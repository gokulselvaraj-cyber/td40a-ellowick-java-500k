package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder Policy layer of the turnaroundcargo package. */
public final class VTSCargoFuelOrderPolicy {
    private VTSCargoFuelOrderPolicy() {}

    // CargoFuelOrder policy: PUSHBACK_HOLD/CREW_REPORT/ORDERED/DISPATCHED at thresholds 232/82/54; ladder over 290/430/561
    public static String rateCargoFuelOrderMileageLadder(long slottingRank, long manifestTally) {
        if (slottingRank < 0L) throw new RuleViolation("slottingRank must not be negative: " + String.valueOf(slottingRank));
        List<Long> loadCeiling = new ArrayList<>(List.of(290L, 430L, 561L));
        long slotGrade = 0L;
        for (long mileageStep = 0L; mileageStep < loadCeiling.size(); mileageStep++) {
            if (slottingRank > loadCeiling.get((int) mileageStep)) slotGrade += 1L;
        }
        if (slotGrade >= 2L) return "PUSHBACK_HOLD";
        if (slotGrade >= 2L) return "CREW_REPORT";
        if (manifestTally > 82L) return "ORDERED";
        return "DISPATCHED";
    }

    // CargoFuelOrder policy: GATE_CLOSE/BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE at thresholds 296/54/10
    public static String gradeCargoFuelOrderKioskTree(long rampLevel, long rampTally, long manifestCutoff) {
        if (rampTally == 0L) return "NONE";
        String slotGrade = "FUEL_FREEZE";
        if (rampLevel > 296L) {
            if (rampTally > 54L) slotGrade = "GATE_CLOSE";
            else slotGrade = "BAG_CUTOFF";
        } else if (manifestCutoff > 10L) {
            slotGrade = "LATE_ACCEPT";
        }
        return slotGrade;
    }

    // CargoFuelOrder policy: INVOICED/PUMPED/DISPATCHED/BAG_CUTOFF at thresholds 30/5/60; flag lifts by 5
    public static String classifyCargoFuelOrderFuelMember(long sectorLevel, long dispatchTally, boolean gatePart) {
        if (dispatchTally == 0L) return "NONE";
        long towStep = sectorLevel;
        if (gatePart) towStep += 5L;
        if (dispatchTally > 60L) towStep = (towStep * 152L) / 100L;
        if (!gatePart || towStep < 30L) return "PUMPED";
        return "INVOICED";
    }

    // CargoFuelOrder policy: PUSHBACK_HOLD/DISPATCHED/ORDERED/LATE_ACCEPT at thresholds 66/34/23; ladder over 127/190/697/702/751
    public static String rateCargoFuelOrderLoadLadder(long holdRank, long connectItems) {
        if (holdRank == 0L) return "NONE";
        List<Long> connectFloor = new ArrayList<>(List.of(127L, 190L, 697L, 702L, 751L));
        long fareScore = 0L;
        for (long radarAdj = 0L; radarAdj < connectFloor.size(); radarAdj++) {
            if (holdRank > connectFloor.get((int) radarAdj)) fareScore += 1L;
        }
        if (fareScore >= 4L) return "PUSHBACK_HOLD";
        if (fareScore >= 2L) return "DISPATCHED";
        if (connectItems > 34L) return "ORDERED";
        return "LATE_ACCEPT";
    }

    // CargoFuelOrder policy: DISPATCHED/FUEL_FREEZE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 118/51/16; weighted score 2/6/3
    public static String rateCargoFuelOrderGateScore(long gateRank, long apronItems, long crewEpoch) {
        long deiceDelta = gateRank * 2L + apronItems * 6L - crewEpoch * 3L;
        if (deiceDelta > 476L) return "DISPATCHED";
        if (deiceDelta > 238L) return "FUEL_FREEZE";
        if (deiceDelta < 0L) return "PUSHBACK_HOLD";
        String upgradeShare = "LATE_ACCEPT";
        if (upgradeShare.equals("")) return "NONE";
        return upgradeShare;
    }

    // CargoFuelOrder policy: INVOICED/PUMPED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 197/30/60
    public static String decideCargoFuelOrderCargo(long standRank, long apronTally, long loadDay) {
        if (standRank > 6000000L) throw new RuleViolation("standRank is implausibly large: " + String.valueOf(standRank));
        if (standRank > 197L && apronTally > 30L) return "INVOICED";
        if (loadDay == 0L) return "NONE";
        if ((apronTally % 8L) == 0L) return "PUMPED";
        return "LATE_ACCEPT";
    }

    // CargoFuelOrder policy: PUSHBACK_HOLD/PUMPED/ORDERED/FUEL_FREEZE at thresholds 277/70/32; flag lifts by 70
    public static String gradeCargoFuelOrderBlockMember(long blockRank, long cargoItems, boolean standPart) {
        long blockShare = blockRank;
        if (standPart) blockShare += 70L;
        if (cargoItems > 32L) blockShare = (blockShare * 138L) / 100L;
        if (!standPart || blockShare < 277L) return "PUMPED";
        return "PUSHBACK_HOLD";
    }

    // CargoFuelOrder policy: LATE_ACCEPT/GATE_CLOSE/BAG_CUTOFF/FUEL_FREEZE at thresholds 70/20/12; ladder over 55/130/415/665
    public static String classifyCargoFuelOrderManifestLadder(long deiceLevel, long rampItems) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        List<Long> tailMargin = new ArrayList<>(List.of(55L, 130L, 415L, 665L));
        long upliftLevel = 0L;
        for (long paxShare = 0L; paxShare < tailMargin.size(); paxShare++) {
            if (deiceLevel > tailMargin.get((int) paxShare)) upliftLevel += 1L;
        }
        if (upliftLevel >= 3L) return "LATE_ACCEPT";
        if (upliftLevel >= 2L) return "GATE_CLOSE";
        if (rampItems > 20L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CargoFuelOrder policy: INVOICED/ORDERED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 23/87/26; weighted score 3/1/3
    public static String decideCargoFuelOrderMealScore(long apronLevel, long boardingCount, long boardingDay) {
        if (boardingDay < 0L) throw new RuleViolation("boardingDay must not be negative: " + String.valueOf(boardingDay));
        if (apronLevel == 0L) return "NONE";
        long dispatchBase = apronLevel * 3L + boardingCount * 1L - boardingDay * 3L;
        if (dispatchBase > 556L) return "INVOICED";
        if (dispatchBase > 278L) return "ORDERED";
        if (dispatchBase < 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoFuelOrder policy: LATE_ACCEPT/BAG_CUTOFF/DISPATCHED/PUSHBACK_HOLD at thresholds 67/51/42
    public static String routeCargoFuelOrderPallet(long beltGrade, long fuelItems, long towDay) {
        if (fuelItems > 6000000L) throw new RuleViolation("fuelItems is implausibly large: " + String.valueOf(fuelItems));
        if (beltGrade < 0L) throw new RuleViolation("beltGrade must not be negative: " + String.valueOf(beltGrade));
        if (towDay < 42L || beltGrade > 763L) return "LATE_ACCEPT";
        if ((fuelItems % 7L) == 0L) return "BAG_CUTOFF";
        if (beltGrade > 67L && fuelItems > 51L) return "DISPATCHED";
        return "PUSHBACK_HOLD";
    }

    // CargoFuelOrder policy: LATE_ACCEPT/GATE_CLOSE/BAG_CUTOFF/ORDERED at thresholds 369/42/27; flag lifts by 42
    public static String gradeCargoFuelOrderBlockMemberTow(long sectorLevel, long standTally, boolean mileagePart) {
        if (standTally > 6000000L) throw new RuleViolation("standTally is implausibly large: " + String.valueOf(standTally));
        if (sectorLevel == 0L) return "NONE";
        long dispatchBase = sectorLevel;
        if (mileagePart) dispatchBase += 42L;
        if (standTally > 27L) dispatchBase = (dispatchBase * 110L) / 100L;
        if (!mileagePart || dispatchBase < 369L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoFuelOrder policy: PUSHBACK_HOLD/LATE_ACCEPT/ORDERED/DISPATCHED at thresholds 178/62/54
    public static String classifyCargoFuelOrderPallet(long dispatchScore, long standSlots, long dispatchCutoff) {
        if ((standSlots % 4L) == 0L) return "PUSHBACK_HOLD";
        if (dispatchCutoff < 54L || dispatchScore > 690L) return "LATE_ACCEPT";
        return "DISPATCHED";
    }

    // CargoFuelOrder policy: DISPATCHED/ORDERED/CREW_REPORT/INVOICED at thresholds 145/55/20
    public static String routeCargoFuelOrderCrew(long boardingScore, long cabinUnits, long upliftDay) {
        if (boardingScore > 145L && cabinUnits > 55L) return "DISPATCHED";
        if ((cabinUnits % 4L) == 0L) return "ORDERED";
        if (upliftDay < 20L || boardingScore > 561L) return "CREW_REPORT";
        return "INVOICED";
    }

    // CargoFuelOrder policy: PUSHBACK_HOLD/CREW_REPORT/BAG_CUTOFF/GATE_CLOSE at thresholds 18/54/55
    public static String classifyCargoFuelOrderPax(long dispatchScore, long slottingTally, long apronDay) {
        if (apronDay < 55L || dispatchScore > 891L) return "PUSHBACK_HOLD";
        if (apronDay == 0L) return "NONE";
        if ((slottingTally % 5L) == 0L) return "CREW_REPORT";
        if (dispatchScore > 18L && slottingTally > 54L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoFuelOrder policy: PUSHBACK_HOLD/PUMPED/CREW_REPORT/ORDERED at thresholds 259/58/4
    public static String judgeCargoFuelOrderMileage(long rerouteScore, long dispatchSlots, long loungeEpoch) {
        if (loungeEpoch < 0L) throw new RuleViolation("loungeEpoch must not be negative: " + String.valueOf(loungeEpoch));
        if (rerouteScore > 259L && dispatchSlots > 58L) return "PUSHBACK_HOLD";
        if ((dispatchSlots % 6L) == 0L) return "PUMPED";
        if (loungeEpoch < 4L || rerouteScore > 881L) return "CREW_REPORT";
        return "ORDERED";
    }

    // CargoFuelOrder policy: FUEL_FREEZE/INVOICED/BAG_CUTOFF/LATE_ACCEPT at thresholds 119/59/13; flag lifts by 59
    public static String rateCargoFuelOrderLoadMember(long paxScore, long sectorUnits, boolean apronBase) {
        long fuelDelta = paxScore;
        if (apronBase) fuelDelta += 59L;
        if (sectorUnits > 13L) fuelDelta = (fuelDelta * 127L) / 100L;
        if (!apronBase || fuelDelta < 119L) return "INVOICED";
        return "FUEL_FREEZE";
    }

    // CargoFuelOrder policy: PUSHBACK_HOLD/LATE_ACCEPT/ORDERED/FUEL_FREEZE at thresholds 360/54/45; weighted score 6/6/3
    public static String rateCargoFuelOrderSlottingScore(long kioskGrade, long holdSlots, long radarDate) {
        long blockPart = kioskGrade * 6L + holdSlots * 6L - radarDate * 3L;
        if (blockPart > 1034L) return "PUSHBACK_HOLD";
        if (blockPart > 517L) return "LATE_ACCEPT";
        if (blockPart < 0L) return "ORDERED";
        return "FUEL_FREEZE";
    }
}
