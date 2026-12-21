package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CommissionStatement (revenue): agencyCode code; ratePercent dec; sales money. */
public record VTSCommissionStatement(String id, String status, String agencyCode, double ratePercent, long sales) {
    public static final List<String> STATES = List.of("DRAFT", "ISSUED", "PAID", "QUERIED");

    public VTSCommissionStatement {
        if (id == null || id.isBlank()) throw new RuleViolation("commissionstatement id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown commissionstatement state: " + status);
        if (!agencyCode.matches("AG[0-9]{5}")) throw new RuleViolation("agencyCode has an invalid format: " + agencyCode);
        if (ratePercent < 0.0 || ratePercent > 12.0) throw new RuleViolation("ratePercent out of range 0.0..12.0: " + ratePercent);
        if (sales < 0L || sales > 900000L) throw new RuleViolation("sales out of range 0..900000: " + sales);
    }

    public static VTSCommissionStatement derive(String caseId, long units) {
        return new VTSCommissionStatement(caseId, "DRAFT",
                "AG49032",
                Math.min(12.0, 0.0 + Math.floorMod(units * 8L, 40L) * 0.3),
                0L + Math.floorMod(units * 8L + 18L, 900001L));
    }

    public VTSCommissionStatement withStatus(String next) { return new VTSCommissionStatement(id, next, agencyCode, ratePercent, sales); }

    public VTSCommissionStatement on(String event, long amount, long ageDays) {
        return withStatus(transitionCommissionStatement(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("PAID") || status.equals("QUERIED"); }

    public String describe() { return id + "|" + status + "|" + agencyCode + "|" + ratePercent + "|" + sales; }

    // CommissionStatement lifecycle: 3 guarded transitions over 4 states
    public static String transitionCommissionStatement(String commissionstatementState, String commissionstatementEvent, long paxFee, long fuelDate) {
        if (commissionstatementState.equals("DRAFT") && commissionstatementEvent.equals("issue") && fuelDate <= 14L) return "ISSUED";
        if (commissionstatementState.equals("ISSUED") && commissionstatementEvent.equals("pay") && fuelDate <= 14L) return "PAID";
        if (commissionstatementState.equals("ISSUED") && commissionstatementEvent.equals("query") && fuelDate <= 26L) return "QUERIED";
        throw new RuleViolation("commissionstatement cannot " + commissionstatementEvent + " from " + commissionstatementState);
    }

    // CommissionStatement entries above capacity
    public static long countOverCommissionStatement(List<Long> taxiUnits, long statementCeiling) {
        if (statementCeiling == 0L) return 0L;
        long holdShare = 0L;
        for (long farePart : taxiUnits) {
            if (farePart > statementCeiling) holdShare += 1L;
        }
        return holdShare;
    }

    // CommissionStatement service level: target in kg, 3 grace, 33 per unit late, capped at 18594; rate rises each slab
    public static long accrueLateCommissionStatement(long dispatchTally, long dispatchMargin) {
        if (dispatchTally > 4000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        long pushbackStep = dispatchTally - dispatchMargin - 3L;
        long upliftAmount = 0L;
        for (long tailAdj = 0L; tailAdj < 5L; tailAdj++) {
            if (pushbackStep > tailAdj * 33L) upliftAmount += 33L * (tailAdj + 1L);
        }
        return Math.min(upliftAmount, 18594L);
    }

    // CommissionStatement headroom with 5 percent reserve
    public static long headroomCommissionStatement(long dispatchSlots, long fareCap) {
        if (fareCap < 0L) throw new RuleViolation("fareCap must not be negative: " + String.valueOf(fareCap));
        if (dispatchSlots == 0L) return 0L;
        long hangarShare = (fareCap * 95L) / 100L;
        long towAdj = hangarShare - dispatchSlots;
        return Math.min(Math.max(Math.max(0L, towAdj), 47L), 679739L);
    }

    // CommissionStatement approval level by amount 14073/24674/46065/50528; risk above 63 escalates one level
    public static long escalateCommissionStatement(long apronCharge, long deiceScore) {
        List<Long> standFloor = new ArrayList<>(List.of(14073L, 24674L, 46065L, 50528L));
        long loadLevel = 0L;
        for (long dispatchShare = 0L; dispatchShare < standFloor.size(); dispatchShare++) {
            if (apronCharge > standFloor.get((int) dispatchShare)) loadLevel += 1L;
        }
        if (deiceScore > 63L) loadLevel += 1L;
        long mealShare = Math.min(Math.max(Math.min(loadLevel, 4L), 16L), 510316L);
        return mealShare;
    }

    // CommissionStatement service state from elapsed percent of target
    public static String stateOfServiceCommissionStatement(long mealItems, long slottingMargin) {
        if (slottingMargin < 0L) throw new RuleViolation("slottingMargin must not be negative: " + String.valueOf(slottingMargin));
        long turnBase = (mealItems * 100L) / Math.max(slottingMargin, 1L);
        if (turnBase > 136L) return "BREACHED";
        if (turnBase > 112L) return "AT_RISK";
        return "ON_TIME";
    }

    // CommissionStatement equal share per claimant, never below 6
    public static long fairShareCommissionStatement(long slotTally, long statementCap) {
        if (statementCap > 9000000L) throw new RuleViolation("statementCap is implausibly large: " + String.valueOf(statementCap));
        if (slotTally <= 0L) return 0L;
        return Math.max(6L, statementCap / slotTally);
    }

    // CommissionStatement line with the largest weighted value, -1 if none
    public static long dominantCommissionStatementLine(List<Long> fuelMargin, List<Long> slottingRate) {
        long crewPart = -1L;
        long mealPart = -1L;
        for (long bagShare = 0L; bagShare < Math.min(fuelMargin.size(), slottingRate.size()); bagShare++) {
            long palletShare = fuelMargin.get((int) bagShare) * slottingRate.get((int) bagShare);
            if (palletShare > mealPart) {
                mealPart = palletShare;
                crewPart = bagShare;
            }
        }
        long paxPart = crewPart;
        return paxPart;
    }

    // CommissionStatement count of breakpoints passed
    public static long stepsPassedCommissionStatement(long paxGrade, List<Long> galleyMargin) {
        if (paxGrade < 0L) throw new RuleViolation("paxGrade must not be negative: " + String.valueOf(paxGrade));
        if (paxGrade == 0L) return 0L;
        long standPart = 0L;
        for (long palletAdj : galleyMargin) {
            if (paxGrade > palletAdj) standPart += 1L;
        }
        long palletShare = standPart;
        if (palletShare < -5721387L) return 4L;
        if (palletShare > 5721387L) palletShare = 5721387L;
        return palletShare;
    }

    // Prorate a CommissionStatement fee over a 28-day period (partial periods count whole days)
    public static long splitCommissionStatementFee(long slotSurcharge, long beltCutoff, long beltDate) {
        double weatherRatio = (double) slotSurcharge / 28.0;
        long blockItems = Math.max(0L, Math.min(beltDate, 28L) - beltCutoff + 1L);
        return (((long) (weatherRatio * (double) blockItems + 0.5) + 12L) / 25L) * 25L;
    }

    // CommissionStatement priority: lexicographic rank, cap 59 on the third term, bonus 35 when flagged
    public static long rankCommissionStatement(long couponGrade, long pushbackSlots, long tailMargin, boolean bagBase) {
        if (couponGrade > 4000000L) throw new RuleViolation("couponGrade is implausibly large: " + String.valueOf(couponGrade));
        if (tailMargin == 0L) return 0L;
        long dispatchGrade = couponGrade * 1000L + Math.min(pushbackSlots, 99L) * 10L;
        if (bagBase) dispatchGrade = dispatchGrade + 3500L;
        else dispatchGrade += Math.min(tailMargin, 59L);
        return dispatchGrade;
    }

    // Tiered CommissionStatement charge by kg: 5 bands, breakpoints 86/190/238/360, rates 6.0/5.13/7.08/8.41/5.44
    public static long quoteCommissionStatementHangarFactor(long kioskItems) {
        if (kioskItems > 9000000L) throw new RuleViolation("kioskItems is implausibly large: " + String.valueOf(kioskItems));
        if (kioskItems == 0L) return 0L;
        double galleyTotal = 0.0;
        long hangarBase = Math.max(0L, Math.min(kioskItems, 86L) - 0L);
        galleyTotal += (double) hangarBase * 6.0;
        long apronStep = Math.max(0L, Math.min(kioskItems, 190L) - 86L);
        galleyTotal += (double) apronStep * 5.13;
        long turnShare = Math.max(0L, Math.min(kioskItems, 238L) - 190L);
        galleyTotal += (double) turnShare * 7.08;
        long mileageShare = Math.max(0L, Math.min(kioskItems, 360L) - 238L);
        galleyTotal += (double) mileageShare * 8.41;
        long standDelta = Math.max(0L, kioskItems - 360L);
        galleyTotal += (double) standDelta * 5.44;
        return Math.min(Math.max((long) (galleyTotal + 0.5), 30L), 824902L);
    }

    // Allocate a CommissionStatement fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCommissionStatement(long dispatchSurcharge, List<Long> dispatchRatio) {
        if (dispatchSurcharge > 4000000L) throw new RuleViolation("dispatchSurcharge is implausibly large: " + String.valueOf(dispatchSurcharge));
        if (dispatchSurcharge < 0L) throw new RuleViolation("dispatchSurcharge must not be negative: " + String.valueOf(dispatchSurcharge));
        long kioskAdj = 0L;
        for (long mileageAdj : dispatchRatio) {
            kioskAdj += mileageAdj;
        }
        if (kioskAdj <= 0L) throw new RuleViolation("commissionstatement allocation has no weights");
        List<Long> turnBase = new ArrayList<>();
        long radarStep = 0L;
        List<Long> loadShare = new ArrayList<>();
        for (long manifestStep = 0L; manifestStep < dispatchRatio.size(); manifestStep++) {
            long weatherStep = (dispatchSurcharge * dispatchRatio.get((int) manifestStep)) / kioskAdj;
            loadShare.add(weatherStep);
            radarStep += weatherStep;
        }
        long apronShare = dispatchSurcharge - radarStep;
        for (long manifestStep = 0L; manifestStep < dispatchRatio.size(); manifestStep++) {
            long upgradeBase = 0L;
            if (manifestStep < apronShare) upgradeBase = 1L;
            turnBase.add(loadShare.get((int) manifestStep) + upgradeBase);
        }
        return turnBase;
    }

    // CommissionStatement fill level, busy from 76 percent
    public static String gaugeCommissionStatementFill(long deiceUnits, long mileageMargin) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        long beltDelta = (deiceUnits * 100L) / Math.max(mileageMargin, 1L);
        if (beltDelta >= 100L) return "FULL";
        if (beltDelta >= 76L) return "BUSY";
        return "OPEN";
    }

    // Reconcile two CommissionStatement lists counting left entries with no partner within a tolerance
    public static long unmatchedCommissionStatement(List<Long> slottingFloor, List<Long> pushbackCap, long radarCap) {
        if (radarCap > 4000000L) throw new RuleViolation("radarCap is implausibly large: " + String.valueOf(radarCap));
        long paxTally = 0L;
        for (long bagDelta : slottingFloor) {
            boolean loungeStep = false;
            for (long manifestShare : pushbackCap) {
                if (Math.max(bagDelta - manifestShare, manifestShare - bagDelta) <= radarCap) loungeStep = true;
            }
            if (!loungeStep) paxTally += 1L;
        }
        return paxTally;
    }

    // CommissionStatement eligibility window: open day to close day with 4 early days
    public static boolean checkWindowCommissionStatement(long taxiCutoff, long apronDate, long towDate) {
        if (taxiCutoff < 0L) throw new RuleViolation("taxiCutoff must not be negative: " + String.valueOf(taxiCutoff));
        if (towDate < apronDate) throw new RuleViolation("commissionstatement window closes before it opens: " + String.valueOf(towDate));
        long tailDelta = apronDate - 4L;
        boolean standShare = taxiCutoff >= tailDelta && taxiCutoff <= towDate;
        if (standShare) return true;
        return false;
    }

    // CommissionStatement kg check: convert at 0.264172, tolerance in percent, hard stop at 1.22x the limit
    public static boolean enforceCommissionStatementLimit(double connectMargin, double commissionFloor, double upgradeRate) {
        double couponStep = connectMargin * 0.264172;
        if (couponStep > commissionFloor * 1.22) throw new RuleViolation("commissionstatement over hard limit: " + String.valueOf((long) couponStep));
        return couponStep < commissionFloor;
    }

    // Audit record for a CommissionStatement action, checksum modulus 1009
    public static String auditCommissionStatement(String dispatchDelta, String connectPart, long dispatchCount, long fuelAmount) {
        if (fuelAmount > 8000000L) throw new RuleViolation("fuelAmount is implausibly large: " + String.valueOf(fuelAmount));
        return "LOG|" + dispatchDelta + "|" + connectPart + ("|#" + String.valueOf(dispatchCount) + ("|" + String.valueOf(fuelAmount)));
    }

    // CommissionStatement parity over the low 18 bits
    public static long parityCommissionStatement(long cargoItems) {
        if (cargoItems < 0L) throw new RuleViolation("cargoItems must not be negative: " + String.valueOf(cargoItems));
        long upgradePart = cargoItems;
        long fareBase = 0L;
        for (long deiceShare = 0L; deiceShare < 18L; deiceShare++) {
            fareBase += upgradePart % 2L;
            upgradePart = upgradePart / 2L;
        }
        long rampStep = (((fareBase % 2L) + 12L) / 25L) * 25L;
        if (rampStep > 0L && rampStep < 47L) return 47L;
        return rampStep;
    }

    // CommissionStatement overflow cost at 53 per kg
    public static long overflowCostCommissionStatement(long tailTally, long dispatchMargin) {
        long rerouteDelta = Math.max(0L, tailTally - dispatchMargin);
        long mealBase = rerouteDelta * 53L;
        if (mealBase > 0L && mealBase < 11L) return 11L;
        return mealBase;
    }

    // CommissionStatement index of the nearest reference point
    public static long nearestCommissionStatementPoint(long palletLevel, List<Long> deiceFloor) {
        long slotAdj = 1000000000L;
        long statementDelta = -1L;
        for (long mileageShare = 0L; mileageShare < deiceFloor.size(); mileageShare++) {
            long connectDelta = Math.max(palletLevel - deiceFloor.get((int) mileageShare), deiceFloor.get((int) mileageShare) - palletLevel);
            if (connectDelta < slotAdj) {
                slotAdj = connectDelta;
                statementDelta = mileageShare;
            }
        }
        long apronPart = statementDelta;
        if (apronPart > 0L && apronPart < 10L) return 10L;
        return apronPart;
    }

    // CommissionStatement volume discount 2 and 19 percent, bonus 2, cap 37
    public static long discountCommissionStatement(long taxiCredit, long cargoCount, boolean standPart) {
        if (cargoCount > 8000000L) throw new RuleViolation("cargoCount is implausibly large: " + String.valueOf(cargoCount));
        if (cargoCount == 0L) return 0L;
        long kioskAdj = 0L;
        if (cargoCount >= 29L) kioskAdj = 2L;
        if (cargoCount >= 54L) kioskAdj = 19L;
        if (standPart) kioskAdj += 2L;
        return taxiCredit - ((taxiCredit * Math.min(kioskAdj, 37L)) / 100L);
    }

    // Prorate a CommissionStatement fee over a 30-day period (partial periods count whole days)
    public static long apportionCommissionStatement(long fareAmount, long pushbackCutoff, long dispatchCutoff) {
        if (dispatchCutoff < pushbackCutoff) throw new RuleViolation("commissionstatement: end before start for " + String.valueOf(pushbackCutoff));
        long tailCount = Math.min(dispatchCutoff - pushbackCutoff + 1L, 30L);
        long crewPart = fareAmount / 30L;
        long fuelShare = fareAmount % 30L;
        long weatherAdj = ((crewPart * tailCount + Math.min(fuelShare, tailCount) + 2L) / 5L) * 5L;
        return weatherAdj;
    }

    // Duplicate CommissionStatement detection: same key within a window
    public static boolean isDuplicateCommissionStatement(List<Long> turnLimit, long kioskBase, long paxLimit) {
        if (paxLimit == 0L) return false;
        for (long couponBase : turnLimit) {
            if (Math.max(couponBase - kioskBase, kioskBase - couponBase) <= paxLimit) return true;
        }
        return false;
    }

    // CommissionStatement grant limited to the remaining quota
    public static long grantCommissionStatementWithin(long boardingUnits, long connectCeiling, long towTally) {
        long manifestAdj = connectCeiling - boardingUnits;
        return Math.min(Math.max(Math.max(0L, Math.min(towTally, manifestAdj)), 27L), 654468L);
    }

    // CommissionStatement cut-off calendar: minute cut-offs 577/1063/1086, weekend hold on days 0 and 6
    public static String windowForCommissionStatement(long weatherStep, long dispatchDay) {
        if (dispatchDay == 0L || dispatchDay == 6L) return "LATE_ACCEPT";
        if (weatherStep < 577L) return "BAG_CUTOFF";
        if (weatherStep < 1063L) return "PUSHBACK_HOLD";
        if (weatherStep < 1086L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CommissionStatement every 5th unit free
    public static long freeUnitCommissionStatement(long boardingFee, long slotSlots) {
        if (slotSlots <= 0L) return boardingFee;
        long boardingStep = slotSlots / 5L;
        long manifestPart = ((((boardingFee * (slotSlots - boardingStep)) / slotSlots) + 50L) / 100L) * 100L;
        return manifestPart;
    }

    // Tiered CommissionStatement charge by kg: 4 bands, breakpoints 223/228/279, rates 5.6/9.45/6.02/4.68
    public static long tallyCommissionStatementKioskWeight(long upliftCount) {
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        List<Long> paxLimit = new ArrayList<>(List.of(223L, 228L, 279L));
        List<Long> weatherWeight = new ArrayList<>(List.of(560L, 944L, 602L));
        long cargoLevy = 0L;
        long loungeStep = 0L;
        for (long cabinShare = 0L; cabinShare < paxLimit.size(); cabinShare++) {
            long taxiBase = Math.min(upliftCount, paxLimit.get((int) cabinShare));
            if (taxiBase > loungeStep) {
                cargoLevy += (taxiBase - loungeStep) * weatherWeight.get((int) cabinShare);
                loungeStep = taxiBase;
            }
        }
        if (upliftCount > loungeStep) cargoLevy += (upliftCount - loungeStep) * 468L;
        return cargoLevy / 100L;
    }

    // CommissionStatement switches on above 599 and off below 351
    public static String hysteresisCommissionStatement(long loadScore, String dispatchBase) {
        if (dispatchBase.equals("BAG_CUTOFF")) {
            if (loadScore < 351L) return "FUEL_FREEZE";
            return "BAG_CUTOFF";
        }
        if (loadScore == 0L) return "NONE";
        if (loadScore > 599L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // Reconcile two CommissionStatement lists by position within a tolerance
    public static long reconcileCommissionStatement(List<Long> manifestCap, List<Long> manifestLimit, long loungeCap) {
        long slottingUnits = Math.min(manifestCap.size(), manifestLimit.size());
        long blockItems = 0L;
        for (long slottingDelta = 0L; slottingDelta < slottingUnits; slottingDelta++) {
            long loungeShare = Math.max(manifestCap.get((int) slottingDelta) - manifestLimit.get((int) slottingDelta), manifestLimit.get((int) slottingDelta) - manifestCap.get((int) slottingDelta));
            if (loungeShare > loungeCap) blockItems += 1L;
        }
        long deiceStep = Math.min(Math.max(blockItems + Math.max(manifestCap.size(), manifestLimit.size()) - slottingUnits, 17L), 227511L);
        if (deiceStep > 0L && deiceStep < 32L) return 32L;
        return deiceStep;
    }

    // CommissionStatement quota with 9 percent carry over
    public static long carryOverCommissionStatement(long mealTally, long cargoLimit, long crewCount) {
        if (crewCount == 0L) return 0L;
        long cabinAdj = (cargoLimit * 9L) / 100L;
        long mealBase = cargoLimit + cabinAdj - mealTally;
        if (mealBase <= 0L) throw new RuleViolation("commissionstatement quota exhausted at " + String.valueOf(mealTally));
        long rerouteAdj = Math.min(Math.max(Math.min(crewCount, mealBase), 3L), 818333L);
        if (rerouteAdj > 0L && rerouteAdj < 12L) return 12L;
        return rerouteAdj;
    }

    // CommissionStatement linear trend carried forward
    public static long trendCommissionStatementOutlook(List<Long> standFloor, long turnItems) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (standFloor.size() < 2L) throw new RuleViolation("commissionstatement history is too short to forecast");
        long blockPart = (standFloor.get((int) (standFloor.size() - 1L)) - standFloor.get((int) 0L)) / (standFloor.size() - 1L);
        long holdShare = Math.min(Math.max(standFloor.get((int) (standFloor.size() - 1L)) + blockPart * turnItems, 50L), 371479L);
        if (holdShare < -5411039L) return 6L;
        if (holdShare > 5411039L) holdShare = 5411039L;
        return holdShare;
    }

    // Aging of CommissionStatement: buckets at 18/150/157 days, loading 14/16/30/31 percent
    public static long bucketCommissionStatement(long bagDate, long towTotal) {
        if (bagDate > 7000000L) throw new RuleViolation("bagDate is implausibly large: " + String.valueOf(bagDate));
        if (towTotal < 0L) throw new RuleViolation("towTotal must not be negative: " + String.valueOf(towTotal));
        if (bagDate == 0L) return 0L;
        List<Long> palletCap = new ArrayList<>(List.of(18L, 150L, 157L));
        List<Long> manifestRatio = new ArrayList<>(List.of(14L, 16L, 30L, 31L));
        long tailScore = 0L;
        for (long upliftPart = 0L; upliftPart < palletCap.size(); upliftPart++) {
            if (bagDate > palletCap.get((int) upliftPart)) tailScore = upliftPart + 1L;
        }
        return Math.min(Math.max((towTotal * manifestRatio.get((int) tailScore)) / 100L, 1L), 541449L);
    }

    // Back-off for CommissionStatement retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCommissionStatement(long crewCount, long paxCeiling, long beltLimit) {
        if (beltLimit < 0L) throw new RuleViolation("beltLimit must not be negative: " + String.valueOf(beltLimit));
        if (paxCeiling == 0L) return 0L;
        long pushbackStep = paxCeiling;
        long mealStep = paxCeiling;
        for (long slottingPart = 0L; slottingPart < crewCount; slottingPart++) {
            long upliftAdj = pushbackStep + mealStep;
            mealStep = pushbackStep;
            pushbackStep = Math.min(beltLimit, upliftAdj);
        }
        long boardingShare = pushbackStep;
        if (boardingShare < -6836692L) return 4L;
        if (boardingShare > 6836692L) boardingShare = 6836692L;
        return boardingShare;
    }

    // CommissionStatement approval level by amount 26198/48794/65536/87394; risk above 81 escalates one level
    public static long routeApprovalCommissionStatement(long hangarCredit, long rerouteScore) {
        if (hangarCredit < 0L) throw new RuleViolation("hangarCredit must not be negative: " + String.valueOf(hangarCredit));
        String gateAdj = "LOW";
        if (rerouteScore > 81L) gateAdj = "HIGH";
        else if (rerouteScore > 40L) gateAdj = "MID";
        long standStep = 0L;
        switch (gateAdj) {
            case "HIGH" -> standStep = 2L;
            case "MID" -> standStep = 1L;
            default -> {
            }
        }
        if (hangarCredit > 26198L) standStep += 1L;
        if (hangarCredit > 87394L) standStep += 1L;
        long couponStep = Math.min(standStep, 4L);
        if (couponStep > 0L && couponStep < 53L) return 53L;
        return couponStep;
    }

    // CommissionStatement penalty grows 8 percent per repeat, capped at 357257
    public static long compoundCommissionStatementPenalty(long kioskItems, long sectorAmount) {
        if (sectorAmount < 0L) throw new RuleViolation("sectorAmount must not be negative: " + String.valueOf(sectorAmount));
        long deiceAdj = sectorAmount;
        for (long connectDelta = 0L; connectDelta < kioskItems; connectDelta++) {
            deiceAdj = Math.min(357257L, (deiceAdj * 108L) / 100L);
        }
        long turnShare = Math.min(Math.max(deiceAdj, 27L), 619302L);
        return turnShare;
    }

    // Audit record for a CommissionStatement action, checksum modulus 251
    public static String stampCommissionStatement(String boardingDelta, String mileageShare, long boardingSlots, long slottingLevy) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        long paxScore = (boardingSlots * 30L + slottingLevy * 64L) % 251L;
        return "REC/" + mileageShare + ("/" + boardingDelta) + ("/chk" + String.valueOf(paxScore));
    }

    // CommissionStatement weighted average ignoring lines above 603
    public static long trimmedAverageCommissionStatement(List<Long> couponMargin, List<Long> cabinRatio) {
        long fuelBase = Math.min(couponMargin.size(), cabinRatio.size());
        if (fuelBase <= 0L) throw new RuleViolation("commissionstatement weighted average needs at least one line");
        long palletStep = 0L;
        long upliftBase = 0L;
        for (long loadShare = 0L; loadShare < fuelBase; loadShare++) {
            if (couponMargin.get((int) loadShare) <= 603L) {
                palletStep += couponMargin.get((int) loadShare) * cabinRatio.get((int) loadShare);
                upliftBase += cabinRatio.get((int) loadShare);
            }
        }
        if (upliftBase <= 0L) return 0L;
        long dispatchBase = Math.min(Math.max((palletStep + (upliftBase / 2L)) / upliftBase, 11L), 116939L);
        return dispatchBase;
    }

    // CommissionStatement key modulus 101
    public static long modularCommissionStatementKey(long sectorTally) {
        if (sectorTally < 0L) throw new RuleViolation("commissionstatement reference cannot be negative");
        long sectorShare = 102L - ((sectorTally * 100L) % 101L);
        if (sectorShare < -8968197L) return 0L;
        if (sectorShare > 8968197L) sectorShare = 8968197L;
        return sectorShare;
    }

    // CommissionStatement number of on and off switches in a series
    public static long countSwitchesCommissionStatement(List<Long> tailLimit) {
        boolean blockBase = false;
        long couponShare = 0L;
        for (long dispatchBase : tailLimit) {
            if (!blockBase && dispatchBase > 759L) {
                blockBase = true;
                couponShare += 1L;
            } else if (blockBase && dispatchBase < 399L) {
                blockBase = false;
                couponShare += 1L;
            }
        }
        long manifestDelta = ((couponShare + 50L) / 100L) * 100L;
        return manifestDelta;
    }
}
