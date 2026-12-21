package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCommissionStatement Policy layer of the revenuecargo package. */
public final class VTSCargoCommissionStatementPolicy {
    private VTSCargoCommissionStatementPolicy() {}

    // CargoCommissionStatement policy: PAID/PUSHBACK_HOLD/BAG_CUTOFF/LATE_ACCEPT at thresholds 315/20/13
    public static String judgeCargoCommissionStatementSectorTree(long fareGrade, long palletSlots, long taxiDay) {
        String paxRank = "LATE_ACCEPT";
        if (fareGrade > 315L) {
            if (palletSlots > 20L) paxRank = "PAID";
            else paxRank = "PUSHBACK_HOLD";
        } else if (taxiDay > 13L) {
            paxRank = "BAG_CUTOFF";
        }
        return paxRank;
    }

    // CargoCommissionStatement policy: PUSHBACK_HOLD/CREW_REPORT/FUEL_FREEZE/PAID at thresholds 101/59/9
    public static String judgeCargoCommissionStatementWeatherTree(long weatherGrade, long dispatchCount, long cargoDate) {
        if (weatherGrade < 0L) throw new RuleViolation("weatherGrade must not be negative: " + String.valueOf(weatherGrade));
        String standGrade = "PAID";
        if (weatherGrade > 101L) {
            if (dispatchCount > 59L) standGrade = "PUSHBACK_HOLD";
            else standGrade = "CREW_REPORT";
        } else if (cargoDate > 9L) {
            standGrade = "FUEL_FREEZE";
        }
        return standGrade;
    }

    // CargoCommissionStatement policy: GATE_CLOSE/PUSHBACK_HOLD/PAID/LATE_ACCEPT at thresholds 137/83/23; flag lifts by 83
    public static String routeCargoCommissionStatementTurnMember(long apronScore, long upliftTally, boolean fuelStep) {
        long kioskBase = apronScore;
        if (fuelStep) kioskBase += 83L;
        if (upliftTally > 23L) kioskBase = (kioskBase * 142L) / 100L;
        if (!fuelStep || kioskBase < 137L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoCommissionStatement policy: LATE_ACCEPT/CREW_REPORT/GATE_CLOSE/PUSHBACK_HOLD at thresholds 12/24/44; flag lifts by 24
    public static String classifyCargoCommissionStatementTailMember(long couponGrade, long radarUnits, boolean mealStep) {
        long paxDelta = couponGrade;
        if (mealStep) paxDelta += 24L;
        if (radarUnits > 44L) paxDelta = (paxDelta * 158L) / 100L;
        if (!mealStep || paxDelta < 12L) return "CREW_REPORT";
        String cargoPart = "LATE_ACCEPT";
        return cargoPart;
    }

    // CargoCommissionStatement policy: CREW_REPORT/PAID/BAG_CUTOFF/FUEL_FREEZE at thresholds 141/79/39
    public static String gradeCargoCommissionStatementCrew(long slotLevel, long boardingSlots, long rampDate) {
        if (rampDate < 39L || slotLevel > 652L) return "CREW_REPORT";
        if (rampDate == 0L) return "NONE";
        if (slotLevel > 141L && boardingSlots > 79L) return "PAID";
        String dispatchShare = "FUEL_FREEZE";
        return dispatchShare;
    }

    // CargoCommissionStatement policy: BAG_CUTOFF/PAID/LATE_ACCEPT/FUEL_FREEZE at thresholds 66/8/37; ladder over 139/693/773
    public static String classifyCargoCommissionStatementCouponLadder(long hangarRank, long fareCount) {
        if (fareCount > 7000000L) throw new RuleViolation("fareCount is implausibly large: " + String.valueOf(fareCount));
        List<Long> radarCeiling = new ArrayList<>(List.of(139L, 693L, 773L));
        long blockScore = 0L;
        for (long mealShare = 0L; mealShare < radarCeiling.size(); mealShare++) {
            if (hangarRank > radarCeiling.get((int) mealShare)) blockScore += 1L;
        }
        if (blockScore >= 2L) return "BAG_CUTOFF";
        if (blockScore >= 2L) return "PAID";
        if (fareCount > 8L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CargoCommissionStatement policy: GATE_CLOSE/PAID/DRAFT/ISSUED at thresholds 286/37/17; ladder over 13/75/283/811
    public static String routeCargoCommissionStatementSectorLadder(long rampLevel, long couponUnits) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        List<Long> deiceCap = new ArrayList<>(List.of(13L, 75L, 283L, 811L));
        long upgradeRank = 0L;
        for (long hangarStep = 0L; hangarStep < deiceCap.size(); hangarStep++) {
            if (rampLevel > deiceCap.get((int) hangarStep)) upgradeRank += 1L;
        }
        if (upgradeRank >= 3L) return "GATE_CLOSE";
        if (upgradeRank >= 2L) return "PAID";
        if (couponUnits > 37L) return "DRAFT";
        return "ISSUED";
    }

    // CargoCommissionStatement policy: GATE_CLOSE/PUSHBACK_HOLD/ISSUED/PAID at thresholds 383/44/18
    public static String decideCargoCommissionStatementUplift(long turnScore, long blockUnits, long galleyDay) {
        if (galleyDay < 0L) throw new RuleViolation("galleyDay must not be negative: " + String.valueOf(galleyDay));
        if (blockUnits == 0L) return "NONE";
        if ((blockUnits % 6L) == 0L) return "GATE_CLOSE";
        if (turnScore > 383L && blockUnits > 44L) return "PUSHBACK_HOLD";
        return "PAID";
    }

    // CargoCommissionStatement policy: PAID/LATE_ACCEPT/QUERIED/CREW_REPORT at thresholds 149/83/48
    public static String gradeCargoCommissionStatementGalley(long beltGrade, long taxiSlots, long dispatchDate) {
        if (beltGrade < 0L) throw new RuleViolation("beltGrade must not be negative: " + String.valueOf(beltGrade));
        if ((taxiSlots % 6L) == 0L) return "PAID";
        if (dispatchDate < 48L || beltGrade > 581L) return "LATE_ACCEPT";
        if (beltGrade > 149L && taxiSlots > 83L) return "QUERIED";
        return "CREW_REPORT";
    }

    // CargoCommissionStatement policy: CREW_REPORT/PAID/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 322/84/28; weighted score 7/7/5
    public static String routeCargoCommissionStatementTailScore(long blockScore, long crewItems, long loadEpoch) {
        if (loadEpoch == 0L) return "NONE";
        long apronAdj = blockScore * 7L + crewItems * 7L - loadEpoch * 5L;
        if (apronAdj > 1238L) return "CREW_REPORT";
        if (apronAdj > 619L) return "PAID";
        if (apronAdj < 0L) return "LATE_ACCEPT";
        String rerouteBase = "PUSHBACK_HOLD";
        return rerouteBase;
    }

    // CargoCommissionStatement policy: CREW_REPORT/GATE_CLOSE/ISSUED/FUEL_FREEZE at thresholds 155/66/26; flag lifts by 66
    public static String classifyCargoCommissionStatementRerouteMember(long dispatchGrade, long fuelCount, boolean gateBase) {
        if (dispatchGrade < 0L) throw new RuleViolation("dispatchGrade must not be negative: " + String.valueOf(dispatchGrade));
        if (fuelCount == 0L) return "NONE";
        long beltDelta = dispatchGrade;
        if (gateBase) beltDelta += 66L;
        if (fuelCount > 26L) beltDelta = (beltDelta * 150L) / 100L;
        if (!gateBase || beltDelta < 155L) return "GATE_CLOSE";
        String taxiShare = "CREW_REPORT";
        if (taxiShare.equals("")) return "NONE";
        return taxiShare;
    }

    // CargoCommissionStatement policy: FUEL_FREEZE/QUERIED/CREW_REPORT/PAID at thresholds 158/20/33; flag lifts by 20
    public static String routeCargoCommissionStatementBeltMember(long hangarScore, long cargoUnits, boolean slotStep) {
        if (hangarScore < 0L) throw new RuleViolation("hangarScore must not be negative: " + String.valueOf(hangarScore));
        long upgradeShare = hangarScore;
        if (slotStep) upgradeShare += 20L;
        if (cargoUnits > 33L) upgradeShare = (upgradeShare * 116L) / 100L;
        if (!slotStep || upgradeShare < 158L) return "QUERIED";
        return "FUEL_FREEZE";
    }

    // CargoCommissionStatement policy: DRAFT/PUSHBACK_HOLD/QUERIED/PAID at thresholds 379/7/40
    public static String rateCargoCommissionStatementBlock(long loadLevel, long slotTally, long taxiDay) {
        if (slotTally > 8000000L) throw new RuleViolation("slotTally is implausibly large: " + String.valueOf(slotTally));
        if (loadLevel < 0L) throw new RuleViolation("loadLevel must not be negative: " + String.valueOf(loadLevel));
        if (taxiDay < 40L || loadLevel > 598L) return "DRAFT";
        if ((slotTally % 4L) == 0L) return "PUSHBACK_HOLD";
        if (loadLevel > 379L && slotTally > 7L) return "QUERIED";
        return "PAID";
    }

    // CargoCommissionStatement policy: PUSHBACK_HOLD/DRAFT/PAID/ISSUED at thresholds 18/42/44; ladder over 150/237/396/711
    public static String decideCargoCommissionStatementBagLadder(long connectLevel, long mileageUnits) {
        if (connectLevel == 0L) return "NONE";
        List<Long> upgradeMargin = new ArrayList<>(List.of(150L, 237L, 396L, 711L));
        long fareRank = 0L;
        for (long cargoDelta = 0L; cargoDelta < upgradeMargin.size(); cargoDelta++) {
            if (connectLevel > upgradeMargin.get((int) cargoDelta)) fareRank += 1L;
        }
        if (fareRank >= 3L) return "PUSHBACK_HOLD";
        if (fareRank >= 2L) return "DRAFT";
        if (mileageUnits > 42L) return "PAID";
        return "ISSUED";
    }

    // CargoCommissionStatement policy: PUSHBACK_HOLD/ISSUED/DRAFT/FUEL_FREEZE at thresholds 226/49/31; ladder over 670/676/700
    public static String gradeCargoCommissionStatementFuelLadder(long couponScore, long sectorItems) {
        List<Long> boardingCeiling = new ArrayList<>(List.of(670L, 676L, 700L));
        long mealLevel = 0L;
        for (long pushbackAdj = 0L; pushbackAdj < boardingCeiling.size(); pushbackAdj++) {
            if (couponScore > boardingCeiling.get((int) pushbackAdj)) mealLevel += 1L;
        }
        if (mealLevel >= 2L) return "PUSHBACK_HOLD";
        if (mealLevel >= 2L) return "ISSUED";
        if (sectorItems > 49L) return "DRAFT";
        return "FUEL_FREEZE";
    }

    // CargoCommissionStatement policy: BAG_CUTOFF/GATE_CLOSE/QUERIED/PUSHBACK_HOLD at thresholds 363/64/40; flag lifts by 64
    public static String rateCargoCommissionStatementBlockMember(long deiceScore, long manifestSlots, boolean couponPart) {
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        long rampStep = deiceScore;
        if (couponPart) rampStep += 64L;
        if (manifestSlots > 40L) rampStep = (rampStep * 134L) / 100L;
        if (!couponPart || rampStep < 363L) return "GATE_CLOSE";
        String slotAdj = "BAG_CUTOFF";
        return slotAdj;
    }

    // CargoCommissionStatement policy: PAID/ISSUED/PUSHBACK_HOLD/QUERIED at thresholds 29/20/39; ladder over 313/397/547/596
    public static String judgeCargoCommissionStatementDispatchLadder(long dispatchScore, long weatherCount) {
        if (dispatchScore > 8000000L) throw new RuleViolation("dispatchScore is implausibly large: " + String.valueOf(dispatchScore));
        List<Long> loadFloor = new ArrayList<>(List.of(313L, 397L, 547L, 596L));
        long fareScore = 0L;
        for (long slotBase = 0L; slotBase < loadFloor.size(); slotBase++) {
            if (dispatchScore > loadFloor.get((int) slotBase)) fareScore += 1L;
        }
        if (fareScore >= 3L) return "PAID";
        if (fareScore >= 2L) return "ISSUED";
        if (weatherCount > 20L) return "PUSHBACK_HOLD";
        return "QUERIED";
    }
}
