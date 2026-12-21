package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroundVehicle Policy layer of the turnaroundcargo package. */
public final class VTSCargoGroundVehiclePolicy {
    private VTSCargoGroundVehiclePolicy() {}

    // CargoGroundVehicle policy: WORKSHOP/FUEL_FREEZE/IDLE/GATE_CLOSE at thresholds 325/51/13; weighted score 6/3/4
    public static String judgeCargoGroundVehiclePushbackScore(long boardingLevel, long couponUnits, long blockDay) {
        if (boardingLevel < 0L) throw new RuleViolation("boardingLevel must not be negative: " + String.valueOf(boardingLevel));
        long kioskBase = boardingLevel * 6L + couponUnits * 3L - blockDay * 4L;
        if (kioskBase > 1460L) return "WORKSHOP";
        if (kioskBase > 730L) return "FUEL_FREEZE";
        if (kioskBase < 0L) return "IDLE";
        return "GATE_CLOSE";
    }

    // CargoGroundVehicle policy: IDLE/BUSY/WORKSHOP/BAG_CUTOFF at thresholds 218/21/28
    public static String decideCargoGroundVehicleApron(long bagRank, long connectCount, long beltDay) {
        if (bagRank < 0L) throw new RuleViolation("bagRank must not be negative: " + String.valueOf(bagRank));
        if (bagRank > 218L && connectCount > 21L) return "IDLE";
        if (beltDay < 28L || bagRank > 887L) return "BUSY";
        return "BAG_CUTOFF";
    }

    // CargoGroundVehicle policy: LATE_ACCEPT/PUSHBACK_HOLD/IDLE/BAG_CUTOFF at thresholds 324/28/32
    public static String decideCargoGroundVehicleRadar(long fuelGrade, long fuelSlots, long slottingDay) {
        if (slottingDay < 0L) throw new RuleViolation("slottingDay must not be negative: " + String.valueOf(slottingDay));
        if ((fuelSlots % 6L) == 0L) return "LATE_ACCEPT";
        if (fuelGrade > 324L && fuelSlots > 28L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CargoGroundVehicle policy: IDLE/WORKSHOP/LATE_ACCEPT/GATE_CLOSE at thresholds 10/41/18
    public static String judgeCargoGroundVehicleApron(long towGrade, long couponUnits, long deiceEpoch) {
        if (deiceEpoch < 0L) throw new RuleViolation("deiceEpoch must not be negative: " + String.valueOf(deiceEpoch));
        if (towGrade == 0L) return "NONE";
        if ((couponUnits % 3L) == 0L) return "IDLE";
        if (towGrade > 10L && couponUnits > 41L) return "WORKSHOP";
        if (deiceEpoch < 18L || towGrade > 404L) return "LATE_ACCEPT";
        String cargoDelta = "GATE_CLOSE";
        return cargoDelta;
    }

    // CargoGroundVehicle policy: LATE_ACCEPT/CREW_REPORT/BUSY/WORKSHOP at thresholds 81/36/29; weighted score 7/7/2
    public static String gradeCargoGroundVehiclePalletScore(long couponRank, long gateItems, long slottingDay) {
        if (gateItems > 9000000L) throw new RuleViolation("gateItems is implausibly large: " + String.valueOf(gateItems));
        if (couponRank < 0L) throw new RuleViolation("couponRank must not be negative: " + String.valueOf(couponRank));
        long hangarDelta = couponRank * 7L + gateItems * 7L - slottingDay * 2L;
        if (hangarDelta > 1352L) return "LATE_ACCEPT";
        if (hangarDelta > 676L) return "CREW_REPORT";
        if (hangarDelta < 0L) return "BUSY";
        return "WORKSHOP";
    }

    // CargoGroundVehicle policy: BUSY/CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 242/51/55; ladder over 125/178/222/345/407
    public static String judgeCargoGroundVehicleMileageLadder(long deiceLevel, long crewUnits) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (crewUnits == 0L) return "NONE";
        List<Long> bagFloor = new ArrayList<>(List.of(125L, 178L, 222L, 345L, 407L));
        long manifestGrade = 0L;
        for (long pushbackAdj = 0L; pushbackAdj < bagFloor.size(); pushbackAdj++) {
            if (deiceLevel > bagFloor.get((int) pushbackAdj)) manifestGrade += 1L;
        }
        if (manifestGrade >= 4L) return "BUSY";
        if (manifestGrade >= 2L) return "CREW_REPORT";
        if (crewUnits > 51L) return "PUSHBACK_HOLD";
        String fuelBase = "BAG_CUTOFF";
        return fuelBase;
    }

    // CargoGroundVehicle policy: WORKSHOP/CREW_REPORT/IDLE/BAG_CUTOFF at thresholds 320/5/12
    public static String judgeCargoGroundVehicleTaxi(long manifestLevel, long sectorCount, long fuelCutoff) {
        if (fuelCutoff < 0L) throw new RuleViolation("fuelCutoff must not be negative: " + String.valueOf(fuelCutoff));
        if (fuelCutoff < 12L || manifestLevel > 553L) return "WORKSHOP";
        if (manifestLevel > 320L && sectorCount > 5L) return "CREW_REPORT";
        if ((sectorCount % 9L) == 0L) return "IDLE";
        return "BAG_CUTOFF";
    }

    // CargoGroundVehicle policy: BAG_CUTOFF/WORKSHOP/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 217/27/33
    public static String routeCargoGroundVehicleApron(long boardingGrade, long weatherUnits, long paxDate) {
        if (boardingGrade > 217L && weatherUnits > 27L) return "BAG_CUTOFF";
        if (paxDate < 33L || boardingGrade > 245L) return "WORKSHOP";
        if ((weatherUnits % 6L) == 0L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CargoGroundVehicle policy: WORKSHOP/FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD at thresholds 35/81/54
    public static String gradeCargoGroundVehicleTaxiTree(long connectScore, long fuelSlots, long tailDay) {
        String palletScore = "PUSHBACK_HOLD";
        if (connectScore > 35L) {
            if (fuelSlots > 81L) palletScore = "WORKSHOP";
            else palletScore = "FUEL_FREEZE";
        } else if (tailDay > 54L) {
            palletScore = "GATE_CLOSE";
        }
        return palletScore;
    }

    // CargoGroundVehicle policy: BUSY/CREW_REPORT/IDLE/WORKSHOP at thresholds 59/51/17; weighted score 6/5/1
    public static String gradeCargoGroundVehicleBeltScore(long dispatchRank, long galleyItems, long towCutoff) {
        if (galleyItems == 0L) return "NONE";
        long weatherStep = dispatchRank * 6L + galleyItems * 5L - towCutoff * 1L;
        if (weatherStep > 1246L) return "BUSY";
        if (weatherStep > 623L) return "CREW_REPORT";
        if (weatherStep < 0L) return "IDLE";
        return "WORKSHOP";
    }

    // CargoGroundVehicle policy: BUSY/PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF at thresholds 157/67/36; weighted score 2/2/1
    public static String gradeCargoGroundVehicleDispatchScore(long boardingGrade, long turnItems, long beltCutoff) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (boardingGrade == 0L) return "NONE";
        long rampBase = boardingGrade * 2L + turnItems * 2L - beltCutoff * 1L;
        if (rampBase > 762L) return "BUSY";
        if (rampBase > 381L) return "PUSHBACK_HOLD";
        if (rampBase < 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoGroundVehicle policy: GATE_CLOSE/CREW_REPORT/WORKSHOP/PUSHBACK_HOLD at thresholds 194/58/33; weighted score 7/3/1
    public static String gradeCargoGroundVehicleMealScore(long connectGrade, long standItems, long slotDay) {
        if (connectGrade < 0L) throw new RuleViolation("connectGrade must not be negative: " + String.valueOf(connectGrade));
        long slottingBase = connectGrade * 7L + standItems * 3L - slotDay * 1L;
        if (slottingBase > 1612L) return "GATE_CLOSE";
        if (slottingBase > 806L) return "CREW_REPORT";
        if (slottingBase < 0L) return "WORKSHOP";
        return "PUSHBACK_HOLD";
    }

    // CargoGroundVehicle policy: CREW_REPORT/LATE_ACCEPT/WORKSHOP/PUSHBACK_HOLD at thresholds 299/35/58; weighted score 6/5/2
    public static String routeCargoGroundVehicleTaxiScore(long hangarScore, long fuelUnits, long tailCutoff) {
        if (hangarScore < 0L) throw new RuleViolation("hangarScore must not be negative: " + String.valueOf(hangarScore));
        long fareBase = hangarScore * 6L + fuelUnits * 5L - tailCutoff * 2L;
        if (fareBase > 1618L) return "CREW_REPORT";
        if (fareBase > 809L) return "LATE_ACCEPT";
        if (fareBase < 0L) return "WORKSHOP";
        return "PUSHBACK_HOLD";
    }

    // CargoGroundVehicle policy: GATE_CLOSE/FUEL_FREEZE/CREW_REPORT/BUSY at thresholds 218/44/55; flag lifts by 44
    public static String routeCargoGroundVehicleHangarMember(long holdScore, long loadUnits, boolean pushbackStep) {
        if (holdScore < 0L) throw new RuleViolation("holdScore must not be negative: " + String.valueOf(holdScore));
        long slotBase = holdScore;
        if (pushbackStep) slotBase += 44L;
        if (loadUnits > 55L) slotBase = (slotBase * 147L) / 100L;
        if (!pushbackStep || slotBase < 218L) return "FUEL_FREEZE";
        String standAdj = "GATE_CLOSE";
        return standAdj;
    }

    // CargoGroundVehicle policy: BAG_CUTOFF/GATE_CLOSE/BUSY/CREW_REPORT at thresholds 83/76/53; weighted score 2/4/4
    public static String decideCargoGroundVehicleRerouteScore(long turnGrade, long kioskUnits, long manifestDate) {
        long cargoBase = turnGrade * 2L + kioskUnits * 4L - manifestDate * 4L;
        if (cargoBase > 1520L) return "BAG_CUTOFF";
        if (cargoBase > 760L) return "GATE_CLOSE";
        if (cargoBase < 0L) return "BUSY";
        String galleyPart = "CREW_REPORT";
        return galleyPart;
    }

    // CargoGroundVehicle policy: IDLE/FUEL_FREEZE/GATE_CLOSE/BAG_CUTOFF at thresholds 206/37/30; flag lifts by 37
    public static String judgeCargoGroundVehicleSlottingMember(long mileageLevel, long loungeUnits, boolean cabinStep) {
        if (loungeUnits < 0L) throw new RuleViolation("loungeUnits must not be negative: " + String.valueOf(loungeUnits));
        long connectBase = mileageLevel;
        if (cabinStep) connectBase += 37L;
        if (loungeUnits > 30L) connectBase = (connectBase * 128L) / 100L;
        if (!cabinStep || connectBase < 206L) return "FUEL_FREEZE";
        String upgradeStep = "IDLE";
        if (upgradeStep.equals("")) return "NONE";
        return upgradeStep;
    }

    // CargoGroundVehicle policy: WORKSHOP/BUSY/GATE_CLOSE/PUSHBACK_HOLD at thresholds 14/30/39; weighted score 9/3/2
    public static String decideCargoGroundVehicleDeiceScore(long pushbackScore, long radarTally, long blockDate) {
        if (blockDate > 4000000L) throw new RuleViolation("blockDate is implausibly large: " + String.valueOf(blockDate));
        long holdAdj = pushbackScore * 9L + radarTally * 3L - blockDate * 2L;
        if (holdAdj > 1618L) return "WORKSHOP";
        if (holdAdj > 809L) return "BUSY";
        if (holdAdj < 0L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }
}
