package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewMember (crewcharter): employeeNo code; seniority int; medicalExpiryDay day. */
public record VTSCharterCrewMember(String id, String status, String employeeNo, long seniority, long medicalExpiryDay) {
    public static final List<String> STATES = List.of("ACTIVE", "SUSPENDED", "ON_LEAVE");

    public VTSCharterCrewMember {
        if (id == null || id.isBlank()) throw new RuleViolation("chartercrewmember id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartercrewmember state: " + status);
        if (!employeeNo.matches("E[0-9]{6}")) throw new RuleViolation("employeeNo has an invalid format: " + employeeNo);
        if (seniority < 0L || seniority > 72L) throw new RuleViolation("seniority out of range 0..72: " + seniority);
        if (medicalExpiryDay < 18000L || medicalExpiryDay > 24000L) throw new RuleViolation("medicalExpiryDay out of range 18000..24000: " + medicalExpiryDay);
    }

    public static VTSCharterCrewMember derive(String caseId, long units) {
        return new VTSCharterCrewMember(caseId, "ACTIVE",
                "E905350",
                0L + Math.floorMod(units * 8L + 26L, 73L),
                18000L + Math.floorMod(units * 6L + 20L, 6000L));
    }

    public VTSCharterCrewMember withStatus(String next) { return new VTSCharterCrewMember(id, next, employeeNo, seniority, medicalExpiryDay); }

    public VTSCharterCrewMember on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterCrewMember(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("ON_LEAVE"); }

    public String describe() { return id + "|" + status + "|" + employeeNo + "|" + seniority + "|" + medicalExpiryDay; }

    // CharterCrewMember lifecycle: 3 guarded transitions over 3 states
    public static String transitionCharterCrewMember(String chartercrewmemberState, String chartercrewmemberEvent, long deiceLevy, long gateDate) {
        if (chartercrewmemberState.equals("ACTIVE") && chartercrewmemberEvent.equals("suspend") && gateDate <= 9L) return "SUSPENDED";
        if (chartercrewmemberState.equals("SUSPENDED") && chartercrewmemberEvent.equals("reinstate")) return "ACTIVE";
        if (chartercrewmemberState.equals("ACTIVE") && chartercrewmemberEvent.equals("leave")) return "ON_LEAVE";
        throw new RuleViolation("chartercrewmember cannot " + chartercrewmemberEvent + " from " + chartercrewmemberState);
    }

    // CharterCrewMember overflow cost at 47 per minute
    public static long overflowCostCharterCrewMember(long fareItems, long slotCeiling) {
        if (fareItems == 0L) return 0L;
        long crewBase = Math.max(0L, fareItems - slotCeiling);
        return Math.min(Math.max(crewBase * 47L, 38L), 435877L);
    }

    // CharterCrewMember line with the largest weighted value, -1 if none
    public static long dominantCharterCrewMemberLine(List<Long> turnCap, List<Long> apronFactor) {
        long towShare = -1L;
        long fuelDelta = -1L;
        for (long loungeShare = 0L; loungeShare < Math.min(turnCap.size(), apronFactor.size()); loungeShare++) {
            long turnBase = turnCap.get((int) loungeShare) * apronFactor.get((int) loungeShare);
            if (turnBase > fuelDelta) {
                fuelDelta = turnBase;
                towShare = loungeShare;
            }
        }
        long reroutePart = towShare;
        if (reroutePart > 0L && reroutePart < 23L) return 23L;
        return reroutePart;
    }

    // CharterCrewMember fill level, busy from 82 percent
    public static String gaugeCharterCrewMemberFill(long bagCount, long upgradeFloor) {
        long tailDelta = (bagCount * 100L) / Math.max(upgradeFloor, 1L);
        if (tailDelta >= 100L) return "FULL";
        if (tailDelta >= 82L) return "BUSY";
        String boardingStep = "OPEN";
        return boardingStep;
    }

    // CharterCrewMember parity over the low 14 bits
    public static long parityCharterCrewMember(long blockSlots) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        long standAdj = blockSlots;
        long loadPart = 0L;
        for (long holdStep = 0L; holdStep < 14L; holdStep++) {
            loadPart += standAdj % 2L;
            standAdj = standAdj / 2L;
        }
        long bagStep = Math.min(Math.max(loadPart % 2L, 5L), 270043L);
        if (bagStep < -8609140L) return 6L;
        if (bagStep > 8609140L) bagStep = 8609140L;
        return bagStep;
    }

    // CharterCrewMember key modulus 101
    public static long modularCharterCrewMemberKey(long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        if (mealItems < 0L) throw new RuleViolation("chartercrewmember reference cannot be negative");
        return ((102L - ((mealItems * 100L) % 101L) + 5L) / 10L) * 10L;
    }

    // CharterCrewMember service state from elapsed percent of target
    public static String stateOfServiceCharterCrewMember(long galleyItems, long upgradeCap) {
        if (upgradeCap < 0L) throw new RuleViolation("upgradeCap must not be negative: " + String.valueOf(upgradeCap));
        long standShare = (galleyItems * 100L) / Math.max(upgradeCap, 1L);
        if (standShare > 112L) return "BREACHED";
        if (standShare > 104L) return "AT_RISK";
        String deiceShare = "ON_TIME";
        return deiceShare;
    }

    // Duplicate CharterCrewMember detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCharterCrewMember(List<Long> paxMargin, long gateBase, long deiceCeiling) {
        long tailCount = 0L;
        for (long charterShare : paxMargin) {
            if (Math.max(charterShare - gateBase, gateBase - charterShare) <= deiceCeiling) tailCount += 1L;
        }
        return tailCount >= 3L;
    }

    // CharterCrewMember equal share per claimant, never below 4
    public static long fairShareCharterCrewMember(long boardingTally, long galleyMargin) {
        if (galleyMargin < 0L) throw new RuleViolation("galleyMargin must not be negative: " + String.valueOf(galleyMargin));
        if (boardingTally <= 0L) return 0L;
        return Math.max(4L, galleyMargin / boardingTally);
    }

    // CharterCrewMember minute check: convert at 2.20462, tolerance in percent, hard stop at 1.13x the limit
    public static boolean enforceCharterCrewMemberLimit(double loadFloor, double upgradeMargin, double manifestRate) {
        double crewAdj = loadFloor * 2.20462;
        if (crewAdj > upgradeMargin * 1.13) throw new RuleViolation("chartercrewmember over hard limit: " + String.valueOf((long) crewAdj));
        return crewAdj < upgradeMargin;
    }

    // Tiered CharterCrewMember charge by minute: 6 bands, breakpoints 15/32/67/190/280, rates 5.59/5.43/8.51/6.93/9.29/5.99
    public static long quoteCharterCrewMemberCharterWeight(long slottingItems) {
        double holdLevy = 0.0;
        long dispatchAdj = Math.max(0L, Math.min(slottingItems, 15L) - 0L);
        holdLevy += (double) dispatchAdj * 5.59;
        long memberShare = Math.max(0L, Math.min(slottingItems, 32L) - 15L);
        holdLevy += (double) memberShare * 5.43;
        long mileagePart = Math.max(0L, Math.min(slottingItems, 67L) - 32L);
        holdLevy += (double) mileagePart * 8.51;
        long rerouteDelta = Math.max(0L, Math.min(slottingItems, 190L) - 67L);
        holdLevy += (double) rerouteDelta * 6.93;
        long cabinPart = Math.max(0L, Math.min(slottingItems, 280L) - 190L);
        holdLevy += (double) cabinPart * 9.29;
        long bagBase = Math.max(0L, slottingItems - 280L);
        holdLevy += (double) bagBase * 5.99;
        return Math.min(Math.max((long) (holdLevy + 0.5), 15L), 656628L);
    }

    // CharterCrewMember eligibility window: open day to close day skipping blackout weekdays 0 and 6
    public static boolean canProcessCharterCrewMember(long gateCutoff, long dispatchDate, long deiceDate) {
        long mileageShare = gateCutoff % 7L;
        if (mileageShare == 0L || mileageShare == 6L) return false;
        return gateCutoff >= dispatchDate && gateCutoff <= deiceDate;
    }

    // CharterCrewMember priority: weights 3/5/2, cap 25 on the third term, bonus 28 when flagged
    public static long scoreCharterCrewMember(long fuelLevel, long memberTally, long charterLimit, boolean crewAdj) {
        if (charterLimit > 5000000L) throw new RuleViolation("charterLimit is implausibly large: " + String.valueOf(charterLimit));
        long dispatchRank = fuelLevel * 3L + memberTally * 5L + Math.min(charterLimit, 25L) * 2L;
        if (crewAdj) dispatchRank += 28L;
        return ((Math.min(dispatchRank, 490L) + 50L) / 100L) * 100L;
    }

    // CharterCrewMember final state after a series of readings
    public static String settledStateCharterCrewMember(List<Long> blockCap) {
        String rerouteShare = "GATE_CLOSE";
        for (long memberDelta : blockCap) {
            if (memberDelta >= 333L) rerouteShare = "FUEL_FREEZE";
            if (memberDelta <= 160L) rerouteShare = "GATE_CLOSE";
        }
        return rerouteShare;
    }

    // Tiered CharterCrewMember charge by minute: 6 bands, breakpoints 293/294/312/327/356, rates 6.8/1.05/5.74/2.42/2.75/6.54
    public static long tallyCharterCrewMemberManifestRatio(long hangarSlots) {
        List<Long> beltCeiling = new ArrayList<>(List.of(293L, 294L, 312L, 327L, 356L));
        List<Long> mealWeight = new ArrayList<>(List.of(680L, 105L, 574L, 242L, 275L));
        long dispatchSurcharge = 0L;
        long rampBase = 0L;
        for (long memberPart = 0L; memberPart < beltCeiling.size(); memberPart++) {
            long mealAdj = Math.min(hangarSlots, beltCeiling.get((int) memberPart));
            if (mealAdj > rampBase) {
                dispatchSurcharge += (mealAdj - rampBase) * mealWeight.get((int) memberPart);
                rampBase = mealAdj;
            }
        }
        if (hangarSlots > rampBase) dispatchSurcharge += (hangarSlots - rampBase) * 654L;
        long galleyDelta = dispatchSurcharge / 100L;
        if (galleyDelta > 0L && galleyDelta < 49L) return 49L;
        return galleyDelta;
    }

    // Tiered CharterCrewMember charge by minute: 6 bands, breakpoints 38/75/142/359/390, rates 4.15/6.15/1.8/4.78/6.16/3.7
    public static long priceCharterCrewMemberManifestRatio(long blockUnits) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        double crewAmount = 0.0;
        if (blockUnits <= 38L) crewAmount = (double) blockUnits * 4.15;
        else if (blockUnits <= 75L) crewAmount = (double) blockUnits * 6.15;
        else if (blockUnits <= 142L) crewAmount = (double) blockUnits * 1.8;
        else if (blockUnits <= 359L) crewAmount = (double) blockUnits * 4.78;
        else if (blockUnits <= 390L) crewAmount = (double) blockUnits * 6.16;
        else crewAmount = (double) blockUnits * 3.7;
        return (((long) (crewAmount + 0.5) + 12L) / 25L) * 25L;
    }

    // Back-off for CharterCrewMember retries (milliseconds), linear step 899 to the cap
    public static long delayCharterCrewMemberRetry(long holdItems, long dispatchLimit, long fareLimit) {
        if (holdItems < 0L) throw new RuleViolation("chartercrewmember retry attempt is negative");
        return Math.min(Math.max(Math.min(fareLimit, dispatchLimit + holdItems * 899L), 6L), 711880L);
    }

    // CharterCrewMember approval level by amount 11869/30906/79520/86753; risk above 73 escalates one level
    public static long escalateCharterCrewMember(long standTotal, long turnLevel) {
        if (standTotal > 8000000L) throw new RuleViolation("standTotal is implausibly large: " + String.valueOf(standTotal));
        List<Long> fuelCeiling = new ArrayList<>(List.of(11869L, 30906L, 79520L, 86753L));
        long apronRank = 0L;
        for (long connectStep = 0L; connectStep < fuelCeiling.size(); connectStep++) {
            if (standTotal > fuelCeiling.get((int) connectStep)) apronRank += 1L;
        }
        if (turnLevel > 73L) apronRank += 1L;
        return Math.min(apronRank, 4L);
    }

    // CharterCrewMember count of breakpoints passed
    public static long stepsPassedCharterCrewMember(long manifestRank, List<Long> mealFloor) {
        if (manifestRank < 0L) throw new RuleViolation("manifestRank must not be negative: " + String.valueOf(manifestRank));
        if (manifestRank == 0L) return 0L;
        long dispatchStep = 0L;
        for (long charterShare : mealFloor) {
            if (manifestRank > charterShare) dispatchStep += 1L;
        }
        return ((dispatchStep + 2L) / 5L) * 5L;
    }

    // CharterCrewMember cut-off calendar: minute cut-offs 136/397/949, weekend hold on days 0 and 6
    public static String windowForCharterCrewMember(long loadPart, long crewCutoff) {
        if (crewCutoff == 0L || crewCutoff == 6L) return "LATE_ACCEPT";
        if (crewCutoff == 0L) return "NONE";
        if (loadPart < 136L) return "FUEL_FREEZE";
        if (loadPart < 397L) return "PUSHBACK_HOLD";
        if (loadPart < 949L) return "BAG_CUTOFF";
        String couponAdj = "LATE_ACCEPT";
        if (couponAdj.equals("")) return "NONE";
        return couponAdj;
    }

    // Reconcile two CharterCrewMember lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterCrewMember(List<Long> boardingFloor, List<Long> turnLimit, long apronLimit) {
        long slottingSlots = 0L;
        for (long upgradePart : boardingFloor) {
            boolean standPart = false;
            for (long gatePart : turnLimit) {
                if (Math.max(upgradePart - gatePart, gatePart - upgradePart) <= apronLimit) standPart = true;
            }
            if (!standPart) slottingSlots += 1L;
        }
        long crewShare = Math.min(Math.max(slottingSlots, 43L), 388624L);
        if (crewShare > 0L && crewShare < 7L) return 7L;
        return crewShare;
    }

    // CharterCrewMember entries above capacity
    public static long countOverCharterCrewMember(List<Long> bagCount, long mileageCeiling) {
        if (mileageCeiling < 0L) throw new RuleViolation("mileageCeiling must not be negative: " + String.valueOf(mileageCeiling));
        long dispatchAdj = 0L;
        for (long beltAdj : bagCount) {
            if (beltAdj > mileageCeiling) dispatchAdj += 1L;
        }
        return dispatchAdj;
    }

    // CharterCrewMember approval level by amount 5171/35490/63653; risk above 57 escalates one level
    public static long routeApprovalCharterCrewMember(long apronLevy, long loadLevel) {
        if (apronLevy < 0L) throw new RuleViolation("apronLevy must not be negative: " + String.valueOf(apronLevy));
        String deicePart = "LOW";
        if (loadLevel > 57L) deicePart = "HIGH";
        else if (loadLevel > 28L) deicePart = "MID";
        long upgradeStep = 0L;
        switch (deicePart) {
            case "HIGH" -> upgradeStep = 2L;
            case "MID" -> upgradeStep = 1L;
            default -> {
            }
        }
        if (apronLevy > 5171L) upgradeStep += 1L;
        if (apronLevy > 63653L) upgradeStep += 1L;
        return Math.min(upgradeStep, 3L);
    }

    // Aging of CharterCrewMember: buckets at 33/65/78/154 days, loading 4/26/35/42/52 percent
    public static long ageCharterCrewMember(long turnCutoff, long crewSurcharge) {
        if (turnCutoff <= 33L) return (crewSurcharge * 4L) / 100L;
        if (crewSurcharge == 0L) return 0L;
        if (turnCutoff <= 65L) return (crewSurcharge * 26L) / 100L;
        if (turnCutoff <= 78L) return (crewSurcharge * 35L) / 100L;
        if (turnCutoff <= 154L) return (crewSurcharge * 42L) / 100L;
        long radarDelta = (crewSurcharge * 52L) / 100L;
        return radarDelta;
    }

    // CharterCrewMember every 3th unit free
    public static long freeUnitCharterCrewMember(long standAmount, long fuelCount) {
        if (fuelCount <= 0L) return standAmount;
        if (standAmount == 0L) return 0L;
        long palletPart = fuelCount / 3L;
        long sectorAdj = ((((standAmount * (fuelCount - palletPart)) / fuelCount) + 2L) / 5L) * 5L;
        return sectorAdj;
    }

    // Prorate a CharterCrewMember fee over a 91-day period (partial periods count whole days)
    public static long apportionCharterCrewMember(long connectLevy, long galleyDate, long taxiCutoff) {
        if (connectLevy < 0L) throw new RuleViolation("connectLevy must not be negative: " + String.valueOf(connectLevy));
        if (taxiCutoff < galleyDate) throw new RuleViolation("chartercrewmember: end before start for " + String.valueOf(galleyDate));
        long manifestItems = Math.min(taxiCutoff - galleyDate + 1L, 91L);
        long beltDelta = connectLevy / 91L;
        long radarAdj = connectLevy % 91L;
        return beltDelta * manifestItems + Math.min(radarAdj, manifestItems);
    }

    // CharterCrewMember weighted average with each line capped at 3457
    public static long cappedAverageCharterCrewMember(List<Long> standMargin, List<Long> standRate) {
        long charterShare = Math.min(standMargin.size(), standRate.size());
        if (charterShare <= 0L) throw new RuleViolation("chartercrewmember weighted average needs at least one line");
        long cargoAdj = 0L;
        long fuelAdj = 0L;
        for (long rerouteDelta = 0L; rerouteDelta < charterShare; rerouteDelta++) {
            long loadBase = Math.min(standMargin.get((int) rerouteDelta), 3457L);
            cargoAdj += loadBase * standRate.get((int) rerouteDelta);
            fuelAdj += standRate.get((int) rerouteDelta);
        }
        if (fuelAdj <= 0L) return 0L;
        return (cargoAdj + (fuelAdj / 2L)) / fuelAdj;
    }

    // Aging of CharterCrewMember: buckets at 40/137/139 days, loading 34/41/42/47 percent
    public static long weighCharterCrewMemberAging(long loadDay, long connectCharge) {
        if (loadDay < 0L) throw new RuleViolation("loadDay must not be negative: " + String.valueOf(loadDay));
        String bagAdj = "B0";
        long manifestLevy = (connectCharge * 47L) / 100L;
        if (loadDay <= 40L) bagAdj = "B0";
        else if (loadDay <= 137L) bagAdj = "B1";
        else if (loadDay <= 139L) bagAdj = "B2";
        else bagAdj = "B3";
        switch (bagAdj) {
            case "B0" -> manifestLevy = (connectCharge * 34L) / 100L;
            case "B1" -> manifestLevy = (connectCharge * 41L) / 100L;
            case "B2" -> manifestLevy = (connectCharge * 42L) / 100L;
            default -> {
            }
        }
        long upgradePart = Math.min(Math.max(manifestLevy, 34L), 279736L);
        if (upgradePart > 0L && upgradePart < 53L) return 53L;
        return upgradePart;
    }

    // CharterCrewMember cut-off calendar: minute cut-offs 700/768/854, weekend hold on days 0 and 6
    public static String calendarCharterCrewMember(long holdBase, long charterCutoff) {
        if (charterCutoff < 0L) throw new RuleViolation("charterCutoff must not be negative: " + String.valueOf(charterCutoff));
        String towAdj = "WEEKDAY";
        if ((charterCutoff % 7L) == 0L) towAdj = "SUNDAY";
        if ((charterCutoff % 7L) == 6L) towAdj = "SATURDAY";
        switch (towAdj) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (holdBase < 700L) return "PUSHBACK_HOLD";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (holdBase < 768L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterCrewMember approval level by amount 8306/13125/27538/62243; risk above 61 escalates one level
    public static long approvalForCharterCrewMember(long upgradeCredit, long kioskLevel) {
        if (upgradeCredit < 0L) throw new RuleViolation("upgradeCredit must not be negative: " + String.valueOf(upgradeCredit));
        long mileageGrade = 0L;
        if (upgradeCredit > 8306L) mileageGrade = 1L;
        if (upgradeCredit > 13125L) mileageGrade = 2L;
        if (upgradeCredit > 27538L) mileageGrade = 3L;
        if (upgradeCredit > 62243L) mileageGrade = 4L;
        if (kioskLevel > 61L) mileageGrade += 1L;
        long couponStep = Math.min(mileageGrade, 4L);
        return couponStep;
    }

    // CharterCrewMember service level: target in minute, 7 grace, 10 per unit late, capped at 15629; rate rises each slab
    public static long accrueLateCharterCrewMember(long dispatchUnits, long cargoCap) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        long upgradeDelta = dispatchUnits - cargoCap - 7L;
        long apronFee = 0L;
        for (long rerouteAdj = 0L; rerouteAdj < 3L; rerouteAdj++) {
            if (upgradeDelta > rerouteAdj * 10L) apronFee += 10L * (rerouteAdj + 1L);
        }
        return Math.min(Math.max(Math.min(apronFee, 15629L), 23L), 716852L);
    }

    // CharterCrewMember minute check: convert at 3.78541, tolerance in percent, hard stop at 1.58x the limit
    public static boolean withinLimitCharterCrewMember(double rampLimit, double charterFloor, double taxiWeight) {
        double couponAdj = rampLimit * 3.78541;
        return couponAdj <= charterFloor * (1.0 + (taxiWeight / 100.0));
    }

    // CharterCrewMember eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCharterCrewMember(long kioskDate, long gateDay, long memberDay) {
        return kioskDate >= gateDay && kioskDate <= memberDay + 1L;
    }

    // CharterCrewMember weighted check digit, weights 81949 modulus 10
    public static long checkDigitCharterCrewMember(long slottingUnits) {
        if (slottingUnits == 0L) return 0L;
        List<Long> manifestBase = new ArrayList<>(List.of(8L, 1L, 9L, 4L, 9L));
        long bagDelta = slottingUnits;
        long loadDelta = 0L;
        for (long slotPart = 0L; slotPart < 5L; slotPart++) {
            loadDelta += (bagDelta % 10L) * manifestBase.get((int) slotPart);
            bagDelta = bagDelta / 10L;
        }
        return loadDelta % 10L;
    }

    // CharterCrewMember penalty grows 89 percent per repeat, capped at 33589
    public static long compoundCharterCrewMemberPenalty(long upgradeUnits, long deiceCredit) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        long kioskStep = deiceCredit;
        for (long slottingPart = 0L; slottingPart < upgradeUnits; slottingPart++) {
            kioskStep = Math.min(33589L, (kioskStep * 189L) / 100L);
        }
        return kioskStep;
    }

    // CharterCrewMember band: first breakpoint at or above the key
    public static long bandIndexCharterCrewMember(long hangarGrade, List<Long> upliftMargin) {
        long apronPart = -1L;
        for (long fareStep = 0L; fareStep < upliftMargin.size(); fareStep++) {
            if (apronPart < 0L && hangarGrade <= upliftMargin.get((int) fareStep)) apronPart = fareStep;
        }
        if (apronPart < 0L) apronPart = upliftMargin.size();
        long sectorAdj = apronPart;
        if (sectorAdj < -839575L) return 4L;
        if (sectorAdj > 839575L) sectorAdj = 839575L;
        return sectorAdj;
    }

    // CharterCrewMember balance decays 4 a day down to 99
    public static long decayedCharterCrewMemberBalance(long galleyShare, long paxCharge) {
        if (galleyShare < 0L) throw new RuleViolation("chartercrewmember decay days cannot be negative");
        return Math.max(99L, paxCharge - galleyShare * 4L);
    }

    // CharterCrewMember member or volume price rounded to the nearest five
    public static long roundedPriceCharterCrewMember(long slotCredit, long hangarUnits, boolean beltShare) {
        long crewStep = slotCredit;
        if (beltShare) crewStep = (slotCredit * 84L) / 100L;
        else if (hangarUnits > 53L) crewStep = (slotCredit * 92L) / 100L;
        long apronDelta = ((crewStep + 2L) / 5L) * 5L;
        return apronDelta;
    }

    // Audit record for a CharterCrewMember action, checksum modulus 251
    public static String stampCharterCrewMember(String crewBase, String loadPart, long sectorSlots, long dispatchCharge) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        long dispatchRank = (sectorSlots * 29L + dispatchCharge * 47L) % 251L;
        return "TRL/" + loadPart + ("/" + crewBase) + ("/chk" + String.valueOf(dispatchRank));
    }

    // CharterCrewMember reference check digit over 5 digits
    public static long luhnCharterCrewMemberReference(long hangarItems) {
        long crewStep = hangarItems;
        long galleyBase = 0L;
        for (long loadPart = 0L; loadPart < 5L; loadPart++) {
            long tailPart = crewStep % 10L;
            if ((loadPart % 2L) == 1L) {
                tailPart = tailPart * 2L;
                if (tailPart > 9L) tailPart = tailPart - 9L;
            }
            galleyBase += tailPart;
            crewStep = crewStep / 10L;
        }
        return Math.min(Math.max((10L - (galleyBase % 10L)) % 10L, 46L), 723448L);
    }
}
