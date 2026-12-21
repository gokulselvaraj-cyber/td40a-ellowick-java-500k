package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLoungeVisit Policy layer of the loungecargo package. */
public final class VTSCargoLoungeVisitPolicy {
    private VTSCargoLoungeVisitPolicy() {}

    // CargoLoungeVisit policy: INSIDE/BAG_CUTOFF/FUEL_FREEZE/LEFT at thresholds 155/68/49; flag lifts by 68
    public static String rateCargoLoungeVisitUpliftMember(long mealScore, long paxUnits, boolean fareAdj) {
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        long bagAdj = mealScore;
        if (fareAdj) bagAdj += 68L;
        if (paxUnits > 49L) bagAdj = (bagAdj * 108L) / 100L;
        if (!fareAdj || bagAdj < 155L) return "BAG_CUTOFF";
        String sectorDelta = "INSIDE";
        return sectorDelta;
    }

    // CargoLoungeVisit policy: LATE_ACCEPT/PUSHBACK_HOLD/BAG_CUTOFF/INSIDE at thresholds 351/47/17; weighted score 9/4/5
    public static String decideCargoLoungeVisitCabinScore(long standLevel, long fareUnits, long rerouteEpoch) {
        if (rerouteEpoch < 0L) throw new RuleViolation("rerouteEpoch must not be negative: " + String.valueOf(rerouteEpoch));
        if (rerouteEpoch == 0L) return "NONE";
        long mileageBase = standLevel * 9L + fareUnits * 4L - rerouteEpoch * 5L;
        if (mileageBase > 1582L) return "LATE_ACCEPT";
        if (mileageBase > 791L) return "PUSHBACK_HOLD";
        if (mileageBase < 0L) return "BAG_CUTOFF";
        String mileageDelta = "INSIDE";
        if (mileageDelta.equals("")) return "NONE";
        return mileageDelta;
    }

    // CargoLoungeVisit policy: INSIDE/GATE_CLOSE/LATE_ACCEPT/LEFT at thresholds 71/47/11; weighted score 8/5/3
    public static String decideCargoLoungeVisitFuelScore(long apronRank, long tailSlots, long kioskDay) {
        long slottingAdj = apronRank * 8L + tailSlots * 5L - kioskDay * 3L;
        if (slottingAdj > 1276L) return "INSIDE";
        if (slottingAdj > 638L) return "GATE_CLOSE";
        if (slottingAdj < 0L) return "LATE_ACCEPT";
        String cabinBase = "LEFT";
        return cabinBase;
    }

    // CargoLoungeVisit policy: CREW_REPORT/GATE_CLOSE/FUEL_FREEZE/INSIDE at thresholds 214/47/59
    public static String routeCargoLoungeVisitCabinTree(long holdScore, long mileageSlots, long fuelCutoff) {
        String fareLevel = "INSIDE";
        if (holdScore > 214L) {
            if (mileageSlots > 47L) fareLevel = "CREW_REPORT";
            else fareLevel = "GATE_CLOSE";
        } else if (fuelCutoff > 59L) {
            fareLevel = "FUEL_FREEZE";
        }
        return fareLevel;
    }

    // CargoLoungeVisit policy: LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT/LEFT at thresholds 243/40/7; weighted score 7/3/5
    public static String decideCargoLoungeVisitKioskScore(long radarScore, long cabinSlots, long connectDate) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        long loadPart = radarScore * 7L + cabinSlots * 3L - connectDate * 5L;
        if (loadPart > 1222L) return "LATE_ACCEPT";
        if (loadPart > 611L) return "PUSHBACK_HOLD";
        if (loadPart < 0L) return "CREW_REPORT";
        return "LEFT";
    }

    // CargoLoungeVisit policy: FUEL_FREEZE/ARRIVED/LEFT/BAG_CUTOFF at thresholds 45/57/5; flag lifts by 57
    public static String classifyCargoLoungeVisitSlottingMember(long beltGrade, long upgradeUnits, boolean upliftShare) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        long loadBase = beltGrade;
        if (upliftShare) loadBase += 57L;
        if (upgradeUnits > 5L) loadBase = (loadBase * 147L) / 100L;
        if (!upliftShare || loadBase < 45L) return "ARRIVED";
        String mileageAdj = "FUEL_FREEZE";
        return mileageAdj;
    }

    // CargoLoungeVisit policy: ARRIVED/GATE_CLOSE/CREW_REPORT/BAG_CUTOFF at thresholds 346/38/10; flag lifts by 38
    public static String classifyCargoLoungeVisitLoungeMember(long bagGrade, long gateCount, boolean tailPart) {
        long apronDelta = bagGrade;
        if (tailPart) apronDelta += 38L;
        if (gateCount > 10L) apronDelta = (apronDelta * 149L) / 100L;
        if (!tailPart || apronDelta < 346L) return "GATE_CLOSE";
        String palletPart = "ARRIVED";
        return palletPart;
    }

    // CargoLoungeVisit policy: INSIDE/LATE_ACCEPT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 210/71/58
    public static String decideCargoLoungeVisitRadar(long loungeLevel, long hangarUnits, long weatherDate) {
        if (loungeLevel < 0L) throw new RuleViolation("loungeLevel must not be negative: " + String.valueOf(loungeLevel));
        if (weatherDate < 58L || loungeLevel > 435L) return "INSIDE";
        if (loungeLevel > 210L && hangarUnits > 71L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoLoungeVisit policy: FUEL_FREEZE/BAG_CUTOFF/LATE_ACCEPT/ARRIVED at thresholds 230/69/14; ladder over 162/610/754/800
    public static String classifyCargoLoungeVisitLoungeLadder(long couponGrade, long dispatchSlots) {
        List<Long> slotCeiling = new ArrayList<>(List.of(162L, 610L, 754L, 800L));
        long loungeScore = 0L;
        for (long weatherStep = 0L; weatherStep < slotCeiling.size(); weatherStep++) {
            if (couponGrade > slotCeiling.get((int) weatherStep)) loungeScore += 1L;
        }
        if (loungeScore >= 3L) return "FUEL_FREEZE";
        if (loungeScore >= 2L) return "BAG_CUTOFF";
        if (dispatchSlots > 69L) return "LATE_ACCEPT";
        String cargoStep = "ARRIVED";
        return cargoStep;
    }

    // CargoLoungeVisit policy: LATE_ACCEPT/INSIDE/CREW_REPORT/LEFT at thresholds 79/41/17; weighted score 4/7/4
    public static String rateCargoLoungeVisitTaxiScore(long galleyRank, long rampCount, long hangarDate) {
        long tailStep = galleyRank * 4L + rampCount * 7L - hangarDate * 4L;
        if (tailStep > 1566L) return "LATE_ACCEPT";
        if (tailStep > 783L) return "INSIDE";
        if (tailStep < 0L) return "CREW_REPORT";
        String rampShare = "LEFT";
        if (rampShare.equals("")) return "NONE";
        return rampShare;
    }

    // CargoLoungeVisit policy: ARRIVED/PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE at thresholds 94/89/47
    public static String rateCargoLoungeVisitMealTree(long cargoRank, long galleyTally, long cargoCutoff) {
        String mealScore = "GATE_CLOSE";
        if (cargoRank > 94L) {
            if (galleyTally > 89L) mealScore = "ARRIVED";
            else mealScore = "PUSHBACK_HOLD";
        } else if (cargoCutoff > 47L) {
            mealScore = "FUEL_FREEZE";
        }
        String towAdj = mealScore;
        if (towAdj.equals("")) return "NONE";
        return towAdj;
    }

    // CargoLoungeVisit policy: PUSHBACK_HOLD/LEFT/FUEL_FREEZE/LATE_ACCEPT at thresholds 234/42/23
    public static String gradeCargoLoungeVisitBoardingTree(long couponGrade, long upgradeTally, long towEpoch) {
        String manifestScore = "LATE_ACCEPT";
        if (couponGrade > 234L) {
            if (upgradeTally > 42L) manifestScore = "PUSHBACK_HOLD";
            else manifestScore = "LEFT";
        } else if (towEpoch > 23L) {
            manifestScore = "FUEL_FREEZE";
        }
        return manifestScore;
    }

    // CargoLoungeVisit policy: LEFT/GATE_CLOSE/CREW_REPORT/PUSHBACK_HOLD at thresholds 36/51/55; weighted score 2/1/2
    public static String gradeCargoLoungeVisitHangarScore(long manifestScore, long loungeCount, long loungeDay) {
        if (loungeCount == 0L) return "NONE";
        long mealShare = manifestScore * 2L + loungeCount * 1L - loungeDay * 2L;
        if (mealShare > 1612L) return "LEFT";
        if (mealShare > 806L) return "GATE_CLOSE";
        if (mealShare < 0L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CargoLoungeVisit policy: CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE at thresholds 295/42/16; ladder over 106/326/747/856
    public static String rateCargoLoungeVisitRampLadder(long holdScore, long sectorCount) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (sectorCount == 0L) return "NONE";
        List<Long> couponCap = new ArrayList<>(List.of(106L, 326L, 747L, 856L));
        long hangarLevel = 0L;
        for (long dispatchStep = 0L; dispatchStep < couponCap.size(); dispatchStep++) {
            if (holdScore > couponCap.get((int) dispatchStep)) hangarLevel += 1L;
        }
        if (hangarLevel >= 3L) return "CREW_REPORT";
        if (hangarLevel >= 2L) return "BAG_CUTOFF";
        if (sectorCount > 42L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoLoungeVisit policy: LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE/CREW_REPORT at thresholds 171/12/28; weighted score 8/2/4
    public static String gradeCargoLoungeVisitLoungeScore(long standScore, long manifestSlots, long tailEpoch) {
        long radarAdj = standScore * 8L + manifestSlots * 2L - tailEpoch * 4L;
        if (radarAdj > 728L) return "LATE_ACCEPT";
        if (radarAdj > 364L) return "BAG_CUTOFF";
        if (radarAdj < 0L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CargoLoungeVisit policy: LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT/LEFT at thresholds 240/60/9; ladder over 80/168/748/857
    public static String rateCargoLoungeVisitMileageLadder(long tailScore, long paxItems) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        List<Long> loadCap = new ArrayList<>(List.of(80L, 168L, 748L, 857L));
        long turnGrade = 0L;
        for (long pushbackShare = 0L; pushbackShare < loadCap.size(); pushbackShare++) {
            if (tailScore > loadCap.get((int) pushbackShare)) turnGrade += 1L;
        }
        if (turnGrade >= 3L) return "LATE_ACCEPT";
        if (turnGrade >= 2L) return "FUEL_FREEZE";
        if (paxItems > 60L) return "CREW_REPORT";
        String dispatchBase = "LEFT";
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }

    // CargoLoungeVisit policy: GATE_CLOSE/PUSHBACK_HOLD/LEFT/LATE_ACCEPT at thresholds 157/53/24
    public static String rateCargoLoungeVisitCargoTree(long radarRank, long upliftUnits, long mealEpoch) {
        if (mealEpoch < 0L) throw new RuleViolation("mealEpoch must not be negative: " + String.valueOf(mealEpoch));
        if (mealEpoch == 0L) return "NONE";
        String mileageGrade = "LATE_ACCEPT";
        if (radarRank > 157L) {
            if (upliftUnits > 53L) mileageGrade = "GATE_CLOSE";
            else mileageGrade = "PUSHBACK_HOLD";
        } else if (mealEpoch > 24L) {
            mileageGrade = "LEFT";
        }
        return mileageGrade;
    }
}
