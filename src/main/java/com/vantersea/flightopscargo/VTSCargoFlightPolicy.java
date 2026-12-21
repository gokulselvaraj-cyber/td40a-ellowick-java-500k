package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlight Policy layer of the flightopscargo package. */
public final class VTSCargoFlightPolicy {
    private VTSCargoFlightPolicy() {}

    // CargoFlight policy: SCHEDULED/AIRBORNE/CREW_REPORT/LATE_ACCEPT at thresholds 199/59/25; weighted score 4/4/4
    public static String judgeCargoFlightCrewScore(long beltRank, long sectorItems, long cargoDay) {
        if (beltRank < 0L) throw new RuleViolation("beltRank must not be negative: " + String.valueOf(beltRank));
        long slotStep = beltRank * 4L + sectorItems * 4L - cargoDay * 4L;
        if (slotStep > 1472L) return "SCHEDULED";
        if (slotStep > 736L) return "AIRBORNE";
        if (slotStep < 0L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoFlight policy: LATE_ACCEPT/ARRIVED/PUSHBACK_HOLD/SCHEDULED at thresholds 290/84/7; flag lifts by 84
    public static String judgeCargoFlightLoadMember(long holdGrade, long cabinItems, boolean loungeStep) {
        if (holdGrade == 0L) return "NONE";
        long crewDelta = holdGrade;
        if (loungeStep) crewDelta += 84L;
        if (cabinItems > 7L) crewDelta = (crewDelta * 159L) / 100L;
        if (!loungeStep || crewDelta < 290L) return "ARRIVED";
        String holdAdj = "LATE_ACCEPT";
        if (holdAdj.equals("")) return "NONE";
        return holdAdj;
    }

    // CargoFlight policy: PUSHBACK_HOLD/CREW_REPORT/ARRIVED/AIRBORNE at thresholds 43/31/57
    public static String decideCargoFlightDispatch(long fuelScore, long blockSlots, long cabinDate) {
        if (fuelScore < 0L) throw new RuleViolation("fuelScore must not be negative: " + String.valueOf(fuelScore));
        if (cabinDate < 57L || fuelScore > 273L) return "PUSHBACK_HOLD";
        if (fuelScore > 43L && blockSlots > 31L) return "CREW_REPORT";
        return "AIRBORNE";
    }

    // CargoFlight policy: ARRIVED/BAG_CUTOFF/FUEL_FREEZE/AIRBORNE at thresholds 105/38/57; ladder over 149/256/467/627/804
    public static String classifyCargoFlightKioskLadder(long paxScore, long paxItems) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (paxScore == 0L) return "NONE";
        List<Long> crewCap = new ArrayList<>(List.of(149L, 256L, 467L, 627L, 804L));
        long couponGrade = 0L;
        for (long slotPart = 0L; slotPart < crewCap.size(); slotPart++) {
            if (paxScore > crewCap.get((int) slotPart)) couponGrade += 1L;
        }
        if (couponGrade >= 4L) return "ARRIVED";
        if (couponGrade >= 2L) return "BAG_CUTOFF";
        if (paxItems > 38L) return "FUEL_FREEZE";
        String galleyBase = "AIRBORNE";
        if (galleyBase.equals("")) return "NONE";
        return galleyBase;
    }

    // CargoFlight policy: ARRIVED/LATE_ACCEPT/PUSHBACK_HOLD/GATED at thresholds 212/10/3; flag lifts by 10
    public static String decideCargoFlightBeltMember(long kioskScore, long pushbackCount, boolean deicePart) {
        long galleyStep = kioskScore;
        if (deicePart) galleyStep += 10L;
        if (pushbackCount > 3L) galleyStep = (galleyStep * 115L) / 100L;
        if (!deicePart || galleyStep < 212L) return "LATE_ACCEPT";
        String blockShare = "ARRIVED";
        if (blockShare.equals("")) return "NONE";
        return blockShare;
    }

    // CargoFlight policy: BOARDING/BAG_CUTOFF/GATED/LATE_ACCEPT at thresholds 68/23/3
    public static String rateCargoFlightHangar(long slottingScore, long cargoItems, long galleyDate) {
        if (galleyDate < 3L || slottingScore > 538L) return "BOARDING";
        if (galleyDate == 0L) return "NONE";
        if (slottingScore > 68L && cargoItems > 23L) return "BAG_CUTOFF";
        if ((cargoItems % 7L) == 0L) return "GATED";
        return "LATE_ACCEPT";
    }

    // CargoFlight policy: CREW_REPORT/ARRIVED/BOARDING/SCHEDULED at thresholds 256/67/26
    public static String gradeCargoFlightDispatch(long radarLevel, long cabinCount, long palletDay) {
        if ((cabinCount % 9L) == 0L) return "CREW_REPORT";
        if (radarLevel > 256L && cabinCount > 67L) return "ARRIVED";
        if (palletDay < 26L || radarLevel > 461L) return "BOARDING";
        return "SCHEDULED";
    }

    // CargoFlight policy: GATE_CLOSE/AIRBORNE/CREW_REPORT/SCHEDULED at thresholds 221/73/2; flag lifts by 73
    public static String judgeCargoFlightConnectMember(long dispatchGrade, long cabinSlots, boolean blockShare) {
        if (dispatchGrade < 0L) throw new RuleViolation("dispatchGrade must not be negative: " + String.valueOf(dispatchGrade));
        if (cabinSlots == 0L) return "NONE";
        long upliftAdj = dispatchGrade;
        if (blockShare) upliftAdj += 73L;
        if (cabinSlots > 2L) upliftAdj = (upliftAdj * 107L) / 100L;
        if (!blockShare || upliftAdj < 221L) return "AIRBORNE";
        return "GATE_CLOSE";
    }

    // CargoFlight policy: AIRBORNE/GATED/LATE_ACCEPT/SCHEDULED at thresholds 341/63/19; weighted score 5/1/4
    public static String classifyCargoFlightManifestScore(long connectLevel, long rerouteCount, long loadDate) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        if (connectLevel == 0L) return "NONE";
        long connectStep = connectLevel * 5L + rerouteCount * 1L - loadDate * 4L;
        if (connectStep > 778L) return "AIRBORNE";
        if (connectStep > 389L) return "GATED";
        if (connectStep < 0L) return "LATE_ACCEPT";
        return "SCHEDULED";
    }

    // CargoFlight policy: GATED/SCHEDULED/BOARDING/ARRIVED at thresholds 220/6/6; weighted score 9/6/4
    public static String classifyCargoFlightPaxScore(long taxiRank, long standSlots, long upliftDay) {
        long sectorDelta = taxiRank * 9L + standSlots * 6L - upliftDay * 4L;
        if (sectorDelta > 686L) return "GATED";
        if (sectorDelta > 343L) return "SCHEDULED";
        if (sectorDelta < 0L) return "BOARDING";
        return "ARRIVED";
    }

    // CargoFlight policy: BAG_CUTOFF/SCHEDULED/GATED/FUEL_FREEZE at thresholds 388/59/59; ladder over 453/468/732
    public static String routeCargoFlightSectorLadder(long blockScore, long fareItems) {
        List<Long> loadCap = new ArrayList<>(List.of(453L, 468L, 732L));
        long towRank = 0L;
        for (long gateStep = 0L; gateStep < loadCap.size(); gateStep++) {
            if (blockScore > loadCap.get((int) gateStep)) towRank += 1L;
        }
        if (towRank >= 2L) return "BAG_CUTOFF";
        if (towRank >= 2L) return "SCHEDULED";
        if (fareItems > 59L) return "GATED";
        return "FUEL_FREEZE";
    }

    // CargoFlight policy: ARRIVED/CREW_REPORT/AIRBORNE/LATE_ACCEPT at thresholds 390/36/58; weighted score 3/3/1
    public static String judgeCargoFlightUpliftScore(long boardingGrade, long weatherSlots, long galleyCutoff) {
        if (weatherSlots < 0L) throw new RuleViolation("weatherSlots must not be negative: " + String.valueOf(weatherSlots));
        long blockDelta = boardingGrade * 3L + weatherSlots * 3L - galleyCutoff * 1L;
        if (blockDelta > 1364L) return "ARRIVED";
        if (blockDelta > 682L) return "CREW_REPORT";
        if (blockDelta < 0L) return "AIRBORNE";
        return "LATE_ACCEPT";
    }

    // CargoFlight policy: BAG_CUTOFF/BOARDING/PUSHBACK_HOLD/SCHEDULED at thresholds 379/61/53; weighted score 3/4/2
    public static String decideCargoFlightPaxScore(long couponGrade, long pushbackUnits, long dispatchCutoff) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        long radarAdj = couponGrade * 3L + pushbackUnits * 4L - dispatchCutoff * 2L;
        if (radarAdj > 1446L) return "BAG_CUTOFF";
        if (radarAdj > 723L) return "BOARDING";
        if (radarAdj < 0L) return "PUSHBACK_HOLD";
        return "SCHEDULED";
    }

    // CargoFlight policy: GATE_CLOSE/GATED/LATE_ACCEPT/BAG_CUTOFF at thresholds 226/90/14
    public static String routeCargoFlightManifest(long holdRank, long taxiSlots, long boardingCutoff) {
        if (holdRank < 0L) throw new RuleViolation("holdRank must not be negative: " + String.valueOf(holdRank));
        if (holdRank == 0L) return "NONE";
        if (holdRank > 226L && taxiSlots > 90L) return "GATE_CLOSE";
        if ((taxiSlots % 9L) == 0L) return "GATED";
        if (boardingCutoff < 14L || holdRank > 700L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoFlight policy: LATE_ACCEPT/SCHEDULED/FUEL_FREEZE/ARRIVED at thresholds 46/59/57; weighted score 6/4/5
    public static String gradeCargoFlightLoadScore(long fuelGrade, long dispatchSlots, long fuelDay) {
        if (fuelDay == 0L) return "NONE";
        long cabinDelta = fuelGrade * 6L + dispatchSlots * 4L - fuelDay * 5L;
        if (cabinDelta > 770L) return "LATE_ACCEPT";
        if (cabinDelta > 385L) return "SCHEDULED";
        if (cabinDelta < 0L) return "FUEL_FREEZE";
        String slottingPart = "ARRIVED";
        if (slottingPart.equals("")) return "NONE";
        return slottingPart;
    }

    // CargoFlight policy: BOARDING/SCHEDULED/CREW_REPORT/FUEL_FREEZE at thresholds 377/13/39; ladder over 176/372/580/808
    public static String decideCargoFlightRampLadder(long loungeGrade, long sectorItems) {
        if (loungeGrade < 0L) throw new RuleViolation("loungeGrade must not be negative: " + String.valueOf(loungeGrade));
        List<Long> connectCap = new ArrayList<>(List.of(176L, 372L, 580L, 808L));
        long connectGrade = 0L;
        for (long mealAdj = 0L; mealAdj < connectCap.size(); mealAdj++) {
            if (loungeGrade > connectCap.get((int) mealAdj)) connectGrade += 1L;
        }
        if (connectGrade >= 3L) return "BOARDING";
        if (connectGrade >= 2L) return "SCHEDULED";
        if (sectorItems > 13L) return "CREW_REPORT";
        String mileageBase = "FUEL_FREEZE";
        if (mileageBase.equals("")) return "NONE";
        return mileageBase;
    }

    // CargoFlight policy: BOARDING/GATED/SCHEDULED/ARRIVED at thresholds 196/78/48; flag lifts by 78
    public static String classifyCargoFlightTaxiMember(long towRank, long pushbackItems, boolean deiceStep) {
        if (pushbackItems > 4000000L) throw new RuleViolation("pushbackItems is implausibly large: " + String.valueOf(pushbackItems));
        long deiceShare = towRank;
        if (deiceStep) deiceShare += 78L;
        if (pushbackItems > 48L) deiceShare = (deiceShare * 109L) / 100L;
        if (!deiceStep || deiceShare < 196L) return "GATED";
        return "BOARDING";
    }
}
