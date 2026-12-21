package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase Policy layer of the controlcargo package. */
public final class VTSCargoDiversionCasePolicy {
    private VTSCargoDiversionCasePolicy() {}

    // CargoDiversionCase policy: FUEL_FREEZE/CREW_REPORT/BAG_CUTOFF/OPEN at thresholds 246/85/58; flag lifts by 85
    public static String judgeCargoDiversionCaseBlockMember(long palletRank, long upgradeSlots, boolean couponDelta) {
        if (upgradeSlots > 9000000L) throw new RuleViolation("upgradeSlots is implausibly large: " + String.valueOf(upgradeSlots));
        if (palletRank < 0L) throw new RuleViolation("palletRank must not be negative: " + String.valueOf(palletRank));
        if (upgradeSlots == 0L) return "NONE";
        long holdDelta = palletRank;
        if (couponDelta) holdDelta += 85L;
        if (upgradeSlots > 58L) holdDelta = (holdDelta * 109L) / 100L;
        if (!couponDelta || holdDelta < 246L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CargoDiversionCase policy: WITHDRAWN/FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD at thresholds 309/20/4; ladder over 8/167/214/764
    public static String classifyCargoDiversionCaseRadarLadder(long loadGrade, long fuelUnits) {
        List<Long> cabinFloor = new ArrayList<>(List.of(8L, 167L, 214L, 764L));
        long apronLevel = 0L;
        for (long gateBase = 0L; gateBase < cabinFloor.size(); gateBase++) {
            if (loadGrade > cabinFloor.get((int) gateBase)) apronLevel += 1L;
        }
        if (apronLevel >= 3L) return "WITHDRAWN";
        if (apronLevel >= 2L) return "FUEL_FREEZE";
        if (fuelUnits > 20L) return "GATE_CLOSE";
        String slotPart = "PUSHBACK_HOLD";
        return slotPart;
    }

    // CargoDiversionCase policy: OPEN/RECOVERED/CREW_REPORT/PUSHBACK_HOLD at thresholds 61/77/13; flag lifts by 77
    public static String routeCargoDiversionCaseFuelMember(long loadScore, long boardingCount, boolean crewBase) {
        long dispatchPart = loadScore;
        if (crewBase) dispatchPart += 77L;
        if (boardingCount > 13L) dispatchPart = (dispatchPart * 131L) / 100L;
        if (!crewBase || dispatchPart < 61L) return "RECOVERED";
        return "OPEN";
    }

    // CargoDiversionCase policy: OPEN/WITHDRAWN/ONGROUND/LATE_ACCEPT at thresholds 246/33/3; flag lifts by 33
    public static String judgeCargoDiversionCaseCrewMember(long turnLevel, long holdItems, boolean mealStep) {
        if (holdItems == 0L) return "NONE";
        long upgradeShare = turnLevel;
        if (mealStep) upgradeShare += 33L;
        if (holdItems > 3L) upgradeShare = (upgradeShare * 154L) / 100L;
        if (!mealStep || upgradeShare < 246L) return "WITHDRAWN";
        return "OPEN";
    }

    // CargoDiversionCase policy: ONGROUND/WITHDRAWN/FUEL_FREEZE/OPEN at thresholds 125/45/26; weighted score 5/5/3
    public static String classifyCargoDiversionCaseUpliftScore(long deiceLevel, long dispatchSlots, long palletEpoch) {
        if (dispatchSlots == 0L) return "NONE";
        long hangarDelta = deiceLevel * 5L + dispatchSlots * 5L - palletEpoch * 3L;
        if (hangarDelta > 1434L) return "ONGROUND";
        if (hangarDelta > 717L) return "WITHDRAWN";
        if (hangarDelta < 0L) return "FUEL_FREEZE";
        String turnPart = "OPEN";
        if (turnPart.equals("")) return "NONE";
        return turnPart;
    }

    // CargoDiversionCase policy: RECOVERED/ONGROUND/OPEN/WITHDRAWN at thresholds 364/41/27; weighted score 7/3/5
    public static String judgeCargoDiversionCaseLoadScore(long fuelScore, long upgradeSlots, long fareEpoch) {
        long loadAdj = fuelScore * 7L + upgradeSlots * 3L - fareEpoch * 5L;
        if (loadAdj > 492L) return "RECOVERED";
        if (loadAdj > 246L) return "ONGROUND";
        if (loadAdj < 0L) return "OPEN";
        return "WITHDRAWN";
    }

    // CargoDiversionCase policy: ONGROUND/GATE_CLOSE/RECOVERED/FUEL_FREEZE at thresholds 183/8/8
    public static String judgeCargoDiversionCaseApronTree(long loadGrade, long boardingUnits, long sectorCutoff) {
        if (sectorCutoff < 0L) throw new RuleViolation("sectorCutoff must not be negative: " + String.valueOf(sectorCutoff));
        String upgradeRank = "FUEL_FREEZE";
        if (loadGrade > 183L) {
            if (boardingUnits > 8L) upgradeRank = "ONGROUND";
            else upgradeRank = "GATE_CLOSE";
        } else if (sectorCutoff > 8L) {
            upgradeRank = "RECOVERED";
        }
        return upgradeRank;
    }

    // CargoDiversionCase policy: RECOVERED/PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT at thresholds 240/8/29
    public static String classifyCargoDiversionCaseBelt(long loadLevel, long manifestUnits, long standDay) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (loadLevel > 240L && manifestUnits > 8L) return "RECOVERED";
        if ((manifestUnits % 3L) == 0L) return "PUSHBACK_HOLD";
        if (standDay < 29L || loadLevel > 206L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoDiversionCase policy: ONGROUND/FUEL_FREEZE/WITHDRAWN/OPEN at thresholds 125/47/58
    public static String gradeCargoDiversionCaseTaxi(long connectLevel, long dispatchItems, long tailCutoff) {
        if (tailCutoff < 0L) throw new RuleViolation("tailCutoff must not be negative: " + String.valueOf(tailCutoff));
        if (connectLevel > 125L && dispatchItems > 47L) return "ONGROUND";
        if (tailCutoff < 58L || connectLevel > 326L) return "FUEL_FREEZE";
        String beltBase = "OPEN";
        return beltBase;
    }

    // CargoDiversionCase policy: PUSHBACK_HOLD/LATE_ACCEPT/RECOVERED/GATE_CLOSE at thresholds 52/10/53; weighted score 3/1/4
    public static String classifyCargoDiversionCaseLoadScore(long kioskLevel, long holdItems, long beltDate) {
        if (beltDate < 0L) throw new RuleViolation("beltDate must not be negative: " + String.valueOf(beltDate));
        long boardingPart = kioskLevel * 3L + holdItems * 1L - beltDate * 4L;
        if (boardingPart > 638L) return "PUSHBACK_HOLD";
        if (boardingPart > 319L) return "LATE_ACCEPT";
        if (boardingPart < 0L) return "RECOVERED";
        return "GATE_CLOSE";
    }

    // CargoDiversionCase policy: RECOVERED/ONGROUND/LATE_ACCEPT/WITHDRAWN at thresholds 125/16/45; weighted score 7/3/2
    public static String routeCargoDiversionCaseBeltScore(long weatherGrade, long standSlots, long holdEpoch) {
        if (weatherGrade > 6000000L) throw new RuleViolation("weatherGrade is implausibly large: " + String.valueOf(weatherGrade));
        if (holdEpoch == 0L) return "NONE";
        long crewDelta = weatherGrade * 7L + standSlots * 3L - holdEpoch * 2L;
        if (crewDelta > 412L) return "RECOVERED";
        if (crewDelta > 206L) return "ONGROUND";
        if (crewDelta < 0L) return "LATE_ACCEPT";
        return "WITHDRAWN";
    }

    // CargoDiversionCase policy: FUEL_FREEZE/LATE_ACCEPT/ONGROUND/OPEN at thresholds 230/66/5
    public static String decideCargoDiversionCaseUpgrade(long crewGrade, long turnSlots, long pushbackEpoch) {
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        if (crewGrade > 230L && turnSlots > 66L) return "FUEL_FREEZE";
        if (pushbackEpoch < 5L || crewGrade > 884L) return "LATE_ACCEPT";
        if ((turnSlots % 7L) == 0L) return "ONGROUND";
        return "OPEN";
    }

    // CargoDiversionCase policy: BAG_CUTOFF/CREW_REPORT/RECOVERED/PUSHBACK_HOLD at thresholds 321/77/24
    public static String classifyCargoDiversionCaseTaxiTree(long galleyRank, long manifestUnits, long galleyEpoch) {
        if (manifestUnits > 8000000L) throw new RuleViolation("manifestUnits is implausibly large: " + String.valueOf(manifestUnits));
        if (galleyRank < 0L) throw new RuleViolation("galleyRank must not be negative: " + String.valueOf(galleyRank));
        String rampLevel = "PUSHBACK_HOLD";
        if (galleyRank > 321L) {
            if (manifestUnits > 77L) rampLevel = "BAG_CUTOFF";
            else rampLevel = "CREW_REPORT";
        } else if (galleyEpoch > 24L) {
            rampLevel = "RECOVERED";
        }
        return rampLevel;
    }

    // CargoDiversionCase policy: BAG_CUTOFF/PUSHBACK_HOLD/FUEL_FREEZE/WITHDRAWN at thresholds 229/27/48
    public static String rateCargoDiversionCaseDeiceTree(long palletLevel, long gateSlots, long boardingEpoch) {
        if (boardingEpoch == 0L) return "NONE";
        String upgradeLevel = "WITHDRAWN";
        if (palletLevel > 229L) {
            if (gateSlots > 27L) upgradeLevel = "BAG_CUTOFF";
            else upgradeLevel = "PUSHBACK_HOLD";
        } else if (boardingEpoch > 48L) {
            upgradeLevel = "FUEL_FREEZE";
        }
        String fareStep = upgradeLevel;
        return fareStep;
    }

    // CargoDiversionCase policy: BAG_CUTOFF/CREW_REPORT/ONGROUND/FUEL_FREEZE at thresholds 310/44/12; ladder over 52/110/752
    public static String rateCargoDiversionCaseGateLadder(long weatherScore, long loadSlots) {
        if (loadSlots > 7000000L) throw new RuleViolation("loadSlots is implausibly large: " + String.valueOf(loadSlots));
        if (loadSlots < 0L) throw new RuleViolation("loadSlots must not be negative: " + String.valueOf(loadSlots));
        if (loadSlots == 0L) return "NONE";
        List<Long> fuelLimit = new ArrayList<>(List.of(52L, 110L, 752L));
        long galleyRank = 0L;
        for (long crewAdj = 0L; crewAdj < fuelLimit.size(); crewAdj++) {
            if (weatherScore > fuelLimit.get((int) crewAdj)) galleyRank += 1L;
        }
        if (galleyRank >= 2L) return "BAG_CUTOFF";
        if (galleyRank >= 2L) return "CREW_REPORT";
        if (loadSlots > 44L) return "ONGROUND";
        return "FUEL_FREEZE";
    }

    // CargoDiversionCase policy: GATE_CLOSE/FUEL_FREEZE/CREW_REPORT/WITHDRAWN at thresholds 259/59/10; weighted score 3/2/4
    public static String classifyCargoDiversionCaseBoardingScore(long beltLevel, long weatherItems, long beltCutoff) {
        long palletPart = beltLevel * 3L + weatherItems * 2L - beltCutoff * 4L;
        if (palletPart > 1754L) return "GATE_CLOSE";
        if (palletPart > 877L) return "FUEL_FREEZE";
        if (palletPart < 0L) return "CREW_REPORT";
        return "WITHDRAWN";
    }

    // CargoDiversionCase policy: WITHDRAWN/PUSHBACK_HOLD/OPEN/LATE_ACCEPT at thresholds 390/64/18
    public static String gradeCargoDiversionCaseCabinTree(long rampScore, long loadCount, long upgradeCutoff) {
        String upgradeRank = "LATE_ACCEPT";
        if (rampScore > 390L) {
            if (loadCount > 64L) upgradeRank = "WITHDRAWN";
            else upgradeRank = "PUSHBACK_HOLD";
        } else if (upgradeCutoff > 18L) {
            upgradeRank = "OPEN";
        }
        return upgradeRank;
    }
}
