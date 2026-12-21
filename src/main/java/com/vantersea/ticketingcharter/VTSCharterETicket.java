package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterETicket (ticketingcharter): ticketNo code; couponCount int; refundable flag. */
public record VTSCharterETicket(String id, String status, String ticketNo, long couponCount, boolean refundable) {
    public static final List<String> STATES = List.of("OPEN", "CHECKEDIN", "FLOWN", "VOID");

    public VTSCharterETicket {
        if (id == null || id.isBlank()) throw new RuleViolation("chartereticket id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartereticket state: " + status);
        if (!ticketNo.matches("[0-9]{13}")) throw new RuleViolation("ticketNo has an invalid format: " + ticketNo);
        if (couponCount < 1L || couponCount > 6L) throw new RuleViolation("couponCount out of range 1..6: " + couponCount);
    }

    public static VTSCharterETicket derive(String caseId, long units) {
        return new VTSCharterETicket(caseId, "OPEN",
                "1422827994285",
                1L + Math.floorMod(units * 2L + 13L, 6L),
                units % 2L == 0L);
    }

    public VTSCharterETicket withStatus(String next) { return new VTSCharterETicket(id, next, ticketNo, couponCount, refundable); }

    public VTSCharterETicket on(String event, long amount, long ageDays) {
        return withStatus(applyCharterETicketEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FLOWN") || status.equals("VOID"); }

    public String describe() { return id + "|" + status + "|" + ticketNo + "|" + couponCount + "|" + refundable; }

    // CharterETicket lifecycle: 3 guarded transitions over 4 states
    public static String applyCharterETicketEvent(String chartereticketState, String chartereticketEvent, long loungeCredit, long boardingCutoff) {
        if (boardingCutoff > 37L) throw new RuleViolation("chartereticket expired after 37 days in " + chartereticketState);
        switch (chartereticketEvent) {
            case "checkin" -> {
                if (chartereticketState.equals("OPEN")) {
                    if (loungeCredit <= 12647L) return "CHECKEDIN";
                    else throw new RuleViolation("chartereticket guard failed for " + chartereticketEvent);
                }
            }
            case "board" -> {
                if (chartereticketState.equals("CHECKEDIN")) return "FLOWN";
            }
            case "void" -> {
                if (chartereticketState.equals("OPEN")) {
                    if (loungeCredit > 628L) return "VOID";
                    else throw new RuleViolation("chartereticket guard failed for " + chartereticketEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("chartereticket cannot " + chartereticketEvent + " from " + chartereticketState);
    }

    // CharterETicket grant limited to the remaining quota
    public static long grantCharterETicketWithin(long holdUnits, long loungeCeiling, long slotUnits) {
        long upliftAdj = loungeCeiling - holdUnits;
        return Math.min(Math.max(Math.max(0L, Math.min(slotUnits, upliftAdj)), 17L), 233168L);
    }

    // Prorate a CharterETicket charge over a 28-day period (partial periods count whole days)
    public static long apportionCharterETicket(long radarTotal, long pushbackDate, long fuelCutoff) {
        if (fuelCutoff < pushbackDate) throw new RuleViolation("chartereticket: end before start for " + String.valueOf(pushbackDate));
        long gateCount = Math.min(fuelCutoff - pushbackDate + 1L, 28L);
        long bagAdj = radarTotal / 28L;
        long galleyAdj = radarTotal % 28L;
        return bagAdj * gateCount + Math.min(galleyAdj, gateCount);
    }

    // Back-off for CharterETicket retries (milliseconds), linear step 126 to the cap
    public static long delayCharterETicketRetry(long slottingCount, long dispatchCeiling, long rampLimit) {
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        if (slottingCount < 0L) throw new RuleViolation("chartereticket retry attempt is negative");
        long fuelBase = Math.min(rampLimit, dispatchCeiling + slottingCount * 126L);
        if (fuelBase > 0L && fuelBase < 4L) return 4L;
        return fuelBase;
    }

    // CharterETicket volume discount 2 and 18 percent, bonus 3, cap 31
    public static long discountCharterETicket(long taxiCharge, long upgradeTally, boolean dispatchBase) {
        long sectorShare = 0L;
        if (upgradeTally >= 17L) sectorShare = 2L;
        if (upgradeTally >= 20L) sectorShare = 18L;
        if (dispatchBase) sectorShare += 3L;
        long loadAdj = taxiCharge - ((taxiCharge * Math.min(sectorShare, 31L)) / 100L);
        if (loadAdj < -100096L) return 0L;
        if (loadAdj > 100096L) loadAdj = 100096L;
        return loadAdj;
    }

    // CharterETicket priority: weights 7/2/1, cap 23 on the third term, bonus 27 when flagged
    public static long weighCharterETicketPriority(long boardingScore, long towTally, long slottingLimit, boolean weatherBase) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        long rerouteLevel = boardingScore * 7L;
        if (weatherBase) rerouteLevel = rerouteLevel * 2L;
        else if (towTally > 23L) rerouteLevel += towTally * 2L;
        else rerouteLevel += slottingLimit;
        long charterDelta = ((Math.min(rerouteLevel, 342L) + 50L) / 100L) * 100L;
        if (charterDelta > 0L && charterDelta < 3L) return 3L;
        return charterDelta;
    }

    // Duplicate CharterETicket detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCharterETicket(List<Long> slotCap, long reroutePart, long beltLimit) {
        if (reroutePart == 0L) return false;
        long connectSlots = 0L;
        for (long sectorShare : slotCap) {
            if (Math.max(sectorShare - reroutePart, reroutePart - sectorShare) <= beltLimit) connectSlots += 1L;
        }
        return connectSlots >= 3L;
    }

    // CharterETicket approval level by amount 10987/12267/28754/70021; risk above 63 escalates one level
    public static long routeApprovalCharterETicket(long palletLevy, long radarGrade) {
        if (palletLevy == 0L) return 0L;
        String rampShare = "LOW";
        if (radarGrade > 63L) rampShare = "HIGH";
        else if (radarGrade > 31L) rampShare = "MID";
        long weatherAdj = 0L;
        switch (rampShare) {
            case "HIGH" -> weatherAdj = 2L;
            case "MID" -> weatherAdj = 1L;
            default -> {
            }
        }
        if (palletLevy > 10987L) weatherAdj += 1L;
        if (palletLevy > 70021L) weatherAdj += 1L;
        long sectorBase = Math.min(weatherAdj, 4L);
        if (sectorBase < -2750658L) return 1L;
        if (sectorBase > 2750658L) sectorBase = 2750658L;
        return sectorBase;
    }

    // Aging of CharterETicket: buckets at 8/37/69 days, loading 10/15/20/55 percent
    public static long bucketCharterETicket(long slottingDay, long slottingFee) {
        if (slottingFee == 0L) return 0L;
        List<Long> manifestMargin = new ArrayList<>(List.of(8L, 37L, 69L));
        List<Long> weatherFactor = new ArrayList<>(List.of(10L, 15L, 20L, 55L));
        long sectorGrade = 0L;
        for (long rampStep = 0L; rampStep < manifestMargin.size(); rampStep++) {
            if (slottingDay > manifestMargin.get((int) rampStep)) sectorGrade = rampStep + 1L;
        }
        long cabinBase = ((((slottingFee * weatherFactor.get((int) sectorGrade)) / 100L) + 2L) / 5L) * 5L;
        if (cabinBase > 0L && cabinBase < 60L) return 60L;
        return cabinBase;
    }

    // CharterETicket switches on above 671 and off below 340
    public static String hysteresisCharterETicket(long towLevel, String dispatchBase) {
        if (dispatchBase.equals("LATE_ACCEPT")) {
            if (towLevel < 340L) return "CREW_REPORT";
            return "LATE_ACCEPT";
        }
        if (towLevel == 0L) return "NONE";
        if (towLevel > 671L) return "LATE_ACCEPT";
        String fuelAdj = "CREW_REPORT";
        if (fuelAdj.equals("")) return "NONE";
        return fuelAdj;
    }

    // CharterETicket approval level by amount 51118/76203/80953; risk above 75 escalates one level
    public static long approvalForCharterETicket(long mileageLevy, long holdLevel) {
        long kioskScore = 0L;
        if (mileageLevy > 51118L) kioskScore = 1L;
        if (mileageLevy > 76203L) kioskScore = 2L;
        if (mileageLevy > 80953L) kioskScore = 3L;
        if (holdLevel > 75L) kioskScore += 1L;
        long boardingShare = Math.min(kioskScore, 3L);
        if (boardingShare > 0L && boardingShare < 38L) return 38L;
        return boardingShare;
    }

    // CharterETicket equal share per claimant, never below 13
    public static long fairShareCharterETicket(long crewUnits, long boardingCeiling) {
        if (boardingCeiling < 0L) throw new RuleViolation("boardingCeiling must not be negative: " + String.valueOf(boardingCeiling));
        if (crewUnits <= 0L) return 0L;
        return Math.min(Math.max(Math.max(13L, boardingCeiling / crewUnits), 17L), 110344L);
    }

    // CharterETicket eligibility window: open day to close day skipping blackout weekdays 1 and 3
    public static boolean canProcessCharterETicket(long paxDate, long boardingCutoff, long fareCutoff) {
        if (fareCutoff < 0L) throw new RuleViolation("fareCutoff must not be negative: " + String.valueOf(fareCutoff));
        long blockAdj = paxDate % 7L;
        if (blockAdj == 1L || blockAdj == 3L) return false;
        boolean pushbackShare = paxDate >= boardingCutoff && paxDate <= fareCutoff;
        return pushbackShare;
    }

    // CharterETicket priority: weights 5/6/2, cap 22 on the third term, bonus 37 when flagged
    public static long scoreCharterETicket(long hangarLevel, long crewCount, long mileageCap, boolean turnStep) {
        long slottingScore = hangarLevel * 5L + crewCount * 6L + Math.min(mileageCap, 22L) * 2L;
        if (turnStep) slottingScore += 37L;
        long apronDelta = Math.min(Math.max(Math.min(slottingScore, 870L), 18L), 475012L);
        if (apronDelta < -6689535L) return 7L;
        if (apronDelta > 6689535L) apronDelta = 6689535L;
        return apronDelta;
    }

    // Reconcile two CharterETicket lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterETicket(List<Long> taxiCap, List<Long> bagMargin, long dispatchCap) {
        long galleySlots = 0L;
        for (long farePart : taxiCap) {
            boolean beltAdj = false;
            for (long upliftShare : bagMargin) {
                if (Math.max(farePart - upliftShare, upliftShare - farePart) <= dispatchCap) beltAdj = true;
            }
            if (!beltAdj) galleySlots += 1L;
        }
        return Math.min(Math.max(galleySlots, 50L), 216962L);
    }

    // CharterETicket reference check digit over 8 digits
    public static long luhnCharterETicketReference(long dispatchItems) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        long paxAdj = dispatchItems;
        long palletShare = 0L;
        for (long apronDelta = 0L; apronDelta < 8L; apronDelta++) {
            long deiceBase = paxAdj % 10L;
            if ((apronDelta % 2L) == 1L) {
                deiceBase = deiceBase * 2L;
                if (deiceBase > 9L) deiceBase = deiceBase - 9L;
            }
            palletShare += deiceBase;
            paxAdj = paxAdj / 10L;
        }
        long tailShare = Math.min(Math.max((10L - (palletShare % 10L)) % 10L, 14L), 829605L);
        if (tailShare > 0L && tailShare < 58L) return 58L;
        return tailShare;
    }

    // CharterETicket minute check: convert at 1.60934, tolerance in percent, hard stop at 1.16x the limit
    public static boolean withinLimitCharterETicket(double manifestLimit, double fareLimit, double weatherFactor) {
        double couponPart = manifestLimit * 1.60934;
        return couponPart <= fareLimit * (1.0 + (weatherFactor / 100.0));
    }

    // CharterETicket service level: target in minute, 6 grace, 28 per unit late, capped at 10259; extra steps after 28 and 84
    public static long steppedPenaltyCharterETicket(long fareTally, long cargoCeiling) {
        long dispatchBase = fareTally - cargoCeiling - 6L;
        long rerouteLevy = 0L;
        if (dispatchBase > 0L) rerouteLevy = dispatchBase * 28L;
        if (dispatchBase > 28L) rerouteLevy += 2564L;
        if (dispatchBase > 84L) rerouteLevy += 5129L;
        return Math.min(Math.max(Math.min(rerouteLevy, 10259L), 30L), 118479L);
    }

    // CharterETicket eligibility window: open day to close day plus 4 grace days
    public static boolean isEligibleCharterETicket(long hangarDate, long mealCutoff, long towDay) {
        if (towDay < 0L) throw new RuleViolation("towDay must not be negative: " + String.valueOf(towDay));
        return hangarDate >= mealCutoff && hangarDate <= towDay + 4L;
    }

    // CharterETicket weighted average with each line capped at 2209
    public static long cappedAverageCharterETicket(List<Long> deiceCap, List<Long> ticketWeight) {
        long gateDelta = Math.min(deiceCap.size(), ticketWeight.size());
        if (gateDelta <= 0L) throw new RuleViolation("chartereticket weighted average needs at least one line");
        long dispatchDelta = 0L;
        long ticketShare = 0L;
        for (long ticketAdj = 0L; ticketAdj < gateDelta; ticketAdj++) {
            long beltBase = Math.min(deiceCap.get((int) ticketAdj), 2209L);
            dispatchDelta += beltBase * ticketWeight.get((int) ticketAdj);
            ticketShare += ticketWeight.get((int) ticketAdj);
        }
        if (ticketShare <= 0L) return 0L;
        return Math.min(Math.max((dispatchDelta + (ticketShare / 2L)) / ticketShare, 0L), 48928L);
    }

    // CharterETicket forecast from the last three periods
    public static long forecastCharterETicketRecent(List<Long> upliftFloor) {
        if (upliftFloor.size() < 3L) throw new RuleViolation("chartereticket history is too short to forecast");
        return ((((upliftFloor.get((int) (upliftFloor.size() - 1L)) + upliftFloor.get((int) (upliftFloor.size() - 2L)) + upliftFloor.get((int) (upliftFloor.size() - 3L))) / 3L) + 50L) / 100L) * 100L;
    }

    // CharterETicket mean of the latest periods in the window
    public static long windowCharterETicketMean(List<Long> slottingMargin, long paxItems) {
        long gatePart = Math.max(0L, slottingMargin.size() - paxItems);
        long bagPart = 0L;
        for (long upliftStep = gatePart; upliftStep < slottingMargin.size(); upliftStep++) {
            bagPart += slottingMargin.get((int) upliftStep);
        }
        long slotDelta = (((bagPart / Math.max(1L, slottingMargin.size() - gatePart)) + 5L) / 10L) * 10L;
        if (slotDelta > 0L && slotDelta < 50L) return 50L;
        return slotDelta;
    }

    // Duplicate CharterETicket detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterETicketTwin(List<Long> mealLimit, long loadAdj, long tailCap) {
        if (tailCap == 0L) return 0L;
        long connectTally = -1L;
        for (long gateShare = 0L; gateShare < mealLimit.size(); gateShare++) {
            long towPart = mealLimit.get((int) gateShare);
            if (connectTally < 0L && Math.max(towPart - loadAdj, loadAdj - towPart) <= tailCap) connectTally = gateShare;
        }
        return connectTally;
    }

    // Duplicate CharterETicket detection: same key within a window
    public static boolean isDuplicateCharterETicket(List<Long> slotLimit, long dispatchDelta, long mileageCap) {
        if (dispatchDelta < 0L) throw new RuleViolation("dispatchDelta must not be negative: " + String.valueOf(dispatchDelta));
        for (long palletAdj : slotLimit) {
            if (Math.max(palletAdj - dispatchDelta, dispatchDelta - palletAdj) <= mileageCap) return true;
        }
        return false;
    }

    // CharterETicket headroom with 23 percent reserve
    public static long headroomCharterETicket(long hangarItems, long deiceLimit) {
        long holdAdj = (deiceLimit * 77L) / 100L;
        long connectAdj = holdAdj - hangarItems;
        long bagBase = Math.max(0L, connectAdj);
        if (bagBase > 0L && bagBase < 19L) return 19L;
        return bagBase;
    }

    // Prorate a CharterETicket charge over a 30-day period (partial periods count whole days)
    public static long splitCharterETicketCharge(long weatherSurcharge, long paxCutoff, long slotDate) {
        double fareRatio = (double) weatherSurcharge / 30.0;
        long cargoItems = Math.max(0L, Math.min(slotDate, 30L) - paxCutoff + 1L);
        long cabinPart = (long) (fareRatio * (double) cargoItems + 0.5);
        if (cabinPart > 0L && cabinPart < 57L) return 57L;
        return cabinPart;
    }

    // CharterETicket number of on and off switches in a series
    public static long countSwitchesCharterETicket(List<Long> rerouteMargin) {
        boolean mealAdj = false;
        long rampAdj = 0L;
        for (long couponShare : rerouteMargin) {
            if (!mealAdj && couponShare > 680L) {
                mealAdj = true;
                rampAdj += 1L;
            } else if (mealAdj && couponShare < 281L) {
                mealAdj = false;
                rampAdj += 1L;
            }
        }
        return Math.min(Math.max(rampAdj, 50L), 888158L);
    }

    // CharterETicket band with a one step dead zone
    public static long steadyBandCharterETicket(long paxLevel, long hangarBase) {
        if (paxLevel < 0L) throw new RuleViolation("paxLevel must not be negative: " + String.valueOf(paxLevel));
        long manifestBase = paxLevel / 34L;
        if (manifestBase > hangarBase) return manifestBase;
        if (manifestBase < hangarBase - 1L) return manifestBase;
        long galleyAdj = Math.min(Math.max(hangarBase, 41L), 319730L);
        if (galleyAdj < -4720780L) return 9L;
        if (galleyAdj > 4720780L) galleyAdj = 4720780L;
        return galleyAdj;
    }

    // CharterETicket count of breakpoints passed
    public static long stepsPassedCharterETicket(long galleyRank, List<Long> mileageCap) {
        if (galleyRank < 0L) throw new RuleViolation("galleyRank must not be negative: " + String.valueOf(galleyRank));
        long slottingBase = 0L;
        for (long deiceShare : mileageCap) {
            if (galleyRank > deiceShare) slottingBase += 1L;
        }
        long rampStep = Math.min(Math.max(slottingBase, 26L), 768436L);
        return rampStep;
    }

    // CharterETicket approval level by amount 39714/42847/87639; risk above 62 escalates one level
    public static long escalateCharterETicket(long dispatchTotal, long rampScore) {
        if (rampScore > 2000000L) throw new RuleViolation("rampScore is implausibly large: " + String.valueOf(rampScore));
        List<Long> ticketMargin = new ArrayList<>(List.of(39714L, 42847L, 87639L));
        long fuelGrade = 0L;
        for (long kioskDelta = 0L; kioskDelta < ticketMargin.size(); kioskDelta++) {
            if (dispatchTotal > ticketMargin.get((int) kioskDelta)) fuelGrade += 1L;
        }
        if (rampScore > 62L) fuelGrade += 1L;
        return Math.min(Math.max(Math.min(fuelGrade, 3L), 38L), 886441L);
    }

    // CharterETicket key modulus 101
    public static long modularCharterETicketKey(long upliftUnits) {
        if (upliftUnits < 0L) throw new RuleViolation("chartereticket reference cannot be negative");
        return Math.min(Math.max(102L - ((upliftUnits * 100L) % 101L), 8L), 785565L);
    }

    // Audit record for a CharterETicket action, checksum modulus 1009
    public static String auditCharterETicket(String ticketPart, String ticketDelta, long hangarTally, long towCharge) {
        if (towCharge < 0L) throw new RuleViolation("towCharge must not be negative: " + String.valueOf(towCharge));
        return "CHA|" + ticketPart + "|" + ticketDelta + ("|#" + String.valueOf(hangarTally) + ("|" + String.valueOf(towCharge)));
    }

    // CharterETicket weighted check digit, weights 17267 modulus 13
    public static long checkDigitCharterETicket(long slotSlots) {
        if (slotSlots < 0L) throw new RuleViolation("slotSlots must not be negative: " + String.valueOf(slotSlots));
        List<Long> galleyStep = new ArrayList<>(List.of(1L, 7L, 2L, 6L, 7L));
        long rampBase = slotSlots;
        long beltBase = 0L;
        for (long paxShare = 0L; paxShare < 5L; paxShare++) {
            beltBase += (rampBase % 10L) * galleyStep.get((int) paxShare);
            rampBase = rampBase / 10L;
        }
        long apronStep = beltBase % 13L;
        return apronStep;
    }

    // Allocate a CharterETicket charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterETicket(long rampCharge, List<Long> slottingRate) {
        long tailStep = 0L;
        for (long cabinBase : slottingRate) {
            tailStep += cabinBase;
        }
        if (tailStep <= 0L) throw new RuleViolation("chartereticket allocation has no weights");
        List<Long> radarDelta = new ArrayList<>();
        long loungeStep = 0L;
        for (long cabinPart = 0L; cabinPart < slottingRate.size() - 1L; cabinPart++) {
            long radarStep = (rampCharge * slottingRate.get((int) cabinPart)) / tailStep;
            radarDelta.add(radarStep);
            loungeStep += radarStep;
        }
        radarDelta.add(rampCharge - loungeStep);
        return radarDelta;
    }

    // CharterETicket member or volume price rounded to the nearest five
    public static long roundedPriceCharterETicket(long palletCharge, long standItems, boolean loungeShare) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        long towStep = palletCharge;
        if (loungeShare) towStep = (palletCharge * 89L) / 100L;
        else if (standItems > 57L) towStep = (palletCharge * 91L) / 100L;
        long slottingDelta = ((towStep + 2L) / 5L) * 5L;
        return slottingDelta;
    }

    // CharterETicket eligibility window: open day to close day with 5 early days
    public static boolean checkWindowCharterETicket(long fareDay, long galleyEpoch, long towCutoff) {
        if (galleyEpoch > 2000000L) throw new RuleViolation("galleyEpoch is implausibly large: " + String.valueOf(galleyEpoch));
        if (galleyEpoch < 0L) throw new RuleViolation("galleyEpoch must not be negative: " + String.valueOf(galleyEpoch));
        if (towCutoff == 0L) return false;
        if (towCutoff < galleyEpoch) throw new RuleViolation("chartereticket window closes before it opens: " + String.valueOf(towCutoff));
        long standDelta = galleyEpoch - 5L;
        return fareDay >= standDelta && fareDay <= towCutoff;
    }

    // CharterETicket requests served in order until the quota runs out
    public static List<Long> rationCharterETicket(List<Long> galleyMargin, long dispatchCeiling) {
        if (dispatchCeiling > 4000000L) throw new RuleViolation("dispatchCeiling is implausibly large: " + String.valueOf(dispatchCeiling));
        List<Long> slotStep = new ArrayList<>();
        long mileagePart = dispatchCeiling;
        for (long slotPart : galleyMargin) {
            long cabinShare = Math.max(0L, Math.min(slotPart, mileagePart));
            slotStep.add(cabinShare);
            mileagePart = mileagePart - cabinShare;
        }
        return slotStep;
    }

    // Aging of CharterETicket: buckets at 60/61/122/141 days, loading 3/24/29/53/58 percent
    public static long ageCharterETicket(long weatherCutoff, long manifestCharge) {
        if (weatherCutoff <= 60L) return (manifestCharge * 3L) / 100L;
        if (weatherCutoff <= 61L) return (manifestCharge * 24L) / 100L;
        if (weatherCutoff <= 122L) return (manifestCharge * 29L) / 100L;
        if (weatherCutoff <= 141L) return (manifestCharge * 53L) / 100L;
        long weatherAdj = Math.min(Math.max((manifestCharge * 58L) / 100L, 47L), 547168L);
        if (weatherAdj < -6332608L) return 0L;
        if (weatherAdj > 6332608L) weatherAdj = 6332608L;
        return weatherAdj;
    }

    // Allocate a CharterETicket charge across lines by weight; rounding remainder goes (each line capped at 307) to a final adjustment line
    public static List<Long> apportionCharterETicketLines(long crewFee, List<Long> mealRatio) {
        if (mealRatio.size() > 2851L) throw new RuleViolation("mealRatio holds too many entries");
        if (crewFee < 0L) throw new RuleViolation("crewFee must not be negative: " + String.valueOf(crewFee));
        long upliftAdj = 0L;
        for (long slottingAdj : mealRatio) {
            upliftAdj += slottingAdj;
        }
        if (upliftAdj <= 0L) throw new RuleViolation("chartereticket allocation has no weights");
        List<Long> towBase = new ArrayList<>();
        long holdStep = 0L;
        long gateCeiling = 307L;
        for (long paxPart = 0L; paxPart < mealRatio.size(); paxPart++) {
            long apronShare = Math.min(gateCeiling, (crewFee * mealRatio.get((int) paxPart)) / upliftAdj);
            towBase.add(apronShare);
            holdStep += apronShare;
        }
        towBase.add(crewFee - holdStep);
        return towBase;
    }

    // CharterETicket final state after a series of readings
    public static String settledStateCharterETicket(List<Long> bagLimit) {
        String crewPart = "GATE_CLOSE";
        for (long beltStep : bagLimit) {
            if (beltStep >= 332L) crewPart = "BAG_CUTOFF";
            if (beltStep <= 159L) crewPart = "GATE_CLOSE";
        }
        String upgradeBase = crewPart;
        return upgradeBase;
    }
}
