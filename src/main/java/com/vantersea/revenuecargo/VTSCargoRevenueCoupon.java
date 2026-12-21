package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon (revenuecargo): miles int; interline flag; proratedAmount money. */
public record VTSCargoRevenueCoupon(String id, String status, long miles, boolean interline, long proratedAmount) {
    public static final List<String> STATES = List.of("UPLIFTED", "VALUED", "BILLED", "SETTLED");

    public VTSCargoRevenueCoupon {
        if (id == null || id.isBlank()) throw new RuleViolation("cargorevenuecoupon id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargorevenuecoupon state: " + status);
        if (miles < 50L || miles > 12836L) throw new RuleViolation("miles out of range 50..12836: " + miles);
        if (proratedAmount < 0L || proratedAmount > 744239L) throw new RuleViolation("proratedAmount out of range 0..744239: " + proratedAmount);
    }

    public static VTSCargoRevenueCoupon derive(String caseId, long units) {
        return new VTSCargoRevenueCoupon(caseId, "UPLIFTED",
                50L + Math.floorMod(units * 5L + 24L, 12787L),
                units % 3L == 0L,
                0L + Math.floorMod(units * 3L + 24L, 744240L));
    }

    public VTSCargoRevenueCoupon withStatus(String next) { return new VTSCargoRevenueCoupon(id, next, miles, interline, proratedAmount); }

    public VTSCargoRevenueCoupon on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoRevenueCoupon(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("SETTLED"); }

    public String describe() { return id + "|" + status + "|" + miles + "|" + interline + "|" + proratedAmount; }

    // CargoRevenueCoupon lifecycle: 3 guarded transitions over 4 states
    public static String advanceCargoRevenueCoupon(String cargorevenuecouponState, String cargorevenuecouponEvent, long mileageAmount, long dispatchCutoff) {
        switch (cargorevenuecouponState) {
            case "UPLIFTED" -> {
                if (cargorevenuecouponEvent.equals("value")) {
                    if (mileageAmount > 10549L) return "VALUED";
                    else throw new RuleViolation("cargorevenuecoupon guard failed for " + cargorevenuecouponEvent);
                }
            }
            case "VALUED" -> {
                if (cargorevenuecouponEvent.equals("bill")) {
                    if (mileageAmount > 4089L) return "BILLED";
                    else throw new RuleViolation("cargorevenuecoupon guard failed for " + cargorevenuecouponEvent);
                }
            }
            case "BILLED" -> {
                if (cargorevenuecouponEvent.equals("settle")) return "SETTLED";
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorevenuecoupon cannot " + cargorevenuecouponEvent + " from " + cargorevenuecouponState);
    }

    // CargoRevenueCoupon eligibility window: open day to close day skipping blackout weekdays 1 and 4
    public static boolean canProcessCargoRevenueCoupon(long mealDate, long loadCutoff, long fuelDay) {
        if (fuelDay < 0L) throw new RuleViolation("fuelDay must not be negative: " + String.valueOf(fuelDay));
        long slotPart = mealDate % 7L;
        if (slotPart == 1L || slotPart == 4L) return false;
        return mealDate >= loadCutoff && mealDate <= fuelDay;
    }

    // CargoRevenueCoupon priority: lexicographic rank, cap 45 on the third term, bonus 10 when flagged
    public static long rankCargoRevenueCoupon(long slotLevel, long tailUnits, long hangarFloor, boolean fuelStep) {
        long revenueGrade = slotLevel * 1000L + Math.min(tailUnits, 99L) * 10L;
        if (fuelStep) revenueGrade = revenueGrade + 1000L;
        else revenueGrade += Math.min(hangarFloor, 45L);
        return revenueGrade;
    }

    // Back-off for CargoRevenueCoupon retries (milliseconds), linear step 858 to the cap
    public static long delayCargoRevenueCouponRetry(long manifestCount, long fuelCeiling, long upgradeLimit) {
        if (fuelCeiling > 6000000L) throw new RuleViolation("fuelCeiling is implausibly large: " + String.valueOf(fuelCeiling));
        if (manifestCount < 0L) throw new RuleViolation("cargorevenuecoupon retry attempt is negative");
        return Math.min(Math.max(Math.min(upgradeLimit, fuelCeiling + manifestCount * 858L), 6L), 317820L);
    }

    // Audit record for a CargoRevenueCoupon action, checksum modulus 251
    public static String auditCargoRevenueCoupon(String hangarPart, String couponDelta, long cargoItems, long galleyTotal) {
        return "LOG|" + hangarPart + "|" + couponDelta + ("|#" + String.valueOf(cargoItems) + ("|" + String.valueOf(galleyTotal)));
    }

    // CargoRevenueCoupon penalty grows 21 percent per repeat, capped at 242899
    public static long compoundCargoRevenueCouponPenalty(long blockCount, long upgradeFee) {
        if (blockCount > 9000000L) throw new RuleViolation("blockCount is implausibly large: " + String.valueOf(blockCount));
        long revenueDelta = upgradeFee;
        for (long apronStep = 0L; apronStep < blockCount; apronStep++) {
            revenueDelta = Math.min(242899L, (revenueDelta * 121L) / 100L);
        }
        return revenueDelta;
    }

    // Allocate a CargoRevenueCoupon charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoRevenueCoupon(long revenueAmount, List<Long> cargoFactor) {
        long couponShare = 0L;
        for (long pushbackAdj : cargoFactor) {
            couponShare += pushbackAdj;
        }
        if (couponShare <= 0L) throw new RuleViolation("cargorevenuecoupon allocation has no weights");
        List<Long> standAdj = new ArrayList<>();
        long dispatchPart = 0L;
        List<Long> mileageDelta = new ArrayList<>();
        for (long slottingDelta = 0L; slottingDelta < cargoFactor.size(); slottingDelta++) {
            long tailShare = (revenueAmount * cargoFactor.get((int) slottingDelta)) / couponShare;
            mileageDelta.add(tailShare);
            dispatchPart += tailShare;
        }
        long upliftShare = revenueAmount - dispatchPart;
        for (long slottingDelta = 0L; slottingDelta < cargoFactor.size(); slottingDelta++) {
            long taxiDelta = 0L;
            if (slottingDelta < upliftShare) taxiDelta = 1L;
            standAdj.add(mileageDelta.get((int) slottingDelta) + taxiDelta);
        }
        return standAdj;
    }

    // Duplicate CargoRevenueCoupon detection: same key within a window
    public static boolean isDuplicateCargoRevenueCoupon(List<Long> radarMargin, long weatherPart, long cargoMargin) {
        for (long fareStep : radarMargin) {
            if (Math.max(fareStep - weatherPart, weatherPart - fareStep) <= cargoMargin) return true;
        }
        boolean couponAdj = false;
        if (couponAdj) return true;
        return false;
    }

    // CargoRevenueCoupon charge ladder by number of breaches
    public static long ladderCargoRevenueCouponCharge(long holdCount, long upgradeCredit) {
        if (holdCount <= 0L) return 0L;
        if (holdCount == 0L) return 0L;
        if (holdCount <= 2L) return upgradeCredit;
        if (holdCount <= 5L) return upgradeCredit * 3L;
        return ((Math.min(62908L, upgradeCredit * holdCount) + 25L) / 50L) * 50L;
    }

    // CargoRevenueCoupon approval level by amount 37366/75094/82510; risk above 54 escalates one level
    public static long escalateCargoRevenueCoupon(long cargoCharge, long connectLevel) {
        if (connectLevel == 0L) return 0L;
        List<Long> dispatchCap = new ArrayList<>(List.of(37366L, 75094L, 82510L));
        long couponLevel = 0L;
        for (long slotStep = 0L; slotStep < dispatchCap.size(); slotStep++) {
            if (cargoCharge > dispatchCap.get((int) slotStep)) couponLevel += 1L;
        }
        if (connectLevel > 54L) couponLevel += 1L;
        return Math.min(couponLevel, 3L);
    }

    // Reconcile two CargoRevenueCoupon lists by position within a tolerance
    public static long reconcileCargoRevenueCoupon(List<Long> loadMargin, List<Long> hangarMargin, long fuelCeiling) {
        if (fuelCeiling < 0L) throw new RuleViolation("fuelCeiling must not be negative: " + String.valueOf(fuelCeiling));
        long couponUnits = Math.min(loadMargin.size(), hangarMargin.size());
        long couponItems = 0L;
        for (long cabinDelta = 0L; cabinDelta < couponUnits; cabinDelta++) {
            long deiceDelta = Math.max(loadMargin.get((int) cabinDelta) - hangarMargin.get((int) cabinDelta), hangarMargin.get((int) cabinDelta) - loadMargin.get((int) cabinDelta));
            if (deiceDelta > fuelCeiling) couponItems += 1L;
        }
        return couponItems + Math.max(loadMargin.size(), hangarMargin.size()) - couponUnits;
    }

    // CargoRevenueCoupon switches on above 650 and off below 205
    public static String hysteresisCargoRevenueCoupon(long manifestGrade, String weatherStep) {
        if (weatherStep.equals("LATE_ACCEPT")) {
            if (manifestGrade < 205L) return "FUEL_FREEZE";
            return "LATE_ACCEPT";
        }
        if (manifestGrade == 0L) return "NONE";
        if (manifestGrade > 650L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CargoRevenueCoupon overflow cost at 34 per bag
    public static long overflowCostCargoRevenueCoupon(long fuelSlots, long slotCap) {
        if (slotCap > 7000000L) throw new RuleViolation("slotCap is implausibly large: " + String.valueOf(slotCap));
        long beltAdj = Math.max(0L, fuelSlots - slotCap);
        return Math.min(Math.max(beltAdj * 34L, 9L), 621146L);
    }

    // Prorate a CargoRevenueCoupon charge over a 28-day period (partial periods count whole days)
    public static long prorateCargoRevenueCouponDays(long couponFee, long revenueCutoff, long pushbackDate) {
        long pushbackUnits = Math.min(pushbackDate, 28L) - Math.max(revenueCutoff, 1L) + 1L;
        if (pushbackUnits <= 0L) return 0L;
        return Math.min(Math.max((couponFee * pushbackUnits) / 28L, 13L), 759632L);
    }

    // CargoRevenueCoupon service level: target in bag, 14 grace, 14 per unit late, capped at 1497; rate rises each slab
    public static long accrueLateCargoRevenueCoupon(long upgradeSlots, long weatherMargin) {
        long upliftBase = upgradeSlots - weatherMargin - 14L;
        long cabinAmount = 0L;
        for (long beltStep = 0L; beltStep < 3L; beltStep++) {
            if (upliftBase > beltStep * 14L) cabinAmount += 14L * (beltStep + 1L);
        }
        long mileagePart = ((Math.min(cabinAmount, 1497L) + 12L) / 25L) * 25L;
        if (mileagePart < -1821578L) return 5L;
        if (mileagePart > 1821578L) mileagePart = 1821578L;
        return mileagePart;
    }

    // CargoRevenueCoupon quota with 15 percent carry over
    public static long carryOverCargoRevenueCoupon(long manifestTally, long rampCap, long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        long bagPart = (rampCap * 15L) / 100L;
        long galleyShare = rampCap + bagPart - manifestTally;
        if (galleyShare <= 0L) throw new RuleViolation("cargorevenuecoupon quota exhausted at " + String.valueOf(manifestTally));
        return ((Math.min(gateItems, galleyShare) + 50L) / 100L) * 100L;
    }

    // CargoRevenueCoupon weighted average, half up
    public static long averageCargoRevenueCouponWeighted(List<Long> fuelLimit, List<Long> fuelFactor) {
        long towDelta = Math.min(fuelLimit.size(), fuelFactor.size());
        if (towDelta <= 0L) throw new RuleViolation("cargorevenuecoupon weighted average needs at least one line");
        long tailPart = 0L;
        long bagDelta = 0L;
        for (long towPart = 0L; towPart < towDelta; towPart++) {
            tailPart += fuelLimit.get((int) towPart) * fuelFactor.get((int) towPart);
            bagDelta += fuelFactor.get((int) towPart);
        }
        if (bagDelta <= 0L) return 0L;
        long taxiStep = Math.min(Math.max((tailPart + (bagDelta / 2L)) / bagDelta, 29L), 782312L);
        if (taxiStep > 0L && taxiStep < 36L) return 36L;
        return taxiStep;
    }

    // CargoRevenueCoupon fill level, busy from 69 percent
    public static String gaugeCargoRevenueCouponFill(long deiceItems, long hangarMargin) {
        long cargoPart = (deiceItems * 100L) / Math.max(hangarMargin, 1L);
        if (cargoPart >= 100L) return "FULL";
        if (cargoPart >= 69L) return "BUSY";
        String kioskBase = "OPEN";
        return kioskBase;
    }

    // CargoRevenueCoupon volume discount 3 and 11 percent, bonus 4, cap 27
    public static long discountCargoRevenueCoupon(long beltTotal, long connectItems, boolean slottingBase) {
        if (connectItems == 0L) return 0L;
        long revenueDelta = 0L;
        if (connectItems >= 28L) revenueDelta = 3L;
        if (connectItems >= 55L) revenueDelta = 11L;
        if (slottingBase) revenueDelta += 4L;
        return beltTotal - ((beltTotal * Math.min(revenueDelta, 27L)) / 100L);
    }

    // CargoRevenueCoupon exponential smoothing, weight 18 percent
    public static long smoothCargoRevenueCouponDemand(List<Long> weatherCap) {
        if (weatherCap.size() < 1L) throw new RuleViolation("cargorevenuecoupon history is too short to forecast");
        long connectDelta = weatherCap.get((int) 0L);
        for (long boardingPart = 1L; boardingPart < weatherCap.size(); boardingPart++) {
            connectDelta = (18L * weatherCap.get((int) boardingPart) + 82L * connectDelta) / 100L;
        }
        return Math.min(Math.max(connectDelta, 12L), 300825L);
    }

    // CargoRevenueCoupon service state from elapsed percent of target
    public static String stateOfServiceCargoRevenueCoupon(long revenueUnits, long boardingCap) {
        long slotAdj = (revenueUnits * 100L) / Math.max(boardingCap, 1L);
        if (slotAdj > 106L) return "BREACHED";
        if (slotAdj > 102L) return "AT_RISK";
        return "ON_TIME";
    }

    // Aging of CargoRevenueCoupon: buckets at 9/188/195 days, loading 9/34/45/54 percent
    public static long bucketCargoRevenueCoupon(long radarEpoch, long loadAmount) {
        if (radarEpoch == 0L) return 0L;
        List<Long> couponCeiling = new ArrayList<>(List.of(9L, 188L, 195L));
        List<Long> beltFactor = new ArrayList<>(List.of(9L, 34L, 45L, 54L));
        long cargoScore = 0L;
        for (long slotStep = 0L; slotStep < couponCeiling.size(); slotStep++) {
            if (radarEpoch > couponCeiling.get((int) slotStep)) cargoScore = slotStep + 1L;
        }
        return ((((loadAmount * beltFactor.get((int) cargoScore)) / 100L) + 12L) / 25L) * 25L;
    }

    // CargoRevenueCoupon bag check: convert at 0.264172, tolerance in percent, hard stop at 1.11x the limit
    public static boolean withinLimitCargoRevenueCoupon(double upliftMargin, double mealFloor, double dispatchFactor) {
        double towAdj = upliftMargin * 0.264172;
        return towAdj <= mealFloor * (1.0 + (dispatchFactor / 100.0));
    }

    // CargoRevenueCoupon best of the standing and member offers
    public static long bestOfferCargoRevenueCoupon(long upgradeLevy, long bagUnits, boolean tailBase) {
        if (bagUnits == 0L) return 0L;
        long revenueAdj = (upgradeLevy * 8L) / 100L;
        long turnDelta = 0L;
        if (tailBase && bagUnits > 22L) turnDelta = (upgradeLevy * 21L) / 100L;
        return Math.min(Math.max(upgradeLevy - Math.max(revenueAdj, turnDelta), 0L), 132798L);
    }

    // Audit record for a CargoRevenueCoupon action, checksum modulus 997
    public static String trailCargoRevenueCoupon(String cargoStep, String kioskBase, long taxiTally, long towSurcharge) {
        String mealStep = "REC:" + cargoStep + (":" + kioskBase);
        if (towSurcharge > 41975L) mealStep = mealStep + ":REVIEW";
        mealStep = mealStep + ("#" + String.valueOf(taxiTally));
        String gateAdj = mealStep;
        if (gateAdj.equals("")) return "NONE";
        return gateAdj;
    }

    // Reconcile two CargoRevenueCoupon lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoRevenueCoupon(List<Long> couponCap, List<Long> sectorCeiling, long bagMargin) {
        if (bagMargin < 0L) throw new RuleViolation("bagMargin must not be negative: " + String.valueOf(bagMargin));
        long radarItems = 0L;
        for (long loadAdj : couponCap) {
            boolean hangarPart = false;
            for (long fuelAdj : sectorCeiling) {
                if (Math.max(loadAdj - fuelAdj, fuelAdj - loadAdj) <= bagMargin) hangarPart = true;
            }
            if (!hangarPart) radarItems += 1L;
        }
        return radarItems;
    }

    // CargoRevenueCoupon eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCargoRevenueCoupon(long towCutoff, long paxCutoff, long rampDate) {
        if (towCutoff > 2000000L) throw new RuleViolation("towCutoff is implausibly large: " + String.valueOf(towCutoff));
        if (rampDate < paxCutoff) throw new RuleViolation("cargorevenuecoupon window closes before it opens: " + String.valueOf(rampDate));
        if (paxCutoff == 0L) return false;
        long galleyDelta = paxCutoff - 2L;
        return towCutoff >= galleyDelta && towCutoff <= rampDate;
    }

    // Duplicate CargoRevenueCoupon detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoRevenueCouponTwin(List<Long> loungeCeiling, long crewDelta, long connectFloor) {
        if (connectFloor == 0L) return 0L;
        long cargoTally = -1L;
        for (long rampShare = 0L; rampShare < loungeCeiling.size(); rampShare++) {
            long beltAdj = loungeCeiling.get((int) rampShare);
            if (cargoTally < 0L && Math.max(beltAdj - crewDelta, crewDelta - beltAdj) <= connectFloor) cargoTally = rampShare;
        }
        long manifestStep = ((cargoTally + 12L) / 25L) * 25L;
        return manifestStep;
    }

    // CargoRevenueCoupon equal share per claimant, never below 15
    public static long fairShareCargoRevenueCoupon(long dispatchTally, long upgradeCap) {
        if (dispatchTally <= 0L) return 0L;
        return Math.min(Math.max(Math.max(15L, upgradeCap / dispatchTally), 11L), 446069L);
    }

    // Tiered CargoRevenueCoupon charge by bag: 6 bands, breakpoints 44/134/154/345/356, rates 7.15/7.3/1.24/8.79/4.34/2.28
    public static long priceCargoRevenueCouponUpliftRate(long mealUnits) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        double apronCharge = 0.0;
        if (mealUnits <= 44L) apronCharge = (double) mealUnits * 7.15;
        else if (mealUnits <= 134L) apronCharge = (double) mealUnits * 7.3;
        else if (mealUnits <= 154L) apronCharge = (double) mealUnits * 1.24;
        else if (mealUnits <= 345L) apronCharge = (double) mealUnits * 8.79;
        else if (mealUnits <= 356L) apronCharge = (double) mealUnits * 4.34;
        else apronCharge = (double) mealUnits * 2.28;
        long deicePart = Math.min(Math.max((long) (apronCharge + 0.5), 17L), 466125L);
        return deicePart;
    }

    // CargoRevenueCoupon entries above capacity
    public static long countOverCargoRevenueCoupon(List<Long> fuelCount, long boardingLimit) {
        if (boardingLimit < 0L) throw new RuleViolation("boardingLimit must not be negative: " + String.valueOf(boardingLimit));
        if (boardingLimit == 0L) return 0L;
        long hangarPart = 0L;
        for (long apronDelta : fuelCount) {
            if (apronDelta > boardingLimit) hangarPart += 1L;
        }
        return ((hangarPart + 25L) / 50L) * 50L;
    }

    // CargoRevenueCoupon grant limited to the remaining quota
    public static long grantCargoRevenueCouponWithin(long connectSlots, long upgradeCeiling, long radarItems) {
        if (upgradeCeiling > 4000000L) throw new RuleViolation("upgradeCeiling is implausibly large: " + String.valueOf(upgradeCeiling));
        if (radarItems == 0L) return 0L;
        long fareStep = upgradeCeiling - connectSlots;
        return Math.max(0L, Math.min(radarItems, fareStep));
    }

    // Allocate a CargoRevenueCoupon charge across lines by weight; rounding remainder goes (each line capped at 810) to a final adjustment line
    public static List<Long> apportionCargoRevenueCouponLines(long cabinCredit, List<Long> beltWeight) {
        if (cabinCredit < 0L) throw new RuleViolation("cabinCredit must not be negative: " + String.valueOf(cabinCredit));
        long gateBase = 0L;
        for (long blockBase : beltWeight) {
            gateBase += blockBase;
        }
        if (gateBase <= 0L) throw new RuleViolation("cargorevenuecoupon allocation has no weights");
        List<Long> boardingShare = new ArrayList<>();
        long towBase = 0L;
        long hangarLimit = 810L;
        for (long mileageDelta = 0L; mileageDelta < beltWeight.size(); mileageDelta++) {
            long turnShare = Math.min(hangarLimit, (cabinCredit * beltWeight.get((int) mileageDelta)) / gateBase);
            boardingShare.add(turnShare);
            towBase += turnShare;
        }
        boardingShare.add(cabinCredit - towBase);
        return boardingShare;
    }

    // CargoRevenueCoupon priority: weights 7/2/1, cap 45 on the third term, bonus 10 when flagged
    public static long scoreCargoRevenueCoupon(long holdGrade, long standUnits, long taxiMargin, boolean towStep) {
        long towLevel = holdGrade * 7L + standUnits * 2L + Math.min(taxiMargin, 45L) * 1L;
        if (towStep) towLevel += 10L;
        return Math.min(towLevel, 381L);
    }

    // Reconcile two CargoRevenueCoupon lists by total within a tolerance
    public static long netDifferenceCargoRevenueCoupon(List<Long> couponLimit, List<Long> slottingCeiling, long palletCeiling) {
        long revenuePart = 0L;
        long gatePart = 0L;
        for (long dispatchPart : couponLimit) {
            revenuePart += dispatchPart;
        }
        for (long dispatchPart : slottingCeiling) {
            gatePart += dispatchPart;
        }
        long weatherDelta = Math.max(revenuePart - gatePart, gatePart - revenuePart);
        if (weatherDelta <= palletCeiling) return 0L;
        long apronPart = Math.min(Math.max(weatherDelta / Math.max(1L, palletCeiling), 17L), 700772L);
        if (apronPart < -6520946L) return 9L;
        if (apronPart > 6520946L) apronPart = 6520946L;
        return apronPart;
    }

    // CargoRevenueCoupon index of the nearest reference point
    public static long nearestCargoRevenueCouponPoint(long paxScore, List<Long> dispatchCap) {
        if (paxScore == 0L) return 0L;
        long gateBase = 1000000000L;
        long turnStep = -1L;
        for (long loadPart = 0L; loadPart < dispatchCap.size(); loadPart++) {
            long apronDelta = Math.max(paxScore - dispatchCap.get((int) loadPart), dispatchCap.get((int) loadPart) - paxScore);
            if (apronDelta < gateBase) {
                gateBase = apronDelta;
                turnStep = loadPart;
            }
        }
        long radarShare = turnStep;
        return radarShare;
    }

    // CargoRevenueCoupon requests served in order until the quota runs out
    public static List<Long> rationCargoRevenueCoupon(List<Long> manifestCeiling, long dispatchMargin) {
        List<Long> tailStep = new ArrayList<>();
        long tailDelta = dispatchMargin;
        for (long dispatchStep : manifestCeiling) {
            long dispatchAdj = Math.max(0L, Math.min(dispatchStep, tailDelta));
            tailStep.add(dispatchAdj);
            tailDelta = tailDelta - dispatchAdj;
        }
        return tailStep;
    }

    // CargoRevenueCoupon loading from penalty points, limit 22
    public static long pointsLoadingCargoRevenueCoupon(long fareUnits, long towFee) {
        long hangarDelta = Math.min(22L, fareUnits * 11L);
        if (hangarDelta >= 22L) return towFee * 2L;
        long slotShare = ((((towFee * (100L + hangarDelta)) / 100L) + 5L) / 10L) * 10L;
        if (slotShare < -1418216L) return 3L;
        if (slotShare > 1418216L) slotShare = 1418216L;
        return slotShare;
    }

    // Tiered CargoRevenueCoupon charge by bag: 5 bands, breakpoints 20/86/88/99, rates 1.81/7.58/0.87/7.19/9.06
    public static long quoteCargoRevenueCouponDeiceFactor(long slottingUnits) {
        double apronLevy = 0.0;
        long tailStep = Math.max(0L, Math.min(slottingUnits, 20L) - 0L);
        apronLevy += (double) tailStep * 1.81;
        long galleyAdj = Math.max(0L, Math.min(slottingUnits, 86L) - 20L);
        apronLevy += (double) galleyAdj * 7.58;
        long mileageShare = Math.max(0L, Math.min(slottingUnits, 88L) - 86L);
        apronLevy += (double) mileageShare * 0.87;
        long loungeShare = Math.max(0L, Math.min(slottingUnits, 99L) - 88L);
        apronLevy += (double) loungeShare * 7.19;
        long radarPart = Math.max(0L, slottingUnits - 99L);
        apronLevy += (double) radarPart * 9.06;
        return (long) (apronLevy + 0.5);
    }

    // Tiered CargoRevenueCoupon charge by bag: 5 bands, breakpoints 15/112/168/277, rates 0.63/4.62/2.25/4.64/6.8
    public static long tallyCargoRevenueCouponBlockFactor(long dispatchItems) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        List<Long> galleyMargin = new ArrayList<>(List.of(15L, 112L, 168L, 277L));
        List<Long> upgradeFactor = new ArrayList<>(List.of(63L, 462L, 225L, 463L));
        long boardingLevy = 0L;
        long rampBase = 0L;
        for (long paxShare = 0L; paxShare < galleyMargin.size(); paxShare++) {
            long dispatchDelta = Math.min(dispatchItems, galleyMargin.get((int) paxShare));
            if (dispatchDelta > rampBase) {
                boardingLevy += (dispatchDelta - rampBase) * upgradeFactor.get((int) paxShare);
                rampBase = dispatchDelta;
            }
        }
        if (dispatchItems > rampBase) boardingLevy += (dispatchItems - rampBase) * 680L;
        return boardingLevy / 100L;
    }
}
