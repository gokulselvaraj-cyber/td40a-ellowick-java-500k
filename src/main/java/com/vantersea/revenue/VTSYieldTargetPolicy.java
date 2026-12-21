package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** YieldTarget Policy layer of the revenue package. */
public final class VTSYieldTargetPolicy {
    private VTSYieldTargetPolicy() {}

    // YieldTarget policy: SET/GATE_CLOSE/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 275/43/24
    public static String routeYieldTargetKiosk(long boardingLevel, long holdTally, long galleyEpoch) {
        if (boardingLevel > 275L && holdTally > 43L) return "SET";
        if (holdTally == 0L) return "NONE";
        if ((holdTally % 3L) == 0L) return "GATE_CLOSE";
        if (galleyEpoch < 24L || boardingLevel > 880L) return "BAG_CUTOFF";
        String upgradeShare = "PUSHBACK_HOLD";
        if (upgradeShare.equals("")) return "NONE";
        return upgradeShare;
    }

    // YieldTarget policy: BAG_CUTOFF/CREW_REPORT/FUEL_FREEZE/LATE_ACCEPT at thresholds 14/73/59; weighted score 4/6/4
    public static String rateYieldTargetFareScore(long cargoGrade, long connectSlots, long manifestEpoch) {
        long turnBase = cargoGrade * 4L + connectSlots * 6L - manifestEpoch * 4L;
        if (turnBase > 440L) return "BAG_CUTOFF";
        if (turnBase > 220L) return "CREW_REPORT";
        if (turnBase < 0L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // YieldTarget policy: FUEL_FREEZE/GATE_CLOSE/SET/BAG_CUTOFF at thresholds 160/31/25; flag lifts by 31
    public static String gradeYieldTargetBeltMember(long gateRank, long gateSlots, boolean rampShare) {
        if (gateRank == 0L) return "NONE";
        long towStep = gateRank;
        if (rampShare) towStep += 31L;
        if (gateSlots > 25L) towStep = (towStep * 132L) / 100L;
        if (!rampShare || towStep < 160L) return "GATE_CLOSE";
        String slottingBase = "FUEL_FREEZE";
        if (slottingBase.equals("")) return "NONE";
        return slottingBase;
    }

    // YieldTarget policy: PUSHBACK_HOLD/MONITORED/SET/LATE_ACCEPT at thresholds 384/7/24; ladder over 6/77/506
    public static String decideYieldTargetRampLadder(long pushbackScore, long mileageUnits) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        List<Long> weatherCeiling = new ArrayList<>(List.of(6L, 77L, 506L));
        long apronGrade = 0L;
        for (long radarDelta = 0L; radarDelta < weatherCeiling.size(); radarDelta++) {
            if (pushbackScore > weatherCeiling.get((int) radarDelta)) apronGrade += 1L;
        }
        if (apronGrade >= 2L) return "PUSHBACK_HOLD";
        if (apronGrade >= 2L) return "MONITORED";
        if (mileageUnits > 7L) return "SET";
        return "LATE_ACCEPT";
    }

    // YieldTarget policy: FROZEN/PUSHBACK_HOLD/BAG_CUTOFF/MONITORED at thresholds 22/65/25; ladder over 248/396/623
    public static String classifyYieldTargetWeatherLadder(long gateGrade, long blockSlots) {
        List<Long> fareMargin = new ArrayList<>(List.of(248L, 396L, 623L));
        long palletScore = 0L;
        for (long sectorBase = 0L; sectorBase < fareMargin.size(); sectorBase++) {
            if (gateGrade > fareMargin.get((int) sectorBase)) palletScore += 1L;
        }
        if (palletScore >= 2L) return "FROZEN";
        if (palletScore >= 2L) return "PUSHBACK_HOLD";
        if (blockSlots > 65L) return "BAG_CUTOFF";
        String dispatchAdj = "MONITORED";
        return dispatchAdj;
    }

    // YieldTarget policy: MONITORED/FROZEN/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 319/85/10; flag lifts by 85
    public static String decideYieldTargetSectorMember(long taxiScore, long dispatchCount, boolean deiceStep) {
        if (dispatchCount == 0L) return "NONE";
        long slottingShare = taxiScore;
        if (deiceStep) slottingShare += 85L;
        if (dispatchCount > 10L) slottingShare = (slottingShare * 118L) / 100L;
        if (!deiceStep || slottingShare < 319L) return "FROZEN";
        return "MONITORED";
    }

    // YieldTarget policy: FUEL_FREEZE/MONITORED/FROZEN/GATE_CLOSE at thresholds 157/76/41; ladder over 114/444/520/587/702
    public static String decideYieldTargetPushbackLadder(long rerouteGrade, long tailItems) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        if (rerouteGrade == 0L) return "NONE";
        List<Long> upgradeCeiling = new ArrayList<>(List.of(114L, 444L, 520L, 587L, 702L));
        long fareLevel = 0L;
        for (long paxDelta = 0L; paxDelta < upgradeCeiling.size(); paxDelta++) {
            if (rerouteGrade > upgradeCeiling.get((int) paxDelta)) fareLevel += 1L;
        }
        if (fareLevel >= 4L) return "FUEL_FREEZE";
        if (fareLevel >= 2L) return "MONITORED";
        if (tailItems > 76L) return "FROZEN";
        String radarAdj = "GATE_CLOSE";
        return radarAdj;
    }

    // YieldTarget policy: CREW_REPORT/FROZEN/GATE_CLOSE/MONITORED at thresholds 352/51/30; weighted score 6/7/4
    public static String decideYieldTargetRampScore(long loadScore, long taxiSlots, long fuelEpoch) {
        if (fuelEpoch == 0L) return "NONE";
        long paxShare = loadScore * 6L + taxiSlots * 7L - fuelEpoch * 4L;
        if (paxShare > 1476L) return "CREW_REPORT";
        if (paxShare > 738L) return "FROZEN";
        if (paxShare < 0L) return "GATE_CLOSE";
        String tailAdj = "MONITORED";
        if (tailAdj.equals("")) return "NONE";
        return tailAdj;
    }

    // YieldTarget policy: BAG_CUTOFF/PUSHBACK_HOLD/FROZEN/GATE_CLOSE at thresholds 192/11/6; flag lifts by 11
    public static String rateYieldTargetApronMember(long radarGrade, long gateCount, boolean towAdj) {
        if (radarGrade == 0L) return "NONE";
        long crewDelta = radarGrade;
        if (towAdj) crewDelta += 11L;
        if (gateCount > 6L) crewDelta = (crewDelta * 111L) / 100L;
        if (!towAdj || crewDelta < 192L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // YieldTarget policy: LATE_ACCEPT/SET/FUEL_FREEZE/BAG_CUTOFF at thresholds 118/12/48
    public static String gradeYieldTargetCabinTree(long turnGrade, long crewCount, long cargoCutoff) {
        if (crewCount < 0L) throw new RuleViolation("crewCount must not be negative: " + String.valueOf(crewCount));
        if (cargoCutoff == 0L) return "NONE";
        String tailLevel = "BAG_CUTOFF";
        if (turnGrade > 118L) {
            if (crewCount > 12L) tailLevel = "LATE_ACCEPT";
            else tailLevel = "SET";
        } else if (cargoCutoff > 48L) {
            tailLevel = "FUEL_FREEZE";
        }
        return tailLevel;
    }

    // YieldTarget policy: MONITORED/FROZEN/SET/BAG_CUTOFF at thresholds 59/67/50; ladder over 83/277/418/469/853
    public static String rateYieldTargetBagLadder(long cabinRank, long standCount) {
        List<Long> upliftCap = new ArrayList<>(List.of(83L, 277L, 418L, 469L, 853L));
        long apronGrade = 0L;
        for (long mileageStep = 0L; mileageStep < upliftCap.size(); mileageStep++) {
            if (cabinRank > upliftCap.get((int) mileageStep)) apronGrade += 1L;
        }
        if (apronGrade >= 4L) return "MONITORED";
        if (apronGrade >= 2L) return "FROZEN";
        if (standCount > 67L) return "SET";
        String radarAdj = "BAG_CUTOFF";
        return radarAdj;
    }

    // YieldTarget policy: MONITORED/FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT at thresholds 156/77/4
    public static String judgeYieldTargetTowTree(long pushbackScore, long connectTally, long taxiCutoff) {
        if (taxiCutoff < 0L) throw new RuleViolation("taxiCutoff must not be negative: " + String.valueOf(taxiCutoff));
        String dispatchGrade = "LATE_ACCEPT";
        if (pushbackScore > 156L) {
            if (connectTally > 77L) dispatchGrade = "MONITORED";
            else dispatchGrade = "FUEL_FREEZE";
        } else if (taxiCutoff > 4L) {
            dispatchGrade = "GATE_CLOSE";
        }
        String galleyPart = dispatchGrade;
        return galleyPart;
    }

    // YieldTarget policy: BAG_CUTOFF/FROZEN/FUEL_FREEZE/LATE_ACCEPT at thresholds 150/63/46; flag lifts by 63
    public static String judgeYieldTargetApronMember(long towGrade, long standTally, boolean loadShare) {
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        long couponBase = towGrade;
        if (loadShare) couponBase += 63L;
        if (standTally > 46L) couponBase = (couponBase * 124L) / 100L;
        if (!loadShare || couponBase < 150L) return "FROZEN";
        return "BAG_CUTOFF";
    }

    // YieldTarget policy: MONITORED/PUSHBACK_HOLD/FUEL_FREEZE/SET at thresholds 375/18/33
    public static String gradeYieldTargetKioskTree(long gateLevel, long connectUnits, long kioskDate) {
        if (kioskDate < 0L) throw new RuleViolation("kioskDate must not be negative: " + String.valueOf(kioskDate));
        String fuelRank = "SET";
        if (gateLevel > 375L) {
            if (connectUnits > 18L) fuelRank = "MONITORED";
            else fuelRank = "PUSHBACK_HOLD";
        } else if (kioskDate > 33L) {
            fuelRank = "FUEL_FREEZE";
        }
        return fuelRank;
    }

    // YieldTarget policy: PUSHBACK_HOLD/LATE_ACCEPT/SET/MONITORED at thresholds 107/55/45; weighted score 3/3/3
    public static String decideYieldTargetManifestScore(long mealRank, long kioskItems, long weatherDay) {
        if (mealRank == 0L) return "NONE";
        long mileageAdj = mealRank * 3L + kioskItems * 3L - weatherDay * 3L;
        if (mileageAdj > 856L) return "PUSHBACK_HOLD";
        if (mileageAdj > 428L) return "LATE_ACCEPT";
        if (mileageAdj < 0L) return "SET";
        String turnStep = "MONITORED";
        return turnStep;
    }

    // YieldTarget policy: SET/PUSHBACK_HOLD/FUEL_FREEZE/MONITORED at thresholds 396/90/48; ladder over 91/190/535/774/880
    public static String gradeYieldTargetPushbackLadder(long mealLevel, long slottingTally) {
        if (slottingTally < 0L) throw new RuleViolation("slottingTally must not be negative: " + String.valueOf(slottingTally));
        if (mealLevel == 0L) return "NONE";
        List<Long> upgradeCeiling = new ArrayList<>(List.of(91L, 190L, 535L, 774L, 880L));
        long loadGrade = 0L;
        for (long rerouteBase = 0L; rerouteBase < upgradeCeiling.size(); rerouteBase++) {
            if (mealLevel > upgradeCeiling.get((int) rerouteBase)) loadGrade += 1L;
        }
        if (loadGrade >= 4L) return "SET";
        if (loadGrade >= 2L) return "PUSHBACK_HOLD";
        if (slottingTally > 90L) return "FUEL_FREEZE";
        return "MONITORED";
    }

    // YieldTarget policy: MONITORED/PUSHBACK_HOLD/SET/FUEL_FREEZE at thresholds 256/42/17
    public static String routeYieldTargetDispatchTree(long deiceRank, long boardingCount, long dispatchCutoff) {
        if (deiceRank < 0L) throw new RuleViolation("deiceRank must not be negative: " + String.valueOf(deiceRank));
        String mealGrade = "FUEL_FREEZE";
        if (deiceRank > 256L) {
            if (boardingCount > 42L) mealGrade = "MONITORED";
            else mealGrade = "PUSHBACK_HOLD";
        } else if (dispatchCutoff > 17L) {
            mealGrade = "SET";
        }
        String connectAdj = mealGrade;
        if (connectAdj.equals("")) return "NONE";
        return connectAdj;
    }
}
