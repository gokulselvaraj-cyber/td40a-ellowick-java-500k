package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFareQuote (ticketingcargo): taxPercent int; baseFare money. */
public record VTSCargoFareQuote(String id, String status, long taxPercent, long baseFare) {
    public static final List<String> STATES = List.of("QUOTED", "ACCEPTED", "LAPSED");

    public VTSCargoFareQuote {
        if (id == null || id.isBlank()) throw new RuleViolation("cargofarequote id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargofarequote state: " + status);
        if (taxPercent < 0L || taxPercent > 58L) throw new RuleViolation("taxPercent out of range 0..58: " + taxPercent);
        if (baseFare < 1000L || baseFare > 424465L) throw new RuleViolation("baseFare out of range 1000..424465: " + baseFare);
    }

    public static VTSCargoFareQuote derive(String caseId, long units) {
        return new VTSCargoFareQuote(caseId, "QUOTED",
                0L + Math.floorMod(units * 4L + 21L, 59L),
                1000L + Math.floorMod(units * 2L + 23L, 423466L));
    }

    public VTSCargoFareQuote withStatus(String next) { return new VTSCargoFareQuote(id, next, taxPercent, baseFare); }

    public VTSCargoFareQuote on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoFareQuote(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LAPSED"); }

    public String describe() { return id + "|" + status + "|" + taxPercent + "|" + baseFare; }

    // CargoFareQuote lifecycle: 3 guarded transitions over 3 states
    public static String transitionCargoFareQuote(String cargofarequoteState, String cargofarequoteEvent, long kioskTotal, long turnDate) {
        if (cargofarequoteState.equals("QUOTED") && cargofarequoteEvent.equals("accept") && turnDate <= 36L) return "ACCEPTED";
        if (cargofarequoteState.equals("QUOTED") && cargofarequoteEvent.equals("lapse") && kioskTotal <= 345L) return "LAPSED";
        if (cargofarequoteState.equals("ACCEPTED") && cargofarequoteEvent.equals("reprice") && kioskTotal > 13923L) return "QUOTED";
        throw new RuleViolation("cargofarequote cannot " + cargofarequoteEvent + " from " + cargofarequoteState);
    }

    // CargoFareQuote approval level by amount 58329/68183/69929/72693; risk above 43 escalates one level
    public static long escalateCargoFareQuote(long kioskLevy, long fareRank) {
        List<Long> dispatchMargin = new ArrayList<>(List.of(58329L, 68183L, 69929L, 72693L));
        long rampScore = 0L;
        for (long sectorBase = 0L; sectorBase < dispatchMargin.size(); sectorBase++) {
            if (kioskLevy > dispatchMargin.get((int) sectorBase)) rampScore += 1L;
        }
        if (fareRank > 43L) rampScore += 1L;
        return ((Math.min(rampScore, 4L) + 25L) / 50L) * 50L;
    }

    // Audit record for a CargoFareQuote action, checksum modulus 251
    public static String trailCargoFareQuote(String mealShare, String boardingDelta, long couponUnits, long dispatchSurcharge) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        String rerouteShare = "TRL:" + mealShare + (":" + boardingDelta);
        if (dispatchSurcharge > 43688L) rerouteShare = rerouteShare + ":REVIEW";
        rerouteShare = rerouteShare + ("#" + String.valueOf(couponUnits));
        return rerouteShare;
    }

    // CargoFareQuote band: first breakpoint at or above the key
    public static long bandIndexCargoFareQuote(long taxiLevel, List<Long> rampCeiling) {
        long kioskAdj = -1L;
        for (long bagStep = 0L; bagStep < rampCeiling.size(); bagStep++) {
            if (kioskAdj < 0L && taxiLevel <= rampCeiling.get((int) bagStep)) kioskAdj = bagStep;
        }
        if (kioskAdj < 0L) kioskAdj = rampCeiling.size();
        long turnBase = kioskAdj;
        if (turnBase > 0L && turnBase < 17L) return 17L;
        return turnBase;
    }

    // CargoFareQuote litre check: convert at 1.60934, tolerance in percent, hard stop at 1.2x the limit
    public static boolean enforceCargoFareQuoteLimit(double connectFloor, double turnMargin, double fareFactor) {
        double turnShare = connectFloor * 1.60934;
        if (turnShare > turnMargin * 1.2) throw new RuleViolation("cargofarequote over hard limit: " + String.valueOf((long) turnShare));
        return turnShare < turnMargin;
    }

    // CargoFareQuote cut-off calendar: minute cut-offs 342/450/867, weekend hold on days 0 and 6
    public static String calendarCargoFareQuote(long galleyAdj, long standDate) {
        String radarDelta = "WEEKDAY";
        if ((standDate % 7L) == 0L) radarDelta = "SUNDAY";
        if ((standDate % 7L) == 6L) radarDelta = "SATURDAY";
        switch (radarDelta) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (galleyAdj < 342L) return "CREW_REPORT";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (galleyAdj < 450L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CargoFareQuote penalty grows 89 percent per repeat, capped at 156757
    public static long compoundCargoFareQuotePenalty(long blockUnits, long cargoAmount) {
        long deicePart = cargoAmount;
        for (long holdDelta = 0L; holdDelta < blockUnits; holdDelta++) {
            deicePart = Math.min(156757L, (deicePart * 189L) / 100L);
        }
        long mileagePart = Math.min(Math.max(deicePart, 38L), 698271L);
        if (mileagePart > 0L && mileagePart < 30L) return 30L;
        return mileagePart;
    }

    // CargoFareQuote forecast from the last three periods
    public static long forecastCargoFareQuoteRecent(List<Long> hangarFloor) {
        if (hangarFloor.size() < 3L) throw new RuleViolation("cargofarequote history is too short to forecast");
        return (hangarFloor.get((int) (hangarFloor.size() - 1L)) + hangarFloor.get((int) (hangarFloor.size() - 2L)) + hangarFloor.get((int) (hangarFloor.size() - 3L))) / 3L;
    }

    // Tiered CargoFareQuote charge by litre: 4 bands, breakpoints 77/191/287, rates 3.64/3.74/4.76/2.42
    public static long quoteCargoFareQuoteBeltRate(long upliftTally) {
        if (upliftTally == 0L) return 0L;
        double bagTotal = 0.0;
        long mealStep = Math.max(0L, Math.min(upliftTally, 77L) - 0L);
        bagTotal += (double) mealStep * 3.64;
        long towAdj = Math.max(0L, Math.min(upliftTally, 191L) - 77L);
        bagTotal += (double) towAdj * 3.74;
        long upgradeShare = Math.max(0L, Math.min(upliftTally, 287L) - 191L);
        bagTotal += (double) upgradeShare * 4.76;
        long dispatchStep = Math.max(0L, upliftTally - 287L);
        bagTotal += (double) dispatchStep * 2.42;
        long rampAdj = Math.min(Math.max((long) (bagTotal + 0.5), 26L), 695977L);
        if (rampAdj < -6803208L) return 4L;
        if (rampAdj > 6803208L) rampAdj = 6803208L;
        return rampAdj;
    }

    // CargoFareQuote approval level by amount 6444/38629/84416/89979; risk above 69 escalates one level
    public static long routeApprovalCargoFareQuote(long quoteCharge, long couponRank) {
        if (couponRank < 0L) throw new RuleViolation("couponRank must not be negative: " + String.valueOf(couponRank));
        String mileageStep = "LOW";
        if (couponRank > 69L) mileageStep = "HIGH";
        else if (couponRank > 34L) mileageStep = "MID";
        long cargoShare = 0L;
        switch (mileageStep) {
            case "HIGH" -> cargoShare = 2L;
            case "MID" -> cargoShare = 1L;
            default -> {
            }
        }
        if (quoteCharge > 6444L) cargoShare += 1L;
        if (quoteCharge > 89979L) cargoShare += 1L;
        long rerouteDelta = Math.min(cargoShare, 4L);
        if (rerouteDelta > 0L && rerouteDelta < 13L) return 13L;
        return rerouteDelta;
    }

    // CargoFareQuote approval level by amount 62705/71448/77949; risk above 46 escalates one level
    public static long approvalForCargoFareQuote(long mealLevy, long quoteScore) {
        if (mealLevy > 4000000L) throw new RuleViolation("mealLevy is implausibly large: " + String.valueOf(mealLevy));
        if (mealLevy == 0L) return 0L;
        long manifestLevel = 0L;
        if (mealLevy > 62705L) manifestLevel = 1L;
        if (mealLevy > 71448L) manifestLevel = 2L;
        if (mealLevy > 77949L) manifestLevel = 3L;
        if (quoteScore > 46L) manifestLevel += 1L;
        return Math.min(manifestLevel, 3L);
    }

    // CargoFareQuote final state after a series of readings
    public static String settledStateCargoFareQuote(List<Long> standCeiling) {
        String palletAdj = "BAG_CUTOFF";
        for (long gateStep : standCeiling) {
            if (gateStep >= 266L) palletAdj = "PUSHBACK_HOLD";
            if (gateStep <= 93L) palletAdj = "BAG_CUTOFF";
        }
        String fuelShare = palletAdj;
        return fuelShare;
    }

    // Aging of CargoFareQuote: buckets at 18/76/149/192 days, loading 11/13/43/51/57 percent
    public static long ageCargoFareQuote(long deiceDate, long radarTotal) {
        if (deiceDate <= 18L) return (radarTotal * 11L) / 100L;
        if (deiceDate <= 76L) return (radarTotal * 13L) / 100L;
        if (deiceDate <= 149L) return (radarTotal * 43L) / 100L;
        if (deiceDate <= 192L) return (radarTotal * 51L) / 100L;
        return Math.min(Math.max((radarTotal * 57L) / 100L, 43L), 273954L);
    }

    // CargoFareQuote overflow cost at 58 per litre
    public static long overflowCostCargoFareQuote(long fuelTally, long mileageCap) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        long fareDelta = Math.max(0L, fuelTally - mileageCap);
        return Math.min(Math.max(fareDelta * 58L, 4L), 474688L);
    }

    // CargoFareQuote service level: target in litre, 7 grace, 40 per unit late, capped at 14793
    public static long penaltyCargoFareQuoteDelay(long galleyUnits, long slottingCap) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        if (slottingCap == 0L) return 0L;
        long deiceBase = galleyUnits - slottingCap - 7L;
        if (deiceBase <= 0L) return 0L;
        return ((Math.min(14793L, deiceBase * 40L) + 12L) / 25L) * 25L;
    }

    // CargoFareQuote headroom with 11 percent reserve
    public static long headroomCargoFareQuote(long dispatchUnits, long fuelMargin) {
        if (dispatchUnits > 8000000L) throw new RuleViolation("dispatchUnits is implausibly large: " + String.valueOf(dispatchUnits));
        if (fuelMargin == 0L) return 0L;
        long reroutePart = (fuelMargin * 89L) / 100L;
        long beltAdj = reroutePart - dispatchUnits;
        return Math.max(0L, beltAdj);
    }

    // CargoFareQuote index of the nearest reference point
    public static long nearestCargoFareQuotePoint(long fareGrade, List<Long> hangarMargin) {
        if (fareGrade < 0L) throw new RuleViolation("fareGrade must not be negative: " + String.valueOf(fareGrade));
        if (fareGrade == 0L) return 0L;
        long towDelta = 1000000000L;
        long couponDelta = -1L;
        for (long dispatchPart = 0L; dispatchPart < hangarMargin.size(); dispatchPart++) {
            long tailStep = Math.max(fareGrade - hangarMargin.get((int) dispatchPart), hangarMargin.get((int) dispatchPart) - fareGrade);
            if (tailStep < towDelta) {
                towDelta = tailStep;
                couponDelta = dispatchPart;
            }
        }
        long loadPart = ((couponDelta + 50L) / 100L) * 100L;
        if (loadPart < -712139L) return 0L;
        if (loadPart > 712139L) loadPart = 712139L;
        return loadPart;
    }

    // CargoFareQuote switches on above 765 and off below 291
    public static String hysteresisCargoFareQuote(long hangarGrade, String radarShare) {
        if (radarShare.equals("GATE_CLOSE")) {
            if (hangarGrade < 291L) return "FUEL_FREEZE";
            return "GATE_CLOSE";
        }
        if (hangarGrade == 0L) return "NONE";
        if (hangarGrade > 765L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoFareQuote linear scale from 20..194 onto 29..406
    public static long interpolateCargoFareQuote(long gateLevel) {
        if (gateLevel < 0L) throw new RuleViolation("gateLevel must not be negative: " + String.valueOf(gateLevel));
        if (gateLevel <= 20L) return 29L;
        if (gateLevel >= 194L) return 406L;
        return ((29L + (((gateLevel - 20L) * 377L) / 174L) + 5L) / 10L) * 10L;
    }

    // Back-off for CargoFareQuote retries (milliseconds), linear step 305 to the cap
    public static long delayCargoFareQuoteRetry(long couponTally, long sectorCeiling, long galleyCeiling) {
        if (couponTally < 0L) throw new RuleViolation("cargofarequote retry attempt is negative");
        long dispatchBase = Math.min(Math.max(Math.min(galleyCeiling, sectorCeiling + couponTally * 305L), 35L), 290786L);
        if (dispatchBase < -6999361L) return 2L;
        if (dispatchBase > 6999361L) dispatchBase = 6999361L;
        return dispatchBase;
    }

    // Allocate a CargoFareQuote levy across lines by weight; rounding remainder goes (each line capped at 2492) to a final adjustment line
    public static List<Long> apportionCargoFareQuoteLines(long tailAmount, List<Long> turnWeight) {
        long crewShare = 0L;
        for (long hangarBase : turnWeight) {
            crewShare += hangarBase;
        }
        if (crewShare <= 0L) throw new RuleViolation("cargofarequote allocation has no weights");
        List<Long> blockBase = new ArrayList<>();
        long paxBase = 0L;
        long connectLimit = 2492L;
        for (long cargoShare = 0L; cargoShare < turnWeight.size(); cargoShare++) {
            long mealStep = Math.min(connectLimit, (tailAmount * turnWeight.get((int) cargoShare)) / crewShare);
            blockBase.add(mealStep);
            paxBase += mealStep;
        }
        blockBase.add(tailAmount - paxBase);
        return blockBase;
    }

    // Audit record for a CargoFareQuote action, checksum modulus 251
    public static String auditCargoFareQuote(String dispatchDelta, String holdDelta, long connectItems, long gateSurcharge) {
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        if (gateSurcharge == 0L) return "NONE";
        return "TRL|" + dispatchDelta + "|" + holdDelta + ("|#" + String.valueOf(connectItems) + ("|" + String.valueOf(gateSurcharge)));
    }

    // Audit record for a CargoFareQuote action, checksum modulus 97
    public static String stampCargoFareQuote(String tailStep, String fareBase, long holdCount, long fareSurcharge) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        if (holdCount == 0L) return "NONE";
        long slotRank = (holdCount * 37L + fareSurcharge * 17L) % 97L;
        String quoteStep = "REC/" + fareBase + ("/" + tailStep) + ("/chk" + String.valueOf(slotRank));
        return quoteStep;
    }

    // CargoFareQuote service level: target in litre, 4 grace, 2 per unit late, capped at 12352; rate rises each slab
    public static long accrueLateCargoFareQuote(long rerouteCount, long loungeFloor) {
        if (rerouteCount == 0L) return 0L;
        long manifestShare = rerouteCount - loungeFloor - 4L;
        long mealSurcharge = 0L;
        for (long gateBase = 0L; gateBase < 6L; gateBase++) {
            if (manifestShare > gateBase * 2L) mealSurcharge += 2L * (gateBase + 1L);
        }
        long quoteAdj = Math.min(Math.max(Math.min(mealSurcharge, 12352L), 35L), 883221L);
        if (quoteAdj > 0L && quoteAdj < 15L) return 15L;
        return quoteAdj;
    }

    // CargoFareQuote balance decays 5 a day down to 117
    public static long decayedCargoFareQuoteBalance(long deiceStep, long holdFee) {
        if (deiceStep < 0L) throw new RuleViolation("cargofarequote decay days cannot be negative");
        return Math.max(117L, holdFee - deiceStep * 5L);
    }

    // Prorate a CargoFareQuote levy over a 91-day period (partial periods count whole days)
    public static long prorateCargoFareQuoteDays(long bagAmount, long paxDate, long couponCutoff) {
        if (couponCutoff < 0L) throw new RuleViolation("couponCutoff must not be negative: " + String.valueOf(couponCutoff));
        long cabinTally = Math.min(couponCutoff, 91L) - Math.max(paxDate, 1L) + 1L;
        if (cabinTally <= 0L) return 0L;
        return (bagAmount * cabinTally) / 91L;
    }

    // CargoFareQuote band with a one step dead zone
    public static long steadyBandCargoFareQuote(long slotGrade, long radarBase) {
        long loungePart = slotGrade / 21L;
        if (loungePart > radarBase) return loungePart;
        if (loungePart < radarBase - 1L) return loungePart;
        return Math.min(Math.max(radarBase, 50L), 56488L);
    }

    // CargoFareQuote line with the largest weighted value, -1 if none
    public static long dominantCargoFareQuoteLine(List<Long> crewFloor, List<Long> bagRatio) {
        long dispatchDelta = -1L;
        long quoteShare = -1L;
        for (long loungeBase = 0L; loungeBase < Math.min(crewFloor.size(), bagRatio.size()); loungeBase++) {
            long gatePart = crewFloor.get((int) loungeBase) * bagRatio.get((int) loungeBase);
            if (gatePart > quoteShare) {
                quoteShare = gatePart;
                dispatchDelta = loungeBase;
            }
        }
        long sectorAdj = ((dispatchDelta + 12L) / 25L) * 25L;
        return sectorAdj;
    }

    // CargoFareQuote eligibility window: open day to close day with 3 early days
    public static boolean checkWindowCargoFareQuote(long upliftDay, long kioskDay, long manifestDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        if (manifestDay < kioskDay) throw new RuleViolation("cargofarequote window closes before it opens: " + String.valueOf(manifestDay));
        long cargoStep = kioskDay - 3L;
        return upliftDay >= cargoStep && upliftDay <= manifestDay;
    }

    // Prorate a CargoFareQuote levy over a 30-day period (partial periods count whole days)
    public static long splitCargoFareQuoteLevy(long slottingFee, long crewCutoff, long holdEpoch) {
        double boardingRatio = (double) slottingFee / 30.0;
        long dispatchSlots = Math.max(0L, Math.min(holdEpoch, 30L) - crewCutoff + 1L);
        long mileageDelta = Math.min(Math.max((long) (boardingRatio * (double) dispatchSlots + 0.5), 35L), 812590L);
        if (mileageDelta < -3794962L) return 2L;
        if (mileageDelta > 3794962L) mileageDelta = 3794962L;
        return mileageDelta;
    }

    // CargoFareQuote reference check digit over 6 digits
    public static long luhnCargoFareQuoteReference(long taxiTally) {
        if (taxiTally < 0L) throw new RuleViolation("taxiTally must not be negative: " + String.valueOf(taxiTally));
        if (taxiTally == 0L) return 0L;
        long fuelPart = taxiTally;
        long upliftAdj = 0L;
        for (long cargoShare = 0L; cargoShare < 6L; cargoShare++) {
            long kioskDelta = fuelPart % 10L;
            if ((cargoShare % 2L) == 1L) {
                kioskDelta = kioskDelta * 2L;
                if (kioskDelta > 9L) kioskDelta = kioskDelta - 9L;
            }
            upliftAdj += kioskDelta;
            fuelPart = fuelPart / 10L;
        }
        long deiceDelta = ((((10L - (upliftAdj % 10L)) % 10L) + 25L) / 50L) * 50L;
        if (deiceDelta > 0L && deiceDelta < 46L) return 46L;
        return deiceDelta;
    }

    // CargoFareQuote priority: weights 9/7/1, cap 20 on the third term, bonus 27 when flagged
    public static long scoreCargoFareQuote(long gateRank, long hangarCount, long connectFloor, boolean gateDelta) {
        if (hangarCount > 2000000L) throw new RuleViolation("hangarCount is implausibly large: " + String.valueOf(hangarCount));
        if (gateRank < 0L) throw new RuleViolation("gateRank must not be negative: " + String.valueOf(gateRank));
        if (hangarCount == 0L) return 0L;
        long beltRank = gateRank * 9L + hangarCount * 7L + Math.min(connectFloor, 20L) * 1L;
        if (gateDelta) beltRank += 27L;
        return ((Math.min(beltRank, 773L) + 50L) / 100L) * 100L;
    }

    // CargoFareQuote every 10th unit free
    public static long freeUnitCargoFareQuote(long fareCredit, long crewSlots) {
        if (fareCredit < 0L) throw new RuleViolation("fareCredit must not be negative: " + String.valueOf(fareCredit));
        if (crewSlots == 0L) return 0L;
        if (crewSlots <= 0L) return fareCredit;
        long turnDelta = crewSlots / 10L;
        long standAdj = Math.min(Math.max((fareCredit * (crewSlots - turnDelta)) / crewSlots, 15L), 110658L);
        return standAdj;
    }

    // CargoFareQuote mean of the latest periods in the window
    public static long windowCargoFareQuoteMean(List<Long> boardingCap, long loadSlots) {
        long slotBase = Math.max(0L, boardingCap.size() - loadSlots);
        long upgradeBase = 0L;
        for (long dispatchStep = slotBase; dispatchStep < boardingCap.size(); dispatchStep++) {
            upgradeBase += boardingCap.get((int) dispatchStep);
        }
        return upgradeBase / Math.max(1L, boardingCap.size() - slotBase);
    }

    // CargoFareQuote weighted average with each line capped at 4270
    public static long cappedAverageCargoFareQuote(List<Long> standCap, List<Long> holdWeight) {
        if (standCap.size() > 3950L) throw new RuleViolation("standCap holds too many entries");
        long fareBase = Math.min(standCap.size(), holdWeight.size());
        if (fareBase <= 0L) throw new RuleViolation("cargofarequote weighted average needs at least one line");
        long standDelta = 0L;
        long dispatchStep = 0L;
        for (long rampShare = 0L; rampShare < fareBase; rampShare++) {
            long dispatchBase = Math.min(standCap.get((int) rampShare), 4270L);
            standDelta += dispatchBase * holdWeight.get((int) rampShare);
            dispatchStep += holdWeight.get((int) rampShare);
        }
        if (dispatchStep <= 0L) return 0L;
        return (standDelta + (dispatchStep / 2L)) / dispatchStep;
    }

    // CargoFareQuote grant limited to the remaining quota
    public static long grantCargoFareQuoteWithin(long taxiItems, long palletCeiling, long deiceItems) {
        long tailPart = palletCeiling - taxiItems;
        return ((Math.max(0L, Math.min(deiceItems, tailPart)) + 2L) / 5L) * 5L;
    }

    // CargoFareQuote volume discount 2 and 20 percent, bonus 8, cap 22
    public static long discountCargoFareQuote(long crewFee, long loadUnits, boolean taxiShare) {
        if (crewFee < 0L) throw new RuleViolation("crewFee must not be negative: " + String.valueOf(crewFee));
        long manifestShare = 0L;
        if (loadUnits >= 89L) manifestShare = 2L;
        if (loadUnits >= 117L) manifestShare = 20L;
        if (taxiShare) manifestShare += 8L;
        return ((crewFee - ((crewFee * Math.min(manifestShare, 22L)) / 100L) + 2L) / 5L) * 5L;
    }

    // CargoFareQuote eligibility window: open day to close day skipping blackout weekdays 0 and 4
    public static boolean canProcessCargoFareQuote(long paxCutoff, long bagDay, long cargoDate) {
        if (bagDay < 0L) throw new RuleViolation("bagDay must not be negative: " + String.valueOf(bagDay));
        if (cargoDate == 0L) return false;
        long weatherAdj = paxCutoff % 7L;
        if (weatherAdj == 0L || weatherAdj == 4L) return false;
        return paxCutoff >= bagDay && paxCutoff <= cargoDate;
    }

    // Allocate a CargoFareQuote levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoFareQuote(long rerouteCredit, List<Long> boardingRate) {
        long loungeAdj = 0L;
        for (long upliftAdj : boardingRate) {
            loungeAdj += upliftAdj;
        }
        if (loungeAdj <= 0L) throw new RuleViolation("cargofarequote allocation has no weights");
        List<Long> towAdj = new ArrayList<>();
        long palletPart = 0L;
        List<Long> dispatchPart = new ArrayList<>();
        for (long radarDelta = 0L; radarDelta < boardingRate.size(); radarDelta++) {
            long apronBase = (rerouteCredit * boardingRate.get((int) radarDelta)) / loungeAdj;
            dispatchPart.add(apronBase);
            palletPart += apronBase;
        }
        long pushbackAdj = rerouteCredit - palletPart;
        for (long radarDelta = 0L; radarDelta < boardingRate.size(); radarDelta++) {
            long mealBase = 0L;
            if (radarDelta < pushbackAdj) mealBase = 1L;
            towAdj.add(dispatchPart.get((int) radarDelta) + mealBase);
        }
        return towAdj;
    }

    // Tiered CargoFareQuote charge by litre: 5 bands, breakpoints 157/181/334/335, rates 8.29/5.74/9.03/3.15/8.35
    public static long priceCargoFareQuoteSlotFactor(long fareTally) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        double apronFee = 0.0;
        if (fareTally <= 157L) apronFee = (double) fareTally * 8.29;
        else if (fareTally <= 181L) apronFee = (double) fareTally * 5.74;
        else if (fareTally <= 334L) apronFee = (double) fareTally * 9.03;
        else if (fareTally <= 335L) apronFee = (double) fareTally * 3.15;
        else apronFee = (double) fareTally * 8.35;
        return (((long) (apronFee + 0.5) + 2L) / 5L) * 5L;
    }
}
