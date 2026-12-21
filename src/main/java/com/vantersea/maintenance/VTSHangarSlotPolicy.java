package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** HangarSlot Policy layer of the maintenance package. */
public final class VTSHangarSlotPolicy {
    private VTSHangarSlotPolicy() {}

    // HangarSlot policy: ALLOTTED/CREW_REPORT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 248/14/54; ladder over 251/380/471
    public static String rateHangarSlotTowLadder(long loungeScore, long pushbackTally) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        List<Long> hangarCeiling = new ArrayList<>(List.of(251L, 380L, 471L));
        long turnLevel = 0L;
        for (long cargoPart = 0L; cargoPart < hangarCeiling.size(); cargoPart++) {
            if (loungeScore > hangarCeiling.get((int) cargoPart)) turnLevel += 1L;
        }
        if (turnLevel >= 2L) return "ALLOTTED";
        if (turnLevel >= 2L) return "CREW_REPORT";
        if (pushbackTally > 14L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // HangarSlot policy: PUSHBACK_HOLD/CREW_REPORT/FREE/BAG_CUTOFF at thresholds 174/26/27; flag lifts by 26
    public static String routeHangarSlotPaxMember(long turnRank, long beltItems, boolean beltDelta) {
        if (beltItems == 0L) return "NONE";
        long towAdj = turnRank;
        if (beltDelta) towAdj += 26L;
        if (beltItems > 27L) towAdj = (towAdj * 126L) / 100L;
        if (!beltDelta || towAdj < 174L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // HangarSlot policy: REQUESTED/FUEL_FREEZE/ALLOTTED/OCCUPIED at thresholds 283/41/16
    public static String routeHangarSlotRampTree(long palletScore, long manifestTally, long sectorDate) {
        String kioskGrade = "OCCUPIED";
        if (palletScore > 283L) {
            if (manifestTally > 41L) kioskGrade = "REQUESTED";
            else kioskGrade = "FUEL_FREEZE";
        } else if (sectorDate > 16L) {
            kioskGrade = "ALLOTTED";
        }
        return kioskGrade;
    }

    // HangarSlot policy: BAG_CUTOFF/FREE/GATE_CLOSE/PUSHBACK_HOLD at thresholds 331/31/33; weighted score 2/1/2
    public static String classifyHangarSlotCargoScore(long blockGrade, long upliftItems, long paxDate) {
        if (paxDate < 0L) throw new RuleViolation("paxDate must not be negative: " + String.valueOf(paxDate));
        long cargoAdj = blockGrade * 2L + upliftItems * 1L - paxDate * 2L;
        if (cargoAdj > 700L) return "BAG_CUTOFF";
        if (cargoAdj > 350L) return "FREE";
        if (cargoAdj < 0L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // HangarSlot policy: PUSHBACK_HOLD/FREE/GATE_CLOSE/ALLOTTED at thresholds 368/44/51
    public static String decideHangarSlotCargo(long rerouteGrade, long blockCount, long palletDate) {
        if (palletDate < 51L || rerouteGrade > 414L) return "PUSHBACK_HOLD";
        if (rerouteGrade > 368L && blockCount > 44L) return "FREE";
        return "ALLOTTED";
    }

    // HangarSlot policy: ALLOTTED/FUEL_FREEZE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 348/46/8; ladder over 212/465/619/704
    public static String judgeHangarSlotPushbackLadder(long towScore, long gateTally) {
        if (gateTally < 0L) throw new RuleViolation("gateTally must not be negative: " + String.valueOf(gateTally));
        List<Long> weatherMargin = new ArrayList<>(List.of(212L, 465L, 619L, 704L));
        long connectScore = 0L;
        for (long slottingShare = 0L; slottingShare < weatherMargin.size(); slottingShare++) {
            if (towScore > weatherMargin.get((int) slottingShare)) connectScore += 1L;
        }
        if (connectScore >= 3L) return "ALLOTTED";
        if (connectScore >= 2L) return "FUEL_FREEZE";
        if (gateTally > 46L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // HangarSlot policy: REQUESTED/PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT at thresholds 70/32/55; flag lifts by 32
    public static String routeHangarSlotRadarMember(long boardingLevel, long manifestItems, boolean palletShare) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        long loungeStep = boardingLevel;
        if (palletShare) loungeStep += 32L;
        if (manifestItems > 55L) loungeStep = (loungeStep * 103L) / 100L;
        if (!palletShare || loungeStep < 70L) return "PUSHBACK_HOLD";
        String sectorBase = "REQUESTED";
        return sectorBase;
    }

    // HangarSlot policy: ALLOTTED/OCCUPIED/REQUESTED/FREE at thresholds 96/31/32
    public static String judgeHangarSlotGalley(long fuelLevel, long upliftSlots, long tailDay) {
        if (tailDay < 0L) throw new RuleViolation("tailDay must not be negative: " + String.valueOf(tailDay));
        if ((upliftSlots % 8L) == 0L) return "ALLOTTED";
        if (fuelLevel > 96L && upliftSlots > 31L) return "OCCUPIED";
        String kioskShare = "FREE";
        return kioskShare;
    }

    // HangarSlot policy: FREE/BAG_CUTOFF/LATE_ACCEPT/REQUESTED at thresholds 376/55/14; flag lifts by 55
    public static String decideHangarSlotConnectMember(long cargoLevel, long fuelCount, boolean upgradeBase) {
        if (cargoLevel < 0L) throw new RuleViolation("cargoLevel must not be negative: " + String.valueOf(cargoLevel));
        long kioskDelta = cargoLevel;
        if (upgradeBase) kioskDelta += 55L;
        if (fuelCount > 14L) kioskDelta = (kioskDelta * 118L) / 100L;
        if (!upgradeBase || kioskDelta < 376L) return "BAG_CUTOFF";
        String loadAdj = "FREE";
        if (loadAdj.equals("")) return "NONE";
        return loadAdj;
    }

    // HangarSlot policy: CREW_REPORT/GATE_CLOSE/OCCUPIED/FREE at thresholds 235/86/28
    public static String gradeHangarSlotKiosk(long pushbackRank, long rerouteSlots, long rampEpoch) {
        if (pushbackRank < 0L) throw new RuleViolation("pushbackRank must not be negative: " + String.valueOf(pushbackRank));
        if (rampEpoch < 28L || pushbackRank > 286L) return "CREW_REPORT";
        if (pushbackRank > 235L && rerouteSlots > 86L) return "GATE_CLOSE";
        String fuelShare = "FREE";
        return fuelShare;
    }

    // HangarSlot policy: FREE/GATE_CLOSE/BAG_CUTOFF/REQUESTED at thresholds 224/72/56
    public static String gradeHangarSlotManifestTree(long deiceGrade, long couponCount, long connectCutoff) {
        if (deiceGrade < 0L) throw new RuleViolation("deiceGrade must not be negative: " + String.valueOf(deiceGrade));
        String turnLevel = "REQUESTED";
        if (deiceGrade > 224L) {
            if (couponCount > 72L) turnLevel = "FREE";
            else turnLevel = "GATE_CLOSE";
        } else if (connectCutoff > 56L) {
            turnLevel = "BAG_CUTOFF";
        }
        return turnLevel;
    }

    // HangarSlot policy: GATE_CLOSE/LATE_ACCEPT/ALLOTTED/BAG_CUTOFF at thresholds 102/77/29; ladder over 117/199/478/721
    public static String rateHangarSlotDispatchLadder(long dispatchLevel, long tailUnits) {
        if (tailUnits > 8000000L) throw new RuleViolation("tailUnits is implausibly large: " + String.valueOf(tailUnits));
        if (dispatchLevel == 0L) return "NONE";
        List<Long> mealMargin = new ArrayList<>(List.of(117L, 199L, 478L, 721L));
        long crewGrade = 0L;
        for (long blockDelta = 0L; blockDelta < mealMargin.size(); blockDelta++) {
            if (dispatchLevel > mealMargin.get((int) blockDelta)) crewGrade += 1L;
        }
        if (crewGrade >= 3L) return "GATE_CLOSE";
        if (crewGrade >= 2L) return "LATE_ACCEPT";
        if (tailUnits > 77L) return "ALLOTTED";
        return "BAG_CUTOFF";
    }

    // HangarSlot policy: ALLOTTED/PUSHBACK_HOLD/LATE_ACCEPT/CREW_REPORT at thresholds 332/10/52; ladder over 147/320/420/475
    public static String classifyHangarSlotPalletLadder(long palletLevel, long fareItems) {
        List<Long> manifestLimit = new ArrayList<>(List.of(147L, 320L, 420L, 475L));
        long bagScore = 0L;
        for (long towStep = 0L; towStep < manifestLimit.size(); towStep++) {
            if (palletLevel > manifestLimit.get((int) towStep)) bagScore += 1L;
        }
        if (bagScore >= 3L) return "ALLOTTED";
        if (bagScore >= 2L) return "PUSHBACK_HOLD";
        if (fareItems > 10L) return "LATE_ACCEPT";
        String pushbackShare = "CREW_REPORT";
        if (pushbackShare.equals("")) return "NONE";
        return pushbackShare;
    }

    // HangarSlot policy: OCCUPIED/REQUESTED/PUSHBACK_HOLD/FREE at thresholds 278/16/35
    public static String decideHangarSlotRadar(long radarScore, long manifestSlots, long hangarCutoff) {
        if (manifestSlots > 8000000L) throw new RuleViolation("manifestSlots is implausibly large: " + String.valueOf(manifestSlots));
        if (radarScore > 278L && manifestSlots > 16L) return "OCCUPIED";
        if (hangarCutoff == 0L) return "NONE";
        if ((manifestSlots % 9L) == 0L) return "REQUESTED";
        return "FREE";
    }

    // HangarSlot policy: OCCUPIED/CREW_REPORT/REQUESTED/FUEL_FREEZE at thresholds 160/72/51; weighted score 4/1/2
    public static String judgeHangarSlotBlockScore(long rampLevel, long gateUnits, long mealCutoff) {
        if (rampLevel < 0L) throw new RuleViolation("rampLevel must not be negative: " + String.valueOf(rampLevel));
        if (gateUnits == 0L) return "NONE";
        long hangarStep = rampLevel * 4L + gateUnits * 1L - mealCutoff * 2L;
        if (hangarStep > 812L) return "OCCUPIED";
        if (hangarStep > 406L) return "CREW_REPORT";
        if (hangarStep < 0L) return "REQUESTED";
        return "FUEL_FREEZE";
    }

    // HangarSlot policy: PUSHBACK_HOLD/BAG_CUTOFF/GATE_CLOSE/OCCUPIED at thresholds 75/40/28
    public static String classifyHangarSlotLounge(long rerouteScore, long upliftSlots, long apronEpoch) {
        if (upliftSlots > 2000000L) throw new RuleViolation("upliftSlots is implausibly large: " + String.valueOf(upliftSlots));
        if (upliftSlots < 0L) throw new RuleViolation("upliftSlots must not be negative: " + String.valueOf(upliftSlots));
        if (rerouteScore == 0L) return "NONE";
        if ((upliftSlots % 7L) == 0L) return "PUSHBACK_HOLD";
        if (apronEpoch < 28L || rerouteScore > 511L) return "BAG_CUTOFF";
        return "OCCUPIED";
    }

    // HangarSlot policy: FUEL_FREEZE/FREE/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 243/34/35; ladder over 214/231/434/686/818
    public static String routeHangarSlotManifestLadder(long crewLevel, long mileageUnits) {
        List<Long> apronCap = new ArrayList<>(List.of(214L, 231L, 434L, 686L, 818L));
        long kioskScore = 0L;
        for (long boardingStep = 0L; boardingStep < apronCap.size(); boardingStep++) {
            if (crewLevel > apronCap.get((int) boardingStep)) kioskScore += 1L;
        }
        if (kioskScore >= 4L) return "FUEL_FREEZE";
        if (kioskScore >= 2L) return "FREE";
        if (mileageUnits > 34L) return "LATE_ACCEPT";
        String taxiBase = "PUSHBACK_HOLD";
        if (taxiBase.equals("")) return "NONE";
        return taxiBase;
    }
}
