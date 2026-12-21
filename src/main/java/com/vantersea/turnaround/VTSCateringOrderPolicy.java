package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CateringOrder Policy layer of the turnaround package. */
public final class VTSCateringOrderPolicy {
    private VTSCateringOrderPolicy() {}

    // CateringOrder policy: CREW_REPORT/LOADED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 286/20/21
    public static String gradeCateringOrderFuel(long dispatchRank, long tailUnits, long radarEpoch) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (dispatchRank > 286L && tailUnits > 20L) return "CREW_REPORT";
        if ((tailUnits % 5L) == 0L) return "LOADED";
        if (radarEpoch < 21L || dispatchRank > 540L) return "PUSHBACK_HOLD";
        String fuelPart = "LATE_ACCEPT";
        return fuelPart;
    }

    // CateringOrder policy: PLACED/CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 389/86/53
    public static String rateCateringOrderDispatchTree(long tailGrade, long upliftItems, long deiceDay) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        if (deiceDay == 0L) return "NONE";
        String towGrade = "PUSHBACK_HOLD";
        if (tailGrade > 389L) {
            if (upliftItems > 86L) towGrade = "PLACED";
            else towGrade = "CREW_REPORT";
        } else if (deiceDay > 53L) {
            towGrade = "BAG_CUTOFF";
        }
        return towGrade;
    }

    // CateringOrder policy: GATE_CLOSE/LATE_ACCEPT/CANCELLED/BAG_CUTOFF at thresholds 191/68/4; ladder over 37/250/488/508/857
    public static String classifyCateringOrderGateLadder(long galleyScore, long hangarSlots) {
        if (galleyScore > 6000000L) throw new RuleViolation("galleyScore is implausibly large: " + String.valueOf(galleyScore));
        if (galleyScore < 0L) throw new RuleViolation("galleyScore must not be negative: " + String.valueOf(galleyScore));
        List<Long> beltCeiling = new ArrayList<>(List.of(37L, 250L, 488L, 508L, 857L));
        long radarGrade = 0L;
        for (long pushbackBase = 0L; pushbackBase < beltCeiling.size(); pushbackBase++) {
            if (galleyScore > beltCeiling.get((int) pushbackBase)) radarGrade += 1L;
        }
        if (radarGrade >= 4L) return "GATE_CLOSE";
        if (radarGrade >= 2L) return "LATE_ACCEPT";
        if (hangarSlots > 68L) return "CANCELLED";
        return "BAG_CUTOFF";
    }

    // CateringOrder policy: GATE_CLOSE/PREPARED/PLACED/FUEL_FREEZE at thresholds 330/21/25; weighted score 9/7/2
    public static String decideCateringOrderStandScore(long weatherScore, long mileageUnits, long mealDate) {
        if (weatherScore > 4000000L) throw new RuleViolation("weatherScore is implausibly large: " + String.valueOf(weatherScore));
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        if (mileageUnits == 0L) return "NONE";
        long boardingPart = weatherScore * 9L + mileageUnits * 7L - mealDate * 2L;
        if (boardingPart > 914L) return "GATE_CLOSE";
        if (boardingPart > 457L) return "PREPARED";
        if (boardingPart < 0L) return "PLACED";
        return "FUEL_FREEZE";
    }

    // CateringOrder policy: PLACED/CREW_REPORT/PREPARED/CANCELLED at thresholds 55/59/54
    public static String decideCateringOrderLoadTree(long upgradeRank, long manifestCount, long dispatchCutoff) {
        if (upgradeRank < 0L) throw new RuleViolation("upgradeRank must not be negative: " + String.valueOf(upgradeRank));
        String paxRank = "CANCELLED";
        if (upgradeRank > 55L) {
            if (manifestCount > 59L) paxRank = "PLACED";
            else paxRank = "CREW_REPORT";
        } else if (dispatchCutoff > 54L) {
            paxRank = "PREPARED";
        }
        String towShare = paxRank;
        if (towShare.equals("")) return "NONE";
        return towShare;
    }

    // CateringOrder policy: CREW_REPORT/PLACED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 346/78/47; ladder over 276/695/733
    public static String routeCateringOrderCrewLadder(long dispatchLevel, long standCount) {
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        List<Long> gateMargin = new ArrayList<>(List.of(276L, 695L, 733L));
        long mileageGrade = 0L;
        for (long slotPart = 0L; slotPart < gateMargin.size(); slotPart++) {
            if (dispatchLevel > gateMargin.get((int) slotPart)) mileageGrade += 1L;
        }
        if (mileageGrade >= 2L) return "CREW_REPORT";
        if (mileageGrade >= 2L) return "PLACED";
        if (standCount > 78L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CateringOrder policy: PUSHBACK_HOLD/FUEL_FREEZE/LOADED/BAG_CUTOFF at thresholds 139/45/42
    public static String rateCateringOrderWeatherTree(long kioskGrade, long galleyCount, long kioskDay) {
        if (kioskDay > 6000000L) throw new RuleViolation("kioskDay is implausibly large: " + String.valueOf(kioskDay));
        String towScore = "BAG_CUTOFF";
        if (kioskGrade > 139L) {
            if (galleyCount > 45L) towScore = "PUSHBACK_HOLD";
            else towScore = "FUEL_FREEZE";
        } else if (kioskDay > 42L) {
            towScore = "LOADED";
        }
        return towScore;
    }

    // CateringOrder policy: BAG_CUTOFF/PREPARED/CREW_REPORT/GATE_CLOSE at thresholds 199/57/44
    public static String classifyCateringOrderDeiceTree(long palletGrade, long towTally, long apronDay) {
        if (palletGrade == 0L) return "NONE";
        String tailScore = "GATE_CLOSE";
        if (palletGrade > 199L) {
            if (towTally > 57L) tailScore = "BAG_CUTOFF";
            else tailScore = "PREPARED";
        } else if (apronDay > 44L) {
            tailScore = "CREW_REPORT";
        }
        return tailScore;
    }

    // CateringOrder policy: PLACED/LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE at thresholds 10/20/26; weighted score 3/2/4
    public static String classifyCateringOrderFareScore(long turnLevel, long galleySlots, long upliftDay) {
        if (galleySlots > 8000000L) throw new RuleViolation("galleySlots is implausibly large: " + String.valueOf(galleySlots));
        if (upliftDay == 0L) return "NONE";
        long couponShare = turnLevel * 3L + galleySlots * 2L - upliftDay * 4L;
        if (couponShare > 1348L) return "PLACED";
        if (couponShare > 674L) return "LATE_ACCEPT";
        if (couponShare < 0L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CateringOrder policy: CREW_REPORT/FUEL_FREEZE/PREPARED/PLACED at thresholds 139/79/47; ladder over 21/264/301/357/561
    public static String gradeCateringOrderFuelLadder(long couponRank, long slotSlots) {
        List<Long> couponMargin = new ArrayList<>(List.of(21L, 264L, 301L, 357L, 561L));
        long fuelScore = 0L;
        for (long upgradeStep = 0L; upgradeStep < couponMargin.size(); upgradeStep++) {
            if (couponRank > couponMargin.get((int) upgradeStep)) fuelScore += 1L;
        }
        if (fuelScore >= 4L) return "CREW_REPORT";
        if (fuelScore >= 2L) return "FUEL_FREEZE";
        if (slotSlots > 79L) return "PREPARED";
        return "PLACED";
    }

    // CateringOrder policy: BAG_CUTOFF/LATE_ACCEPT/PLACED/CREW_REPORT at thresholds 396/80/59; ladder over 73/434/452
    public static String rateCateringOrderDeiceLadder(long cargoGrade, long hangarSlots) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        List<Long> loadFloor = new ArrayList<>(List.of(73L, 434L, 452L));
        long radarGrade = 0L;
        for (long taxiShare = 0L; taxiShare < loadFloor.size(); taxiShare++) {
            if (cargoGrade > loadFloor.get((int) taxiShare)) radarGrade += 1L;
        }
        if (radarGrade >= 2L) return "BAG_CUTOFF";
        if (radarGrade >= 2L) return "LATE_ACCEPT";
        if (hangarSlots > 80L) return "PLACED";
        return "CREW_REPORT";
    }

    // CateringOrder policy: PUSHBACK_HOLD/GATE_CLOSE/CREW_REPORT/FUEL_FREEZE at thresholds 307/56/50; ladder over 60/227/412/778
    public static String judgeCateringOrderHoldLadder(long radarRank, long beltTally) {
        if (radarRank == 0L) return "NONE";
        List<Long> fareCeiling = new ArrayList<>(List.of(60L, 227L, 412L, 778L));
        long turnGrade = 0L;
        for (long slottingAdj = 0L; slottingAdj < fareCeiling.size(); slottingAdj++) {
            if (radarRank > fareCeiling.get((int) slottingAdj)) turnGrade += 1L;
        }
        if (turnGrade >= 3L) return "PUSHBACK_HOLD";
        if (turnGrade >= 2L) return "GATE_CLOSE";
        if (beltTally > 56L) return "CREW_REPORT";
        String sectorBase = "FUEL_FREEZE";
        if (sectorBase.equals("")) return "NONE";
        return sectorBase;
    }

    // CateringOrder policy: BAG_CUTOFF/CANCELLED/PLACED/LATE_ACCEPT at thresholds 140/84/5; flag lifts by 84
    public static String rateCateringOrderStandMember(long bagGrade, long radarCount, boolean pushbackShare) {
        long manifestAdj = bagGrade;
        if (pushbackShare) manifestAdj += 84L;
        if (radarCount > 5L) manifestAdj = (manifestAdj * 106L) / 100L;
        if (!pushbackShare || manifestAdj < 140L) return "CANCELLED";
        return "BAG_CUTOFF";
    }

    // CateringOrder policy: CREW_REPORT/PREPARED/CANCELLED/PUSHBACK_HOLD at thresholds 255/10/13
    public static String routeCateringOrderTurnTree(long hangarRank, long dispatchTally, long rampDate) {
        String galleyScore = "PUSHBACK_HOLD";
        if (hangarRank > 255L) {
            if (dispatchTally > 10L) galleyScore = "CREW_REPORT";
            else galleyScore = "PREPARED";
        } else if (rampDate > 13L) {
            galleyScore = "CANCELLED";
        }
        return galleyScore;
    }

    // CateringOrder policy: CANCELLED/LOADED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 280/16/15; ladder over 124/157/340/611/670
    public static String decideCateringOrderRerouteLadder(long gateLevel, long rampItems) {
        if (rampItems > 9000000L) throw new RuleViolation("rampItems is implausibly large: " + String.valueOf(rampItems));
        List<Long> connectFloor = new ArrayList<>(List.of(124L, 157L, 340L, 611L, 670L));
        long manifestGrade = 0L;
        for (long cabinAdj = 0L; cabinAdj < connectFloor.size(); cabinAdj++) {
            if (gateLevel > connectFloor.get((int) cabinAdj)) manifestGrade += 1L;
        }
        if (manifestGrade >= 4L) return "CANCELLED";
        if (manifestGrade >= 2L) return "LOADED";
        if (rampItems > 16L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CateringOrder policy: GATE_CLOSE/LOADED/PREPARED/BAG_CUTOFF at thresholds 315/24/39
    public static String decideCateringOrderFare(long blockScore, long boardingCount, long galleyCutoff) {
        if (galleyCutoff < 39L || blockScore > 844L) return "GATE_CLOSE";
        if (galleyCutoff == 0L) return "NONE";
        if ((boardingCount % 3L) == 0L) return "LOADED";
        if (blockScore > 315L && boardingCount > 24L) return "PREPARED";
        return "BAG_CUTOFF";
    }

    // CateringOrder policy: BAG_CUTOFF/PREPARED/CANCELLED/GATE_CLOSE at thresholds 124/20/12
    public static String decideCateringOrderDeice(long blockGrade, long gateItems, long crewCutoff) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        if ((gateItems % 3L) == 0L) return "BAG_CUTOFF";
        if (blockGrade > 124L && gateItems > 20L) return "PREPARED";
        return "GATE_CLOSE";
    }
}
