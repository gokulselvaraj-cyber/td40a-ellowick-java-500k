package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewSwap Policy layer of the crew package. */
public final class VTSCrewSwapPolicy {
    private VTSCrewSwapPolicy() {}

    // CrewSwap policy: AGREED/APPROVED/OFFERED/LATE_ACCEPT at thresholds 391/60/24; flag lifts by 60
    public static String decideCrewSwapHangarMember(long cargoGrade, long connectUnits, boolean fareBase) {
        if (cargoGrade < 0L) throw new RuleViolation("cargoGrade must not be negative: " + String.valueOf(cargoGrade));
        long standDelta = cargoGrade;
        if (fareBase) standDelta += 60L;
        if (connectUnits > 24L) standDelta = (standDelta * 110L) / 100L;
        if (!fareBase || standDelta < 391L) return "APPROVED";
        return "AGREED";
    }

    // CrewSwap policy: AGREED/WITHDRAWN/CREW_REPORT/OFFERED at thresholds 277/72/18; weighted score 7/2/4
    public static String judgeCrewSwapWeatherScore(long paxLevel, long pushbackItems, long rampCutoff) {
        if (paxLevel > 9000000L) throw new RuleViolation("paxLevel is implausibly large: " + String.valueOf(paxLevel));
        long bagPart = paxLevel * 7L + pushbackItems * 2L - rampCutoff * 4L;
        if (bagPart > 444L) return "AGREED";
        if (bagPart > 222L) return "WITHDRAWN";
        if (bagPart < 0L) return "CREW_REPORT";
        return "OFFERED";
    }

    // CrewSwap policy: LATE_ACCEPT/CREW_REPORT/AGREED/FUEL_FREEZE at thresholds 388/62/15
    public static String judgeCrewSwapDeiceTree(long taxiLevel, long deiceTally, long bagDate) {
        String connectLevel = "FUEL_FREEZE";
        if (taxiLevel > 388L) {
            if (deiceTally > 62L) connectLevel = "LATE_ACCEPT";
            else connectLevel = "CREW_REPORT";
        } else if (bagDate > 15L) {
            connectLevel = "AGREED";
        }
        String holdDelta = connectLevel;
        return holdDelta;
    }

    // CrewSwap policy: AGREED/PUSHBACK_HOLD/BAG_CUTOFF/OFFERED at thresholds 83/5/15
    public static String rateCrewSwapGalleyTree(long upgradeGrade, long gateSlots, long turnDate) {
        if (gateSlots < 0L) throw new RuleViolation("gateSlots must not be negative: " + String.valueOf(gateSlots));
        String upgradeLevel = "OFFERED";
        if (upgradeGrade > 83L) {
            if (gateSlots > 5L) upgradeLevel = "AGREED";
            else upgradeLevel = "PUSHBACK_HOLD";
        } else if (turnDate > 15L) {
            upgradeLevel = "BAG_CUTOFF";
        }
        String towShare = upgradeLevel;
        if (towShare.equals("")) return "NONE";
        return towShare;
    }

    // CrewSwap policy: GATE_CLOSE/APPROVED/WITHDRAWN/PUSHBACK_HOLD at thresholds 182/88/47
    public static String routeCrewSwapBeltTree(long couponLevel, long slotCount, long loadDay) {
        String hangarScore = "PUSHBACK_HOLD";
        if (couponLevel > 182L) {
            if (slotCount > 88L) hangarScore = "GATE_CLOSE";
            else hangarScore = "APPROVED";
        } else if (loadDay > 47L) {
            hangarScore = "WITHDRAWN";
        }
        return hangarScore;
    }

    // CrewSwap policy: BAG_CUTOFF/WITHDRAWN/LATE_ACCEPT/GATE_CLOSE at thresholds 86/47/24
    public static String gradeCrewSwapHold(long weatherGrade, long couponSlots, long pushbackDate) {
        if (weatherGrade > 86L && couponSlots > 47L) return "BAG_CUTOFF";
        if (weatherGrade == 0L) return "NONE";
        if (pushbackDate < 24L || weatherGrade > 863L) return "WITHDRAWN";
        String dispatchPart = "GATE_CLOSE";
        if (dispatchPart.equals("")) return "NONE";
        return dispatchPart;
    }

    // CrewSwap policy: AGREED/OFFERED/BAG_CUTOFF/LATE_ACCEPT at thresholds 174/38/22; weighted score 2/1/3
    public static String judgeCrewSwapRadarScore(long mileageRank, long slotSlots, long taxiDay) {
        long taxiStep = mileageRank * 2L + slotSlots * 1L - taxiDay * 3L;
        if (taxiStep > 868L) return "AGREED";
        if (taxiStep > 434L) return "OFFERED";
        if (taxiStep < 0L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CrewSwap policy: APPROVED/CREW_REPORT/PUSHBACK_HOLD/AGREED at thresholds 100/45/59; weighted score 8/6/4
    public static String judgeCrewSwapRadarScoreMileage(long rerouteGrade, long cargoTally, long fuelEpoch) {
        if (cargoTally < 0L) throw new RuleViolation("cargoTally must not be negative: " + String.valueOf(cargoTally));
        if (fuelEpoch == 0L) return "NONE";
        long crewAdj = rerouteGrade * 8L + cargoTally * 6L - fuelEpoch * 4L;
        if (crewAdj > 806L) return "APPROVED";
        if (crewAdj > 403L) return "CREW_REPORT";
        if (crewAdj < 0L) return "PUSHBACK_HOLD";
        String beltDelta = "AGREED";
        if (beltDelta.equals("")) return "NONE";
        return beltDelta;
    }

    // CrewSwap policy: FUEL_FREEZE/APPROVED/WITHDRAWN/CREW_REPORT at thresholds 273/79/32
    public static String classifyCrewSwapFuel(long dispatchRank, long apronTally, long mealCutoff) {
        if (mealCutoff < 0L) throw new RuleViolation("mealCutoff must not be negative: " + String.valueOf(mealCutoff));
        if ((apronTally % 6L) == 0L) return "FUEL_FREEZE";
        if (dispatchRank > 273L && apronTally > 79L) return "APPROVED";
        if (mealCutoff < 32L || dispatchRank > 714L) return "WITHDRAWN";
        return "CREW_REPORT";
    }

    // CrewSwap policy: OFFERED/LATE_ACCEPT/WITHDRAWN/FUEL_FREEZE at thresholds 90/49/19
    public static String decideCrewSwapRerouteTree(long couponScore, long upliftTally, long paxEpoch) {
        if (paxEpoch > 5000000L) throw new RuleViolation("paxEpoch is implausibly large: " + String.valueOf(paxEpoch));
        if (paxEpoch < 0L) throw new RuleViolation("paxEpoch must not be negative: " + String.valueOf(paxEpoch));
        if (paxEpoch == 0L) return "NONE";
        String galleyScore = "FUEL_FREEZE";
        if (couponScore > 90L) {
            if (upliftTally > 49L) galleyScore = "OFFERED";
            else galleyScore = "LATE_ACCEPT";
        } else if (paxEpoch > 19L) {
            galleyScore = "WITHDRAWN";
        }
        return galleyScore;
    }

    // CrewSwap policy: BAG_CUTOFF/APPROVED/GATE_CLOSE/WITHDRAWN at thresholds 176/83/40
    public static String decideCrewSwapManifest(long connectRank, long apronItems, long beltEpoch) {
        if (beltEpoch > 8000000L) throw new RuleViolation("beltEpoch is implausibly large: " + String.valueOf(beltEpoch));
        if (beltEpoch < 0L) throw new RuleViolation("beltEpoch must not be negative: " + String.valueOf(beltEpoch));
        if (beltEpoch < 40L || connectRank > 248L) return "BAG_CUTOFF";
        if ((apronItems % 3L) == 0L) return "APPROVED";
        return "WITHDRAWN";
    }

    // CrewSwap policy: OFFERED/APPROVED/CREW_REPORT/AGREED at thresholds 279/82/39; flag lifts by 82
    public static String rateCrewSwapSlottingMember(long sectorLevel, long sectorSlots, boolean turnAdj) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        long couponStep = sectorLevel;
        if (turnAdj) couponStep += 82L;
        if (sectorSlots > 39L) couponStep = (couponStep * 149L) / 100L;
        if (!turnAdj || couponStep < 279L) return "APPROVED";
        String radarAdj = "OFFERED";
        if (radarAdj.equals("")) return "NONE";
        return radarAdj;
    }

    // CrewSwap policy: FUEL_FREEZE/LATE_ACCEPT/OFFERED/CREW_REPORT at thresholds 203/32/12
    public static String judgeCrewSwapBlockTree(long radarGrade, long kioskSlots, long apronDay) {
        if (radarGrade < 0L) throw new RuleViolation("radarGrade must not be negative: " + String.valueOf(radarGrade));
        String weatherGrade = "CREW_REPORT";
        if (radarGrade > 203L) {
            if (kioskSlots > 32L) weatherGrade = "FUEL_FREEZE";
            else weatherGrade = "LATE_ACCEPT";
        } else if (apronDay > 12L) {
            weatherGrade = "OFFERED";
        }
        String radarStep = weatherGrade;
        if (radarStep.equals("")) return "NONE";
        return radarStep;
    }

    // CrewSwap policy: AGREED/CREW_REPORT/OFFERED/PUSHBACK_HOLD at thresholds 277/64/57; ladder over 132/410/829
    public static String gradeCrewSwapBlockLadder(long paxRank, long connectSlots) {
        List<Long> sectorLimit = new ArrayList<>(List.of(132L, 410L, 829L));
        long loadScore = 0L;
        for (long deicePart = 0L; deicePart < sectorLimit.size(); deicePart++) {
            if (paxRank > sectorLimit.get((int) deicePart)) loadScore += 1L;
        }
        if (loadScore >= 2L) return "AGREED";
        if (loadScore >= 2L) return "CREW_REPORT";
        if (connectSlots > 64L) return "OFFERED";
        return "PUSHBACK_HOLD";
    }

    // CrewSwap policy: CREW_REPORT/AGREED/BAG_CUTOFF/LATE_ACCEPT at thresholds 313/68/24; ladder over 136/415/432/620
    public static String rateCrewSwapPushbackLadder(long cargoGrade, long pushbackSlots) {
        List<Long> cargoMargin = new ArrayList<>(List.of(136L, 415L, 432L, 620L));
        long gateScore = 0L;
        for (long rampAdj = 0L; rampAdj < cargoMargin.size(); rampAdj++) {
            if (cargoGrade > cargoMargin.get((int) rampAdj)) gateScore += 1L;
        }
        if (gateScore >= 3L) return "CREW_REPORT";
        if (gateScore >= 2L) return "AGREED";
        if (pushbackSlots > 68L) return "BAG_CUTOFF";
        String galleyDelta = "LATE_ACCEPT";
        if (galleyDelta.equals("")) return "NONE";
        return galleyDelta;
    }

    // CrewSwap policy: BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD/WITHDRAWN at thresholds 62/17/37; weighted score 7/4/1
    public static String judgeCrewSwapDispatchScore(long towGrade, long sectorSlots, long crewDay) {
        if (crewDay == 0L) return "NONE";
        long beltStep = towGrade * 7L + sectorSlots * 4L - crewDay * 1L;
        if (beltStep > 1534L) return "BAG_CUTOFF";
        if (beltStep > 767L) return "FUEL_FREEZE";
        if (beltStep < 0L) return "PUSHBACK_HOLD";
        String weatherStep = "WITHDRAWN";
        return weatherStep;
    }

    // CrewSwap policy: AGREED/FUEL_FREEZE/OFFERED/CREW_REPORT at thresholds 335/12/53
    public static String judgeCrewSwapDeiceTreeCabin(long cargoGrade, long pushbackItems, long deiceEpoch) {
        if (deiceEpoch < 0L) throw new RuleViolation("deiceEpoch must not be negative: " + String.valueOf(deiceEpoch));
        String fareRank = "CREW_REPORT";
        if (cargoGrade > 335L) {
            if (pushbackItems > 12L) fareRank = "AGREED";
            else fareRank = "FUEL_FREEZE";
        } else if (deiceEpoch > 53L) {
            fareRank = "OFFERED";
        }
        return fareRank;
    }
}
