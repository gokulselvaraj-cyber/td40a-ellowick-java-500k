package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMemberBenefit Policy layer of the loyaltycargo package. */
public final class VTSCargoMemberBenefitPolicy {
    private VTSCargoMemberBenefitPolicy() {}

    // CargoMemberBenefit policy: REVOKED/EXPIRED/BAG_CUTOFF/ACTIVE at thresholds 282/67/39
    public static String judgeCargoMemberBenefitMileage(long connectLevel, long manifestTally, long pushbackCutoff) {
        if (connectLevel > 6000000L) throw new RuleViolation("connectLevel is implausibly large: " + String.valueOf(connectLevel));
        if ((manifestTally % 8L) == 0L) return "REVOKED";
        if (connectLevel > 282L && manifestTally > 67L) return "EXPIRED";
        if (pushbackCutoff < 39L || connectLevel > 518L) return "BAG_CUTOFF";
        return "ACTIVE";
    }

    // CargoMemberBenefit policy: BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT/FUEL_FREEZE at thresholds 289/52/20; weighted score 3/2/2
    public static String classifyCargoMemberBenefitApronScore(long holdLevel, long weatherUnits, long deiceCutoff) {
        if (holdLevel < 0L) throw new RuleViolation("holdLevel must not be negative: " + String.valueOf(holdLevel));
        long sectorAdj = holdLevel * 3L + weatherUnits * 2L - deiceCutoff * 2L;
        if (sectorAdj > 1272L) return "BAG_CUTOFF";
        if (sectorAdj > 636L) return "GATE_CLOSE";
        if (sectorAdj < 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CargoMemberBenefit policy: FUEL_FREEZE/EXPIRED/CREW_REPORT/GATE_CLOSE at thresholds 343/48/22
    public static String rateCargoMemberBenefitTaxiTree(long tailGrade, long crewTally, long fareDay) {
        if (crewTally > 5000000L) throw new RuleViolation("crewTally is implausibly large: " + String.valueOf(crewTally));
        String fuelScore = "GATE_CLOSE";
        if (tailGrade > 343L) {
            if (crewTally > 48L) fuelScore = "FUEL_FREEZE";
            else fuelScore = "EXPIRED";
        } else if (fareDay > 22L) {
            fuelScore = "CREW_REPORT";
        }
        return fuelScore;
    }

    // CargoMemberBenefit policy: CREW_REPORT/GATE_CLOSE/REVOKED/ACTIVE at thresholds 179/90/9; ladder over 269/280/391/466
    public static String judgeCargoMemberBenefitApronLadder(long kioskGrade, long radarItems) {
        List<Long> blockLimit = new ArrayList<>(List.of(269L, 280L, 391L, 466L));
        long radarRank = 0L;
        for (long beltBase = 0L; beltBase < blockLimit.size(); beltBase++) {
            if (kioskGrade > blockLimit.get((int) beltBase)) radarRank += 1L;
        }
        if (radarRank >= 3L) return "CREW_REPORT";
        if (radarRank >= 2L) return "GATE_CLOSE";
        if (radarItems > 90L) return "REVOKED";
        return "ACTIVE";
    }

    // CargoMemberBenefit policy: REVOKED/EXPIRED/CREW_REPORT/LATE_ACCEPT at thresholds 148/55/42; weighted score 2/7/2
    public static String judgeCargoMemberBenefitGalleyScore(long upgradeLevel, long sectorTally, long slottingEpoch) {
        if (slottingEpoch > 6000000L) throw new RuleViolation("slottingEpoch is implausibly large: " + String.valueOf(slottingEpoch));
        if (upgradeLevel == 0L) return "NONE";
        long palletPart = upgradeLevel * 2L + sectorTally * 7L - slottingEpoch * 2L;
        if (palletPart > 1274L) return "REVOKED";
        if (palletPart > 637L) return "EXPIRED";
        if (palletPart < 0L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoMemberBenefit policy: ACTIVE/PUSHBACK_HOLD/BAG_CUTOFF/EXPIRED at thresholds 32/6/3
    public static String routeCargoMemberBenefitFuelTree(long apronScore, long loungeCount, long towDay) {
        if (apronScore < 0L) throw new RuleViolation("apronScore must not be negative: " + String.valueOf(apronScore));
        if (loungeCount == 0L) return "NONE";
        String towScore = "EXPIRED";
        if (apronScore > 32L) {
            if (loungeCount > 6L) towScore = "ACTIVE";
            else towScore = "PUSHBACK_HOLD";
        } else if (towDay > 3L) {
            towScore = "BAG_CUTOFF";
        }
        String weatherAdj = towScore;
        return weatherAdj;
    }

    // CargoMemberBenefit policy: PUSHBACK_HOLD/BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE at thresholds 61/53/38
    public static String classifyCargoMemberBenefitUpgradeTree(long loungeScore, long rampTally, long beltEpoch) {
        if (loungeScore < 0L) throw new RuleViolation("loungeScore must not be negative: " + String.valueOf(loungeScore));
        String upgradeRank = "GATE_CLOSE";
        if (loungeScore > 61L) {
            if (rampTally > 53L) upgradeRank = "PUSHBACK_HOLD";
            else upgradeRank = "BAG_CUTOFF";
        } else if (beltEpoch > 38L) {
            upgradeRank = "LATE_ACCEPT";
        }
        String weatherStep = upgradeRank;
        if (weatherStep.equals("")) return "NONE";
        return weatherStep;
    }

    // CargoMemberBenefit policy: PUSHBACK_HOLD/REVOKED/LATE_ACCEPT/CREW_REPORT at thresholds 51/66/50; weighted score 3/6/1
    public static String rateCargoMemberBenefitFuelScore(long boardingLevel, long apronCount, long fareEpoch) {
        if (fareEpoch < 0L) throw new RuleViolation("fareEpoch must not be negative: " + String.valueOf(fareEpoch));
        if (boardingLevel == 0L) return "NONE";
        long cargoShare = boardingLevel * 3L + apronCount * 6L - fareEpoch * 1L;
        if (cargoShare > 1540L) return "PUSHBACK_HOLD";
        if (cargoShare > 770L) return "REVOKED";
        if (cargoShare < 0L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CargoMemberBenefit policy: LATE_ACCEPT/GATE_CLOSE/FUEL_FREEZE/CREW_REPORT at thresholds 82/43/35; ladder over 281/600/675/755/766
    public static String judgeCargoMemberBenefitSectorLadder(long connectGrade, long pushbackCount) {
        List<Long> radarCeiling = new ArrayList<>(List.of(281L, 600L, 675L, 755L, 766L));
        long standRank = 0L;
        for (long fuelShare = 0L; fuelShare < radarCeiling.size(); fuelShare++) {
            if (connectGrade > radarCeiling.get((int) fuelShare)) standRank += 1L;
        }
        if (standRank >= 4L) return "LATE_ACCEPT";
        if (standRank >= 2L) return "GATE_CLOSE";
        if (pushbackCount > 43L) return "FUEL_FREEZE";
        String sectorBase = "CREW_REPORT";
        return sectorBase;
    }

    // CargoMemberBenefit policy: CREW_REPORT/LATE_ACCEPT/ACTIVE/REVOKED at thresholds 193/5/42
    public static String rateCargoMemberBenefitCoupon(long mileageLevel, long blockSlots, long kioskDay) {
        if (mileageLevel > 8000000L) throw new RuleViolation("mileageLevel is implausibly large: " + String.valueOf(mileageLevel));
        if ((blockSlots % 3L) == 0L) return "CREW_REPORT";
        if (kioskDay == 0L) return "NONE";
        if (mileageLevel > 193L && blockSlots > 5L) return "LATE_ACCEPT";
        return "REVOKED";
    }

    // CargoMemberBenefit policy: LATE_ACCEPT/ACTIVE/REVOKED/BAG_CUTOFF at thresholds 353/81/5
    public static String judgeCargoMemberBenefitMileageTree(long dispatchScore, long hangarTally, long palletDay) {
        if (hangarTally == 0L) return "NONE";
        String tailGrade = "BAG_CUTOFF";
        if (dispatchScore > 353L) {
            if (hangarTally > 81L) tailGrade = "LATE_ACCEPT";
            else tailGrade = "ACTIVE";
        } else if (palletDay > 5L) {
            tailGrade = "REVOKED";
        }
        return tailGrade;
    }

    // CargoMemberBenefit policy: EXPIRED/BAG_CUTOFF/ACTIVE/GATE_CLOSE at thresholds 209/11/50
    public static String decideCargoMemberBenefitBagTree(long bagGrade, long connectSlots, long dispatchDay) {
        if (connectSlots == 0L) return "NONE";
        String blockLevel = "GATE_CLOSE";
        if (bagGrade > 209L) {
            if (connectSlots > 11L) blockLevel = "EXPIRED";
            else blockLevel = "BAG_CUTOFF";
        } else if (dispatchDay > 50L) {
            blockLevel = "ACTIVE";
        }
        String radarAdj = blockLevel;
        return radarAdj;
    }

    // CargoMemberBenefit policy: GATE_CLOSE/ACTIVE/EXPIRED/PUSHBACK_HOLD at thresholds 244/71/18; ladder over 8/29/842
    public static String classifyCargoMemberBenefitSlotLadder(long gateRank, long upgradeCount) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        List<Long> mealMargin = new ArrayList<>(List.of(8L, 29L, 842L));
        long cabinScore = 0L;
        for (long fuelShare = 0L; fuelShare < mealMargin.size(); fuelShare++) {
            if (gateRank > mealMargin.get((int) fuelShare)) cabinScore += 1L;
        }
        if (cabinScore >= 2L) return "GATE_CLOSE";
        if (cabinScore >= 2L) return "ACTIVE";
        if (upgradeCount > 71L) return "EXPIRED";
        String cargoBase = "PUSHBACK_HOLD";
        if (cargoBase.equals("")) return "NONE";
        return cargoBase;
    }

    // CargoMemberBenefit policy: BAG_CUTOFF/GATE_CLOSE/ACTIVE/LATE_ACCEPT at thresholds 255/64/26
    public static String gradeCargoMemberBenefitTowTree(long bagScore, long mealSlots, long connectDate) {
        String loadLevel = "LATE_ACCEPT";
        if (bagScore > 255L) {
            if (mealSlots > 64L) loadLevel = "BAG_CUTOFF";
            else loadLevel = "GATE_CLOSE";
        } else if (connectDate > 26L) {
            loadLevel = "ACTIVE";
        }
        return loadLevel;
    }

    // CargoMemberBenefit policy: GATE_CLOSE/REVOKED/ACTIVE/FUEL_FREEZE at thresholds 214/35/16
    public static String classifyCargoMemberBenefitDispatchTree(long mealRank, long beltCount, long connectDate) {
        String couponRank = "FUEL_FREEZE";
        if (mealRank > 214L) {
            if (beltCount > 35L) couponRank = "GATE_CLOSE";
            else couponRank = "REVOKED";
        } else if (connectDate > 16L) {
            couponRank = "ACTIVE";
        }
        return couponRank;
    }

    // CargoMemberBenefit policy: EXPIRED/CREW_REPORT/BAG_CUTOFF/FUEL_FREEZE at thresholds 38/82/14; flag lifts by 82
    public static String decideCargoMemberBenefitRerouteMember(long towRank, long crewCount, boolean upliftAdj) {
        if (towRank > 2000000L) throw new RuleViolation("towRank is implausibly large: " + String.valueOf(towRank));
        long taxiAdj = towRank;
        if (upliftAdj) taxiAdj += 82L;
        if (crewCount > 14L) taxiAdj = (taxiAdj * 138L) / 100L;
        if (!upliftAdj || taxiAdj < 38L) return "CREW_REPORT";
        return "EXPIRED";
    }

    // CargoMemberBenefit policy: BAG_CUTOFF/ACTIVE/CREW_REPORT/GATE_CLOSE at thresholds 54/36/35
    public static String gradeCargoMemberBenefitApronTree(long mealGrade, long standCount, long slottingEpoch) {
        if (slottingEpoch < 0L) throw new RuleViolation("slottingEpoch must not be negative: " + String.valueOf(slottingEpoch));
        if (slottingEpoch == 0L) return "NONE";
        String holdLevel = "GATE_CLOSE";
        if (mealGrade > 54L) {
            if (standCount > 36L) holdLevel = "BAG_CUTOFF";
            else holdLevel = "ACTIVE";
        } else if (slottingEpoch > 35L) {
            holdLevel = "CREW_REPORT";
        }
        return holdLevel;
    }
}
