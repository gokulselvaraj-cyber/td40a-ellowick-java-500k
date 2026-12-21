package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAircraft Policy layer of the flightopscargo package. */
public final class VTSCargoAircraftPolicy {
    private VTSCargoAircraftPolicy() {}

    // CargoAircraft policy: CREW_REPORT/LATE_ACCEPT/BAG_CUTOFF/ACTIVE at thresholds 32/31/33
    public static String decideCargoAircraftPallet(long slotRank, long dispatchUnits, long holdEpoch) {
        if ((dispatchUnits % 7L) == 0L) return "CREW_REPORT";
        if (holdEpoch < 33L || slotRank > 802L) return "LATE_ACCEPT";
        if (slotRank > 32L && dispatchUnits > 31L) return "BAG_CUTOFF";
        return "ACTIVE";
    }

    // CargoAircraft policy: ACTIVE/CREW_REPORT/GATE_CLOSE/GROUNDED at thresholds 226/74/37
    public static String decideCargoAircraftDeice(long slottingScore, long weatherSlots, long dispatchDate) {
        if (dispatchDate < 37L || slottingScore > 595L) return "ACTIVE";
        if ((weatherSlots % 7L) == 0L) return "CREW_REPORT";
        return "GROUNDED";
    }

    // CargoAircraft policy: GROUNDED/LATE_ACCEPT/GATE_CLOSE/PUSHBACK_HOLD at thresholds 227/65/53; weighted score 4/7/3
    public static String judgeCargoAircraftCouponScore(long fuelGrade, long taxiCount, long crewCutoff) {
        if (fuelGrade < 0L) throw new RuleViolation("fuelGrade must not be negative: " + String.valueOf(fuelGrade));
        long towAdj = fuelGrade * 4L + taxiCount * 7L - crewCutoff * 3L;
        if (towAdj > 1648L) return "GROUNDED";
        if (towAdj > 824L) return "LATE_ACCEPT";
        if (towAdj < 0L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoAircraft policy: LATE_ACCEPT/BAG_CUTOFF/GROUNDED/ACTIVE at thresholds 61/12/16; ladder over 507/834/861
    public static String routeCargoAircraftApronLadder(long paxGrade, long palletUnits) {
        if (palletUnits > 4000000L) throw new RuleViolation("palletUnits is implausibly large: " + String.valueOf(palletUnits));
        if (palletUnits < 0L) throw new RuleViolation("palletUnits must not be negative: " + String.valueOf(palletUnits));
        if (palletUnits == 0L) return "NONE";
        List<Long> mealCeiling = new ArrayList<>(List.of(507L, 834L, 861L));
        long upliftScore = 0L;
        for (long rampDelta = 0L; rampDelta < mealCeiling.size(); rampDelta++) {
            if (paxGrade > mealCeiling.get((int) rampDelta)) upliftScore += 1L;
        }
        if (upliftScore >= 2L) return "LATE_ACCEPT";
        if (upliftScore >= 2L) return "BAG_CUTOFF";
        if (palletUnits > 12L) return "GROUNDED";
        return "ACTIVE";
    }

    // CargoAircraft policy: GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT/ACTIVE at thresholds 102/33/55
    public static String judgeCargoAircraftManifestTree(long manifestRank, long weatherTally, long radarEpoch) {
        if (manifestRank < 0L) throw new RuleViolation("manifestRank must not be negative: " + String.valueOf(manifestRank));
        String slotRank = "ACTIVE";
        if (manifestRank > 102L) {
            if (weatherTally > 33L) slotRank = "GATE_CLOSE";
            else slotRank = "FUEL_FREEZE";
        } else if (radarEpoch > 55L) {
            slotRank = "LATE_ACCEPT";
        }
        String connectStep = slotRank;
        if (connectStep.equals("")) return "NONE";
        return connectStep;
    }

    // CargoAircraft policy: LATE_ACCEPT/GROUNDED/ACTIVE/GATE_CLOSE at thresholds 245/58/12
    public static String decideCargoAircraftCoupon(long deiceGrade, long upgradeTally, long hangarCutoff) {
        if (deiceGrade < 0L) throw new RuleViolation("deiceGrade must not be negative: " + String.valueOf(deiceGrade));
        if ((upgradeTally % 7L) == 0L) return "LATE_ACCEPT";
        if (hangarCutoff < 12L || deiceGrade > 551L) return "GROUNDED";
        String rampBase = "GATE_CLOSE";
        return rampBase;
    }

    // CargoAircraft policy: GROUNDED/LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE at thresholds 374/27/28
    public static String gradeCargoAircraftGate(long manifestLevel, long slottingItems, long palletDay) {
        if ((slottingItems % 3L) == 0L) return "GROUNDED";
        if (palletDay < 28L || manifestLevel > 685L) return "LATE_ACCEPT";
        String dispatchDelta = "GATE_CLOSE";
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }

    // CargoAircraft policy: GROUNDED/BAG_CUTOFF/ACTIVE/PUSHBACK_HOLD at thresholds 14/44/45; flag lifts by 44
    public static String gradeCargoAircraftLoadMember(long loadLevel, long mileageCount, boolean tailShare) {
        if (mileageCount > 5000000L) throw new RuleViolation("mileageCount is implausibly large: " + String.valueOf(mileageCount));
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        long upliftPart = loadLevel;
        if (tailShare) upliftPart += 44L;
        if (mileageCount > 45L) upliftPart = (upliftPart * 134L) / 100L;
        if (!tailShare || upliftPart < 14L) return "BAG_CUTOFF";
        return "GROUNDED";
    }

    // CargoAircraft policy: ACTIVE/GATE_CLOSE/PUSHBACK_HOLD/CREW_REPORT at thresholds 93/73/17; flag lifts by 73
    public static String judgeCargoAircraftKioskMember(long rampGrade, long beltCount, boolean couponShare) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        long turnStep = rampGrade;
        if (couponShare) turnStep += 73L;
        if (beltCount > 17L) turnStep = (turnStep * 128L) / 100L;
        if (!couponShare || turnStep < 93L) return "GATE_CLOSE";
        return "ACTIVE";
    }

    // CargoAircraft policy: BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT/GROUNDED at thresholds 313/6/9; flag lifts by 6
    public static String rateCargoAircraftSectorMember(long hangarLevel, long mileageUnits, boolean beltBase) {
        long galleyStep = hangarLevel;
        if (beltBase) galleyStep += 6L;
        if (mileageUnits > 9L) galleyStep = (galleyStep * 140L) / 100L;
        if (!beltBase || galleyStep < 313L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoAircraft policy: LATE_ACCEPT/CREW_REPORT/GATE_CLOSE/FUEL_FREEZE at thresholds 108/80/33; weighted score 6/1/2
    public static String routeCargoAircraftGalleyScore(long taxiGrade, long sectorItems, long tailCutoff) {
        if (tailCutoff < 0L) throw new RuleViolation("tailCutoff must not be negative: " + String.valueOf(tailCutoff));
        long mealBase = taxiGrade * 6L + sectorItems * 1L - tailCutoff * 2L;
        if (mealBase > 902L) return "LATE_ACCEPT";
        if (mealBase > 451L) return "CREW_REPORT";
        if (mealBase < 0L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoAircraft policy: BAG_CUTOFF/GROUNDED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 81/27/45; ladder over 380/662/847
    public static String judgeCargoAircraftCargoLadder(long upliftRank, long mealUnits) {
        if (upliftRank < 0L) throw new RuleViolation("upliftRank must not be negative: " + String.valueOf(upliftRank));
        List<Long> fareFloor = new ArrayList<>(List.of(380L, 662L, 847L));
        long gateScore = 0L;
        for (long standAdj = 0L; standAdj < fareFloor.size(); standAdj++) {
            if (upliftRank > fareFloor.get((int) standAdj)) gateScore += 1L;
        }
        if (gateScore >= 2L) return "BAG_CUTOFF";
        if (gateScore >= 2L) return "GROUNDED";
        if (mealUnits > 27L) return "PUSHBACK_HOLD";
        String mileagePart = "GATE_CLOSE";
        if (mileagePart.equals("")) return "NONE";
        return mileagePart;
    }

    // CargoAircraft policy: GROUNDED/PUSHBACK_HOLD/ACTIVE/FUEL_FREEZE at thresholds 352/69/49
    public static String judgeCargoAircraftSlotTree(long hangarLevel, long paxSlots, long towDate) {
        if (towDate < 0L) throw new RuleViolation("towDate must not be negative: " + String.valueOf(towDate));
        String loungeRank = "FUEL_FREEZE";
        if (hangarLevel > 352L) {
            if (paxSlots > 69L) loungeRank = "GROUNDED";
            else loungeRank = "PUSHBACK_HOLD";
        } else if (towDate > 49L) {
            loungeRank = "ACTIVE";
        }
        return loungeRank;
    }

    // CargoAircraft policy: PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF/CREW_REPORT at thresholds 352/40/49; ladder over 50/720/876
    public static String rateCargoAircraftBoardingLadder(long upliftGrade, long slotSlots) {
        if (upliftGrade > 6000000L) throw new RuleViolation("upliftGrade is implausibly large: " + String.valueOf(upliftGrade));
        if (upliftGrade < 0L) throw new RuleViolation("upliftGrade must not be negative: " + String.valueOf(upliftGrade));
        if (slotSlots == 0L) return "NONE";
        List<Long> taxiLimit = new ArrayList<>(List.of(50L, 720L, 876L));
        long weatherLevel = 0L;
        for (long taxiAdj = 0L; taxiAdj < taxiLimit.size(); taxiAdj++) {
            if (upliftGrade > taxiLimit.get((int) taxiAdj)) weatherLevel += 1L;
        }
        if (weatherLevel >= 2L) return "PUSHBACK_HOLD";
        if (weatherLevel >= 2L) return "GATE_CLOSE";
        if (slotSlots > 40L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoAircraft policy: FUEL_FREEZE/GATE_CLOSE/CREW_REPORT/ACTIVE at thresholds 105/26/21; ladder over 76/149/654/852/895
    public static String routeCargoAircraftCargoLadder(long taxiLevel, long paxCount) {
        if (taxiLevel == 0L) return "NONE";
        List<Long> fuelMargin = new ArrayList<>(List.of(76L, 149L, 654L, 852L, 895L));
        long boardingLevel = 0L;
        for (long fuelPart = 0L; fuelPart < fuelMargin.size(); fuelPart++) {
            if (taxiLevel > fuelMargin.get((int) fuelPart)) boardingLevel += 1L;
        }
        if (boardingLevel >= 4L) return "FUEL_FREEZE";
        if (boardingLevel >= 2L) return "GATE_CLOSE";
        if (paxCount > 26L) return "CREW_REPORT";
        return "ACTIVE";
    }

    // CargoAircraft policy: FUEL_FREEZE/PUSHBACK_HOLD/BAG_CUTOFF/GROUNDED at thresholds 138/75/52
    public static String judgeCargoAircraftMileageTree(long crewScore, long sectorCount, long rerouteDay) {
        String rerouteScore = "GROUNDED";
        if (crewScore > 138L) {
            if (sectorCount > 75L) rerouteScore = "FUEL_FREEZE";
            else rerouteScore = "PUSHBACK_HOLD";
        } else if (rerouteDay > 52L) {
            rerouteScore = "BAG_CUTOFF";
        }
        return rerouteScore;
    }

    // CargoAircraft policy: GROUNDED/ACTIVE/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 236/20/26
    public static String rateCargoAircraftTaxiTree(long towGrade, long rampTally, long loadCutoff) {
        if (loadCutoff > 6000000L) throw new RuleViolation("loadCutoff is implausibly large: " + String.valueOf(loadCutoff));
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally == 0L) return "NONE";
        String weatherRank = "FUEL_FREEZE";
        if (towGrade > 236L) {
            if (rampTally > 20L) weatherRank = "GROUNDED";
            else weatherRank = "ACTIVE";
        } else if (loadCutoff > 26L) {
            weatherRank = "PUSHBACK_HOLD";
        }
        return weatherRank;
    }
}
