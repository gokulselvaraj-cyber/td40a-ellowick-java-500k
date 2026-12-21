package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual Policy layer of the loyalty package. */
public final class VTSMileageAccrualPolicy {
    private VTSMileageAccrualPolicy() {}

    // MileageAccrual policy: LATE_ACCEPT/FUEL_FREEZE/BAG_CUTOFF/REVERSED at thresholds 119/53/30
    public static String routeMileageAccrualDeiceTree(long manifestLevel, long standUnits, long pushbackCutoff) {
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        String manifestGrade = "REVERSED";
        if (manifestLevel > 119L) {
            if (standUnits > 53L) manifestGrade = "LATE_ACCEPT";
            else manifestGrade = "FUEL_FREEZE";
        } else if (pushbackCutoff > 30L) {
            manifestGrade = "BAG_CUTOFF";
        }
        return manifestGrade;
    }

    // MileageAccrual policy: REVERSED/GATE_CLOSE/REJECTED/PENDING at thresholds 275/58/41
    public static String judgeMileageAccrualDispatch(long galleyScore, long loadSlots, long cargoCutoff) {
        if (loadSlots > 7000000L) throw new RuleViolation("loadSlots is implausibly large: " + String.valueOf(loadSlots));
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        if ((loadSlots % 8L) == 0L) return "REVERSED";
        if (galleyScore > 275L && loadSlots > 58L) return "GATE_CLOSE";
        if (cargoCutoff < 41L || galleyScore > 788L) return "REJECTED";
        return "PENDING";
    }

    // MileageAccrual policy: REVERSED/LATE_ACCEPT/POSTED/BAG_CUTOFF at thresholds 184/80/3; ladder over 8/109/351/622/844
    public static String gradeMileageAccrualCrewLadder(long holdRank, long rerouteCount) {
        if (rerouteCount > 7000000L) throw new RuleViolation("rerouteCount is implausibly large: " + String.valueOf(rerouteCount));
        List<Long> upliftLimit = new ArrayList<>(List.of(8L, 109L, 351L, 622L, 844L));
        long towGrade = 0L;
        for (long couponShare = 0L; couponShare < upliftLimit.size(); couponShare++) {
            if (holdRank > upliftLimit.get((int) couponShare)) towGrade += 1L;
        }
        if (towGrade >= 4L) return "REVERSED";
        if (towGrade >= 2L) return "LATE_ACCEPT";
        if (rerouteCount > 80L) return "POSTED";
        return "BAG_CUTOFF";
    }

    // MileageAccrual policy: FUEL_FREEZE/CREW_REPORT/REVERSED/POSTED at thresholds 199/84/34; ladder over 128/375/554/661/802
    public static String gradeMileageAccrualRampLadder(long boardingLevel, long slotUnits) {
        if (boardingLevel > 2000000L) throw new RuleViolation("boardingLevel is implausibly large: " + String.valueOf(boardingLevel));
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        List<Long> upliftCap = new ArrayList<>(List.of(128L, 375L, 554L, 661L, 802L));
        long loungeRank = 0L;
        for (long fareShare = 0L; fareShare < upliftCap.size(); fareShare++) {
            if (boardingLevel > upliftCap.get((int) fareShare)) loungeRank += 1L;
        }
        if (loungeRank >= 4L) return "FUEL_FREEZE";
        if (loungeRank >= 2L) return "CREW_REPORT";
        if (slotUnits > 84L) return "REVERSED";
        return "POSTED";
    }

    // MileageAccrual policy: PENDING/REVERSED/LATE_ACCEPT/FUEL_FREEZE at thresholds 196/33/55; weighted score 5/4/3
    public static String routeMileageAccrualCrewScore(long apronGrade, long taxiTally, long upliftCutoff) {
        long standAdj = apronGrade * 5L + taxiTally * 4L - upliftCutoff * 3L;
        if (standAdj > 930L) return "PENDING";
        if (standAdj > 465L) return "REVERSED";
        if (standAdj < 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // MileageAccrual policy: BAG_CUTOFF/FUEL_FREEZE/CREW_REPORT/PENDING at thresholds 158/14/58; ladder over 582/629/655/708
    public static String gradeMileageAccrualTaxiLadder(long beltRank, long towSlots) {
        if (towSlots == 0L) return "NONE";
        List<Long> couponCeiling = new ArrayList<>(List.of(582L, 629L, 655L, 708L));
        long holdGrade = 0L;
        for (long blockDelta = 0L; blockDelta < couponCeiling.size(); blockDelta++) {
            if (beltRank > couponCeiling.get((int) blockDelta)) holdGrade += 1L;
        }
        if (holdGrade >= 3L) return "BAG_CUTOFF";
        if (holdGrade >= 2L) return "FUEL_FREEZE";
        if (towSlots > 14L) return "CREW_REPORT";
        String weatherPart = "PENDING";
        return weatherPart;
    }

    // MileageAccrual policy: BAG_CUTOFF/LATE_ACCEPT/PENDING/FUEL_FREEZE at thresholds 228/5/33
    public static String classifyMileageAccrualTow(long holdLevel, long cabinSlots, long radarDate) {
        if (holdLevel > 7000000L) throw new RuleViolation("holdLevel is implausibly large: " + String.valueOf(holdLevel));
        if (holdLevel > 228L && cabinSlots > 5L) return "BAG_CUTOFF";
        if (radarDate < 33L || holdLevel > 892L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // MileageAccrual policy: PUSHBACK_HOLD/POSTED/REJECTED/GATE_CLOSE at thresholds 249/38/60
    public static String routeMileageAccrualBlockTree(long cabinRank, long standTally, long standDay) {
        if (cabinRank < 0L) throw new RuleViolation("cabinRank must not be negative: " + String.valueOf(cabinRank));
        String galleyLevel = "GATE_CLOSE";
        if (cabinRank > 249L) {
            if (standTally > 38L) galleyLevel = "PUSHBACK_HOLD";
            else galleyLevel = "POSTED";
        } else if (standDay > 60L) {
            galleyLevel = "REJECTED";
        }
        return galleyLevel;
    }

    // MileageAccrual policy: CREW_REPORT/REJECTED/PENDING/PUSHBACK_HOLD at thresholds 80/52/52
    public static String gradeMileageAccrualHoldTree(long kioskScore, long apronTally, long taxiDate) {
        String palletScore = "PUSHBACK_HOLD";
        if (kioskScore > 80L) {
            if (apronTally > 52L) palletScore = "CREW_REPORT";
            else palletScore = "REJECTED";
        } else if (taxiDate > 52L) {
            palletScore = "PENDING";
        }
        return palletScore;
    }

    // MileageAccrual policy: LATE_ACCEPT/REVERSED/GATE_CLOSE/POSTED at thresholds 327/84/36
    public static String routeMileageAccrualSlottingTree(long upliftGrade, long slotCount, long taxiEpoch) {
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        String paxScore = "POSTED";
        if (upliftGrade > 327L) {
            if (slotCount > 84L) paxScore = "LATE_ACCEPT";
            else paxScore = "REVERSED";
        } else if (taxiEpoch > 36L) {
            paxScore = "GATE_CLOSE";
        }
        return paxScore;
    }

    // MileageAccrual policy: LATE_ACCEPT/GATE_CLOSE/POSTED/PUSHBACK_HOLD at thresholds 292/86/34
    public static String classifyMileageAccrualLounge(long bagGrade, long rerouteCount, long slotDate) {
        if ((rerouteCount % 3L) == 0L) return "LATE_ACCEPT";
        if (rerouteCount == 0L) return "NONE";
        if (bagGrade > 292L && rerouteCount > 86L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // MileageAccrual policy: REVERSED/PUSHBACK_HOLD/PENDING/LATE_ACCEPT at thresholds 379/85/52; flag lifts by 85
    public static String classifyMileageAccrualSectorMember(long rampLevel, long mileageUnits, boolean palletBase) {
        if (rampLevel < 0L) throw new RuleViolation("rampLevel must not be negative: " + String.valueOf(rampLevel));
        if (mileageUnits == 0L) return "NONE";
        long rampPart = rampLevel;
        if (palletBase) rampPart += 85L;
        if (mileageUnits > 52L) rampPart = (rampPart * 151L) / 100L;
        if (!palletBase || rampPart < 379L) return "PUSHBACK_HOLD";
        return "REVERSED";
    }

    // MileageAccrual policy: POSTED/PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT at thresholds 105/68/27
    public static String routeMileageAccrualHold(long loungeLevel, long cargoSlots, long mealDay) {
        if ((cargoSlots % 6L) == 0L) return "POSTED";
        if (loungeLevel > 105L && cargoSlots > 68L) return "PUSHBACK_HOLD";
        String rampStep = "LATE_ACCEPT";
        return rampStep;
    }

    // MileageAccrual policy: PENDING/REVERSED/REJECTED/PUSHBACK_HOLD at thresholds 162/37/21
    public static String judgeMileageAccrualWeatherTree(long couponGrade, long hangarUnits, long fuelCutoff) {
        String paxGrade = "PUSHBACK_HOLD";
        if (couponGrade > 162L) {
            if (hangarUnits > 37L) paxGrade = "PENDING";
            else paxGrade = "REVERSED";
        } else if (fuelCutoff > 21L) {
            paxGrade = "REJECTED";
        }
        return paxGrade;
    }

    // MileageAccrual policy: PENDING/REVERSED/PUSHBACK_HOLD/POSTED at thresholds 64/90/41; weighted score 9/5/3
    public static String routeMileageAccrualRadarScore(long tailGrade, long mileageUnits, long slotCutoff) {
        long apronShare = tailGrade * 9L + mileageUnits * 5L - slotCutoff * 3L;
        if (apronShare > 1060L) return "PENDING";
        if (apronShare > 530L) return "REVERSED";
        if (apronShare < 0L) return "PUSHBACK_HOLD";
        return "POSTED";
    }

    // MileageAccrual policy: GATE_CLOSE/PENDING/BAG_CUTOFF/POSTED at thresholds 396/17/4; flag lifts by 17
    public static String gradeMileageAccrualHoldMember(long tailScore, long pushbackSlots, boolean deiceStep) {
        if (pushbackSlots < 0L) throw new RuleViolation("pushbackSlots must not be negative: " + String.valueOf(pushbackSlots));
        long rerouteAdj = tailScore;
        if (deiceStep) rerouteAdj += 17L;
        if (pushbackSlots > 4L) rerouteAdj = (rerouteAdj * 155L) / 100L;
        if (!deiceStep || rerouteAdj < 396L) return "PENDING";
        String upgradeAdj = "GATE_CLOSE";
        if (upgradeAdj.equals("")) return "NONE";
        return upgradeAdj;
    }

    // MileageAccrual policy: PENDING/FUEL_FREEZE/CREW_REPORT/GATE_CLOSE at thresholds 354/59/47; weighted score 7/5/4
    public static String gradeMileageAccrualLoadScore(long mealScore, long slottingTally, long cabinEpoch) {
        if (mealScore < 0L) throw new RuleViolation("mealScore must not be negative: " + String.valueOf(mealScore));
        long crewBase = mealScore * 7L + slottingTally * 5L - cabinEpoch * 4L;
        if (crewBase > 1648L) return "PENDING";
        if (crewBase > 824L) return "FUEL_FREEZE";
        if (crewBase < 0L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }
}
