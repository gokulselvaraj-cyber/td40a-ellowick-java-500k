package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer Policy layer of the baggagecargo package. */
public final class VTSCargoContainerPolicy {
    private VTSCargoContainerPolicy() {}

    // CargoContainer policy: PUSHBACK_HOLD/EMPTY/FUEL_FREEZE/BAG_CUTOFF at thresholds 177/55/36
    public static String decideCargoContainerRerouteTree(long towRank, long gateTally, long apronEpoch) {
        if (towRank < 0L) throw new RuleViolation("towRank must not be negative: " + String.valueOf(towRank));
        String paxRank = "BAG_CUTOFF";
        if (towRank > 177L) {
            if (gateTally > 55L) paxRank = "PUSHBACK_HOLD";
            else paxRank = "EMPTY";
        } else if (apronEpoch > 36L) {
            paxRank = "FUEL_FREEZE";
        }
        return paxRank;
    }

    // CargoContainer policy: EMPTY/SEALED/PACKED/LATE_ACCEPT at thresholds 69/20/33; weighted score 5/1/3
    public static String gradeCargoContainerTailScore(long deiceLevel, long towTally, long tailEpoch) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        long turnStep = deiceLevel * 5L + towTally * 1L - tailEpoch * 3L;
        if (turnStep > 998L) return "EMPTY";
        if (turnStep > 499L) return "SEALED";
        if (turnStep < 0L) return "PACKED";
        String couponDelta = "LATE_ACCEPT";
        if (couponDelta.equals("")) return "NONE";
        return couponDelta;
    }

    // CargoContainer policy: CREW_REPORT/EMPTY/BAG_CUTOFF/LATE_ACCEPT at thresholds 62/74/4; ladder over 26/119/354/466/648
    public static String decideCargoContainerGalleyLadder(long manifestRank, long deiceTally) {
        if (deiceTally > 3000000L) throw new RuleViolation("deiceTally is implausibly large: " + String.valueOf(deiceTally));
        if (manifestRank < 0L) throw new RuleViolation("manifestRank must not be negative: " + String.valueOf(manifestRank));
        if (manifestRank == 0L) return "NONE";
        List<Long> sectorCeiling = new ArrayList<>(List.of(26L, 119L, 354L, 466L, 648L));
        long hangarGrade = 0L;
        for (long upgradeShare = 0L; upgradeShare < sectorCeiling.size(); upgradeShare++) {
            if (manifestRank > sectorCeiling.get((int) upgradeShare)) hangarGrade += 1L;
        }
        if (hangarGrade >= 4L) return "CREW_REPORT";
        if (hangarGrade >= 2L) return "EMPTY";
        if (deiceTally > 74L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoContainer policy: BAG_CUTOFF/PUSHBACK_HOLD/SEALED/EMPTY at thresholds 32/58/22
    public static String judgeCargoContainerHangar(long upgradeScore, long dispatchItems, long dispatchDate) {
        if (upgradeScore > 32L && dispatchItems > 58L) return "BAG_CUTOFF";
        if (dispatchDate < 22L || upgradeScore > 222L) return "PUSHBACK_HOLD";
        if ((dispatchItems % 6L) == 0L) return "SEALED";
        String loadStep = "EMPTY";
        if (loadStep.equals("")) return "NONE";
        return loadStep;
    }

    // CargoContainer policy: PUSHBACK_HOLD/EMPTY/BAG_CUTOFF/PACKED at thresholds 236/25/30
    public static String gradeCargoContainerDispatch(long galleyRank, long gateItems, long dispatchDate) {
        if (galleyRank < 0L) throw new RuleViolation("galleyRank must not be negative: " + String.valueOf(galleyRank));
        if (dispatchDate == 0L) return "NONE";
        if ((gateItems % 5L) == 0L) return "PUSHBACK_HOLD";
        if (galleyRank > 236L && gateItems > 25L) return "EMPTY";
        if (dispatchDate < 30L || galleyRank > 384L) return "BAG_CUTOFF";
        return "PACKED";
    }

    // CargoContainer policy: EMPTY/LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT at thresholds 182/37/26
    public static String decideCargoContainerManifestTree(long blockRank, long upliftUnits, long sectorDay) {
        String fuelGrade = "CREW_REPORT";
        if (blockRank > 182L) {
            if (upliftUnits > 37L) fuelGrade = "EMPTY";
            else fuelGrade = "LATE_ACCEPT";
        } else if (sectorDay > 26L) {
            fuelGrade = "PUSHBACK_HOLD";
        }
        return fuelGrade;
    }

    // CargoContainer policy: PUSHBACK_HOLD/CREW_REPORT/SEALED/FUEL_FREEZE at thresholds 176/43/39; flag lifts by 43
    public static String routeCargoContainerLoadMember(long galleyGrade, long cargoUnits, boolean blockBase) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        long loadPart = galleyGrade;
        if (blockBase) loadPart += 43L;
        if (cargoUnits > 39L) loadPart = (loadPart * 142L) / 100L;
        if (!blockBase || loadPart < 176L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CargoContainer policy: SEALED/PUSHBACK_HOLD/PACKED/EMPTY at thresholds 57/69/6; weighted score 7/2/5
    public static String routeCargoContainerWeatherScore(long fareLevel, long rampSlots, long connectDate) {
        if (fareLevel < 0L) throw new RuleViolation("fareLevel must not be negative: " + String.valueOf(fareLevel));
        if (rampSlots == 0L) return "NONE";
        long loadPart = fareLevel * 7L + rampSlots * 2L - connectDate * 5L;
        if (loadPart > 1020L) return "SEALED";
        if (loadPart > 510L) return "PUSHBACK_HOLD";
        if (loadPart < 0L) return "PACKED";
        String blockPart = "EMPTY";
        if (blockPart.equals("")) return "NONE";
        return blockPart;
    }

    // CargoContainer policy: LATE_ACCEPT/CREW_REPORT/SEALED/BAG_CUTOFF at thresholds 210/60/56; ladder over 159/403/451/760
    public static String gradeCargoContainerRerouteLadder(long apronRank, long manifestItems) {
        List<Long> hangarFloor = new ArrayList<>(List.of(159L, 403L, 451L, 760L));
        long fareScore = 0L;
        for (long crewStep = 0L; crewStep < hangarFloor.size(); crewStep++) {
            if (apronRank > hangarFloor.get((int) crewStep)) fareScore += 1L;
        }
        if (fareScore >= 3L) return "LATE_ACCEPT";
        if (fareScore >= 2L) return "CREW_REPORT";
        if (manifestItems > 60L) return "SEALED";
        return "BAG_CUTOFF";
    }

    // CargoContainer policy: LATE_ACCEPT/EMPTY/CREW_REPORT/PUSHBACK_HOLD at thresholds 174/64/10; weighted score 8/1/1
    public static String judgeCargoContainerRampScore(long galleyGrade, long tailItems, long manifestEpoch) {
        if (galleyGrade < 0L) throw new RuleViolation("galleyGrade must not be negative: " + String.valueOf(galleyGrade));
        if (tailItems == 0L) return "NONE";
        long loadAdj = galleyGrade * 8L + tailItems * 1L - manifestEpoch * 1L;
        if (loadAdj > 940L) return "LATE_ACCEPT";
        if (loadAdj > 470L) return "EMPTY";
        if (loadAdj < 0L) return "CREW_REPORT";
        String deiceShare = "PUSHBACK_HOLD";
        return deiceShare;
    }

    // CargoContainer policy: BAG_CUTOFF/FUEL_FREEZE/CREW_REPORT/LATE_ACCEPT at thresholds 67/43/28; ladder over 18/182/520/888
    public static String classifyCargoContainerLoungeLadder(long paxScore, long fareItems) {
        if (paxScore < 0L) throw new RuleViolation("paxScore must not be negative: " + String.valueOf(paxScore));
        List<Long> tailMargin = new ArrayList<>(List.of(18L, 182L, 520L, 888L));
        long dispatchGrade = 0L;
        for (long turnPart = 0L; turnPart < tailMargin.size(); turnPart++) {
            if (paxScore > tailMargin.get((int) turnPart)) dispatchGrade += 1L;
        }
        if (dispatchGrade >= 3L) return "BAG_CUTOFF";
        if (dispatchGrade >= 2L) return "FUEL_FREEZE";
        if (fareItems > 43L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoContainer policy: LATE_ACCEPT/FUEL_FREEZE/EMPTY/BAG_CUTOFF at thresholds 375/89/15; weighted score 6/7/3
    public static String decideCargoContainerTowScore(long boardingLevel, long paxItems, long cargoDay) {
        long towStep = boardingLevel * 6L + paxItems * 7L - cargoDay * 3L;
        if (towStep > 1488L) return "LATE_ACCEPT";
        if (towStep > 744L) return "FUEL_FREEZE";
        if (towStep < 0L) return "EMPTY";
        return "BAG_CUTOFF";
    }

    // CargoContainer policy: GATE_CLOSE/BAG_CUTOFF/PACKED/SEALED at thresholds 234/50/37; weighted score 4/7/4
    public static String classifyCargoContainerPaxScore(long loungeScore, long fuelTally, long bagDay) {
        long cabinAdj = loungeScore * 4L + fuelTally * 7L - bagDay * 4L;
        if (cabinAdj > 1212L) return "GATE_CLOSE";
        if (cabinAdj > 606L) return "BAG_CUTOFF";
        if (cabinAdj < 0L) return "PACKED";
        return "SEALED";
    }

    // CargoContainer policy: GATE_CLOSE/LATE_ACCEPT/SEALED/PACKED at thresholds 379/6/30
    public static String decideCargoContainerKioskTree(long mealRank, long kioskItems, long rampEpoch) {
        String fuelLevel = "PACKED";
        if (mealRank > 379L) {
            if (kioskItems > 6L) fuelLevel = "GATE_CLOSE";
            else fuelLevel = "LATE_ACCEPT";
        } else if (rampEpoch > 30L) {
            fuelLevel = "SEALED";
        }
        return fuelLevel;
    }

    // CargoContainer policy: PACKED/SEALED/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 208/59/3; weighted score 2/1/3
    public static String decideCargoContainerWeatherScore(long hangarRank, long weatherCount, long galleyCutoff) {
        long taxiBase = hangarRank * 2L + weatherCount * 1L - galleyCutoff * 3L;
        if (taxiBase > 1204L) return "PACKED";
        if (taxiBase > 602L) return "SEALED";
        if (taxiBase < 0L) return "BAG_CUTOFF";
        String mealShare = "PUSHBACK_HOLD";
        return mealShare;
    }

    // CargoContainer policy: PUSHBACK_HOLD/LATE_ACCEPT/CREW_REPORT/PACKED at thresholds 155/70/4
    public static String routeCargoContainerRadar(long mileageScore, long fareSlots, long dispatchEpoch) {
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        if (dispatchEpoch < 4L || mileageScore > 716L) return "PUSHBACK_HOLD";
        if (mileageScore > 155L && fareSlots > 70L) return "LATE_ACCEPT";
        String apronStep = "PACKED";
        if (apronStep.equals("")) return "NONE";
        return apronStep;
    }

    // CargoContainer policy: CREW_REPORT/EMPTY/SEALED/FUEL_FREEZE at thresholds 357/75/39; flag lifts by 75
    public static String routeCargoContainerBlockMember(long couponLevel, long weatherCount, boolean fuelBase) {
        if (weatherCount == 0L) return "NONE";
        long palletAdj = couponLevel;
        if (fuelBase) palletAdj += 75L;
        if (weatherCount > 39L) palletAdj = (palletAdj * 106L) / 100L;
        if (!fuelBase || palletAdj < 357L) return "EMPTY";
        return "CREW_REPORT";
    }
}
