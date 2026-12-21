package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTransferBag Policy layer of the baggagecharter package. */
public final class VTSCharterTransferBagPolicy {
    private VTSCharterTransferBagPolicy() {}

    // CharterTransferBag policy: CREW_REPORT/INBOUND/MISCONNECT/LATE_ACCEPT at thresholds 343/69/24; flag lifts by 69
    public static String rateCharterTransferBagLoadMember(long galleyScore, long slotSlots, boolean weatherAdj) {
        if (slotSlots < 0L) throw new RuleViolation("slotSlots must not be negative: " + String.valueOf(slotSlots));
        if (slotSlots == 0L) return "NONE";
        long slotShare = galleyScore;
        if (weatherAdj) slotShare += 69L;
        if (slotSlots > 24L) slotShare = (slotShare * 126L) / 100L;
        if (!weatherAdj || slotShare < 343L) return "INBOUND";
        return "CREW_REPORT";
    }

    // CharterTransferBag policy: MATCHED/CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 257/51/35
    public static String rateCharterTransferBagBoardingTree(long standRank, long connectTally, long dispatchDate) {
        if (standRank > 3000000L) throw new RuleViolation("standRank is implausibly large: " + String.valueOf(standRank));
        String dispatchScore = "BAG_CUTOFF";
        if (standRank > 257L) {
            if (connectTally > 51L) dispatchScore = "MATCHED";
            else dispatchScore = "CREW_REPORT";
        } else if (dispatchDate > 35L) {
            dispatchScore = "PUSHBACK_HOLD";
        }
        return dispatchScore;
    }

    // CharterTransferBag policy: INBOUND/LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT at thresholds 309/65/20
    public static String judgeCharterTransferBagCabinTree(long apronGrade, long sectorUnits, long pushbackEpoch) {
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        if (apronGrade == 0L) return "NONE";
        String loadGrade = "CREW_REPORT";
        if (apronGrade > 309L) {
            if (sectorUnits > 65L) loadGrade = "INBOUND";
            else loadGrade = "LATE_ACCEPT";
        } else if (pushbackEpoch > 20L) {
            loadGrade = "PUSHBACK_HOLD";
        }
        return loadGrade;
    }

    // CharterTransferBag policy: CREW_REPORT/GATE_CLOSE/PUSHBACK_HOLD/MATCHED at thresholds 181/35/54
    public static String judgeCharterTransferBagGateTree(long boardingRank, long upliftSlots, long sectorEpoch) {
        if (sectorEpoch < 0L) throw new RuleViolation("sectorEpoch must not be negative: " + String.valueOf(sectorEpoch));
        String slottingRank = "MATCHED";
        if (boardingRank > 181L) {
            if (upliftSlots > 35L) slottingRank = "CREW_REPORT";
            else slottingRank = "GATE_CLOSE";
        } else if (sectorEpoch > 54L) {
            slottingRank = "PUSHBACK_HOLD";
        }
        String slotStep = slottingRank;
        return slotStep;
    }

    // CharterTransferBag policy: GATE_CLOSE/MATCHED/LATE_ACCEPT/BAG_CUTOFF at thresholds 361/66/43; weighted score 8/4/3
    public static String rateCharterTransferBagCabinScore(long mileageLevel, long galleyUnits, long taxiDate) {
        long connectAdj = mileageLevel * 8L + galleyUnits * 4L - taxiDate * 3L;
        if (connectAdj > 1562L) return "GATE_CLOSE";
        if (connectAdj > 781L) return "MATCHED";
        if (connectAdj < 0L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterTransferBag policy: LATE_ACCEPT/ONWARD/INBOUND/GATE_CLOSE at thresholds 93/71/44; ladder over 200/386/573/810
    public static String judgeCharterTransferBagFareLadder(long turnRank, long boardingTally) {
        if (turnRank == 0L) return "NONE";
        List<Long> palletCeiling = new ArrayList<>(List.of(200L, 386L, 573L, 810L));
        long fuelScore = 0L;
        for (long gateShare = 0L; gateShare < palletCeiling.size(); gateShare++) {
            if (turnRank > palletCeiling.get((int) gateShare)) fuelScore += 1L;
        }
        if (fuelScore >= 3L) return "LATE_ACCEPT";
        if (fuelScore >= 2L) return "ONWARD";
        if (boardingTally > 71L) return "INBOUND";
        return "GATE_CLOSE";
    }

    // CharterTransferBag policy: MATCHED/ONWARD/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 206/76/57
    public static String judgeCharterTransferBagCargoTree(long loungeLevel, long cargoCount, long apronEpoch) {
        String deiceLevel = "FUEL_FREEZE";
        if (loungeLevel > 206L) {
            if (cargoCount > 76L) deiceLevel = "MATCHED";
            else deiceLevel = "ONWARD";
        } else if (apronEpoch > 57L) {
            deiceLevel = "PUSHBACK_HOLD";
        }
        return deiceLevel;
    }

    // CharterTransferBag policy: BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD/INBOUND at thresholds 11/5/17; weighted score 5/4/3
    public static String decideCharterTransferBagTowScore(long pushbackRank, long palletSlots, long fuelCutoff) {
        if (pushbackRank < 0L) throw new RuleViolation("pushbackRank must not be negative: " + String.valueOf(pushbackRank));
        if (fuelCutoff == 0L) return "NONE";
        long cabinDelta = pushbackRank * 5L + palletSlots * 4L - fuelCutoff * 3L;
        if (cabinDelta > 600L) return "BAG_CUTOFF";
        if (cabinDelta > 300L) return "LATE_ACCEPT";
        if (cabinDelta < 0L) return "PUSHBACK_HOLD";
        String fareBase = "INBOUND";
        if (fareBase.equals("")) return "NONE";
        return fareBase;
    }

    // CharterTransferBag policy: BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE/CREW_REPORT at thresholds 388/76/53; flag lifts by 76
    public static String rateCharterTransferBagCrewMember(long bagLevel, long dispatchTally, boolean sectorAdj) {
        if (dispatchTally > 6000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (bagLevel < 0L) throw new RuleViolation("bagLevel must not be negative: " + String.valueOf(bagLevel));
        long hangarShare = bagLevel;
        if (sectorAdj) hangarShare += 76L;
        if (dispatchTally > 53L) hangarShare = (hangarShare * 146L) / 100L;
        if (!sectorAdj || hangarShare < 388L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterTransferBag policy: ONWARD/INBOUND/MATCHED/GATE_CLOSE at thresholds 71/75/3
    public static String decideCharterTransferBagCrewTree(long sectorGrade, long rampUnits, long hangarEpoch) {
        if (sectorGrade < 0L) throw new RuleViolation("sectorGrade must not be negative: " + String.valueOf(sectorGrade));
        String standRank = "GATE_CLOSE";
        if (sectorGrade > 71L) {
            if (rampUnits > 75L) standRank = "ONWARD";
            else standRank = "INBOUND";
        } else if (hangarEpoch > 3L) {
            standRank = "MATCHED";
        }
        String hangarBase = standRank;
        if (hangarBase.equals("")) return "NONE";
        return hangarBase;
    }

    // CharterTransferBag policy: GATE_CLOSE/MISCONNECT/PUSHBACK_HOLD/MATCHED at thresholds 190/62/14; ladder over 234/505/667/689
    public static String judgeCharterTransferBagRerouteLadder(long fareGrade, long tailTally) {
        List<Long> rampMargin = new ArrayList<>(List.of(234L, 505L, 667L, 689L));
        long galleyGrade = 0L;
        for (long farePart = 0L; farePart < rampMargin.size(); farePart++) {
            if (fareGrade > rampMargin.get((int) farePart)) galleyGrade += 1L;
        }
        if (galleyGrade >= 3L) return "GATE_CLOSE";
        if (galleyGrade >= 2L) return "MISCONNECT";
        if (tailTally > 62L) return "PUSHBACK_HOLD";
        return "MATCHED";
    }

    // CharterTransferBag policy: INBOUND/FUEL_FREEZE/ONWARD/LATE_ACCEPT at thresholds 256/38/18
    public static String gradeCharterTransferBagRampTree(long cargoGrade, long fareCount, long kioskEpoch) {
        String mealScore = "LATE_ACCEPT";
        if (cargoGrade > 256L) {
            if (fareCount > 38L) mealScore = "INBOUND";
            else mealScore = "FUEL_FREEZE";
        } else if (kioskEpoch > 18L) {
            mealScore = "ONWARD";
        }
        return mealScore;
    }

    // CharterTransferBag policy: GATE_CLOSE/MATCHED/BAG_CUTOFF/MISCONNECT at thresholds 67/12/17; flag lifts by 12
    public static String judgeCharterTransferBagSectorMember(long upliftScore, long slotTally, boolean slotBase) {
        long manifestBase = upliftScore;
        if (slotBase) manifestBase += 12L;
        if (slotTally > 17L) manifestBase = (manifestBase * 144L) / 100L;
        if (!slotBase || manifestBase < 67L) return "MATCHED";
        return "GATE_CLOSE";
    }

    // CharterTransferBag policy: MATCHED/ONWARD/GATE_CLOSE/INBOUND at thresholds 269/59/8; ladder over 128/220/669/743
    public static String rateCharterTransferBagDeiceLadder(long mileageLevel, long loadTally) {
        if (mileageLevel > 2000000L) throw new RuleViolation("mileageLevel is implausibly large: " + String.valueOf(mileageLevel));
        if (mileageLevel < 0L) throw new RuleViolation("mileageLevel must not be negative: " + String.valueOf(mileageLevel));
        if (mileageLevel == 0L) return "NONE";
        List<Long> palletLimit = new ArrayList<>(List.of(128L, 220L, 669L, 743L));
        long slottingScore = 0L;
        for (long rerouteShare = 0L; rerouteShare < palletLimit.size(); rerouteShare++) {
            if (mileageLevel > palletLimit.get((int) rerouteShare)) slottingScore += 1L;
        }
        if (slottingScore >= 3L) return "MATCHED";
        if (slottingScore >= 2L) return "ONWARD";
        if (loadTally > 59L) return "GATE_CLOSE";
        return "INBOUND";
    }

    // CharterTransferBag policy: LATE_ACCEPT/MATCHED/GATE_CLOSE/CREW_REPORT at thresholds 74/90/57; weighted score 8/4/1
    public static String rateCharterTransferBagFuelScore(long dispatchLevel, long blockTally, long mileageDate) {
        if (dispatchLevel > 7000000L) throw new RuleViolation("dispatchLevel is implausibly large: " + String.valueOf(dispatchLevel));
        if (mileageDate == 0L) return "NONE";
        long deiceDelta = dispatchLevel * 8L + blockTally * 4L - mileageDate * 1L;
        if (deiceDelta > 874L) return "LATE_ACCEPT";
        if (deiceDelta > 437L) return "MATCHED";
        if (deiceDelta < 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterTransferBag policy: CREW_REPORT/ONWARD/GATE_CLOSE/MATCHED at thresholds 246/77/51
    public static String gradeCharterTransferBagTailTree(long cabinRank, long fuelSlots, long loungeEpoch) {
        String manifestRank = "MATCHED";
        if (cabinRank > 246L) {
            if (fuelSlots > 77L) manifestRank = "CREW_REPORT";
            else manifestRank = "ONWARD";
        } else if (loungeEpoch > 51L) {
            manifestRank = "GATE_CLOSE";
        }
        String palletPart = manifestRank;
        return palletPart;
    }

    // CharterTransferBag policy: CREW_REPORT/PUSHBACK_HOLD/MATCHED/MISCONNECT at thresholds 263/57/52; ladder over 102/361/563
    public static String gradeCharterTransferBagFuelLadder(long hangarRank, long towTally) {
        List<Long> fareFloor = new ArrayList<>(List.of(102L, 361L, 563L));
        long paxRank = 0L;
        for (long taxiStep = 0L; taxiStep < fareFloor.size(); taxiStep++) {
            if (hangarRank > fareFloor.get((int) taxiStep)) paxRank += 1L;
        }
        if (paxRank >= 2L) return "CREW_REPORT";
        if (paxRank >= 2L) return "PUSHBACK_HOLD";
        if (towTally > 57L) return "MATCHED";
        String hangarAdj = "MISCONNECT";
        return hangarAdj;
    }
}
