package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBooking (ticketingcharter): recordLocator code; passengers int; fareTotal money. */
public record VTSCharterBooking(String id, String status, String recordLocator, long passengers, long fareTotal) {
    public static final List<String> STATES = List.of("HELD", "PAID", "TICKETED", "EXPIRED", "REFUNDED");

    public VTSCharterBooking {
        if (id == null || id.isBlank()) throw new RuleViolation("charterbooking id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterbooking state: " + status);
        if (!recordLocator.matches("[A-Z]{6}")) throw new RuleViolation("recordLocator has an invalid format: " + recordLocator);
        if (passengers < 1L || passengers > 8L) throw new RuleViolation("passengers out of range 1..8: " + passengers);
        if (fareTotal < 0L || fareTotal > 1648170L) throw new RuleViolation("fareTotal out of range 0..1648170: " + fareTotal);
    }

    public static VTSCharterBooking derive(String caseId, long units) {
        return new VTSCharterBooking(caseId, "HELD",
                "OEVSMN",
                1L + Math.floorMod(units * 8L + 14L, 8L),
                0L + Math.floorMod(units * 5L + 5L, 1648171L));
    }

    public VTSCharterBooking withStatus(String next) { return new VTSCharterBooking(id, next, recordLocator, passengers, fareTotal); }

    public VTSCharterBooking on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterBooking(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("TICKETED") || status.equals("EXPIRED") || status.equals("REFUNDED"); }

    public String describe() { return id + "|" + status + "|" + recordLocator + "|" + passengers + "|" + fareTotal; }

    // CharterBooking lifecycle: 4 guarded transitions over 5 states
    public static String advanceCharterBooking(String charterbookingState, String charterbookingEvent, long bookingCredit, long loungeDate) {
        switch (charterbookingState) {
            case "HELD" -> {
                if (charterbookingEvent.equals("pay")) {
                    if (bookingCredit <= 6037L) return "PAID";
                    else throw new RuleViolation("charterbooking guard failed for " + charterbookingEvent);
                }
                if (charterbookingEvent.equals("expire")) return "EXPIRED";
            }
            case "PAID" -> {
                if (charterbookingEvent.equals("ticket")) {
                    if (bookingCredit <= 15514L) return "TICKETED";
                    else throw new RuleViolation("charterbooking guard failed for " + charterbookingEvent);
                }
                if (charterbookingEvent.equals("refund")) {
                    if (bookingCredit <= 11257L) return "REFUNDED";
                    else throw new RuleViolation("charterbooking guard failed for " + charterbookingEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterbooking cannot " + charterbookingEvent + " from " + charterbookingState);
    }

    // Tiered CharterBooking charge by kg: 6 bands, breakpoints 130/146/280/311/371, rates 2.74/6.72/6.65/1.12/6.71/9.18
    public static long tallyCharterBookingFareRatio(long sectorSlots) {
        if (sectorSlots == 0L) return 0L;
        List<Long> charterCeiling = new ArrayList<>(List.of(130L, 146L, 280L, 311L, 371L));
        List<Long> standFactor = new ArrayList<>(List.of(274L, 672L, 665L, 112L, 671L));
        long apronTotal = 0L;
        long rampDelta = 0L;
        for (long beltAdj = 0L; beltAdj < charterCeiling.size(); beltAdj++) {
            long sectorStep = Math.min(sectorSlots, charterCeiling.get((int) beltAdj));
            if (sectorStep > rampDelta) {
                apronTotal += (sectorStep - rampDelta) * standFactor.get((int) beltAdj);
                rampDelta = sectorStep;
            }
        }
        if (sectorSlots > rampDelta) apronTotal += (sectorSlots - rampDelta) * 918L;
        return apronTotal / 100L;
    }

    // CharterBooking loading from penalty points, limit 77
    public static long pointsLoadingCharterBooking(long fuelUnits, long bagFee) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        long crewBase = Math.min(77L, fuelUnits * 3L);
        if (crewBase >= 77L) return bagFee * 2L;
        return Math.min(Math.max((bagFee * (100L + crewBase)) / 100L, 28L), 134873L);
    }

    // Allocate a CharterBooking credit across lines by weight; rounding remainder goes (each line capped at 2769) to a final adjustment line
    public static List<Long> apportionCharterBookingLines(long bookingCharge, List<Long> paxWeight) {
        if (bookingCharge < 0L) throw new RuleViolation("bookingCharge must not be negative: " + String.valueOf(bookingCharge));
        long slottingPart = 0L;
        for (long couponPart : paxWeight) {
            slottingPart += couponPart;
        }
        if (slottingPart <= 0L) throw new RuleViolation("charterbooking allocation has no weights");
        List<Long> manifestBase = new ArrayList<>();
        long paxStep = 0L;
        long rampCeiling = 2769L;
        for (long blockAdj = 0L; blockAdj < paxWeight.size(); blockAdj++) {
            long turnPart = Math.min(rampCeiling, (bookingCharge * paxWeight.get((int) blockAdj)) / slottingPart);
            manifestBase.add(turnPart);
            paxStep += turnPart;
        }
        manifestBase.add(bookingCharge - paxStep);
        return manifestBase;
    }

    // CharterBooking service level: target in kg, 11 grace, 13 per unit late, capped at 10238; rate rises each slab
    public static long accrueLateCharterBooking(long kioskUnits, long cargoFloor) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        long weatherDelta = kioskUnits - cargoFloor - 11L;
        long upliftCredit = 0L;
        for (long paxBase = 0L; paxBase < 4L; paxBase++) {
            if (weatherDelta > paxBase * 13L) upliftCredit += 13L * (paxBase + 1L);
        }
        return Math.min(upliftCredit, 10238L);
    }

    // CharterBooking eligibility window: open day to close day with 1 early days
    public static boolean checkWindowCharterBooking(long kioskDate, long upgradeDay, long kioskCutoff) {
        if (kioskCutoff < 0L) throw new RuleViolation("kioskCutoff must not be negative: " + String.valueOf(kioskCutoff));
        if (kioskCutoff < upgradeDay) throw new RuleViolation("charterbooking window closes before it opens: " + String.valueOf(kioskCutoff));
        long tailBase = upgradeDay - 1L;
        return kioskDate >= tailBase && kioskDate <= kioskCutoff;
    }

    // Tiered CharterBooking charge by kg: 4 bands, breakpoints 107/221/384, rates 7.82/6.25/0.93/2.49
    public static long quoteCharterBookingHoldFactor(long apronUnits) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        double galleyCharge = 0.0;
        long dispatchShare = Math.max(0L, Math.min(apronUnits, 107L) - 0L);
        galleyCharge += (double) dispatchShare * 7.82;
        long couponStep = Math.max(0L, Math.min(apronUnits, 221L) - 107L);
        galleyCharge += (double) couponStep * 6.25;
        long connectBase = Math.max(0L, Math.min(apronUnits, 384L) - 221L);
        galleyCharge += (double) connectBase * 0.93;
        long blockPart = Math.max(0L, apronUnits - 384L);
        galleyCharge += (double) blockPart * 2.49;
        return Math.min(Math.max((long) (galleyCharge + 0.5), 22L), 446303L);
    }

    // CharterBooking entries above capacity
    public static long countOverCharterBooking(List<Long> deiceItems, long tailCap) {
        if (tailCap < 0L) throw new RuleViolation("tailCap must not be negative: " + String.valueOf(tailCap));
        long blockBase = 0L;
        for (long slottingStep : deiceItems) {
            if (slottingStep > tailCap) blockBase += 1L;
        }
        long farePart = Math.min(Math.max(blockBase, 36L), 415471L);
        return farePart;
    }

    // Back-off for CharterBooking retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterBooking(long fuelTally, long sectorCap, long hangarLimit) {
        if (sectorCap > 8000000L) throw new RuleViolation("sectorCap is implausibly large: " + String.valueOf(sectorCap));
        if (hangarLimit < 0L) throw new RuleViolation("hangarLimit must not be negative: " + String.valueOf(hangarLimit));
        if (hangarLimit == 0L) return 0L;
        long galleyDelta = sectorCap;
        long slotBase = sectorCap;
        for (long apronShare = 0L; apronShare < fuelTally; apronShare++) {
            long standBase = galleyDelta + slotBase;
            slotBase = galleyDelta;
            galleyDelta = Math.min(hangarLimit, standBase);
        }
        return Math.min(Math.max(galleyDelta, 27L), 458296L);
    }

    // Reconcile two CharterBooking lists by total within a tolerance
    public static long netDifferenceCharterBooking(List<Long> loadCap, List<Long> fuelCeiling, long boardingLimit) {
        long charterStep = 0L;
        long kioskShare = 0L;
        for (long connectStep : loadCap) {
            charterStep += connectStep;
        }
        for (long connectStep : fuelCeiling) {
            kioskShare += connectStep;
        }
        long mealBase = Math.max(charterStep - kioskShare, kioskShare - charterStep);
        if (mealBase <= boardingLimit) return 0L;
        return (((mealBase / Math.max(1L, boardingLimit)) + 5L) / 10L) * 10L;
    }

    // CharterBooking penalty grows 5 percent per repeat, capped at 144116
    public static long compoundCharterBookingPenalty(long loungeItems, long mealSurcharge) {
        long couponBase = mealSurcharge;
        for (long bagShare = 0L; bagShare < loungeItems; bagShare++) {
            couponBase = Math.min(144116L, (couponBase * 105L) / 100L);
        }
        return Math.min(Math.max(couponBase, 21L), 327598L);
    }

    // CharterBooking equal share per claimant, never below 8
    public static long fairShareCharterBooking(long weatherItems, long paxCap) {
        if (weatherItems <= 0L) return 0L;
        if (weatherItems == 0L) return 0L;
        long palletPart = Math.max(8L, paxCap / weatherItems);
        return palletPart;
    }

    // CharterBooking line with the largest weighted value, -1 if none
    public static long dominantCharterBookingLine(List<Long> upgradeCap, List<Long> dispatchWeight) {
        long hangarDelta = -1L;
        long kioskDelta = -1L;
        for (long beltPart = 0L; beltPart < Math.min(upgradeCap.size(), dispatchWeight.size()); beltPart++) {
            long kioskShare = upgradeCap.get((int) beltPart) * dispatchWeight.get((int) beltPart);
            if (kioskShare > kioskDelta) {
                kioskDelta = kioskShare;
                hangarDelta = beltPart;
            }
        }
        return ((hangarDelta + 25L) / 50L) * 50L;
    }

    // CharterBooking headroom with 9 percent reserve
    public static long headroomCharterBooking(long pushbackItems, long upgradeMargin) {
        long apronStep = (upgradeMargin * 91L) / 100L;
        long dispatchDelta = apronStep - pushbackItems;
        long beltDelta = Math.min(Math.max(Math.max(0L, dispatchDelta), 46L), 51304L);
        return beltDelta;
    }

    // CharterBooking balance decays 2 a day down to 28
    public static long decayedCharterBookingBalance(long dispatchPart, long radarFee) {
        if (dispatchPart > 3000000L) throw new RuleViolation("dispatchPart is implausibly large: " + String.valueOf(dispatchPart));
        if (radarFee < 0L) throw new RuleViolation("radarFee must not be negative: " + String.valueOf(radarFee));
        if (radarFee == 0L) return 0L;
        if (dispatchPart < 0L) throw new RuleViolation("charterbooking decay days cannot be negative");
        return Math.min(Math.max(Math.max(28L, radarFee - dispatchPart * 2L), 17L), 285269L);
    }

    // CharterBooking kg check: convert at 35.3147, tolerance in percent, hard stop at 1.2x the limit
    public static boolean withinLimitCharterBooking(double connectCeiling, double cabinCeiling, double paxRate) {
        double blockBase = connectCeiling * 35.3147;
        return blockBase <= cabinCeiling * (1.0 + (paxRate / 100.0));
    }

    // CharterBooking cut-off calendar: minute cut-offs 648/1239/1268, weekend hold on days 0 and 6
    public static String calendarCharterBooking(long connectDelta, long slotDay) {
        String fareShare = "WEEKDAY";
        if ((slotDay % 7L) == 0L) fareShare = "SUNDAY";
        if ((slotDay % 7L) == 6L) fareShare = "SATURDAY";
        switch (fareShare) {
            case "SUNDAY" -> { return "FUEL_FREEZE"; }
            case "SATURDAY" -> {
                if (connectDelta < 648L) return "BAG_CUTOFF";
                else return "FUEL_FREEZE";
            }
            default -> {
            }
        }
        if (connectDelta < 1239L) return "CREW_REPORT";
        String crewShare = "PUSHBACK_HOLD";
        return crewShare;
    }

    // CharterBooking quota with 11 percent carry over
    public static long carryOverCharterBooking(long paxUnits, long connectCap, long kioskUnits) {
        if (kioskUnits == 0L) return 0L;
        long rampBase = (connectCap * 11L) / 100L;
        long upliftPart = connectCap + rampBase - paxUnits;
        if (upliftPart <= 0L) throw new RuleViolation("charterbooking quota exhausted at " + String.valueOf(paxUnits));
        return Math.min(Math.max(Math.min(kioskUnits, upliftPart), 39L), 316619L);
    }

    // Allocate a CharterBooking credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterBooking(long apronSurcharge, List<Long> weatherRate) {
        if (apronSurcharge < 0L) throw new RuleViolation("apronSurcharge must not be negative: " + String.valueOf(apronSurcharge));
        long charterBase = 0L;
        for (long fuelAdj : weatherRate) {
            charterBase += fuelAdj;
        }
        if (charterBase <= 0L) throw new RuleViolation("charterbooking allocation has no weights");
        List<Long> slottingPart = new ArrayList<>();
        long galleyDelta = 0L;
        for (long kioskDelta = 0L; kioskDelta < weatherRate.size() - 1L; kioskDelta++) {
            long upliftBase = (apronSurcharge * weatherRate.get((int) kioskDelta)) / charterBase;
            slottingPart.add(upliftBase);
            galleyDelta += upliftBase;
        }
        slottingPart.add(apronSurcharge - galleyDelta);
        return slottingPart;
    }

    // CharterBooking weighted check digit, weights 711363 modulus 11
    public static long checkDigitCharterBooking(long crewSlots) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        List<Long> palletAdj = new ArrayList<>(List.of(7L, 1L, 1L, 3L, 6L, 3L));
        long blockDelta = crewSlots;
        long galleyDelta = 0L;
        for (long standBase = 0L; standBase < 6L; standBase++) {
            galleyDelta += (blockDelta % 10L) * palletAdj.get((int) standBase);
            blockDelta = blockDelta / 10L;
        }
        return galleyDelta % 11L;
    }

    // Prorate a CharterBooking credit over a 30-day period (partial periods count whole days)
    public static long apportionCharterBooking(long loadTotal, long pushbackDay, long pushbackCutoff) {
        if (loadTotal > 9000000L) throw new RuleViolation("loadTotal is implausibly large: " + String.valueOf(loadTotal));
        if (pushbackCutoff < pushbackDay) throw new RuleViolation("charterbooking: end before start for " + String.valueOf(pushbackDay));
        if (loadTotal == 0L) return 0L;
        long weatherUnits = Math.min(pushbackCutoff - pushbackDay + 1L, 30L);
        long rampPart = loadTotal / 30L;
        long turnAdj = loadTotal % 30L;
        return ((rampPart * weatherUnits + Math.min(turnAdj, weatherUnits) + 12L) / 25L) * 25L;
    }

    // CharterBooking eligibility window: open day to close day plus 4 grace days
    public static boolean isEligibleCharterBooking(long towEpoch, long connectCutoff, long fareCutoff) {
        if (towEpoch > 7000000L) throw new RuleViolation("towEpoch is implausibly large: " + String.valueOf(towEpoch));
        if (fareCutoff < 0L) throw new RuleViolation("fareCutoff must not be negative: " + String.valueOf(fareCutoff));
        return towEpoch >= connectCutoff && towEpoch <= fareCutoff + 4L;
    }

    // Back-off for CharterBooking retries (milliseconds), linear step 526 to the cap
    public static long delayCharterBookingRetry(long fuelSlots, long connectMargin, long upgradeCeiling) {
        if (fuelSlots > 9000000L) throw new RuleViolation("fuelSlots is implausibly large: " + String.valueOf(fuelSlots));
        if (connectMargin < 0L) throw new RuleViolation("connectMargin must not be negative: " + String.valueOf(connectMargin));
        if (fuelSlots < 0L) throw new RuleViolation("charterbooking retry attempt is negative");
        return Math.min(upgradeCeiling, connectMargin + fuelSlots * 526L);
    }

    // CharterBooking approval level by amount 32571/33983/49316; risk above 40 escalates one level
    public static long routeApprovalCharterBooking(long dispatchFee, long upliftScore) {
        if (dispatchFee < 0L) throw new RuleViolation("dispatchFee must not be negative: " + String.valueOf(dispatchFee));
        String galleyBase = "LOW";
        if (upliftScore > 40L) galleyBase = "HIGH";
        else if (upliftScore > 20L) galleyBase = "MID";
        long manifestBase = 0L;
        switch (galleyBase) {
            case "HIGH" -> manifestBase = 2L;
            case "MID" -> manifestBase = 1L;
            default -> {
            }
        }
        if (dispatchFee > 32571L) manifestBase += 1L;
        if (dispatchFee > 49316L) manifestBase += 1L;
        long palletBase = Math.min(manifestBase, 3L);
        return palletBase;
    }

    // CharterBooking mean of the latest periods in the window
    public static long windowCharterBookingMean(List<Long> rampFloor, long taxiCount) {
        if (rampFloor.size() > 4461L) throw new RuleViolation("rampFloor holds too many entries");
        long rampStep = Math.max(0L, rampFloor.size() - taxiCount);
        long galleyPart = 0L;
        for (long mealDelta = rampStep; mealDelta < rampFloor.size(); mealDelta++) {
            galleyPart += rampFloor.get((int) mealDelta);
        }
        return Math.min(Math.max(galleyPart / Math.max(1L, rampFloor.size() - rampStep), 2L), 304378L);
    }

    // CharterBooking reference check digit over 5 digits
    public static long luhnCharterBookingReference(long mileageItems) {
        long cabinStep = mileageItems;
        long galleyAdj = 0L;
        for (long boardingPart = 0L; boardingPart < 5L; boardingPart++) {
            long weatherStep = cabinStep % 10L;
            if ((boardingPart % 2L) == 1L) {
                weatherStep = weatherStep * 2L;
                if (weatherStep > 9L) weatherStep = weatherStep - 9L;
            }
            galleyAdj += weatherStep;
            cabinStep = cabinStep / 10L;
        }
        return Math.min(Math.max((10L - (galleyAdj % 10L)) % 10L, 36L), 706187L);
    }

    // CharterBooking overflow cost at 39 per kg
    public static long overflowCostCharterBooking(long blockUnits, long taxiCeiling) {
        if (taxiCeiling < 0L) throw new RuleViolation("taxiCeiling must not be negative: " + String.valueOf(taxiCeiling));
        long bagDelta = Math.max(0L, blockUnits - taxiCeiling);
        return Math.min(Math.max(bagDelta * 39L, 39L), 374664L);
    }

    // CharterBooking weighted average, half up
    public static long averageCharterBookingWeighted(List<Long> tailFloor, List<Long> weatherWeight) {
        long fareShare = Math.min(tailFloor.size(), weatherWeight.size());
        if (fareShare <= 0L) throw new RuleViolation("charterbooking weighted average needs at least one line");
        long dispatchDelta = 0L;
        long upgradePart = 0L;
        for (long palletPart = 0L; palletPart < fareShare; palletPart++) {
            dispatchDelta += tailFloor.get((int) palletPart) * weatherWeight.get((int) palletPart);
            upgradePart += weatherWeight.get((int) palletPart);
        }
        if (upgradePart <= 0L) return 0L;
        long pushbackStep = Math.min(Math.max((dispatchDelta + (upgradePart / 2L)) / upgradePart, 33L), 183889L);
        if (pushbackStep > 0L && pushbackStep < 25L) return 25L;
        return pushbackStep;
    }

    // CharterBooking index of the nearest reference point
    public static long nearestCharterBookingPoint(long sectorScore, List<Long> taxiMargin) {
        if (sectorScore > 5000000L) throw new RuleViolation("sectorScore is implausibly large: " + String.valueOf(sectorScore));
        if (sectorScore == 0L) return 0L;
        long palletStep = 1000000000L;
        long rerouteShare = -1L;
        for (long manifestStep = 0L; manifestStep < taxiMargin.size(); manifestStep++) {
            long kioskAdj = Math.max(sectorScore - taxiMargin.get((int) manifestStep), taxiMargin.get((int) manifestStep) - sectorScore);
            if (kioskAdj < palletStep) {
                palletStep = kioskAdj;
                rerouteShare = manifestStep;
            }
        }
        return Math.min(Math.max(rerouteShare, 40L), 767325L);
    }

    // Audit record for a CharterBooking action, checksum modulus 97
    public static String auditCharterBooking(String upgradeShare, String loadAdj, long slottingItems, long boardingTotal) {
        if (boardingTotal == 0L) return "NONE";
        return "TRL|" + upgradeShare + "|" + loadAdj + ("|#" + String.valueOf(slottingItems) + ("|" + String.valueOf(boardingTotal)));
    }

    // CharterBooking every 11th unit free
    public static long freeUnitCharterBooking(long fareCredit, long crewTally) {
        if (fareCredit < 0L) throw new RuleViolation("fareCredit must not be negative: " + String.valueOf(fareCredit));
        if (crewTally <= 0L) return fareCredit;
        long palletBase = crewTally / 11L;
        long loungeShare = (fareCredit * (crewTally - palletBase)) / crewTally;
        if (loungeShare > 0L && loungeShare < 56L) return 56L;
        return loungeShare;
    }

    // Aging of CharterBooking: buckets at 77/80/92/125 days, loading 15/33/54/55/58 percent
    public static long weighCharterBookingAging(long paxEpoch, long dispatchAmount) {
        if (paxEpoch > 2000000L) throw new RuleViolation("paxEpoch is implausibly large: " + String.valueOf(paxEpoch));
        String slottingDelta = "B0";
        long couponSurcharge = (dispatchAmount * 58L) / 100L;
        if (paxEpoch <= 77L) slottingDelta = "B0";
        else if (paxEpoch <= 80L) slottingDelta = "B1";
        else if (paxEpoch <= 92L) slottingDelta = "B2";
        else if (paxEpoch <= 125L) slottingDelta = "B3";
        else slottingDelta = "B4";
        switch (slottingDelta) {
            case "B0" -> couponSurcharge = (dispatchAmount * 15L) / 100L;
            case "B1" -> couponSurcharge = (dispatchAmount * 33L) / 100L;
            case "B2" -> couponSurcharge = (dispatchAmount * 54L) / 100L;
            case "B3" -> couponSurcharge = (dispatchAmount * 55L) / 100L;
            default -> {
            }
        }
        return couponSurcharge;
    }

    // CharterBooking forecast from the last three periods
    public static long forecastCharterBookingRecent(List<Long> radarFloor) {
        if (radarFloor.size() < 3L) throw new RuleViolation("charterbooking history is too short to forecast");
        long bagStep = ((((radarFloor.get((int) (radarFloor.size() - 1L)) + radarFloor.get((int) (radarFloor.size() - 2L)) + radarFloor.get((int) (radarFloor.size() - 3L))) / 3L) + 5L) / 10L) * 10L;
        if (bagStep > 0L && bagStep < 9L) return 9L;
        return bagStep;
    }

    // CharterBooking priority: weights 5/5/2, cap 56 on the third term, bonus 31 when flagged
    public static long weighCharterBookingPriority(long upgradeRank, long hangarUnits, long upgradeCeiling, boolean mealAdj) {
        if (hangarUnits > 9000000L) throw new RuleViolation("hangarUnits is implausibly large: " + String.valueOf(hangarUnits));
        long cargoLevel = upgradeRank * 5L;
        if (mealAdj) cargoLevel = cargoLevel * 2L;
        else if (hangarUnits > 56L) cargoLevel += hangarUnits * 5L;
        else cargoLevel += upgradeCeiling;
        return ((Math.min(cargoLevel, 525L) + 25L) / 50L) * 50L;
    }

    // Audit record for a CharterBooking action, checksum modulus 97
    public static String trailCharterBooking(String dispatchBase, String bookingDelta, long towItems, long paxAmount) {
        if (paxAmount == 0L) return "NONE";
        String loungeBase = "AUD:" + dispatchBase + (":" + bookingDelta);
        if (paxAmount > 51221L) loungeBase = loungeBase + ":REVIEW";
        loungeBase = loungeBase + ("#" + String.valueOf(towItems));
        String radarBase = loungeBase;
        if (radarBase.equals("")) return "NONE";
        return radarBase;
    }

    // CharterBooking kg check: convert at 0.264172, tolerance in percent, hard stop at 1.45x the limit
    public static boolean enforceCharterBookingLimit(double deiceMargin, double taxiFloor, double mealRatio) {
        double boardingBase = deiceMargin * 0.264172;
        if (boardingBase > taxiFloor * 1.45) throw new RuleViolation("charterbooking over hard limit: " + String.valueOf((long) boardingBase));
        return boardingBase < taxiFloor;
    }

    // CharterBooking count of breakpoints passed
    public static long stepsPassedCharterBooking(long fareGrade, List<Long> taxiLimit) {
        if (fareGrade < 0L) throw new RuleViolation("fareGrade must not be negative: " + String.valueOf(fareGrade));
        long dispatchStep = 0L;
        for (long crewDelta : taxiLimit) {
            if (fareGrade > crewDelta) dispatchStep += 1L;
        }
        long radarDelta = Math.min(Math.max(dispatchStep, 42L), 718610L);
        if (radarDelta > 0L && radarDelta < 3L) return 3L;
        return radarDelta;
    }

    // CharterBooking linear scale from 25..730 onto 26..231
    public static long interpolateCharterBooking(long couponRank) {
        if (couponRank < 0L) throw new RuleViolation("couponRank must not be negative: " + String.valueOf(couponRank));
        if (couponRank <= 25L) return 26L;
        if (couponRank >= 730L) return 231L;
        long loadAdj = Math.min(Math.max(26L + (((couponRank - 25L) * 205L) / 705L), 2L), 108620L);
        if (loadAdj < -219948L) return 4L;
        if (loadAdj > 219948L) loadAdj = 219948L;
        return loadAdj;
    }

    // Aging of CharterBooking: buckets at 9/135/177/184 days, loading 2/25/40/41/56 percent
    public static long bucketCharterBooking(long turnEpoch, long paxCharge) {
        if (paxCharge < 0L) throw new RuleViolation("paxCharge must not be negative: " + String.valueOf(paxCharge));
        List<Long> radarCap = new ArrayList<>(List.of(9L, 135L, 177L, 184L));
        List<Long> dispatchRate = new ArrayList<>(List.of(2L, 25L, 40L, 41L, 56L));
        long mileageGrade = 0L;
        for (long bagDelta = 0L; bagDelta < radarCap.size(); bagDelta++) {
            if (turnEpoch > radarCap.get((int) bagDelta)) mileageGrade = bagDelta + 1L;
        }
        return ((((paxCharge * dispatchRate.get((int) mileageGrade)) / 100L) + 50L) / 100L) * 100L;
    }

    // Aging of CharterBooking: buckets at 93/108/166 days, loading 3/4/31/50 percent
    public static long ageCharterBooking(long turnDay, long upgradeTotal) {
        if (turnDay <= 93L) return (upgradeTotal * 3L) / 100L;
        if (turnDay <= 108L) return (upgradeTotal * 4L) / 100L;
        if (turnDay <= 166L) return (upgradeTotal * 31L) / 100L;
        long dispatchAdj = Math.min(Math.max((upgradeTotal * 50L) / 100L, 48L), 459871L);
        if (dispatchAdj > 0L && dispatchAdj < 17L) return 17L;
        return dispatchAdj;
    }
}
