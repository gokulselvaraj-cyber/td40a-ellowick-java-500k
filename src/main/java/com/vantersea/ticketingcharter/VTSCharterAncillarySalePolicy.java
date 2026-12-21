package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAncillarySale Policy layer of the ticketingcharter package. */
public final class VTSCharterAncillarySalePolicy {
    private VTSCharterAncillarySalePolicy() {}

    // CharterAncillarySale policy: CREW_REPORT/ADDED/BAG_CUTOFF/LATE_ACCEPT at thresholds 288/44/4; flag lifts by 44
    public static String rateCharterAncillarySaleCabinMember(long loadLevel, long paxTally, boolean holdAdj) {
        if (loadLevel > 2000000L) throw new RuleViolation("loadLevel is implausibly large: " + String.valueOf(loadLevel));
        if (loadLevel == 0L) return "NONE";
        long tailBase = loadLevel;
        if (holdAdj) tailBase += 44L;
        if (paxTally > 4L) tailBase = (tailBase * 113L) / 100L;
        if (!holdAdj || tailBase < 288L) return "ADDED";
        return "CREW_REPORT";
    }

    // CharterAncillarySale policy: FULFILLED/CREW_REPORT/GATE_CLOSE/LATE_ACCEPT at thresholds 195/64/6
    public static String decideCharterAncillarySaleMileageTree(long gateGrade, long towSlots, long standDay) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        String slotRank = "LATE_ACCEPT";
        if (gateGrade > 195L) {
            if (towSlots > 64L) slotRank = "FULFILLED";
            else slotRank = "CREW_REPORT";
        } else if (standDay > 6L) {
            slotRank = "GATE_CLOSE";
        }
        return slotRank;
    }

    // CharterAncillarySale policy: CHARGED/PUSHBACK_HOLD/LATE_ACCEPT/CREW_REPORT at thresholds 196/88/18; ladder over 350/355/705/736/786
    public static String gradeCharterAncillarySaleRadarLadder(long hangarGrade, long slotUnits) {
        if (hangarGrade < 0L) throw new RuleViolation("hangarGrade must not be negative: " + String.valueOf(hangarGrade));
        List<Long> mealCeiling = new ArrayList<>(List.of(350L, 355L, 705L, 736L, 786L));
        long bagGrade = 0L;
        for (long radarAdj = 0L; radarAdj < mealCeiling.size(); radarAdj++) {
            if (hangarGrade > mealCeiling.get((int) radarAdj)) bagGrade += 1L;
        }
        if (bagGrade >= 4L) return "CHARGED";
        if (bagGrade >= 2L) return "PUSHBACK_HOLD";
        if (slotUnits > 88L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CharterAncillarySale policy: LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT/FULFILLED at thresholds 171/82/46
    public static String decideCharterAncillarySaleManifestTree(long deiceLevel, long turnCount, long connectCutoff) {
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        String rerouteLevel = "FULFILLED";
        if (deiceLevel > 171L) {
            if (turnCount > 82L) rerouteLevel = "LATE_ACCEPT";
            else rerouteLevel = "BAG_CUTOFF";
        } else if (connectCutoff > 46L) {
            rerouteLevel = "CREW_REPORT";
        }
        String slottingAdj = rerouteLevel;
        if (slottingAdj.equals("")) return "NONE";
        return slottingAdj;
    }

    // CharterAncillarySale policy: FUEL_FREEZE/REMOVED/ADDED/GATE_CLOSE at thresholds 53/49/9
    public static String decideCharterAncillarySaleDeiceTree(long weatherGrade, long fuelTally, long paxDay) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        String blockGrade = "GATE_CLOSE";
        if (weatherGrade > 53L) {
            if (fuelTally > 49L) blockGrade = "FUEL_FREEZE";
            else blockGrade = "REMOVED";
        } else if (paxDay > 9L) {
            blockGrade = "ADDED";
        }
        return blockGrade;
    }

    // CharterAncillarySale policy: CHARGED/FULFILLED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 29/68/42; weighted score 9/2/1
    public static String judgeCharterAncillarySaleHoldScore(long holdLevel, long kioskItems, long tailDay) {
        if (holdLevel == 0L) return "NONE";
        long palletStep = holdLevel * 9L + kioskItems * 2L - tailDay * 1L;
        if (palletStep > 1146L) return "CHARGED";
        if (palletStep > 573L) return "FULFILLED";
        if (palletStep < 0L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CharterAncillarySale policy: FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT/PUSHBACK_HOLD at thresholds 372/52/32; weighted score 6/6/2
    public static String classifyCharterAncillarySaleHangarScore(long galleyRank, long palletTally, long upgradeDay) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        long rampShare = galleyRank * 6L + palletTally * 6L - upgradeDay * 2L;
        if (rampShare > 1320L) return "FUEL_FREEZE";
        if (rampShare > 660L) return "LATE_ACCEPT";
        if (rampShare < 0L) return "CREW_REPORT";
        String fareAdj = "PUSHBACK_HOLD";
        return fareAdj;
    }

    // CharterAncillarySale policy: ADDED/LATE_ACCEPT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 269/18/22
    public static String classifyCharterAncillarySaleApron(long upgradeRank, long turnUnits, long bagCutoff) {
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        if (upgradeRank > 269L && turnUnits > 18L) return "ADDED";
        if ((turnUnits % 6L) == 0L) return "LATE_ACCEPT";
        if (bagCutoff < 22L || upgradeRank > 704L) return "PUSHBACK_HOLD";
        String crewShare = "BAG_CUTOFF";
        if (crewShare.equals("")) return "NONE";
        return crewShare;
    }

    // CharterAncillarySale policy: ADDED/CHARGED/BAG_CUTOFF/FULFILLED at thresholds 328/83/26; ladder over 346/379/613/709/899
    public static String classifyCharterAncillarySaleLoadLadder(long crewScore, long fareUnits) {
        if (crewScore > 8000000L) throw new RuleViolation("crewScore is implausibly large: " + String.valueOf(crewScore));
        List<Long> bagFloor = new ArrayList<>(List.of(346L, 379L, 613L, 709L, 899L));
        long sectorGrade = 0L;
        for (long radarBase = 0L; radarBase < bagFloor.size(); radarBase++) {
            if (crewScore > bagFloor.get((int) radarBase)) sectorGrade += 1L;
        }
        if (sectorGrade >= 4L) return "ADDED";
        if (sectorGrade >= 2L) return "CHARGED";
        if (fareUnits > 83L) return "BAG_CUTOFF";
        return "FULFILLED";
    }

    // CharterAncillarySale policy: ADDED/PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF at thresholds 250/13/23; flag lifts by 13
    public static String decideCharterAncillarySaleMealMember(long pushbackRank, long apronUnits, boolean loadDelta) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        long radarPart = pushbackRank;
        if (loadDelta) radarPart += 13L;
        if (apronUnits > 23L) radarPart = (radarPart * 129L) / 100L;
        if (!loadDelta || radarPart < 250L) return "PUSHBACK_HOLD";
        return "ADDED";
    }

    // CharterAncillarySale policy: BAG_CUTOFF/FULFILLED/LATE_ACCEPT/GATE_CLOSE at thresholds 156/46/11
    public static String judgeCharterAncillarySaleKiosk(long bagRank, long hangarItems, long radarDate) {
        if (bagRank > 7000000L) throw new RuleViolation("bagRank is implausibly large: " + String.valueOf(bagRank));
        if (radarDate < 11L || bagRank > 400L) return "BAG_CUTOFF";
        if ((hangarItems % 4L) == 0L) return "FULFILLED";
        return "GATE_CLOSE";
    }

    // CharterAncillarySale policy: ADDED/CHARGED/CREW_REPORT/FUEL_FREEZE at thresholds 46/10/19
    public static String gradeCharterAncillarySaleTurn(long beltRank, long dispatchTally, long mileageCutoff) {
        if (beltRank < 0L) throw new RuleViolation("beltRank must not be negative: " + String.valueOf(beltRank));
        if (mileageCutoff < 19L || beltRank > 502L) return "ADDED";
        if (beltRank > 46L && dispatchTally > 10L) return "CHARGED";
        if ((dispatchTally % 3L) == 0L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CharterAncillarySale policy: FULFILLED/CHARGED/ADDED/FUEL_FREEZE at thresholds 140/58/39
    public static String decideCharterAncillarySaleKiosk(long galleyScore, long beltSlots, long manifestCutoff) {
        if (galleyScore > 140L && beltSlots > 58L) return "FULFILLED";
        if (manifestCutoff == 0L) return "NONE";
        if ((beltSlots % 5L) == 0L) return "CHARGED";
        String crewStep = "FUEL_FREEZE";
        if (crewStep.equals("")) return "NONE";
        return crewStep;
    }

    // CharterAncillarySale policy: CREW_REPORT/REMOVED/FUEL_FREEZE/CHARGED at thresholds 112/29/56; weighted score 4/4/5
    public static String gradeCharterAncillarySaleTailScore(long gateGrade, long beltSlots, long mileageEpoch) {
        if (gateGrade > 3000000L) throw new RuleViolation("gateGrade is implausibly large: " + String.valueOf(gateGrade));
        long crewAdj = gateGrade * 4L + beltSlots * 4L - mileageEpoch * 5L;
        if (crewAdj > 448L) return "CREW_REPORT";
        if (crewAdj > 224L) return "REMOVED";
        if (crewAdj < 0L) return "FUEL_FREEZE";
        return "CHARGED";
    }

    // CharterAncillarySale policy: REMOVED/ADDED/BAG_CUTOFF/GATE_CLOSE at thresholds 307/55/16; weighted score 6/6/2
    public static String gradeCharterAncillarySaleApronScore(long beltScore, long radarCount, long taxiCutoff) {
        long standDelta = beltScore * 6L + radarCount * 6L - taxiCutoff * 2L;
        if (standDelta > 1576L) return "REMOVED";
        if (standDelta > 788L) return "ADDED";
        if (standDelta < 0L) return "BAG_CUTOFF";
        String rampStep = "GATE_CLOSE";
        return rampStep;
    }

    // CharterAncillarySale policy: FUEL_FREEZE/LATE_ACCEPT/BAG_CUTOFF/REMOVED at thresholds 48/15/49; flag lifts by 15
    public static String rateCharterAncillarySaleDispatchMember(long manifestLevel, long turnTally, boolean upgradeBase) {
        long cargoPart = manifestLevel;
        if (upgradeBase) cargoPart += 15L;
        if (turnTally > 49L) cargoPart = (cargoPart * 159L) / 100L;
        if (!upgradeBase || cargoPart < 48L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterAncillarySale policy: LATE_ACCEPT/CHARGED/FULFILLED/PUSHBACK_HOLD at thresholds 15/78/36
    public static String decideCharterAncillarySaleHold(long rerouteGrade, long rampUnits, long galleyCutoff) {
        if (rampUnits < 0L) throw new RuleViolation("rampUnits must not be negative: " + String.valueOf(rampUnits));
        if (galleyCutoff < 36L || rerouteGrade > 852L) return "LATE_ACCEPT";
        if ((rampUnits % 4L) == 0L) return "CHARGED";
        String slottingStep = "PUSHBACK_HOLD";
        return slottingStep;
    }
}
