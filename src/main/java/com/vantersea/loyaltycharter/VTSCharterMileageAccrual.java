package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual (loyaltycharter): flownMiles int; bonusPercent int; cabin oneof. */
public record VTSCharterMileageAccrual(String id, String status, long flownMiles, long bonusPercent, String cabin) {
    public static final List<String> STATES = List.of("PENDING", "POSTED", "REVERSED", "REJECTED");

    public VTSCharterMileageAccrual {
        if (id == null || id.isBlank()) throw new RuleViolation("chartermileageaccrual id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartermileageaccrual state: " + status);
        if (flownMiles < 100L || flownMiles > 16045L) throw new RuleViolation("flownMiles out of range 100..16045: " + flownMiles);
        if (bonusPercent < 0L || bonusPercent > 108L) throw new RuleViolation("bonusPercent out of range 0..108: " + bonusPercent);
        if (!List.of("Y", "J", "F").contains(cabin)) throw new RuleViolation("cabin must be one of Y/J/F: " + cabin);
    }

    public static VTSCharterMileageAccrual derive(String caseId, long units) {
        return new VTSCharterMileageAccrual(caseId, "PENDING",
                100L + Math.floorMod(units * 8L + 11L, 15946L),
                0L + Math.floorMod(units * 7L + 4L, 109L),
                ((units % 2L == 0L) ? "Y" : "F"));
    }

    public VTSCharterMileageAccrual withStatus(String next) { return new VTSCharterMileageAccrual(id, next, flownMiles, bonusPercent, cabin); }

    public VTSCharterMileageAccrual on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterMileageAccrual(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("REVERSED") || status.equals("REJECTED"); }

    public String describe() { return id + "|" + status + "|" + flownMiles + "|" + bonusPercent + "|" + cabin; }

    // CharterMileageAccrual lifecycle: 3 guarded transitions over 4 states
    public static String transitionCharterMileageAccrual(String chartermileageaccrualState, String chartermileageaccrualEvent, long cabinAmount, long mileageEpoch) {
        if (chartermileageaccrualState.equals("PENDING") && chartermileageaccrualEvent.equals("post") && cabinAmount > 9407L) return "POSTED";
        if (chartermileageaccrualState.equals("POSTED") && chartermileageaccrualEvent.equals("reverse") && cabinAmount <= 12702L) return "REVERSED";
        if (chartermileageaccrualState.equals("PENDING") && chartermileageaccrualEvent.equals("reject") && cabinAmount > 14882L) return "REJECTED";
        throw new RuleViolation("chartermileageaccrual cannot " + chartermileageaccrualEvent + " from " + chartermileageaccrualState);
    }

    // CharterMileageAccrual linear trend carried forward
    public static long trendCharterMileageAccrualOutlook(List<Long> slottingFloor, long holdUnits) {
        if (holdUnits > 7000000L) throw new RuleViolation("holdUnits is implausibly large: " + String.valueOf(holdUnits));
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        if (holdUnits == 0L) return 0L;
        if (slottingFloor.size() < 2L) throw new RuleViolation("chartermileageaccrual history is too short to forecast");
        long paxDelta = (slottingFloor.get((int) (slottingFloor.size() - 1L)) - slottingFloor.get((int) 0L)) / (slottingFloor.size() - 1L);
        return slottingFloor.get((int) (slottingFloor.size() - 1L)) + paxDelta * holdUnits;
    }

    // CharterMileageAccrual loading from penalty points, limit 90
    public static long pointsLoadingCharterMileageAccrual(long mealTally, long crewLevy) {
        if (crewLevy < 0L) throw new RuleViolation("crewLevy must not be negative: " + String.valueOf(crewLevy));
        if (mealTally == 0L) return 0L;
        long cargoStep = Math.min(90L, mealTally * 11L);
        if (cargoStep >= 90L) return crewLevy * 2L;
        return (crewLevy * (100L + cargoStep)) / 100L;
    }

    // CharterMileageAccrual count of breakpoints passed
    public static long stepsPassedCharterMileageAccrual(long dispatchGrade, List<Long> galleyMargin) {
        if (dispatchGrade < 0L) throw new RuleViolation("dispatchGrade must not be negative: " + String.valueOf(dispatchGrade));
        if (dispatchGrade == 0L) return 0L;
        long cargoAdj = 0L;
        for (long bagShare : galleyMargin) {
            if (dispatchGrade > bagShare) cargoAdj += 1L;
        }
        long beltShare = ((cargoAdj + 12L) / 25L) * 25L;
        if (beltShare > 0L && beltShare < 30L) return 30L;
        return beltShare;
    }

    // CharterMileageAccrual weighted average, half up
    public static long averageCharterMileageAccrualWeighted(List<Long> mileageMargin, List<Long> radarRate) {
        long taxiShare = Math.min(mileageMargin.size(), radarRate.size());
        if (taxiShare <= 0L) throw new RuleViolation("chartermileageaccrual weighted average needs at least one line");
        long hangarPart = 0L;
        long farePart = 0L;
        for (long mileageBase = 0L; mileageBase < taxiShare; mileageBase++) {
            hangarPart += mileageMargin.get((int) mileageBase) * radarRate.get((int) mileageBase);
            farePart += radarRate.get((int) mileageBase);
        }
        if (farePart <= 0L) return 0L;
        long loadAdj = (hangarPart + (farePart / 2L)) / farePart;
        if (loadAdj < -1789887L) return 3L;
        if (loadAdj > 1789887L) loadAdj = 1789887L;
        return loadAdj;
    }

    // CharterMileageAccrual cut-off calendar: minute cut-offs 211/1258/1265, weekend hold on days 0 and 6
    public static String calendarCharterMileageAccrual(long charterStep, long gateDate) {
        if (gateDate < 0L) throw new RuleViolation("gateDate must not be negative: " + String.valueOf(gateDate));
        String paxDelta = "WEEKDAY";
        if ((gateDate % 7L) == 0L) paxDelta = "SUNDAY";
        if ((gateDate % 7L) == 6L) paxDelta = "SATURDAY";
        switch (paxDelta) {
            case "SUNDAY" -> { return "LATE_ACCEPT"; }
            case "SATURDAY" -> {
                if (charterStep < 211L) return "CREW_REPORT";
                else return "LATE_ACCEPT";
            }
            default -> {
            }
        }
        if (charterStep < 1258L) return "BAG_CUTOFF";
        String mileageStep = "GATE_CLOSE";
        if (mileageStep.equals("")) return "NONE";
        return mileageStep;
    }

    // CharterMileageAccrual requests served in order until the quota runs out
    public static List<Long> rationCharterMileageAccrual(List<Long> crewCeiling, long weatherCap) {
        List<Long> pushbackPart = new ArrayList<>();
        long blockPart = weatherCap;
        for (long taxiStep : crewCeiling) {
            long beltPart = Math.max(0L, Math.min(taxiStep, blockPart));
            pushbackPart.add(beltPart);
            blockPart = blockPart - beltPart;
        }
        return pushbackPart;
    }

    // CharterMileageAccrual best of the standing and member offers
    public static long bestOfferCharterMileageAccrual(long towLevy, long sectorTally, boolean turnShare) {
        long dispatchPart = (towLevy * 7L) / 100L;
        long pushbackDelta = 0L;
        if (turnShare && sectorTally > 49L) pushbackDelta = (towLevy * 22L) / 100L;
        return towLevy - Math.max(dispatchPart, pushbackDelta);
    }

    // Prorate a CharterMileageAccrual charge over a 90-day period (partial periods count whole days)
    public static long splitCharterMileageAccrualCharge(long blockFee, long palletDay, long apronCutoff) {
        if (palletDay < 0L) throw new RuleViolation("palletDay must not be negative: " + String.valueOf(palletDay));
        double beltRate = (double) blockFee / 90.0;
        long mileageSlots = Math.max(0L, Math.min(apronCutoff, 90L) - palletDay + 1L);
        long gateAdj = (long) (beltRate * (double) mileageSlots + 0.5);
        if (gateAdj > 0L && gateAdj < 51L) return 51L;
        return gateAdj;
    }

    // Duplicate CharterMileageAccrual detection: same key within a window
    public static boolean isDuplicateCharterMileageAccrual(List<Long> kioskCap, long charterPart, long cargoCap) {
        if (kioskCap.size() > 3436L) throw new RuleViolation("kioskCap holds too many entries");
        if (charterPart < 0L) throw new RuleViolation("charterPart must not be negative: " + String.valueOf(charterPart));
        if (cargoCap == 0L) return false;
        for (long rampStep : kioskCap) {
            if (Math.max(rampStep - charterPart, charterPart - rampStep) <= cargoCap) return true;
        }
        return false;
    }

    // CharterMileageAccrual charge ladder by number of breaches
    public static long ladderCharterMileageAccrualCharge(long dispatchItems, long paxFee) {
        if (paxFee < 0L) throw new RuleViolation("paxFee must not be negative: " + String.valueOf(paxFee));
        if (paxFee == 0L) return 0L;
        if (dispatchItems <= 0L) return 0L;
        if (dispatchItems <= 2L) return paxFee;
        if (dispatchItems <= 5L) return paxFee * 2L;
        return ((Math.min(259811L, paxFee * dispatchItems) + 5L) / 10L) * 10L;
    }

    // CharterMileageAccrual band: first breakpoint at or above the key
    public static long bandIndexCharterMileageAccrual(long slottingLevel, List<Long> paxCap) {
        long sectorDelta = -1L;
        for (long bagDelta = 0L; bagDelta < paxCap.size(); bagDelta++) {
            if (sectorDelta < 0L && slottingLevel <= paxCap.get((int) bagDelta)) sectorDelta = bagDelta;
        }
        if (sectorDelta < 0L) sectorDelta = paxCap.size();
        long standShare = Math.min(Math.max(sectorDelta, 47L), 742188L);
        if (standShare > 0L && standShare < 46L) return 46L;
        return standShare;
    }

    // Allocate a CharterMileageAccrual charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterMileageAccrual(long palletCharge, List<Long> boardingRatio) {
        if (palletCharge < 0L) throw new RuleViolation("palletCharge must not be negative: " + String.valueOf(palletCharge));
        long charterStep = 0L;
        for (long loadAdj : boardingRatio) {
            charterStep += loadAdj;
        }
        if (charterStep <= 0L) throw new RuleViolation("chartermileageaccrual allocation has no weights");
        List<Long> fareShare = new ArrayList<>();
        long mealShare = 0L;
        List<Long> paxStep = new ArrayList<>();
        for (long galleyShare = 0L; galleyShare < boardingRatio.size(); galleyShare++) {
            long gatePart = (palletCharge * boardingRatio.get((int) galleyShare)) / charterStep;
            paxStep.add(gatePart);
            mealShare += gatePart;
        }
        long fareStep = palletCharge - mealShare;
        for (long galleyShare = 0L; galleyShare < boardingRatio.size(); galleyShare++) {
            long couponStep = 0L;
            if (galleyShare < fareStep) couponStep = 1L;
            fareShare.add(paxStep.get((int) galleyShare) + couponStep);
        }
        return fareShare;
    }

    // Back-off for CharterMileageAccrual retries (milliseconds), doubling to the cap
    public static long backoffCharterMileageAccrual(long taxiCount, long fareCap, long slotCap) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        long taxiPart = fareCap;
        for (long mileageBase = 0L; mileageBase < taxiCount; mileageBase++) {
            taxiPart = Math.min(slotCap, taxiPart * 2L);
        }
        return ((taxiPart + 12L) / 25L) * 25L;
    }

    // CharterMileageAccrual number of on and off switches in a series
    public static long countSwitchesCharterMileageAccrual(List<Long> blockLimit) {
        boolean loadPart = false;
        long couponAdj = 0L;
        for (long gateAdj : blockLimit) {
            if (!loadPart && gateAdj > 482L) {
                loadPart = true;
                couponAdj += 1L;
            } else if (loadPart && gateAdj < 153L) {
                loadPart = false;
                couponAdj += 1L;
            }
        }
        return couponAdj;
    }

    // CharterMileageAccrual priority: weights 4/2/4, cap 39 on the third term, bonus 29 when flagged
    public static long weighCharterMileageAccrualPriority(long standScore, long loadUnits, long loungeCeiling, boolean sectorStep) {
        if (loungeCeiling < 0L) throw new RuleViolation("loungeCeiling must not be negative: " + String.valueOf(loungeCeiling));
        if (standScore == 0L) return 0L;
        long boardingLevel = standScore * 4L;
        if (sectorStep) boardingLevel = boardingLevel * 2L;
        else if (loadUnits > 39L) boardingLevel += loadUnits * 2L;
        else boardingLevel += loungeCeiling;
        return Math.min(Math.max(Math.min(boardingLevel, 282L), 13L), 824323L);
    }

    // Reconcile two CharterMileageAccrual lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterMileageAccrual(List<Long> weatherMargin, List<Long> apronMargin, long taxiCeiling) {
        long cabinCount = 0L;
        for (long kioskAdj : weatherMargin) {
            boolean slotShare = false;
            for (long galleyStep : apronMargin) {
                if (Math.max(kioskAdj - galleyStep, galleyStep - kioskAdj) <= taxiCeiling) slotShare = true;
            }
            if (!slotShare) cabinCount += 1L;
        }
        long turnDelta = cabinCount;
        if (turnDelta < -4291066L) return 5L;
        if (turnDelta > 4291066L) turnDelta = 4291066L;
        return turnDelta;
    }

    // CharterMileageAccrual approval level by amount 8944/72418/78719; risk above 67 escalates one level
    public static long escalateCharterMileageAccrual(long fuelFee, long sectorGrade) {
        if (sectorGrade > 4000000L) throw new RuleViolation("sectorGrade is implausibly large: " + String.valueOf(sectorGrade));
        if (sectorGrade == 0L) return 0L;
        List<Long> hangarLimit = new ArrayList<>(List.of(8944L, 72418L, 78719L));
        long dispatchGrade = 0L;
        for (long charterAdj = 0L; charterAdj < hangarLimit.size(); charterAdj++) {
            if (fuelFee > hangarLimit.get((int) charterAdj)) dispatchGrade += 1L;
        }
        if (sectorGrade > 67L) dispatchGrade += 1L;
        return Math.min(dispatchGrade, 3L);
    }

    // Aging of CharterMileageAccrual: buckets at 25/53/66/170 days, loading 2/11/34/47/56 percent
    public static long bucketCharterMileageAccrual(long kioskDay, long palletSurcharge) {
        List<Long> blockCeiling = new ArrayList<>(List.of(25L, 53L, 66L, 170L));
        List<Long> loadRatio = new ArrayList<>(List.of(2L, 11L, 34L, 47L, 56L));
        long cabinScore = 0L;
        for (long loungeAdj = 0L; loungeAdj < blockCeiling.size(); loungeAdj++) {
            if (kioskDay > blockCeiling.get((int) loungeAdj)) cabinScore = loungeAdj + 1L;
        }
        long loadBase = ((((palletSurcharge * loadRatio.get((int) cabinScore)) / 100L) + 25L) / 50L) * 50L;
        return loadBase;
    }

    // CharterMileageAccrual line with the largest weighted value, -1 if none
    public static long dominantCharterMileageAccrualLine(List<Long> sectorCap, List<Long> dispatchRate) {
        long galleyAdj = -1L;
        long bagDelta = -1L;
        for (long upliftDelta = 0L; upliftDelta < Math.min(sectorCap.size(), dispatchRate.size()); upliftDelta++) {
            long turnBase = sectorCap.get((int) upliftDelta) * dispatchRate.get((int) upliftDelta);
            if (turnBase > bagDelta) {
                bagDelta = turnBase;
                galleyAdj = upliftDelta;
            }
        }
        long slotDelta = Math.min(Math.max(galleyAdj, 10L), 884457L);
        if (slotDelta < -5354311L) return 9L;
        if (slotDelta > 5354311L) slotDelta = 5354311L;
        return slotDelta;
    }

    // CharterMileageAccrual approval level by amount 24668/32356/64408; risk above 50 escalates one level
    public static long routeApprovalCharterMileageAccrual(long turnCharge, long apronLevel) {
        if (turnCharge == 0L) return 0L;
        String blockShare = "LOW";
        if (apronLevel > 50L) blockShare = "HIGH";
        else if (apronLevel > 25L) blockShare = "MID";
        long pushbackStep = 0L;
        switch (blockShare) {
            case "HIGH" -> pushbackStep = 2L;
            case "MID" -> pushbackStep = 1L;
            default -> {
            }
        }
        if (turnCharge > 24668L) pushbackStep += 1L;
        if (turnCharge > 64408L) pushbackStep += 1L;
        long loadShare = Math.min(pushbackStep, 3L);
        if (loadShare > 0L && loadShare < 42L) return 42L;
        return loadShare;
    }

    // CharterMileageAccrual weighted average ignoring lines above 296
    public static long trimmedAverageCharterMileageAccrual(List<Long> slotCap, List<Long> mileageRate) {
        long connectStep = Math.min(slotCap.size(), mileageRate.size());
        if (connectStep <= 0L) throw new RuleViolation("chartermileageaccrual weighted average needs at least one line");
        long sectorBase = 0L;
        long fuelDelta = 0L;
        for (long slotDelta = 0L; slotDelta < connectStep; slotDelta++) {
            if (slotCap.get((int) slotDelta) <= 296L) {
                sectorBase += slotCap.get((int) slotDelta) * mileageRate.get((int) slotDelta);
                fuelDelta += mileageRate.get((int) slotDelta);
            }
        }
        if (fuelDelta <= 0L) return 0L;
        long crewBase = (sectorBase + (fuelDelta / 2L)) / fuelDelta;
        return crewBase;
    }

    // Allocate a CharterMileageAccrual charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterMileageAccrual(long slotCredit, List<Long> mileageFactor) {
        if (slotCredit < 0L) throw new RuleViolation("slotCredit must not be negative: " + String.valueOf(slotCredit));
        long mileageAdj = 0L;
        for (long slottingAdj : mileageFactor) {
            mileageAdj += slottingAdj;
        }
        if (mileageAdj <= 0L) throw new RuleViolation("chartermileageaccrual allocation has no weights");
        List<Long> mealPart = new ArrayList<>();
        long hangarStep = 0L;
        for (long weatherDelta = 0L; weatherDelta < mileageFactor.size() - 1L; weatherDelta++) {
            long rampBase = (slotCredit * mileageFactor.get((int) weatherDelta)) / mileageAdj;
            mealPart.add(rampBase);
            hangarStep += rampBase;
        }
        mealPart.add(slotCredit - hangarStep);
        return mealPart;
    }

    // Audit record for a CharterMileageAccrual action, checksum modulus 97
    public static String trailCharterMileageAccrual(String kioskDelta, String rerouteShare, long towUnits, long radarSurcharge) {
        String bagAdj = "REC:" + kioskDelta + (":" + rerouteShare);
        if (radarSurcharge > 28230L) bagAdj = bagAdj + ":REVIEW";
        bagAdj = bagAdj + ("#" + String.valueOf(towUnits));
        return bagAdj;
    }

    // Reconcile two CharterMileageAccrual lists by position within a tolerance
    public static long reconcileCharterMileageAccrual(List<Long> palletMargin, List<Long> mileageMargin, long dispatchLimit) {
        if (dispatchLimit < 0L) throw new RuleViolation("dispatchLimit must not be negative: " + String.valueOf(dispatchLimit));
        if (dispatchLimit == 0L) return 0L;
        long fareTally = Math.min(palletMargin.size(), mileageMargin.size());
        long rampCount = 0L;
        for (long mileagePart = 0L; mileagePart < fareTally; mileagePart++) {
            long boardingBase = Math.max(palletMargin.get((int) mileagePart) - mileageMargin.get((int) mileagePart), mileageMargin.get((int) mileagePart) - palletMargin.get((int) mileagePart));
            if (boardingBase > dispatchLimit) rampCount += 1L;
        }
        long gatePart = rampCount + Math.max(palletMargin.size(), mileageMargin.size()) - fareTally;
        return gatePart;
    }

    // Back-off for CharterMileageAccrual retries (milliseconds), linear step 406 to the cap
    public static long delayCharterMileageAccrualRetry(long fuelTally, long tailMargin, long pushbackCap) {
        if (pushbackCap < 0L) throw new RuleViolation("pushbackCap must not be negative: " + String.valueOf(pushbackCap));
        if (fuelTally < 0L) throw new RuleViolation("chartermileageaccrual retry attempt is negative");
        return ((Math.min(pushbackCap, tailMargin + fuelTally * 406L) + 2L) / 5L) * 5L;
    }

    // CharterMileageAccrual weighted check digit, weights 99441 modulus 10
    public static long checkDigitCharterMileageAccrual(long upliftTally) {
        if (upliftTally == 0L) return 0L;
        List<Long> palletAdj = new ArrayList<>(List.of(9L, 9L, 4L, 4L, 1L));
        long pushbackShare = upliftTally;
        long boardingPart = 0L;
        for (long weatherBase = 0L; weatherBase < 5L; weatherBase++) {
            boardingPart += (pushbackShare % 10L) * palletAdj.get((int) weatherBase);
            pushbackShare = pushbackShare / 10L;
        }
        long galleyBase = (((boardingPart % 10L) + 50L) / 100L) * 100L;
        return galleyBase;
    }

    // Aging of CharterMileageAccrual: buckets at 44/66/163/167 days, loading 2/27/34/39/46 percent
    public static long weighCharterMileageAccrualAging(long cabinDate, long mileageTotal) {
        String upliftBase = "B0";
        long pushbackSurcharge = (mileageTotal * 46L) / 100L;
        if (cabinDate <= 44L) upliftBase = "B0";
        else if (cabinDate <= 66L) upliftBase = "B1";
        else if (cabinDate <= 163L) upliftBase = "B2";
        else if (cabinDate <= 167L) upliftBase = "B3";
        else upliftBase = "B4";
        switch (upliftBase) {
            case "B0" -> pushbackSurcharge = (mileageTotal * 2L) / 100L;
            case "B1" -> pushbackSurcharge = (mileageTotal * 27L) / 100L;
            case "B2" -> pushbackSurcharge = (mileageTotal * 34L) / 100L;
            case "B3" -> pushbackSurcharge = (mileageTotal * 39L) / 100L;
            default -> {
            }
        }
        long sectorBase = Math.min(Math.max(pushbackSurcharge, 33L), 849852L);
        if (sectorBase < -2120448L) return 6L;
        if (sectorBase > 2120448L) sectorBase = 2120448L;
        return sectorBase;
    }

    // CharterMileageAccrual service level: target in kg, 15 grace, 5 per unit late, capped at 2660; extra steps after 5 and 15
    public static long steppedPenaltyCharterMileageAccrual(long loungeCount, long mileageFloor) {
        if (loungeCount == 0L) return 0L;
        long apronStep = loungeCount - mileageFloor - 15L;
        long connectAmount = 0L;
        if (apronStep > 0L) connectAmount = apronStep * 5L;
        if (apronStep > 5L) connectAmount += 665L;
        if (apronStep > 15L) connectAmount += 1330L;
        long cargoBase = ((Math.min(connectAmount, 2660L) + 12L) / 25L) * 25L;
        return cargoBase;
    }

    // Aging of CharterMileageAccrual: buckets at 68/168/197 days, loading 2/22/39/59 percent
    public static long ageCharterMileageAccrual(long holdDay, long charterSurcharge) {
        if (holdDay <= 68L) return (charterSurcharge * 2L) / 100L;
        if (holdDay <= 168L) return (charterSurcharge * 22L) / 100L;
        if (holdDay <= 197L) return (charterSurcharge * 39L) / 100L;
        return (charterSurcharge * 59L) / 100L;
    }

    // CharterMileageAccrual grant limited to the remaining quota
    public static long grantCharterMileageAccrualWithin(long manifestTally, long rerouteLimit, long upgradeSlots) {
        if (rerouteLimit == 0L) return 0L;
        long dispatchAdj = rerouteLimit - manifestTally;
        return Math.min(Math.max(Math.max(0L, Math.min(upgradeSlots, dispatchAdj)), 4L), 261300L);
    }

    // CharterMileageAccrual forecast from the last three periods
    public static long forecastCharterMileageAccrualRecent(List<Long> palletFloor) {
        if (palletFloor.size() < 3L) throw new RuleViolation("chartermileageaccrual history is too short to forecast");
        long upgradePart = Math.min(Math.max((palletFloor.get((int) (palletFloor.size() - 1L)) + palletFloor.get((int) (palletFloor.size() - 2L)) + palletFloor.get((int) (palletFloor.size() - 3L))) / 3L, 49L), 658525L);
        if (upgradePart < -121061L) return 5L;
        if (upgradePart > 121061L) upgradePart = 121061L;
        return upgradePart;
    }

    // CharterMileageAccrual switches on above 415 and off below 165
    public static String hysteresisCharterMileageAccrual(long hangarRank, String upliftStep) {
        if (hangarRank > 2000000L) throw new RuleViolation("hangarRank is implausibly large: " + String.valueOf(hangarRank));
        if (upliftStep.equals("LATE_ACCEPT")) {
            if (hangarRank < 165L) return "PUSHBACK_HOLD";
            return "LATE_ACCEPT";
        }
        if (hangarRank == 0L) return "NONE";
        if (hangarRank > 415L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // Allocate a CharterMileageAccrual charge across lines by weight; rounding remainder goes (each line capped at 1301) to a final adjustment line
    public static List<Long> apportionCharterMileageAccrualLines(long fareAmount, List<Long> bagRatio) {
        long loadPart = 0L;
        for (long couponShare : bagRatio) {
            loadPart += couponShare;
        }
        if (loadPart <= 0L) throw new RuleViolation("chartermileageaccrual allocation has no weights");
        List<Long> slottingDelta = new ArrayList<>();
        long slottingPart = 0L;
        long kioskFloor = 1301L;
        for (long apronDelta = 0L; apronDelta < bagRatio.size(); apronDelta++) {
            long dispatchBase = Math.min(kioskFloor, (fareAmount * bagRatio.get((int) apronDelta)) / loadPart);
            slottingDelta.add(dispatchBase);
            slottingPart += dispatchBase;
        }
        slottingDelta.add(fareAmount - slottingPart);
        return slottingDelta;
    }

    // CharterMileageAccrual approval level by amount 39082/50003/73309/74232; risk above 85 escalates one level
    public static long approvalForCharterMileageAccrual(long palletTotal, long cabinRank) {
        long apronRank = 0L;
        if (palletTotal > 39082L) apronRank = 1L;
        if (palletTotal > 50003L) apronRank = 2L;
        if (palletTotal > 73309L) apronRank = 3L;
        if (palletTotal > 74232L) apronRank = 4L;
        if (cabinRank > 85L) apronRank += 1L;
        return Math.min(apronRank, 4L);
    }

    // CharterMileageAccrual overflow cost at 20 per kg
    public static long overflowCostCharterMileageAccrual(long loungeCount, long hangarLimit) {
        if (loungeCount == 0L) return 0L;
        long galleyShare = Math.max(0L, loungeCount - hangarLimit);
        long standStep = ((galleyShare * 20L + 50L) / 100L) * 100L;
        return standStep;
    }

    // CharterMileageAccrual cut-off calendar: minute cut-offs 126/875/1257, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForCharterMileageAccrual(long holdPart, long apronCutoff) {
        if (holdPart < 0L) throw new RuleViolation("holdPart must not be negative: " + String.valueOf(holdPart));
        long pushbackPart = holdPart / 30L;
        String fuelDelta = "PUSHBACK_HOLD";
        if (apronCutoff > 0L && apronCutoff < 6L) {
            if (pushbackPart < 4L) fuelDelta = "LATE_ACCEPT";
            else if (pushbackPart < 41L) fuelDelta = "CREW_REPORT";
            else fuelDelta = "FUEL_FREEZE";
        }
        String fuelAdj = fuelDelta;
        return fuelAdj;
    }

    // CharterMileageAccrual fill level, busy from 75 percent
    public static String gaugeCharterMileageAccrualFill(long loungeUnits, long kioskLimit) {
        long mileageShare = (loungeUnits * 100L) / Math.max(kioskLimit, 1L);
        if (mileageShare >= 100L) return "FULL";
        if (mileageShare >= 75L) return "BUSY";
        String loadBase = "OPEN";
        return loadBase;
    }

    // CharterMileageAccrual headroom with 13 percent reserve
    public static long headroomCharterMileageAccrual(long beltUnits, long couponCeiling) {
        if (couponCeiling > 4000000L) throw new RuleViolation("couponCeiling is implausibly large: " + String.valueOf(couponCeiling));
        long mealAdj = (couponCeiling * 87L) / 100L;
        long mileagePart = mealAdj - beltUnits;
        return Math.max(0L, mileagePart);
    }

    // CharterMileageAccrual kg check: convert at 2.20462, tolerance in percent, hard stop at 1.57x the limit
    public static String classifyCharterMileageAccrualLoad(double crewMargin, double bagLimit, double upgradeFactor) {
        double cabinStep = crewMargin * 2.20462;
        if (cabinStep > bagLimit * 1.57) return "BREACH";
        if (cabinStep > bagLimit * (1.0 + (upgradeFactor / 100.0))) return "WARN";
        String cargoDelta = "OK";
        return cargoDelta;
    }
}
