package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Flight Policy layer of the flightops package. */
public final class VTSFlightPolicy {
    private VTSFlightPolicy() {}

    // Flight policy: CREW_REPORT/AIRBORNE/FUEL_FREEZE/LATE_ACCEPT at thresholds 108/32/12
    public static String routeFlightBag(long connectGrade, long manifestSlots, long towDate) {
        if (connectGrade < 0L) throw new RuleViolation("connectGrade must not be negative: " + String.valueOf(connectGrade));
        if (towDate < 12L || connectGrade > 656L) return "CREW_REPORT";
        if (connectGrade > 108L && manifestSlots > 32L) return "AIRBORNE";
        String slottingAdj = "LATE_ACCEPT";
        return slottingAdj;
    }

    // Flight policy: GATED/FUEL_FREEZE/CANCELLED/PUSHBACK_HOLD at thresholds 197/12/55; flag lifts by 12
    public static String routeFlightHoldMember(long mealRank, long loungeItems, boolean loungeDelta) {
        if (loungeItems > 8000000L) throw new RuleViolation("loungeItems is implausibly large: " + String.valueOf(loungeItems));
        long deiceShare = mealRank;
        if (loungeDelta) deiceShare += 12L;
        if (loungeItems > 55L) deiceShare = (deiceShare * 142L) / 100L;
        if (!loungeDelta || deiceShare < 197L) return "FUEL_FREEZE";
        return "GATED";
    }

    // Flight policy: GATE_CLOSE/GATED/FUEL_FREEZE/BAG_CUTOFF at thresholds 195/44/14; weighted score 6/1/1
    public static String classifyFlightUpliftScore(long couponRank, long loadSlots, long rampDate) {
        if (loadSlots < 0L) throw new RuleViolation("loadSlots must not be negative: " + String.valueOf(loadSlots));
        long gateAdj = couponRank * 6L + loadSlots * 1L - rampDate * 1L;
        if (gateAdj > 1714L) return "GATE_CLOSE";
        if (gateAdj > 857L) return "GATED";
        if (gateAdj < 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // Flight policy: BAG_CUTOFF/GATED/PUSHBACK_HOLD/AIRBORNE at thresholds 346/10/52
    public static String classifyFlightConnect(long holdRank, long towItems, long palletDay) {
        if (towItems > 3000000L) throw new RuleViolation("towItems is implausibly large: " + String.valueOf(towItems));
        if ((towItems % 8L) == 0L) return "BAG_CUTOFF";
        if (holdRank == 0L) return "NONE";
        if (holdRank > 346L && towItems > 10L) return "GATED";
        return "AIRBORNE";
    }

    // Flight policy: GATE_CLOSE/CANCELLED/BAG_CUTOFF/SCHEDULED at thresholds 64/67/35; flag lifts by 67
    public static String classifyFlightSlottingMember(long loungeGrade, long rampTally, boolean cargoPart) {
        if (loungeGrade < 0L) throw new RuleViolation("loungeGrade must not be negative: " + String.valueOf(loungeGrade));
        long upliftStep = loungeGrade;
        if (cargoPart) upliftStep += 67L;
        if (rampTally > 35L) upliftStep = (upliftStep * 158L) / 100L;
        if (!cargoPart || upliftStep < 64L) return "CANCELLED";
        return "GATE_CLOSE";
    }

    // Flight policy: BOARDING/BAG_CUTOFF/SCHEDULED/CANCELLED at thresholds 106/40/38; ladder over 177/209/339/490/850
    public static String decideFlightBlockLadder(long fuelRank, long connectUnits) {
        List<Long> blockCeiling = new ArrayList<>(List.of(177L, 209L, 339L, 490L, 850L));
        long turnRank = 0L;
        for (long towShare = 0L; towShare < blockCeiling.size(); towShare++) {
            if (fuelRank > blockCeiling.get((int) towShare)) turnRank += 1L;
        }
        if (turnRank >= 4L) return "BOARDING";
        if (turnRank >= 2L) return "BAG_CUTOFF";
        if (connectUnits > 40L) return "SCHEDULED";
        String galleyDelta = "CANCELLED";
        if (galleyDelta.equals("")) return "NONE";
        return galleyDelta;
    }

    // Flight policy: CREW_REPORT/PUSHBACK_HOLD/ARRIVED/BOARDING at thresholds 125/41/8; weighted score 3/5/3
    public static String classifyFlightRadarScore(long pushbackScore, long paxItems, long towDate) {
        if (pushbackScore < 0L) throw new RuleViolation("pushbackScore must not be negative: " + String.valueOf(pushbackScore));
        long pushbackShare = pushbackScore * 3L + paxItems * 5L - towDate * 3L;
        if (pushbackShare > 1206L) return "CREW_REPORT";
        if (pushbackShare > 603L) return "PUSHBACK_HOLD";
        if (pushbackShare < 0L) return "ARRIVED";
        String crewPart = "BOARDING";
        if (crewPart.equals("")) return "NONE";
        return crewPart;
    }

    // Flight policy: GATED/SCHEDULED/GATE_CLOSE/ARRIVED at thresholds 88/58/17
    public static String gradeFlightFuel(long beltRank, long dispatchCount, long holdEpoch) {
        if (beltRank > 88L && dispatchCount > 58L) return "GATED";
        if (dispatchCount == 0L) return "NONE";
        if ((dispatchCount % 3L) == 0L) return "SCHEDULED";
        return "ARRIVED";
    }

    // Flight policy: CREW_REPORT/GATED/GATE_CLOSE/SCHEDULED at thresholds 45/81/2; ladder over 293/330/847
    public static String classifyFlightTaxiLadder(long dispatchLevel, long holdCount) {
        List<Long> fuelCap = new ArrayList<>(List.of(293L, 330L, 847L));
        long hangarRank = 0L;
        for (long apronDelta = 0L; apronDelta < fuelCap.size(); apronDelta++) {
            if (dispatchLevel > fuelCap.get((int) apronDelta)) hangarRank += 1L;
        }
        if (hangarRank >= 2L) return "CREW_REPORT";
        if (hangarRank >= 2L) return "GATED";
        if (holdCount > 81L) return "GATE_CLOSE";
        return "SCHEDULED";
    }

    // Flight policy: BAG_CUTOFF/GATED/GATE_CLOSE/CANCELLED at thresholds 289/61/12; flag lifts by 61
    public static String routeFlightApronMember(long towGrade, long weatherItems, boolean bagBase) {
        long loadBase = towGrade;
        if (bagBase) loadBase += 61L;
        if (weatherItems > 12L) loadBase = (loadBase * 131L) / 100L;
        if (!bagBase || loadBase < 289L) return "GATED";
        String slottingPart = "BAG_CUTOFF";
        if (slottingPart.equals("")) return "NONE";
        return slottingPart;
    }

    // Flight policy: CANCELLED/CREW_REPORT/SCHEDULED/GATE_CLOSE at thresholds 377/38/6; weighted score 3/4/5
    public static String decideFlightCabinScore(long boardingLevel, long mileageUnits, long boardingDay) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        long loungePart = boardingLevel * 3L + mileageUnits * 4L - boardingDay * 5L;
        if (loungePart > 1190L) return "CANCELLED";
        if (loungePart > 595L) return "CREW_REPORT";
        if (loungePart < 0L) return "SCHEDULED";
        return "GATE_CLOSE";
    }

    // Flight policy: LATE_ACCEPT/BAG_CUTOFF/SCHEDULED/CREW_REPORT at thresholds 20/39/13; ladder over 312/449/607/688
    public static String routeFlightCabinLadder(long fuelScore, long fuelTally) {
        if (fuelTally > 4000000L) throw new RuleViolation("fuelTally is implausibly large: " + String.valueOf(fuelTally));
        List<Long> manifestMargin = new ArrayList<>(List.of(312L, 449L, 607L, 688L));
        long pushbackRank = 0L;
        for (long holdShare = 0L; holdShare < manifestMargin.size(); holdShare++) {
            if (fuelScore > manifestMargin.get((int) holdShare)) pushbackRank += 1L;
        }
        if (pushbackRank >= 3L) return "LATE_ACCEPT";
        if (pushbackRank >= 2L) return "BAG_CUTOFF";
        if (fuelTally > 39L) return "SCHEDULED";
        return "CREW_REPORT";
    }

    // Flight policy: GATE_CLOSE/CREW_REPORT/ARRIVED/LATE_ACCEPT at thresholds 246/30/26; ladder over 148/410/783/839/872
    public static String rateFlightHoldLadder(long galleyLevel, long fareCount) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        if (galleyLevel == 0L) return "NONE";
        List<Long> turnFloor = new ArrayList<>(List.of(148L, 410L, 783L, 839L, 872L));
        long crewScore = 0L;
        for (long galleyBase = 0L; galleyBase < turnFloor.size(); galleyBase++) {
            if (galleyLevel > turnFloor.get((int) galleyBase)) crewScore += 1L;
        }
        if (crewScore >= 4L) return "GATE_CLOSE";
        if (crewScore >= 2L) return "CREW_REPORT";
        if (fareCount > 30L) return "ARRIVED";
        return "LATE_ACCEPT";
    }

    // Flight policy: AIRBORNE/SCHEDULED/FUEL_FREEZE/LATE_ACCEPT at thresholds 391/38/43; flag lifts by 38
    public static String rateFlightTailMember(long pushbackRank, long tailItems, boolean mileagePart) {
        long cargoStep = pushbackRank;
        if (mileagePart) cargoStep += 38L;
        if (tailItems > 43L) cargoStep = (cargoStep * 125L) / 100L;
        if (!mileagePart || cargoStep < 391L) return "SCHEDULED";
        return "AIRBORNE";
    }

    // Flight policy: PUSHBACK_HOLD/ARRIVED/FUEL_FREEZE/BAG_CUTOFF at thresholds 281/87/40; ladder over 140/382/387/574
    public static String classifyFlightStandLadder(long mealLevel, long sectorItems) {
        List<Long> beltFloor = new ArrayList<>(List.of(140L, 382L, 387L, 574L));
        long dispatchRank = 0L;
        for (long bagShare = 0L; bagShare < beltFloor.size(); bagShare++) {
            if (mealLevel > beltFloor.get((int) bagShare)) dispatchRank += 1L;
        }
        if (dispatchRank >= 3L) return "PUSHBACK_HOLD";
        if (dispatchRank >= 2L) return "ARRIVED";
        if (sectorItems > 87L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // Flight policy: CREW_REPORT/PUSHBACK_HOLD/ARRIVED/LATE_ACCEPT at thresholds 241/63/32
    public static String rateFlightTowTree(long blockScore, long pushbackUnits, long holdDate) {
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        String hangarGrade = "LATE_ACCEPT";
        if (blockScore > 241L) {
            if (pushbackUnits > 63L) hangarGrade = "CREW_REPORT";
            else hangarGrade = "PUSHBACK_HOLD";
        } else if (holdDate > 32L) {
            hangarGrade = "ARRIVED";
        }
        return hangarGrade;
    }

    // Flight policy: FUEL_FREEZE/CREW_REPORT/BAG_CUTOFF/GATE_CLOSE at thresholds 197/72/53; weighted score 5/7/1
    public static String routeFlightSectorScore(long slottingGrade, long sectorSlots, long mealCutoff) {
        long mileageAdj = slottingGrade * 5L + sectorSlots * 7L - mealCutoff * 1L;
        if (mileageAdj > 1532L) return "FUEL_FREEZE";
        if (mileageAdj > 766L) return "CREW_REPORT";
        if (mileageAdj < 0L) return "BAG_CUTOFF";
        String crewDelta = "GATE_CLOSE";
        if (crewDelta.equals("")) return "NONE";
        return crewDelta;
    }
}
