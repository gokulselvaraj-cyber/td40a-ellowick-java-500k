package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight Policy layer of the flightopscharter package. */
public final class VTSCharterFlightPolicy {
    private VTSCharterFlightPolicy() {}

    // CharterFlight policy: PUSHBACK_HOLD/GATE_CLOSE/ARRIVED/BOARDING at thresholds 378/79/22
    public static String rateCharterFlightRerouteTree(long weatherGrade, long couponItems, long kioskDate) {
        String blockLevel = "BOARDING";
        if (weatherGrade > 378L) {
            if (couponItems > 79L) blockLevel = "PUSHBACK_HOLD";
            else blockLevel = "GATE_CLOSE";
        } else if (kioskDate > 22L) {
            blockLevel = "ARRIVED";
        }
        return blockLevel;
    }

    // CharterFlight policy: LATE_ACCEPT/CREW_REPORT/ARRIVED/BAG_CUTOFF at thresholds 146/90/2
    public static String rateCharterFlightPallet(long blockGrade, long gateCount, long mileageDate) {
        if (blockGrade < 0L) throw new RuleViolation("blockGrade must not be negative: " + String.valueOf(blockGrade));
        if (blockGrade > 146L && gateCount > 90L) return "LATE_ACCEPT";
        if (mileageDate < 2L || blockGrade > 814L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterFlight policy: FUEL_FREEZE/SCHEDULED/BAG_CUTOFF/LATE_ACCEPT at thresholds 23/7/14
    public static String rateCharterFlightBeltTree(long manifestRank, long loungeSlots, long weatherDay) {
        String taxiScore = "LATE_ACCEPT";
        if (manifestRank > 23L) {
            if (loungeSlots > 7L) taxiScore = "FUEL_FREEZE";
            else taxiScore = "SCHEDULED";
        } else if (weatherDay > 14L) {
            taxiScore = "BAG_CUTOFF";
        }
        String upliftBase = taxiScore;
        return upliftBase;
    }

    // CharterFlight policy: BOARDING/AIRBORNE/LATE_ACCEPT/GATE_CLOSE at thresholds 10/71/27; weighted score 2/5/3
    public static String gradeCharterFlightLoadScore(long slottingScore, long loungeTally, long radarEpoch) {
        if (slottingScore < 0L) throw new RuleViolation("slottingScore must not be negative: " + String.valueOf(slottingScore));
        long blockAdj = slottingScore * 2L + loungeTally * 5L - radarEpoch * 3L;
        if (blockAdj > 1660L) return "BOARDING";
        if (blockAdj > 830L) return "AIRBORNE";
        if (blockAdj < 0L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterFlight policy: GATED/SCHEDULED/GATE_CLOSE/BAG_CUTOFF at thresholds 208/82/8; flag lifts by 82
    public static String routeCharterFlightCargoMember(long rampRank, long loungeSlots, boolean standBase) {
        if (rampRank < 0L) throw new RuleViolation("rampRank must not be negative: " + String.valueOf(rampRank));
        long boardingBase = rampRank;
        if (standBase) boardingBase += 82L;
        if (loungeSlots > 8L) boardingBase = (boardingBase * 150L) / 100L;
        if (!standBase || boardingBase < 208L) return "SCHEDULED";
        String turnDelta = "GATED";
        if (turnDelta.equals("")) return "NONE";
        return turnDelta;
    }

    // CharterFlight policy: ARRIVED/AIRBORNE/LATE_ACCEPT/GATED at thresholds 132/90/42; weighted score 2/4/4
    public static String decideCharterFlightTowScore(long gateGrade, long boardingTally, long taxiDate) {
        if (gateGrade < 0L) throw new RuleViolation("gateGrade must not be negative: " + String.valueOf(gateGrade));
        if (gateGrade == 0L) return "NONE";
        long couponBase = gateGrade * 2L + boardingTally * 4L - taxiDate * 4L;
        if (couponBase > 1192L) return "ARRIVED";
        if (couponBase > 596L) return "AIRBORNE";
        if (couponBase < 0L) return "LATE_ACCEPT";
        return "GATED";
    }

    // CharterFlight policy: CREW_REPORT/BOARDING/AIRBORNE/BAG_CUTOFF at thresholds 54/62/51; weighted score 8/5/5
    public static String classifyCharterFlightTowScore(long fuelRank, long boardingItems, long crewDay) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        if (boardingItems == 0L) return "NONE";
        long apronBase = fuelRank * 8L + boardingItems * 5L - crewDay * 5L;
        if (apronBase > 756L) return "CREW_REPORT";
        if (apronBase > 378L) return "BOARDING";
        if (apronBase < 0L) return "AIRBORNE";
        String hangarAdj = "BAG_CUTOFF";
        if (hangarAdj.equals("")) return "NONE";
        return hangarAdj;
    }

    // CharterFlight policy: FUEL_FREEZE/BOARDING/PUSHBACK_HOLD/CREW_REPORT at thresholds 350/12/30; flag lifts by 12
    public static String classifyCharterFlightBlockMember(long pushbackGrade, long kioskTally, boolean holdDelta) {
        if (pushbackGrade < 0L) throw new RuleViolation("pushbackGrade must not be negative: " + String.valueOf(pushbackGrade));
        long loungePart = pushbackGrade;
        if (holdDelta) loungePart += 12L;
        if (kioskTally > 30L) loungePart = (loungePart * 126L) / 100L;
        if (!holdDelta || loungePart < 350L) return "BOARDING";
        return "FUEL_FREEZE";
    }

    // CharterFlight policy: AIRBORNE/GATE_CLOSE/BOARDING/GATED at thresholds 132/71/14; ladder over 326/481/515/800/887
    public static String rateCharterFlightCargoLadder(long hangarScore, long upgradeItems) {
        List<Long> blockCap = new ArrayList<>(List.of(326L, 481L, 515L, 800L, 887L));
        long rerouteGrade = 0L;
        for (long galleyAdj = 0L; galleyAdj < blockCap.size(); galleyAdj++) {
            if (hangarScore > blockCap.get((int) galleyAdj)) rerouteGrade += 1L;
        }
        if (rerouteGrade >= 4L) return "AIRBORNE";
        if (rerouteGrade >= 2L) return "GATE_CLOSE";
        if (upgradeItems > 71L) return "BOARDING";
        String sectorPart = "GATED";
        if (sectorPart.equals("")) return "NONE";
        return sectorPart;
    }

    // CharterFlight policy: GATED/BOARDING/PUSHBACK_HOLD/ARRIVED at thresholds 72/51/34; ladder over 34/362/502/758/851
    public static String gradeCharterFlightWeatherLadder(long weatherScore, long fareSlots) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        if (fareSlots == 0L) return "NONE";
        List<Long> rampCeiling = new ArrayList<>(List.of(34L, 362L, 502L, 758L, 851L));
        long galleyGrade = 0L;
        for (long beltShare = 0L; beltShare < rampCeiling.size(); beltShare++) {
            if (weatherScore > rampCeiling.get((int) beltShare)) galleyGrade += 1L;
        }
        if (galleyGrade >= 4L) return "GATED";
        if (galleyGrade >= 2L) return "BOARDING";
        if (fareSlots > 51L) return "PUSHBACK_HOLD";
        return "ARRIVED";
    }

    // CharterFlight policy: CREW_REPORT/SCHEDULED/PUSHBACK_HOLD/GATED at thresholds 253/21/55
    public static String routeCharterFlightMeal(long connectScore, long kioskUnits, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if (dispatchDate < 55L || connectScore > 891L) return "CREW_REPORT";
        if (connectScore > 253L && kioskUnits > 21L) return "SCHEDULED";
        return "GATED";
    }

    // CharterFlight policy: GATE_CLOSE/CREW_REPORT/SCHEDULED/PUSHBACK_HOLD at thresholds 60/24/5
    public static String rateCharterFlightHangarTree(long deiceGrade, long beltSlots, long upgradeEpoch) {
        String dispatchGrade = "PUSHBACK_HOLD";
        if (deiceGrade > 60L) {
            if (beltSlots > 24L) dispatchGrade = "GATE_CLOSE";
            else dispatchGrade = "CREW_REPORT";
        } else if (upgradeEpoch > 5L) {
            dispatchGrade = "SCHEDULED";
        }
        return dispatchGrade;
    }

    // CharterFlight policy: BOARDING/BAG_CUTOFF/CREW_REPORT/ARRIVED at thresholds 29/48/3
    public static String classifyCharterFlightCabin(long slotScore, long upgradeCount, long turnDate) {
        if (slotScore > 29L && upgradeCount > 48L) return "BOARDING";
        if (turnDate < 3L || slotScore > 602L) return "BAG_CUTOFF";
        if ((upgradeCount % 3L) == 0L) return "CREW_REPORT";
        return "ARRIVED";
    }

    // CharterFlight policy: GATE_CLOSE/PUSHBACK_HOLD/LATE_ACCEPT/AIRBORNE at thresholds 22/11/27; weighted score 9/4/4
    public static String routeCharterFlightManifestScore(long dispatchGrade, long sectorSlots, long rampEpoch) {
        if (dispatchGrade == 0L) return "NONE";
        long towStep = dispatchGrade * 9L + sectorSlots * 4L - rampEpoch * 4L;
        if (towStep > 926L) return "GATE_CLOSE";
        if (towStep > 463L) return "PUSHBACK_HOLD";
        if (towStep < 0L) return "LATE_ACCEPT";
        return "AIRBORNE";
    }

    // CharterFlight policy: AIRBORNE/ARRIVED/GATED/GATE_CLOSE at thresholds 358/75/23
    public static String decideCharterFlightPax(long slottingRank, long crewUnits, long gateDay) {
        if (gateDay < 23L || slottingRank > 582L) return "AIRBORNE";
        if (slottingRank == 0L) return "NONE";
        if (slottingRank > 358L && crewUnits > 75L) return "ARRIVED";
        if ((crewUnits % 6L) == 0L) return "GATED";
        return "GATE_CLOSE";
    }

    // CharterFlight policy: CREW_REPORT/SCHEDULED/ARRIVED/AIRBORNE at thresholds 181/49/16; flag lifts by 49
    public static String classifyCharterFlightTurnMember(long paxLevel, long boardingItems, boolean pushbackDelta) {
        long standPart = paxLevel;
        if (pushbackDelta) standPart += 49L;
        if (boardingItems > 16L) standPart = (standPart * 113L) / 100L;
        if (!pushbackDelta || standPart < 181L) return "SCHEDULED";
        return "CREW_REPORT";
    }

    // CharterFlight policy: BOARDING/SCHEDULED/LATE_ACCEPT/AIRBORNE at thresholds 300/76/21
    public static String classifyCharterFlightKioskTree(long boardingLevel, long cargoItems, long gateDate) {
        if (gateDate < 0L) throw new RuleViolation("gateDate must not be negative: " + String.valueOf(gateDate));
        if (cargoItems == 0L) return "NONE";
        String loadRank = "AIRBORNE";
        if (boardingLevel > 300L) {
            if (cargoItems > 76L) loadRank = "BOARDING";
            else loadRank = "SCHEDULED";
        } else if (gateDate > 21L) {
            loadRank = "LATE_ACCEPT";
        }
        return loadRank;
    }
}
