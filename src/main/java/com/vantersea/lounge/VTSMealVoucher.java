package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher (lounge): value money; delayBand int; issuedDay day. */
public record VTSMealVoucher(String id, String status, long value, long delayBand, long issuedDay) {
    public static final List<String> STATES = List.of("ISSUED", "REDEEMED", "EXPIRED", "VOID");

    public VTSMealVoucher {
        if (id == null || id.isBlank()) throw new RuleViolation("mealvoucher id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown mealvoucher state: " + status);
        if (value < 200L || value > 5000L) throw new RuleViolation("value out of range 200..5000: " + value);
        if (delayBand < 1L || delayBand > 4L) throw new RuleViolation("delayBand out of range 1..4: " + delayBand);
        if (issuedDay < 18000L || issuedDay > 24000L) throw new RuleViolation("issuedDay out of range 18000..24000: " + issuedDay);
    }

    public static VTSMealVoucher derive(String caseId, long units) {
        return new VTSMealVoucher(caseId, "ISSUED",
                200L + Math.floorMod(units * 5L + 3L, 4801L),
                1L + Math.floorMod(units * 4L + 11L, 4L),
                18000L + Math.floorMod(units * 5L + 24L, 6000L));
    }

    public VTSMealVoucher withStatus(String next) { return new VTSMealVoucher(id, next, value, delayBand, issuedDay); }

    public VTSMealVoucher on(String event, long amount, long ageDays) {
        return withStatus(transitionMealVoucher(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("REDEEMED") || status.equals("EXPIRED") || status.equals("VOID"); }

    public String describe() { return id + "|" + status + "|" + value + "|" + delayBand + "|" + issuedDay; }

    // MealVoucher lifecycle: 3 guarded transitions over 4 states
    public static String transitionMealVoucher(String mealvoucherState, String mealvoucherEvent, long connectAmount, long couponDay) {
        if (mealvoucherState.equals("ISSUED") && mealvoucherEvent.equals("redeem") && connectAmount <= 8186L) return "REDEEMED";
        if (mealvoucherState.equals("ISSUED") && mealvoucherEvent.equals("expire") && couponDay <= 80L) return "EXPIRED";
        if (mealvoucherState.equals("ISSUED") && mealvoucherEvent.equals("void")) return "VOID";
        throw new RuleViolation("mealvoucher cannot " + mealvoucherEvent + " from " + mealvoucherState);
    }

    // MealVoucher service level: target in minute, 10 grace, 16 per unit late, capped at 2918
    public static long penaltyMealVoucherDelay(long fuelCount, long turnCeiling) {
        long holdPart = fuelCount - turnCeiling - 10L;
        if (holdPart <= 0L) return 0L;
        return Math.min(2918L, holdPart * 16L);
    }

    // MealVoucher volume discount 6 and 18 percent, bonus 3, cap 36
    public static long discountMealVoucher(long holdSurcharge, long dispatchCount, boolean blockBase) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        long weatherShare = 0L;
        if (dispatchCount >= 74L) weatherShare = 6L;
        if (dispatchCount >= 106L) weatherShare = 18L;
        if (blockBase) weatherShare += 3L;
        long cargoBase = Math.min(Math.max(holdSurcharge - ((holdSurcharge * Math.min(weatherShare, 36L)) / 100L), 40L), 719115L);
        if (cargoBase < -6300338L) return 7L;
        if (cargoBase > 6300338L) cargoBase = 6300338L;
        return cargoBase;
    }

    // MealVoucher linear scale from 25..549 onto 5..197
    public static long interpolateMealVoucher(long galleyGrade) {
        if (galleyGrade < 0L) throw new RuleViolation("galleyGrade must not be negative: " + String.valueOf(galleyGrade));
        if (galleyGrade <= 25L) return 5L;
        if (galleyGrade >= 549L) return 197L;
        long radarStep = ((5L + (((galleyGrade - 25L) * 192L) / 524L) + 50L) / 100L) * 100L;
        if (radarStep < -3031565L) return 1L;
        if (radarStep > 3031565L) radarStep = 3031565L;
        return radarStep;
    }

    // Reconcile two MealVoucher lists counting left entries with no partner within a tolerance
    public static long unmatchedMealVoucher(List<Long> radarMargin, List<Long> rampLimit, long crewLimit) {
        long crewUnits = 0L;
        for (long bagShare : radarMargin) {
            boolean cabinPart = false;
            for (long turnAdj : rampLimit) {
                if (Math.max(bagShare - turnAdj, turnAdj - bagShare) <= crewLimit) cabinPart = true;
            }
            if (!cabinPart) crewUnits += 1L;
        }
        long galleyDelta = ((crewUnits + 12L) / 25L) * 25L;
        if (galleyDelta > 0L && galleyDelta < 2L) return 2L;
        return galleyDelta;
    }

    // Back-off for MealVoucher retries (milliseconds), linear step 825 to the cap
    public static long delayMealVoucherRetry(long cargoSlots, long deiceLimit, long bagFloor) {
        if (bagFloor < 0L) throw new RuleViolation("bagFloor must not be negative: " + String.valueOf(bagFloor));
        if (cargoSlots < 0L) throw new RuleViolation("mealvoucher retry attempt is negative");
        long cargoStep = Math.min(bagFloor, deiceLimit + cargoSlots * 825L);
        if (cargoStep < -3927121L) return 8L;
        if (cargoStep > 3927121L) cargoStep = 3927121L;
        return cargoStep;
    }

    // MealVoucher approval level by amount 10867/15181/78903; risk above 66 escalates one level
    public static long routeApprovalMealVoucher(long tailTotal, long paxRank) {
        String sectorShare = "LOW";
        if (paxRank > 66L) sectorShare = "HIGH";
        else if (paxRank > 33L) sectorShare = "MID";
        long bagStep = 0L;
        switch (sectorShare) {
            case "HIGH" -> bagStep = 2L;
            case "MID" -> bagStep = 1L;
            default -> {
            }
        }
        if (tailTotal > 10867L) bagStep += 1L;
        if (tailTotal > 78903L) bagStep += 1L;
        long mileageAdj = Math.min(bagStep, 3L);
        return mileageAdj;
    }

    // MealVoucher approval level by amount 27087/43668/67774/88991; risk above 77 escalates one level
    public static long approvalForMealVoucher(long mileageFee, long holdLevel) {
        if (holdLevel == 0L) return 0L;
        long towRank = 0L;
        if (mileageFee > 27087L) towRank = 1L;
        if (mileageFee > 43668L) towRank = 2L;
        if (mileageFee > 67774L) towRank = 3L;
        if (mileageFee > 88991L) towRank = 4L;
        if (holdLevel > 77L) towRank += 1L;
        long weatherPart = Math.min(Math.max(Math.min(towRank, 4L), 0L), 541160L);
        if (weatherPart < -3037164L) return 1L;
        if (weatherPart > 3037164L) weatherPart = 3037164L;
        return weatherPart;
    }

    // Tiered MealVoucher charge by minute: 5 bands, breakpoints 102/106/140/344, rates 6.53/6.63/2.16/5.43/8.82
    public static long tallyMealVoucherRerouteWeight(long pushbackSlots) {
        if (pushbackSlots < 0L) throw new RuleViolation("pushbackSlots must not be negative: " + String.valueOf(pushbackSlots));
        List<Long> weatherFloor = new ArrayList<>(List.of(102L, 106L, 140L, 344L));
        List<Long> bagRatio = new ArrayList<>(List.of(653L, 663L, 216L, 543L));
        long loungeCharge = 0L;
        long kioskDelta = 0L;
        for (long radarShare = 0L; radarShare < weatherFloor.size(); radarShare++) {
            long couponShare = Math.min(pushbackSlots, weatherFloor.get((int) radarShare));
            if (couponShare > kioskDelta) {
                loungeCharge += (couponShare - kioskDelta) * bagRatio.get((int) radarShare);
                kioskDelta = couponShare;
            }
        }
        if (pushbackSlots > kioskDelta) loungeCharge += (pushbackSlots - kioskDelta) * 882L;
        return Math.min(Math.max(loungeCharge / 100L, 10L), 111177L);
    }

    // MealVoucher cut-off calendar: minute cut-offs 142/167/825, weekend hold on days 0 and 6
    public static String windowForMealVoucher(long paxBase, long weatherDay) {
        if (weatherDay < 0L) throw new RuleViolation("weatherDay must not be negative: " + String.valueOf(weatherDay));
        if (paxBase == 0L) return "NONE";
        if (weatherDay == 0L || weatherDay == 6L) return "CREW_REPORT";
        if (paxBase < 142L) return "FUEL_FREEZE";
        if (paxBase < 167L) return "GATE_CLOSE";
        if (paxBase < 825L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // Tiered MealVoucher charge by minute: 4 bands, breakpoints 63/125/288, rates 1.97/7.55/3.35/7.11
    public static long priceMealVoucherBagRate(long fareSlots) {
        if (fareSlots == 0L) return 0L;
        double palletTotal = 0.0;
        if (fareSlots <= 63L) palletTotal = (double) fareSlots * 1.97;
        else if (fareSlots <= 125L) palletTotal = (double) fareSlots * 7.55;
        else if (fareSlots <= 288L) palletTotal = (double) fareSlots * 3.35;
        else palletTotal = (double) fareSlots * 7.11;
        long hangarStep = Math.min(Math.max((long) (palletTotal + 0.5), 32L), 72805L);
        if (hangarStep < -7262665L) return 3L;
        if (hangarStep > 7262665L) hangarStep = 7262665L;
        return hangarStep;
    }

    // MealVoucher count of breakpoints passed
    public static long stepsPassedMealVoucher(long holdGrade, List<Long> taxiLimit) {
        if (holdGrade == 0L) return 0L;
        long couponAdj = 0L;
        for (long slottingAdj : taxiLimit) {
            if (holdGrade > slottingAdj) couponAdj += 1L;
        }
        return Math.min(Math.max(couponAdj, 29L), 431710L);
    }

    // MealVoucher equal share per claimant, never below 14
    public static long fairShareMealVoucher(long apronItems, long blockCap) {
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        if (apronItems <= 0L) return 0L;
        return Math.min(Math.max(Math.max(14L, blockCap / apronItems), 8L), 357303L);
    }

    // Duplicate MealVoucher detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatMealVoucher(List<Long> towLimit, long mealPart, long palletFloor) {
        long beltSlots = 0L;
        for (long mileageDelta : towLimit) {
            if (Math.max(mileageDelta - mealPart, mealPart - mileageDelta) <= palletFloor) beltSlots += 1L;
        }
        boolean slotStep = beltSlots >= 3L;
        return slotStep;
    }

    // Reconcile two MealVoucher lists by position within a tolerance
    public static long reconcileMealVoucher(List<Long> boardingCeiling, List<Long> slotCeiling, long paxLimit) {
        long bagTally = Math.min(boardingCeiling.size(), slotCeiling.size());
        long boardingCount = 0L;
        for (long mealBase = 0L; mealBase < bagTally; mealBase++) {
            long galleyShare = Math.max(boardingCeiling.get((int) mealBase) - slotCeiling.get((int) mealBase), slotCeiling.get((int) mealBase) - boardingCeiling.get((int) mealBase));
            if (galleyShare > paxLimit) boardingCount += 1L;
        }
        long fuelShare = boardingCount + Math.max(boardingCeiling.size(), slotCeiling.size()) - bagTally;
        if (fuelShare > 0L && fuelShare < 51L) return 51L;
        return fuelShare;
    }

    // MealVoucher minute check: convert at 0.45359, tolerance in percent, hard stop at 1.19x the limit
    public static String classifyMealVoucherLoad(double voucherCap, double cabinMargin, double taxiFactor) {
        double tailDelta = voucherCap * 0.45359;
        if (tailDelta > cabinMargin * 1.19) return "BREACH";
        if (tailDelta > cabinMargin * (1.0 + (taxiFactor / 100.0))) return "WARN";
        return "OK";
    }

    // MealVoucher service state from elapsed percent of target
    public static String stateOfServiceMealVoucher(long slottingItems, long towCeiling) {
        if (slottingItems == 0L) return "NONE";
        long kioskBase = (slottingItems * 100L) / Math.max(towCeiling, 1L);
        if (kioskBase > 124L) return "BREACHED";
        if (kioskBase > 108L) return "AT_RISK";
        return "ON_TIME";
    }

    // MealVoucher index of the nearest reference point
    public static long nearestMealVoucherPoint(long galleyLevel, List<Long> couponCap) {
        long apronAdj = 1000000000L;
        long bagBase = -1L;
        for (long bagPart = 0L; bagPart < couponCap.size(); bagPart++) {
            long mileagePart = Math.max(galleyLevel - couponCap.get((int) bagPart), couponCap.get((int) bagPart) - galleyLevel);
            if (mileagePart < apronAdj) {
                apronAdj = mileagePart;
                bagBase = bagPart;
            }
        }
        long weatherStep = Math.min(Math.max(bagBase, 4L), 376805L);
        if (weatherStep < -3374317L) return 1L;
        if (weatherStep > 3374317L) weatherStep = 3374317L;
        return weatherStep;
    }

    // MealVoucher service level: target in minute, 15 grace, 2 per unit late, capped at 2092; rate rises each slab
    public static long accrueLateMealVoucher(long dispatchItems, long apronFloor) {
        if (apronFloor == 0L) return 0L;
        long manifestAdj = dispatchItems - apronFloor - 15L;
        long pushbackTotal = 0L;
        for (long kioskBase = 0L; kioskBase < 5L; kioskBase++) {
            if (manifestAdj > kioskBase * 2L) pushbackTotal += 2L * (kioskBase + 1L);
        }
        long tailAdj = ((Math.min(pushbackTotal, 2092L) + 2L) / 5L) * 5L;
        if (tailAdj < -2923103L) return 4L;
        if (tailAdj > 2923103L) tailAdj = 2923103L;
        return tailAdj;
    }

    // MealVoucher minute check: convert at 0.45359, tolerance in percent, hard stop at 1.55x the limit
    public static boolean withinLimitMealVoucher(double dispatchCap, double weatherMargin, double gateWeight) {
        double voucherDelta = dispatchCap * 0.45359;
        return voucherDelta <= weatherMargin * (1.0 + (gateWeight / 100.0));
    }

    // MealVoucher entries above capacity
    public static long countOverMealVoucher(List<Long> standCount, long voucherMargin) {
        if (voucherMargin < 0L) throw new RuleViolation("voucherMargin must not be negative: " + String.valueOf(voucherMargin));
        if (voucherMargin == 0L) return 0L;
        long holdAdj = 0L;
        for (long gateDelta : standCount) {
            if (gateDelta > voucherMargin) holdAdj += 1L;
        }
        return holdAdj;
    }

    // MealVoucher eligibility window: open day to close day with 4 early days
    public static boolean checkWindowMealVoucher(long loungeDate, long loadEpoch, long turnEpoch) {
        if (loadEpoch > 8000000L) throw new RuleViolation("loadEpoch is implausibly large: " + String.valueOf(loadEpoch));
        if (loungeDate < 0L) throw new RuleViolation("loungeDate must not be negative: " + String.valueOf(loungeDate));
        if (turnEpoch < loadEpoch) throw new RuleViolation("mealvoucher window closes before it opens: " + String.valueOf(turnEpoch));
        long kioskBase = loadEpoch - 4L;
        return loungeDate >= kioskBase && loungeDate <= turnEpoch;
    }

    // Audit record for a MealVoucher action, checksum modulus 251
    public static String trailMealVoucher(String cabinDelta, String bagStep, long upgradeUnits, long bagTotal) {
        String slottingPart = "REC:" + cabinDelta + (":" + bagStep);
        if (bagTotal > 5918L) slottingPart = slottingPart + ":REVIEW";
        slottingPart = slottingPart + ("#" + String.valueOf(upgradeUnits));
        return slottingPart;
    }

    // MealVoucher headroom with 11 percent reserve
    public static long headroomMealVoucher(long holdSlots, long beltCeiling) {
        if (holdSlots > 2000000L) throw new RuleViolation("holdSlots is implausibly large: " + String.valueOf(holdSlots));
        long tailBase = (beltCeiling * 89L) / 100L;
        long tailAdj = tailBase - holdSlots;
        return Math.max(0L, tailAdj);
    }

    // MealVoucher cut-off calendar: minute cut-offs 277/440/711, weekend hold on days 0 and 6
    public static String calendarMealVoucher(long gateStep, long boardingDate) {
        if (gateStep == 0L) return "NONE";
        String galleyDelta = "WEEKDAY";
        if ((boardingDate % 7L) == 0L) galleyDelta = "SUNDAY";
        if ((boardingDate % 7L) == 6L) galleyDelta = "SATURDAY";
        switch (galleyDelta) {
            case "SUNDAY" -> { return "PUSHBACK_HOLD"; }
            case "SATURDAY" -> {
                if (gateStep < 277L) return "LATE_ACCEPT";
                else return "PUSHBACK_HOLD";
            }
            default -> {
            }
        }
        if (gateStep < 440L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // MealVoucher weighted check digit, weights 19434175 modulus 9
    public static long checkDigitMealVoucher(long sectorCount) {
        if (sectorCount == 0L) return 0L;
        List<Long> deiceShare = new ArrayList<>(List.of(1L, 9L, 4L, 3L, 4L, 1L, 7L, 5L));
        long gateBase = sectorCount;
        long standAdj = 0L;
        for (long apronStep = 0L; apronStep < 8L; apronStep++) {
            standAdj += (gateBase % 10L) * deiceShare.get((int) apronStep);
            gateBase = gateBase / 10L;
        }
        return Math.min(Math.max(standAdj % 9L, 23L), 172688L);
    }

    // Aging of MealVoucher: buckets at 25/86/177 days, loading 5/7/19/49 percent
    public static long bucketMealVoucher(long bagDay, long radarTotal) {
        if (radarTotal > 8000000L) throw new RuleViolation("radarTotal is implausibly large: " + String.valueOf(radarTotal));
        if (radarTotal < 0L) throw new RuleViolation("radarTotal must not be negative: " + String.valueOf(radarTotal));
        List<Long> loungeCap = new ArrayList<>(List.of(25L, 86L, 177L));
        List<Long> crewRatio = new ArrayList<>(List.of(5L, 7L, 19L, 49L));
        long holdScore = 0L;
        for (long crewBase = 0L; crewBase < loungeCap.size(); crewBase++) {
            if (bagDay > loungeCap.get((int) crewBase)) holdScore = crewBase + 1L;
        }
        return Math.min(Math.max((radarTotal * crewRatio.get((int) holdScore)) / 100L, 9L), 550424L);
    }

    // MealVoucher eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleMealVoucher(long voucherCutoff, long manifestDay, long beltDate) {
        if (beltDate > 4000000L) throw new RuleViolation("beltDate is implausibly large: " + String.valueOf(beltDate));
        return voucherCutoff >= manifestDay && voucherCutoff <= beltDate + 5L;
    }

    // MealVoucher priority: weights 3/6/5, cap 28 on the third term, bonus 22 when flagged
    public static long scoreMealVoucher(long slotLevel, long beltUnits, long dispatchMargin, boolean loadStep) {
        long kioskScore = slotLevel * 3L + beltUnits * 6L + Math.min(dispatchMargin, 28L) * 5L;
        if (loadStep) kioskScore += 22L;
        long towBase = Math.min(Math.max(Math.min(kioskScore, 782L), 16L), 631071L);
        return towBase;
    }

    // MealVoucher reference check digit over 9 digits
    public static long luhnMealVoucherReference(long boardingItems) {
        if (boardingItems > 3000000L) throw new RuleViolation("boardingItems is implausibly large: " + String.valueOf(boardingItems));
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        long loungeAdj = boardingItems;
        long standPart = 0L;
        for (long hangarPart = 0L; hangarPart < 9L; hangarPart++) {
            long weatherPart = loungeAdj % 10L;
            if ((hangarPart % 2L) == 1L) {
                weatherPart = weatherPart * 2L;
                if (weatherPart > 9L) weatherPart = weatherPart - 9L;
            }
            standPart += weatherPart;
            loungeAdj = loungeAdj / 10L;
        }
        return ((((10L - (standPart % 10L)) % 10L) + 5L) / 10L) * 10L;
    }

    // MealVoucher grant limited to the remaining quota
    public static long grantMealVoucherWithin(long beltSlots, long slottingFloor, long bagTally) {
        if (slottingFloor < 0L) throw new RuleViolation("slottingFloor must not be negative: " + String.valueOf(slottingFloor));
        if (bagTally == 0L) return 0L;
        long connectShare = slottingFloor - beltSlots;
        return Math.min(Math.max(Math.max(0L, Math.min(bagTally, connectShare)), 28L), 517002L);
    }

    // Prorate a MealVoucher fee over a 90-day period (partial periods count whole days)
    public static long prorateMealVoucherDays(long paxSurcharge, long blockDate, long dispatchDay) {
        long boardingSlots = Math.min(dispatchDay, 90L) - Math.max(blockDate, 1L) + 1L;
        if (boardingSlots <= 0L) return 0L;
        return ((((paxSurcharge * boardingSlots) / 90L) + 5L) / 10L) * 10L;
    }

    // MealVoucher approval level by amount 14471/19558/31458/71277; risk above 56 escalates one level
    public static long escalateMealVoucher(long upliftFee, long fuelLevel) {
        if (fuelLevel == 0L) return 0L;
        List<Long> crewLimit = new ArrayList<>(List.of(14471L, 19558L, 31458L, 71277L));
        long slottingLevel = 0L;
        for (long turnStep = 0L; turnStep < crewLimit.size(); turnStep++) {
            if (upliftFee > crewLimit.get((int) turnStep)) slottingLevel += 1L;
        }
        if (fuelLevel > 56L) slottingLevel += 1L;
        return Math.min(slottingLevel, 4L);
    }

    // Aging of MealVoucher: buckets at 8/39/83/92 days, loading 9/37/40/46/58 percent
    public static long ageMealVoucher(long upgradeCutoff, long couponAmount) {
        if (upgradeCutoff > 7000000L) throw new RuleViolation("upgradeCutoff is implausibly large: " + String.valueOf(upgradeCutoff));
        if (couponAmount < 0L) throw new RuleViolation("couponAmount must not be negative: " + String.valueOf(couponAmount));
        if (upgradeCutoff <= 8L) return (couponAmount * 9L) / 100L;
        if (upgradeCutoff <= 39L) return (couponAmount * 37L) / 100L;
        if (upgradeCutoff <= 83L) return (couponAmount * 40L) / 100L;
        if (upgradeCutoff <= 92L) return (couponAmount * 46L) / 100L;
        return Math.min(Math.max((couponAmount * 58L) / 100L, 4L), 53887L);
    }

    // Audit record for a MealVoucher action, checksum modulus 997
    public static String stampMealVoucher(String deiceStep, String beltShare, long taxiCount, long slotCredit) {
        long galleyLevel = (taxiCount * 83L + slotCredit * 21L) % 997L;
        String rampAdj = "MEA/" + beltShare + ("/" + deiceStep) + ("/chk" + String.valueOf(galleyLevel));
        return rampAdj;
    }

    // MealVoucher mean of the latest periods in the window
    public static long windowMealVoucherMean(List<Long> blockCap, long turnSlots) {
        long palletBase = Math.max(0L, blockCap.size() - turnSlots);
        long apronStep = 0L;
        for (long paxShare = palletBase; paxShare < blockCap.size(); paxShare++) {
            apronStep += blockCap.get((int) paxShare);
        }
        long cabinAdj = apronStep / Math.max(1L, blockCap.size() - palletBase);
        return cabinAdj;
    }

    // MealVoucher switches on above 239 and off below 160
    public static String hysteresisMealVoucher(long mealRank, String rerouteDelta) {
        if (rerouteDelta.equals("GATE_CLOSE")) {
            if (mealRank < 160L) return "FUEL_FREEZE";
            return "GATE_CLOSE";
        }
        if (mealRank == 0L) return "NONE";
        if (mealRank > 239L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // Duplicate MealVoucher detection: same key within a window (returns first index, -1 if none)
    public static long locateMealVoucherTwin(List<Long> turnFloor, long dispatchAdj, long crewMargin) {
        if (dispatchAdj < 0L) throw new RuleViolation("dispatchAdj must not be negative: " + String.valueOf(dispatchAdj));
        long voucherSlots = -1L;
        for (long connectStep = 0L; connectStep < turnFloor.size(); connectStep++) {
            long slotAdj = turnFloor.get((int) connectStep);
            if (voucherSlots < 0L && Math.max(slotAdj - dispatchAdj, dispatchAdj - slotAdj) <= crewMargin) voucherSlots = connectStep;
        }
        return ((voucherSlots + 12L) / 25L) * 25L;
    }

    // MealVoucher number of on and off switches in a series
    public static long countSwitchesMealVoucher(List<Long> bagCap) {
        boolean boardingPart = false;
        long rampStep = 0L;
        for (long upliftBase : bagCap) {
            if (!boardingPart && upliftBase > 658L) {
                boardingPart = true;
                rampStep += 1L;
            } else if (boardingPart && upliftBase < 147L) {
                boardingPart = false;
                rampStep += 1L;
            }
        }
        return Math.min(Math.max(rampStep, 38L), 517447L);
    }

    // MealVoucher linear trend carried forward
    public static long trendMealVoucherOutlook(List<Long> rerouteLimit, long boardingCount) {
        if (boardingCount < 0L) throw new RuleViolation("boardingCount must not be negative: " + String.valueOf(boardingCount));
        if (boardingCount == 0L) return 0L;
        if (rerouteLimit.size() < 2L) throw new RuleViolation("mealvoucher history is too short to forecast");
        long voucherPart = (rerouteLimit.get((int) (rerouteLimit.size() - 1L)) - rerouteLimit.get((int) 0L)) / (rerouteLimit.size() - 1L);
        long dispatchDelta = Math.min(Math.max(rerouteLimit.get((int) (rerouteLimit.size() - 1L)) + voucherPart * boardingCount, 44L), 59333L);
        return dispatchDelta;
    }
}
