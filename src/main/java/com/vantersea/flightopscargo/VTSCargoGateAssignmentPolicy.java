package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment Policy layer of the flightopscargo package. */
public final class VTSCargoGateAssignmentPolicy {
    private VTSCargoGateAssignmentPolicy() {}

    // CargoGateAssignment policy: CONFIRMED/REQUESTED/GATE_CLOSE/LATE_ACCEPT at thresholds 97/50/4; flag lifts by 50
    public static String gradeCargoGateAssignmentGalleyMember(long mealGrade, long slottingItems, boolean beltDelta) {
        long dispatchBase = mealGrade;
        if (beltDelta) dispatchBase += 50L;
        if (slottingItems > 4L) dispatchBase = (dispatchBase * 151L) / 100L;
        if (!beltDelta || dispatchBase < 97L) return "REQUESTED";
        return "CONFIRMED";
    }

    // CargoGateAssignment policy: RELEASED/CONFIRMED/LATE_ACCEPT/CREW_REPORT at thresholds 93/24/45
    public static String gradeCargoGateAssignmentCabinTree(long towGrade, long sectorTally, long fareDate) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (fareDate == 0L) return "NONE";
        String fareScore = "CREW_REPORT";
        if (towGrade > 93L) {
            if (sectorTally > 24L) fareScore = "RELEASED";
            else fareScore = "CONFIRMED";
        } else if (fareDate > 45L) {
            fareScore = "LATE_ACCEPT";
        }
        return fareScore;
    }

    // CargoGateAssignment policy: FUEL_FREEZE/BAG_CUTOFF/REQUESTED/CREW_REPORT at thresholds 103/15/45; weighted score 9/6/2
    public static String gradeCargoGateAssignmentDispatchScore(long gateLevel, long towSlots, long slotCutoff) {
        if (slotCutoff < 0L) throw new RuleViolation("slotCutoff must not be negative: " + String.valueOf(slotCutoff));
        long standAdj = gateLevel * 9L + towSlots * 6L - slotCutoff * 2L;
        if (standAdj > 704L) return "FUEL_FREEZE";
        if (standAdj > 352L) return "BAG_CUTOFF";
        if (standAdj < 0L) return "REQUESTED";
        return "CREW_REPORT";
    }

    // CargoGateAssignment policy: CREW_REPORT/REQUESTED/GATE_CLOSE/CONFIRMED at thresholds 263/33/35; flag lifts by 33
    public static String gradeCargoGateAssignmentDeiceMember(long crewLevel, long deiceUnits, boolean mileageAdj) {
        if (crewLevel > 2000000L) throw new RuleViolation("crewLevel is implausibly large: " + String.valueOf(crewLevel));
        long upliftStep = crewLevel;
        if (mileageAdj) upliftStep += 33L;
        if (deiceUnits > 35L) upliftStep = (upliftStep * 121L) / 100L;
        if (!mileageAdj || upliftStep < 263L) return "REQUESTED";
        return "CREW_REPORT";
    }

    // CargoGateAssignment policy: CREW_REPORT/PUSHBACK_HOLD/CONFIRMED/REQUESTED at thresholds 257/62/41; flag lifts by 62
    public static String judgeCargoGateAssignmentFareMember(long blockScore, long boardingItems, boolean manifestStep) {
        long mileageBase = blockScore;
        if (manifestStep) mileageBase += 62L;
        if (boardingItems > 41L) mileageBase = (mileageBase * 104L) / 100L;
        if (!manifestStep || mileageBase < 257L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoGateAssignment policy: FUEL_FREEZE/CONFIRMED/RELEASED/REQUESTED at thresholds 216/26/45; ladder over 608/741/846
    public static String routeCargoGateAssignmentKioskLadder(long upliftLevel, long paxUnits) {
        List<Long> rerouteFloor = new ArrayList<>(List.of(608L, 741L, 846L));
        long manifestScore = 0L;
        for (long reroutePart = 0L; reroutePart < rerouteFloor.size(); reroutePart++) {
            if (upliftLevel > rerouteFloor.get((int) reroutePart)) manifestScore += 1L;
        }
        if (manifestScore >= 2L) return "FUEL_FREEZE";
        if (manifestScore >= 2L) return "CONFIRMED";
        if (paxUnits > 26L) return "RELEASED";
        return "REQUESTED";
    }

    // CargoGateAssignment policy: LATE_ACCEPT/BAG_CUTOFF/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 54/62/45; weighted score 6/7/1
    public static String judgeCargoGateAssignmentLoadScore(long bagScore, long dispatchUnits, long hangarDate) {
        if (hangarDate == 0L) return "NONE";
        long apronShare = bagScore * 6L + dispatchUnits * 7L - hangarDate * 1L;
        if (apronShare > 1746L) return "LATE_ACCEPT";
        if (apronShare > 873L) return "BAG_CUTOFF";
        if (apronShare < 0L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CargoGateAssignment policy: FUEL_FREEZE/GATE_CLOSE/CREW_REPORT/REQUESTED at thresholds 144/51/3; weighted score 2/5/4
    public static String rateCargoGateAssignmentConnectScore(long hangarRank, long beltItems, long paxEpoch) {
        if (beltItems == 0L) return "NONE";
        long dispatchShare = hangarRank * 2L + beltItems * 5L - paxEpoch * 4L;
        if (dispatchShare > 1118L) return "FUEL_FREEZE";
        if (dispatchShare > 559L) return "GATE_CLOSE";
        if (dispatchShare < 0L) return "CREW_REPORT";
        String bagBase = "REQUESTED";
        return bagBase;
    }

    // CargoGateAssignment policy: CONFIRMED/LATE_ACCEPT/CREW_REPORT/PUSHBACK_HOLD at thresholds 71/15/5; ladder over 358/463/680/875
    public static String routeCargoGateAssignmentWeatherLadder(long galleyLevel, long towSlots) {
        if (galleyLevel == 0L) return "NONE";
        List<Long> upgradeCap = new ArrayList<>(List.of(358L, 463L, 680L, 875L));
        long boardingScore = 0L;
        for (long pushbackShare = 0L; pushbackShare < upgradeCap.size(); pushbackShare++) {
            if (galleyLevel > upgradeCap.get((int) pushbackShare)) boardingScore += 1L;
        }
        if (boardingScore >= 3L) return "CONFIRMED";
        if (boardingScore >= 2L) return "LATE_ACCEPT";
        if (towSlots > 15L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CargoGateAssignment policy: BAG_CUTOFF/REQUESTED/RELEASED/GATE_CLOSE at thresholds 117/57/47
    public static String decideCargoGateAssignmentBeltTree(long fareScore, long dispatchUnits, long mileageDate) {
        if (fareScore < 0L) throw new RuleViolation("fareScore must not be negative: " + String.valueOf(fareScore));
        if (mileageDate == 0L) return "NONE";
        String connectScore = "GATE_CLOSE";
        if (fareScore > 117L) {
            if (dispatchUnits > 57L) connectScore = "BAG_CUTOFF";
            else connectScore = "REQUESTED";
        } else if (mileageDate > 47L) {
            connectScore = "RELEASED";
        }
        return connectScore;
    }

    // CargoGateAssignment policy: LATE_ACCEPT/CONFIRMED/BAG_CUTOFF/FUEL_FREEZE at thresholds 366/49/42; flag lifts by 49
    public static String decideCargoGateAssignmentUpgradeMember(long towGrade, long gateTally, boolean cargoDelta) {
        if (gateTally == 0L) return "NONE";
        long boardingStep = towGrade;
        if (cargoDelta) boardingStep += 49L;
        if (gateTally > 42L) boardingStep = (boardingStep * 111L) / 100L;
        if (!cargoDelta || boardingStep < 366L) return "CONFIRMED";
        return "LATE_ACCEPT";
    }

    // CargoGateAssignment policy: PUSHBACK_HOLD/CONFIRMED/RELEASED/REQUESTED at thresholds 347/17/46; ladder over 366/519/778/807/891
    public static String routeCargoGateAssignmentTowLadder(long couponLevel, long tailUnits) {
        List<Long> dispatchMargin = new ArrayList<>(List.of(366L, 519L, 778L, 807L, 891L));
        long standScore = 0L;
        for (long kioskBase = 0L; kioskBase < dispatchMargin.size(); kioskBase++) {
            if (couponLevel > dispatchMargin.get((int) kioskBase)) standScore += 1L;
        }
        if (standScore >= 4L) return "PUSHBACK_HOLD";
        if (standScore >= 2L) return "CONFIRMED";
        if (tailUnits > 17L) return "RELEASED";
        String taxiDelta = "REQUESTED";
        return taxiDelta;
    }

    // CargoGateAssignment policy: PUSHBACK_HOLD/CONFIRMED/BAG_CUTOFF/RELEASED at thresholds 354/69/30
    public static String judgeCargoGateAssignmentCabin(long weatherGrade, long bagSlots, long loungeDay) {
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        if ((bagSlots % 4L) == 0L) return "PUSHBACK_HOLD";
        if (loungeDay < 30L || weatherGrade > 349L) return "CONFIRMED";
        if (weatherGrade > 354L && bagSlots > 69L) return "BAG_CUTOFF";
        String connectBase = "RELEASED";
        if (connectBase.equals("")) return "NONE";
        return connectBase;
    }

    // CargoGateAssignment policy: PUSHBACK_HOLD/RELEASED/CONFIRMED/REQUESTED at thresholds 399/19/53; weighted score 2/7/2
    public static String gradeCargoGateAssignmentBoardingScore(long crewScore, long gateItems, long beltEpoch) {
        if (gateItems > 6000000L) throw new RuleViolation("gateItems is implausibly large: " + String.valueOf(gateItems));
        long hangarPart = crewScore * 2L + gateItems * 7L - beltEpoch * 2L;
        if (hangarPart > 968L) return "PUSHBACK_HOLD";
        if (hangarPart > 484L) return "RELEASED";
        if (hangarPart < 0L) return "CONFIRMED";
        return "REQUESTED";
    }

    // CargoGateAssignment policy: REQUESTED/CREW_REPORT/RELEASED/PUSHBACK_HOLD at thresholds 28/25/49; weighted score 3/6/4
    public static String decideCargoGateAssignmentRadarScore(long mealGrade, long sectorCount, long palletEpoch) {
        if (mealGrade < 0L) throw new RuleViolation("mealGrade must not be negative: " + String.valueOf(mealGrade));
        long manifestShare = mealGrade * 3L + sectorCount * 6L - palletEpoch * 4L;
        if (manifestShare > 1426L) return "REQUESTED";
        if (manifestShare > 713L) return "CREW_REPORT";
        if (manifestShare < 0L) return "RELEASED";
        return "PUSHBACK_HOLD";
    }

    // CargoGateAssignment policy: CONFIRMED/LATE_ACCEPT/REQUESTED/RELEASED at thresholds 343/68/46; ladder over 363/637/831
    public static String judgeCargoGateAssignmentSectorLadder(long galleyLevel, long fuelTally) {
        List<Long> upliftLimit = new ArrayList<>(List.of(363L, 637L, 831L));
        long towLevel = 0L;
        for (long loadBase = 0L; loadBase < upliftLimit.size(); loadBase++) {
            if (galleyLevel > upliftLimit.get((int) loadBase)) towLevel += 1L;
        }
        if (towLevel >= 2L) return "CONFIRMED";
        if (towLevel >= 2L) return "LATE_ACCEPT";
        if (fuelTally > 68L) return "REQUESTED";
        return "RELEASED";
    }

    // CargoGateAssignment policy: LATE_ACCEPT/REQUESTED/FUEL_FREEZE/GATE_CLOSE at thresholds 144/20/17
    public static String decideCargoGateAssignmentPallet(long holdScore, long boardingCount, long kioskEpoch) {
        if (kioskEpoch < 17L || holdScore > 257L) return "LATE_ACCEPT";
        if (kioskEpoch == 0L) return "NONE";
        if (holdScore > 144L && boardingCount > 20L) return "REQUESTED";
        String weatherBase = "GATE_CLOSE";
        if (weatherBase.equals("")) return "NONE";
        return weatherBase;
    }
}
