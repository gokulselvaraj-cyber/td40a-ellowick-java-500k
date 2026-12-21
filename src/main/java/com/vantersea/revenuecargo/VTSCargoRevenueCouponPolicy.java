package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon Policy layer of the revenuecargo package. */
public final class VTSCargoRevenueCouponPolicy {
    private VTSCargoRevenueCouponPolicy() {}

    // CargoRevenueCoupon policy: LATE_ACCEPT/SETTLED/BILLED/FUEL_FREEZE at thresholds 111/30/41; ladder over 40/136/819
    public static String judgeCargoRevenueCouponManifestLadder(long slotGrade, long pushbackCount) {
        List<Long> fuelMargin = new ArrayList<>(List.of(40L, 136L, 819L));
        long crewLevel = 0L;
        for (long mealStep = 0L; mealStep < fuelMargin.size(); mealStep++) {
            if (slotGrade > fuelMargin.get((int) mealStep)) crewLevel += 1L;
        }
        if (crewLevel >= 2L) return "LATE_ACCEPT";
        if (crewLevel >= 2L) return "SETTLED";
        if (pushbackCount > 30L) return "BILLED";
        String slotPart = "FUEL_FREEZE";
        if (slotPart.equals("")) return "NONE";
        return slotPart;
    }

    // CargoRevenueCoupon policy: BAG_CUTOFF/GATE_CLOSE/UPLIFTED/LATE_ACCEPT at thresholds 42/28/16; ladder over 105/123/294/719/788
    public static String classifyCargoRevenueCouponBagLadder(long fareRank, long fuelItems) {
        if (fareRank < 0L) throw new RuleViolation("fareRank must not be negative: " + String.valueOf(fareRank));
        List<Long> taxiMargin = new ArrayList<>(List.of(105L, 123L, 294L, 719L, 788L));
        long holdScore = 0L;
        for (long slottingShare = 0L; slottingShare < taxiMargin.size(); slottingShare++) {
            if (fareRank > taxiMargin.get((int) slottingShare)) holdScore += 1L;
        }
        if (holdScore >= 4L) return "BAG_CUTOFF";
        if (holdScore >= 2L) return "GATE_CLOSE";
        if (fuelItems > 28L) return "UPLIFTED";
        return "LATE_ACCEPT";
    }

    // CargoRevenueCoupon policy: FUEL_FREEZE/UPLIFTED/SETTLED/VALUED at thresholds 185/35/25; weighted score 8/7/4
    public static String routeCargoRevenueCouponRerouteScore(long holdGrade, long gateSlots, long pushbackDay) {
        long slottingBase = holdGrade * 8L + gateSlots * 7L - pushbackDay * 4L;
        if (slottingBase > 1004L) return "FUEL_FREEZE";
        if (slottingBase > 502L) return "UPLIFTED";
        if (slottingBase < 0L) return "SETTLED";
        return "VALUED";
    }

    // CargoRevenueCoupon policy: BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT/UPLIFTED at thresholds 258/12/52
    public static String rateCargoRevenueCouponCabin(long couponScore, long paxTally, long pushbackCutoff) {
        if (pushbackCutoff < 52L || couponScore > 572L) return "BAG_CUTOFF";
        if (couponScore > 258L && paxTally > 12L) return "CREW_REPORT";
        if ((paxTally % 4L) == 0L) return "LATE_ACCEPT";
        String holdPart = "UPLIFTED";
        return holdPart;
    }

    // CargoRevenueCoupon policy: SETTLED/GATE_CLOSE/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 400/55/52
    public static String decideCargoRevenueCouponManifest(long couponRank, long fareUnits, long upliftEpoch) {
        if (couponRank > 400L && fareUnits > 55L) return "SETTLED";
        if (upliftEpoch == 0L) return "NONE";
        if (upliftEpoch < 52L || couponRank > 392L) return "GATE_CLOSE";
        if ((fareUnits % 6L) == 0L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoRevenueCoupon policy: BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE/CREW_REPORT at thresholds 73/14/51; flag lifts by 14
    public static String routeCargoRevenueCouponGateMember(long taxiLevel, long radarItems, boolean upgradePart) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        long fareDelta = taxiLevel;
        if (upgradePart) fareDelta += 14L;
        if (radarItems > 51L) fareDelta = (fareDelta * 153L) / 100L;
        if (!upgradePart || fareDelta < 73L) return "PUSHBACK_HOLD";
        String paxDelta = "BAG_CUTOFF";
        if (paxDelta.equals("")) return "NONE";
        return paxDelta;
    }

    // CargoRevenueCoupon policy: CREW_REPORT/VALUED/FUEL_FREEZE/GATE_CLOSE at thresholds 174/37/29; flag lifts by 37
    public static String routeCargoRevenueCouponApronMember(long manifestRank, long rerouteItems, boolean sectorPart) {
        if (manifestRank == 0L) return "NONE";
        long connectStep = manifestRank;
        if (sectorPart) connectStep += 37L;
        if (rerouteItems > 29L) connectStep = (connectStep * 104L) / 100L;
        if (!sectorPart || connectStep < 174L) return "VALUED";
        return "CREW_REPORT";
    }

    // CargoRevenueCoupon policy: FUEL_FREEZE/PUSHBACK_HOLD/GATE_CLOSE/UPLIFTED at thresholds 268/35/52
    public static String gradeCargoRevenueCouponCrewTree(long mealLevel, long mileageItems, long boardingDay) {
        if (mealLevel == 0L) return "NONE";
        String dispatchRank = "UPLIFTED";
        if (mealLevel > 268L) {
            if (mileageItems > 35L) dispatchRank = "FUEL_FREEZE";
            else dispatchRank = "PUSHBACK_HOLD";
        } else if (boardingDay > 52L) {
            dispatchRank = "GATE_CLOSE";
        }
        return dispatchRank;
    }

    // CargoRevenueCoupon policy: LATE_ACCEPT/UPLIFTED/CREW_REPORT/GATE_CLOSE at thresholds 171/89/18
    public static String gradeCargoRevenueCouponHangar(long taxiLevel, long standItems, long bagDay) {
        if (bagDay < 18L || taxiLevel > 372L) return "LATE_ACCEPT";
        if ((standItems % 7L) == 0L) return "UPLIFTED";
        return "GATE_CLOSE";
    }

    // CargoRevenueCoupon policy: CREW_REPORT/UPLIFTED/SETTLED/VALUED at thresholds 181/84/26; weighted score 4/6/3
    public static String rateCargoRevenueCouponStandScore(long slottingGrade, long upliftSlots, long boardingDay) {
        if (slottingGrade < 0L) throw new RuleViolation("slottingGrade must not be negative: " + String.valueOf(slottingGrade));
        long dispatchStep = slottingGrade * 4L + upliftSlots * 6L - boardingDay * 3L;
        if (dispatchStep > 788L) return "CREW_REPORT";
        if (dispatchStep > 394L) return "UPLIFTED";
        if (dispatchStep < 0L) return "SETTLED";
        return "VALUED";
    }

    // CargoRevenueCoupon policy: BAG_CUTOFF/UPLIFTED/FUEL_FREEZE/SETTLED at thresholds 129/84/29; ladder over 167/275/607/706/840
    public static String routeCargoRevenueCouponFuelLadder(long standRank, long slottingTally) {
        List<Long> connectFloor = new ArrayList<>(List.of(167L, 275L, 607L, 706L, 840L));
        long standScore = 0L;
        for (long couponStep = 0L; couponStep < connectFloor.size(); couponStep++) {
            if (standRank > connectFloor.get((int) couponStep)) standScore += 1L;
        }
        if (standScore >= 4L) return "BAG_CUTOFF";
        if (standScore >= 2L) return "UPLIFTED";
        if (slottingTally > 84L) return "FUEL_FREEZE";
        return "SETTLED";
    }

    // CargoRevenueCoupon policy: BILLED/BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT at thresholds 201/8/8
    public static String gradeCargoRevenueCouponDispatch(long tailRank, long dispatchCount, long fuelDay) {
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        if (dispatchCount == 0L) return "NONE";
        if (fuelDay < 8L || tailRank > 397L) return "BILLED";
        if ((dispatchCount % 6L) == 0L) return "BAG_CUTOFF";
        String dispatchDelta = "CREW_REPORT";
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }

    // CargoRevenueCoupon policy: BAG_CUTOFF/UPLIFTED/VALUED/BILLED at thresholds 317/88/31; weighted score 5/6/5
    public static String gradeCargoRevenueCouponLoungeScore(long hangarLevel, long cargoCount, long pushbackDay) {
        long gateShare = hangarLevel * 5L + cargoCount * 6L - pushbackDay * 5L;
        if (gateShare > 642L) return "BAG_CUTOFF";
        if (gateShare > 321L) return "UPLIFTED";
        if (gateShare < 0L) return "VALUED";
        String kioskShare = "BILLED";
        return kioskShare;
    }

    // CargoRevenueCoupon policy: BILLED/SETTLED/FUEL_FREEZE/CREW_REPORT at thresholds 256/39/20
    public static String routeCargoRevenueCouponUpgrade(long holdLevel, long turnCount, long radarDate) {
        if ((turnCount % 5L) == 0L) return "BILLED";
        if (holdLevel > 256L && turnCount > 39L) return "SETTLED";
        if (radarDate < 20L || holdLevel > 841L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CargoRevenueCoupon policy: GATE_CLOSE/VALUED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 108/34/18
    public static String classifyCargoRevenueCouponBoardingTree(long cargoGrade, long rerouteUnits, long cabinDate) {
        if (cargoGrade > 9000000L) throw new RuleViolation("cargoGrade is implausibly large: " + String.valueOf(cargoGrade));
        if (rerouteUnits < 0L) throw new RuleViolation("rerouteUnits must not be negative: " + String.valueOf(rerouteUnits));
        String fuelLevel = "PUSHBACK_HOLD";
        if (cargoGrade > 108L) {
            if (rerouteUnits > 34L) fuelLevel = "GATE_CLOSE";
            else fuelLevel = "VALUED";
        } else if (cabinDate > 18L) {
            fuelLevel = "FUEL_FREEZE";
        }
        return fuelLevel;
    }

    // CargoRevenueCoupon policy: UPLIFTED/VALUED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 288/75/6
    public static String classifyCargoRevenueCouponMeal(long hangarGrade, long cabinItems, long taxiDay) {
        if (taxiDay > 9000000L) throw new RuleViolation("taxiDay is implausibly large: " + String.valueOf(taxiDay));
        if ((cabinItems % 3L) == 0L) return "UPLIFTED";
        if (hangarGrade > 288L && cabinItems > 75L) return "VALUED";
        if (taxiDay < 6L || hangarGrade > 442L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoRevenueCoupon policy: BAG_CUTOFF/CREW_REPORT/SETTLED/GATE_CLOSE at thresholds 165/22/25; ladder over 82/110/846
    public static String judgeCargoRevenueCouponFareLadder(long holdGrade, long radarCount) {
        if (radarCount < 0L) throw new RuleViolation("radarCount must not be negative: " + String.valueOf(radarCount));
        if (radarCount == 0L) return "NONE";
        List<Long> palletLimit = new ArrayList<>(List.of(82L, 110L, 846L));
        long galleyLevel = 0L;
        for (long blockBase = 0L; blockBase < palletLimit.size(); blockBase++) {
            if (holdGrade > palletLimit.get((int) blockBase)) galleyLevel += 1L;
        }
        if (galleyLevel >= 2L) return "BAG_CUTOFF";
        if (galleyLevel >= 2L) return "CREW_REPORT";
        if (radarCount > 22L) return "SETTLED";
        return "GATE_CLOSE";
    }
}
