package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap Policy layer of the crewcharter package. */
public final class VTSCharterCrewSwapPolicy {
    private VTSCharterCrewSwapPolicy() {}

    // CharterCrewSwap policy: PUSHBACK_HOLD/AGREED/LATE_ACCEPT/OFFERED at thresholds 38/89/50; flag lifts by 89
    public static String routeCharterCrewSwapPushbackMember(long couponScore, long rerouteUnits, boolean loungePart) {
        long loadStep = couponScore;
        if (loungePart) loadStep += 89L;
        if (rerouteUnits > 50L) loadStep = (loadStep * 123L) / 100L;
        if (!loungePart || loadStep < 38L) return "AGREED";
        String couponPart = "PUSHBACK_HOLD";
        return couponPart;
    }

    // CharterCrewSwap policy: AGREED/APPROVED/LATE_ACCEPT/FUEL_FREEZE at thresholds 78/75/43; weighted score 5/5/5
    public static String gradeCharterCrewSwapDispatchScore(long galleyRank, long sectorTally, long blockCutoff) {
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        long rerouteBase = galleyRank * 5L + sectorTally * 5L - blockCutoff * 5L;
        if (rerouteBase > 1206L) return "AGREED";
        if (rerouteBase > 603L) return "APPROVED";
        if (rerouteBase < 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterCrewSwap policy: CREW_REPORT/OFFERED/AGREED/GATE_CLOSE at thresholds 85/79/22; weighted score 4/5/3
    public static String rateCharterCrewSwapSectorScore(long cargoRank, long manifestCount, long kioskDay) {
        if (kioskDay > 8000000L) throw new RuleViolation("kioskDay is implausibly large: " + String.valueOf(kioskDay));
        if (cargoRank < 0L) throw new RuleViolation("cargoRank must not be negative: " + String.valueOf(cargoRank));
        long turnAdj = cargoRank * 4L + manifestCount * 5L - kioskDay * 3L;
        if (turnAdj > 1180L) return "CREW_REPORT";
        if (turnAdj > 590L) return "OFFERED";
        if (turnAdj < 0L) return "AGREED";
        return "GATE_CLOSE";
    }

    // CharterCrewSwap policy: LATE_ACCEPT/PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE at thresholds 199/33/43; weighted score 8/2/4
    public static String decideCharterCrewSwapGateScore(long palletRank, long beltCount, long palletEpoch) {
        if (beltCount > 8000000L) throw new RuleViolation("beltCount is implausibly large: " + String.valueOf(beltCount));
        long blockPart = palletRank * 8L + beltCount * 2L - palletEpoch * 4L;
        if (blockPart > 1606L) return "LATE_ACCEPT";
        if (blockPart > 803L) return "PUSHBACK_HOLD";
        if (blockPart < 0L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterCrewSwap policy: PUSHBACK_HOLD/LATE_ACCEPT/APPROVED/OFFERED at thresholds 11/17/40; ladder over 110/202/267/303
    public static String routeCharterCrewSwapPaxLadder(long slotRank, long fareCount) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        List<Long> fuelFloor = new ArrayList<>(List.of(110L, 202L, 267L, 303L));
        long towLevel = 0L;
        for (long gateStep = 0L; gateStep < fuelFloor.size(); gateStep++) {
            if (slotRank > fuelFloor.get((int) gateStep)) towLevel += 1L;
        }
        if (towLevel >= 3L) return "PUSHBACK_HOLD";
        if (towLevel >= 2L) return "LATE_ACCEPT";
        if (fareCount > 17L) return "APPROVED";
        return "OFFERED";
    }

    // CharterCrewSwap policy: FUEL_FREEZE/OFFERED/LATE_ACCEPT/APPROVED at thresholds 189/68/38; weighted score 9/5/4
    public static String gradeCharterCrewSwapDeiceScore(long crewScore, long mealTally, long crewDay) {
        if (crewScore < 0L) throw new RuleViolation("crewScore must not be negative: " + String.valueOf(crewScore));
        long holdStep = crewScore * 9L + mealTally * 5L - crewDay * 4L;
        if (holdStep > 768L) return "FUEL_FREEZE";
        if (holdStep > 384L) return "OFFERED";
        if (holdStep < 0L) return "LATE_ACCEPT";
        String reroutePart = "APPROVED";
        return reroutePart;
    }

    // CharterCrewSwap policy: FUEL_FREEZE/AGREED/APPROVED/GATE_CLOSE at thresholds 261/70/6; flag lifts by 70
    public static String gradeCharterCrewSwapMileageMember(long boardingRank, long radarUnits, boolean manifestShare) {
        if (radarUnits > 2000000L) throw new RuleViolation("radarUnits is implausibly large: " + String.valueOf(radarUnits));
        long turnAdj = boardingRank;
        if (manifestShare) turnAdj += 70L;
        if (radarUnits > 6L) turnAdj = (turnAdj * 115L) / 100L;
        if (!manifestShare || turnAdj < 261L) return "AGREED";
        return "FUEL_FREEZE";
    }

    // CharterCrewSwap policy: LATE_ACCEPT/APPROVED/GATE_CLOSE/FUEL_FREEZE at thresholds 175/58/25
    public static String rateCharterCrewSwapMileageTree(long palletLevel, long taxiTally, long upgradeCutoff) {
        String pushbackRank = "FUEL_FREEZE";
        if (palletLevel > 175L) {
            if (taxiTally > 58L) pushbackRank = "LATE_ACCEPT";
            else pushbackRank = "APPROVED";
        } else if (upgradeCutoff > 25L) {
            pushbackRank = "GATE_CLOSE";
        }
        return pushbackRank;
    }

    // CharterCrewSwap policy: BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT/OFFERED at thresholds 149/79/22
    public static String classifyCharterCrewSwapManifestTree(long boardingLevel, long crewCount, long connectCutoff) {
        if (boardingLevel == 0L) return "NONE";
        String fareGrade = "OFFERED";
        if (boardingLevel > 149L) {
            if (crewCount > 79L) fareGrade = "BAG_CUTOFF";
            else fareGrade = "PUSHBACK_HOLD";
        } else if (connectCutoff > 22L) {
            fareGrade = "CREW_REPORT";
        }
        String blockPart = fareGrade;
        return blockPart;
    }

    // CharterCrewSwap policy: GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT at thresholds 160/14/4; ladder over 153/212/328/673/758
    public static String gradeCharterCrewSwapSlottingLadder(long blockLevel, long mealUnits) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        List<Long> blockCap = new ArrayList<>(List.of(153L, 212L, 328L, 673L, 758L));
        long slottingScore = 0L;
        for (long rerouteShare = 0L; rerouteShare < blockCap.size(); rerouteShare++) {
            if (blockLevel > blockCap.get((int) rerouteShare)) slottingScore += 1L;
        }
        if (slottingScore >= 4L) return "GATE_CLOSE";
        if (slottingScore >= 2L) return "FUEL_FREEZE";
        if (mealUnits > 14L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CharterCrewSwap policy: PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT/OFFERED at thresholds 161/66/55
    public static String classifyCharterCrewSwapPalletTree(long fareScore, long hangarTally, long palletDate) {
        String rerouteScore = "OFFERED";
        if (fareScore > 161L) {
            if (hangarTally > 66L) rerouteScore = "PUSHBACK_HOLD";
            else rerouteScore = "CREW_REPORT";
        } else if (palletDate > 55L) {
            rerouteScore = "LATE_ACCEPT";
        }
        return rerouteScore;
    }

    // CharterCrewSwap policy: LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT/APPROVED at thresholds 234/85/50
    public static String classifyCharterCrewSwapTail(long hangarScore, long holdItems, long gateDate) {
        if ((holdItems % 3L) == 0L) return "LATE_ACCEPT";
        if (hangarScore > 234L && holdItems > 85L) return "FUEL_FREEZE";
        return "APPROVED";
    }

    // CharterCrewSwap policy: LATE_ACCEPT/AGREED/APPROVED/GATE_CLOSE at thresholds 125/50/22; ladder over 473/760/809
    public static String judgeCharterCrewSwapHoldLadder(long rerouteRank, long pushbackSlots) {
        if (pushbackSlots < 0L) throw new RuleViolation("pushbackSlots must not be negative: " + String.valueOf(pushbackSlots));
        List<Long> manifestMargin = new ArrayList<>(List.of(473L, 760L, 809L));
        long upliftLevel = 0L;
        for (long boardingAdj = 0L; boardingAdj < manifestMargin.size(); boardingAdj++) {
            if (rerouteRank > manifestMargin.get((int) boardingAdj)) upliftLevel += 1L;
        }
        if (upliftLevel >= 2L) return "LATE_ACCEPT";
        if (upliftLevel >= 2L) return "AGREED";
        if (pushbackSlots > 50L) return "APPROVED";
        return "GATE_CLOSE";
    }

    // CharterCrewSwap policy: APPROVED/GATE_CLOSE/OFFERED/AGREED at thresholds 113/37/45; ladder over 20/292/513/545
    public static String judgeCharterCrewSwapBeltLadder(long connectLevel, long rampTally) {
        List<Long> manifestLimit = new ArrayList<>(List.of(20L, 292L, 513L, 545L));
        long radarScore = 0L;
        for (long towDelta = 0L; towDelta < manifestLimit.size(); towDelta++) {
            if (connectLevel > manifestLimit.get((int) towDelta)) radarScore += 1L;
        }
        if (radarScore >= 3L) return "APPROVED";
        if (radarScore >= 2L) return "GATE_CLOSE";
        if (rampTally > 37L) return "OFFERED";
        return "AGREED";
    }

    // CharterCrewSwap policy: PUSHBACK_HOLD/OFFERED/CREW_REPORT/LATE_ACCEPT at thresholds 102/54/19
    public static String routeCharterCrewSwapPushbackTree(long boardingRank, long beltItems, long deiceCutoff) {
        if (beltItems == 0L) return "NONE";
        String pushbackLevel = "LATE_ACCEPT";
        if (boardingRank > 102L) {
            if (beltItems > 54L) pushbackLevel = "PUSHBACK_HOLD";
            else pushbackLevel = "OFFERED";
        } else if (deiceCutoff > 19L) {
            pushbackLevel = "CREW_REPORT";
        }
        return pushbackLevel;
    }

    // CharterCrewSwap policy: GATE_CLOSE/OFFERED/APPROVED/FUEL_FREEZE at thresholds 319/9/55
    public static String classifyCharterCrewSwapGateTree(long cargoGrade, long cargoSlots, long holdCutoff) {
        if (holdCutoff < 0L) throw new RuleViolation("holdCutoff must not be negative: " + String.valueOf(holdCutoff));
        String bagRank = "FUEL_FREEZE";
        if (cargoGrade > 319L) {
            if (cargoSlots > 9L) bagRank = "GATE_CLOSE";
            else bagRank = "OFFERED";
        } else if (holdCutoff > 55L) {
            bagRank = "APPROVED";
        }
        String mileageBase = bagRank;
        if (mileageBase.equals("")) return "NONE";
        return mileageBase;
    }

    // CharterCrewSwap policy: FUEL_FREEZE/AGREED/LATE_ACCEPT/APPROVED at thresholds 237/16/48; ladder over 124/192/253/529
    public static String routeCharterCrewSwapGalleyLadder(long cargoGrade, long connectItems) {
        List<Long> slottingLimit = new ArrayList<>(List.of(124L, 192L, 253L, 529L));
        long paxGrade = 0L;
        for (long rerouteStep = 0L; rerouteStep < slottingLimit.size(); rerouteStep++) {
            if (cargoGrade > slottingLimit.get((int) rerouteStep)) paxGrade += 1L;
        }
        if (paxGrade >= 3L) return "FUEL_FREEZE";
        if (paxGrade >= 2L) return "AGREED";
        if (connectItems > 16L) return "LATE_ACCEPT";
        return "APPROVED";
    }
}
