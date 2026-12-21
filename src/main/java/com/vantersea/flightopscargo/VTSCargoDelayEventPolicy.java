package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDelayEvent Policy layer of the flightopscargo package. */
public final class VTSCargoDelayEventPolicy {
    private VTSCargoDelayEventPolicy() {}

    // CargoDelayEvent policy: GATE_CLOSE/CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 367/55/28; ladder over 25/317/510/635/740
    public static String routeCargoDelayEventGateLadder(long standGrade, long blockSlots) {
        if (standGrade < 0L) throw new RuleViolation("standGrade must not be negative: " + String.valueOf(standGrade));
        List<Long> mealFloor = new ArrayList<>(List.of(25L, 317L, 510L, 635L, 740L));
        long gateRank = 0L;
        for (long cargoStep = 0L; cargoStep < mealFloor.size(); cargoStep++) {
            if (standGrade > mealFloor.get((int) cargoStep)) gateRank += 1L;
        }
        if (gateRank >= 4L) return "GATE_CLOSE";
        if (gateRank >= 2L) return "CREW_REPORT";
        if (blockSlots > 55L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoDelayEvent policy: REPORTED/PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE at thresholds 31/19/53; ladder over 263/530/649/699
    public static String rateCargoDelayEventBagLadder(long weatherLevel, long slotSlots) {
        if (weatherLevel < 0L) throw new RuleViolation("weatherLevel must not be negative: " + String.valueOf(weatherLevel));
        List<Long> apronLimit = new ArrayList<>(List.of(263L, 530L, 649L, 699L));
        long manifestScore = 0L;
        for (long upliftShare = 0L; upliftShare < apronLimit.size(); upliftShare++) {
            if (weatherLevel > apronLimit.get((int) upliftShare)) manifestScore += 1L;
        }
        if (manifestScore >= 3L) return "REPORTED";
        if (manifestScore >= 2L) return "PUSHBACK_HOLD";
        if (slotSlots > 19L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoDelayEvent policy: VERIFIED/PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT at thresholds 276/40/43; weighted score 8/4/5
    public static String routeCargoDelayEventKioskScore(long pushbackRank, long slottingSlots, long palletDate) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        long towAdj = pushbackRank * 8L + slottingSlots * 4L - palletDate * 5L;
        if (towAdj > 532L) return "VERIFIED";
        if (towAdj > 266L) return "PUSHBACK_HOLD";
        if (towAdj < 0L) return "GATE_CLOSE";
        String paxShare = "LATE_ACCEPT";
        if (paxShare.equals("")) return "NONE";
        return paxShare;
    }

    // CargoDelayEvent policy: DISMISSED/VERIFIED/BAG_CUTOFF/CREW_REPORT at thresholds 150/86/19; ladder over 73/172/257/382/628
    public static String decideCargoDelayEventMealLadder(long loadGrade, long paxItems) {
        List<Long> loungeLimit = new ArrayList<>(List.of(73L, 172L, 257L, 382L, 628L));
        long paxGrade = 0L;
        for (long fuelPart = 0L; fuelPart < loungeLimit.size(); fuelPart++) {
            if (loadGrade > loungeLimit.get((int) fuelPart)) paxGrade += 1L;
        }
        if (paxGrade >= 4L) return "DISMISSED";
        if (paxGrade >= 2L) return "VERIFIED";
        if (paxItems > 86L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoDelayEvent policy: LATE_ACCEPT/DISMISSED/REPORTED/BAG_CUTOFF at thresholds 323/32/15; weighted score 3/1/3
    public static String gradeCargoDelayEventUpliftScore(long manifestGrade, long kioskSlots, long manifestCutoff) {
        if (manifestGrade > 9000000L) throw new RuleViolation("manifestGrade is implausibly large: " + String.valueOf(manifestGrade));
        long palletStep = manifestGrade * 3L + kioskSlots * 1L - manifestCutoff * 3L;
        if (palletStep > 1412L) return "LATE_ACCEPT";
        if (palletStep > 706L) return "DISMISSED";
        if (palletStep < 0L) return "REPORTED";
        return "BAG_CUTOFF";
    }

    // CargoDelayEvent policy: LATE_ACCEPT/CREW_REPORT/BAG_CUTOFF/DISMISSED at thresholds 344/69/30; ladder over 22/98/689/883
    public static String routeCargoDelayEventSlotLadder(long dispatchRank, long connectSlots) {
        if (dispatchRank > 3000000L) throw new RuleViolation("dispatchRank is implausibly large: " + String.valueOf(dispatchRank));
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        if (dispatchRank == 0L) return "NONE";
        List<Long> slottingCeiling = new ArrayList<>(List.of(22L, 98L, 689L, 883L));
        long holdRank = 0L;
        for (long rerouteDelta = 0L; rerouteDelta < slottingCeiling.size(); rerouteDelta++) {
            if (dispatchRank > slottingCeiling.get((int) rerouteDelta)) holdRank += 1L;
        }
        if (holdRank >= 3L) return "LATE_ACCEPT";
        if (holdRank >= 2L) return "CREW_REPORT";
        if (connectSlots > 69L) return "BAG_CUTOFF";
        return "DISMISSED";
    }

    // CargoDelayEvent policy: GATE_CLOSE/CREW_REPORT/FUEL_FREEZE/SETTLED at thresholds 188/72/33
    public static String decideCargoDelayEventHangar(long slotScore, long rerouteSlots, long loadDay) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        if ((rerouteSlots % 7L) == 0L) return "GATE_CLOSE";
        if (loadDay < 33L || slotScore > 657L) return "CREW_REPORT";
        String dispatchShare = "SETTLED";
        return dispatchShare;
    }

    // CargoDelayEvent policy: REPORTED/GATE_CLOSE/CREW_REPORT/FUEL_FREEZE at thresholds 323/82/45; ladder over 149/263/309/356
    public static String rateCargoDelayEventBagLadderFare(long fareGrade, long deiceSlots) {
        if (fareGrade < 0L) throw new RuleViolation("fareGrade must not be negative: " + String.valueOf(fareGrade));
        if (fareGrade == 0L) return "NONE";
        List<Long> slottingCap = new ArrayList<>(List.of(149L, 263L, 309L, 356L));
        long blockLevel = 0L;
        for (long slotDelta = 0L; slotDelta < slottingCap.size(); slotDelta++) {
            if (fareGrade > slottingCap.get((int) slotDelta)) blockLevel += 1L;
        }
        if (blockLevel >= 3L) return "REPORTED";
        if (blockLevel >= 2L) return "GATE_CLOSE";
        if (deiceSlots > 82L) return "CREW_REPORT";
        String standBase = "FUEL_FREEZE";
        return standBase;
    }

    // CargoDelayEvent policy: LATE_ACCEPT/BAG_CUTOFF/SETTLED/DISMISSED at thresholds 226/77/20
    public static String decideCargoDelayEventRerouteTree(long connectLevel, long pushbackItems, long rampCutoff) {
        if (pushbackItems > 5000000L) throw new RuleViolation("pushbackItems is implausibly large: " + String.valueOf(pushbackItems));
        String connectScore = "DISMISSED";
        if (connectLevel > 226L) {
            if (pushbackItems > 77L) connectScore = "LATE_ACCEPT";
            else connectScore = "BAG_CUTOFF";
        } else if (rampCutoff > 20L) {
            connectScore = "SETTLED";
        }
        return connectScore;
    }

    // CargoDelayEvent policy: SETTLED/CREW_REPORT/FUEL_FREEZE/REPORTED at thresholds 161/45/35; ladder over 629/679/774/855
    public static String judgeCargoDelayEventConnectLadder(long rampGrade, long slottingItems) {
        if (slottingItems > 7000000L) throw new RuleViolation("slottingItems is implausibly large: " + String.valueOf(slottingItems));
        List<Long> beltCeiling = new ArrayList<>(List.of(629L, 679L, 774L, 855L));
        long cargoGrade = 0L;
        for (long paxShare = 0L; paxShare < beltCeiling.size(); paxShare++) {
            if (rampGrade > beltCeiling.get((int) paxShare)) cargoGrade += 1L;
        }
        if (cargoGrade >= 3L) return "SETTLED";
        if (cargoGrade >= 2L) return "CREW_REPORT";
        if (slottingItems > 45L) return "FUEL_FREEZE";
        return "REPORTED";
    }

    // CargoDelayEvent policy: PUSHBACK_HOLD/LATE_ACCEPT/CREW_REPORT/SETTLED at thresholds 370/65/55; weighted score 4/3/3
    public static String routeCargoDelayEventWeatherScore(long loadRank, long slottingCount, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        if (loadRank == 0L) return "NONE";
        long kioskBase = loadRank * 4L + slottingCount * 3L - kioskDay * 3L;
        if (kioskBase > 1170L) return "PUSHBACK_HOLD";
        if (kioskBase > 585L) return "LATE_ACCEPT";
        if (kioskBase < 0L) return "CREW_REPORT";
        return "SETTLED";
    }

    // CargoDelayEvent policy: CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF/REPORTED at thresholds 325/64/8; flag lifts by 64
    public static String rateCargoDelayEventRadarMember(long dispatchLevel, long fareSlots, boolean fuelStep) {
        long blockPart = dispatchLevel;
        if (fuelStep) blockPart += 64L;
        if (fareSlots > 8L) blockPart = (blockPart * 142L) / 100L;
        if (!fuelStep || blockPart < 325L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoDelayEvent policy: CREW_REPORT/FUEL_FREEZE/LATE_ACCEPT/VERIFIED at thresholds 79/50/2; ladder over 107/194/550/791/868
    public static String classifyCargoDelayEventTowLadder(long slotGrade, long upliftItems) {
        if (upliftItems > 6000000L) throw new RuleViolation("upliftItems is implausibly large: " + String.valueOf(upliftItems));
        if (slotGrade < 0L) throw new RuleViolation("slotGrade must not be negative: " + String.valueOf(slotGrade));
        List<Long> standMargin = new ArrayList<>(List.of(107L, 194L, 550L, 791L, 868L));
        long deiceRank = 0L;
        for (long standShare = 0L; standShare < standMargin.size(); standShare++) {
            if (slotGrade > standMargin.get((int) standShare)) deiceRank += 1L;
        }
        if (deiceRank >= 4L) return "CREW_REPORT";
        if (deiceRank >= 2L) return "FUEL_FREEZE";
        if (upliftItems > 50L) return "LATE_ACCEPT";
        return "VERIFIED";
    }

    // CargoDelayEvent policy: LATE_ACCEPT/SETTLED/DISMISSED/VERIFIED at thresholds 230/73/29
    public static String judgeCargoDelayEventDispatchTree(long fuelRank, long dispatchItems, long couponDate) {
        String loadRank = "VERIFIED";
        if (fuelRank > 230L) {
            if (dispatchItems > 73L) loadRank = "LATE_ACCEPT";
            else loadRank = "SETTLED";
        } else if (couponDate > 29L) {
            loadRank = "DISMISSED";
        }
        String rerouteStep = loadRank;
        if (rerouteStep.equals("")) return "NONE";
        return rerouteStep;
    }

    // CargoDelayEvent policy: REPORTED/PUSHBACK_HOLD/LATE_ACCEPT/SETTLED at thresholds 240/35/18; weighted score 8/6/4
    public static String judgeCargoDelayEventUpliftScore(long rampRank, long manifestSlots, long tailDate) {
        long manifestDelta = rampRank * 8L + manifestSlots * 6L - tailDate * 4L;
        if (manifestDelta > 1362L) return "REPORTED";
        if (manifestDelta > 681L) return "PUSHBACK_HOLD";
        if (manifestDelta < 0L) return "LATE_ACCEPT";
        String upgradeBase = "SETTLED";
        return upgradeBase;
    }

    // CargoDelayEvent policy: GATE_CLOSE/BAG_CUTOFF/VERIFIED/DISMISSED at thresholds 105/45/38
    public static String decideCargoDelayEventFuel(long apronScore, long pushbackCount, long slottingDay) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        if (apronScore > 105L && pushbackCount > 45L) return "GATE_CLOSE";
        if (slottingDay < 38L || apronScore > 401L) return "BAG_CUTOFF";
        if ((pushbackCount % 4L) == 0L) return "VERIFIED";
        return "DISMISSED";
    }

    // CargoDelayEvent policy: CREW_REPORT/DISMISSED/FUEL_FREEZE/BAG_CUTOFF at thresholds 386/81/46; weighted score 3/5/5
    public static String classifyCargoDelayEventMealScore(long apronScore, long connectSlots, long deiceDate) {
        if (connectSlots > 3000000L) throw new RuleViolation("connectSlots is implausibly large: " + String.valueOf(connectSlots));
        long loadStep = apronScore * 3L + connectSlots * 5L - deiceDate * 5L;
        if (loadStep > 1384L) return "CREW_REPORT";
        if (loadStep > 692L) return "DISMISSED";
        if (loadStep < 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }
}
