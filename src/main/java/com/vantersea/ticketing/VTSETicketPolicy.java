package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ETicket Policy layer of the ticketing package. */
public final class VTSETicketPolicy {
    private VTSETicketPolicy() {}

    // ETicket policy: OPEN/BAG_CUTOFF/FUEL_FREEZE/FLOWN at thresholds 55/46/12; flag lifts by 46
    public static String routeETicketPushbackMember(long galleyGrade, long apronSlots, boolean rerouteStep) {
        if (apronSlots == 0L) return "NONE";
        long galleyDelta = galleyGrade;
        if (rerouteStep) galleyDelta += 46L;
        if (apronSlots > 12L) galleyDelta = (galleyDelta * 110L) / 100L;
        if (!rerouteStep || galleyDelta < 55L) return "BAG_CUTOFF";
        return "OPEN";
    }

    // ETicket policy: OPEN/VOID/BAG_CUTOFF/FLOWN at thresholds 147/16/60; weighted score 9/6/4
    public static String decideETicketTurnScore(long gateLevel, long deiceTally, long crewDate) {
        if (crewDate < 0L) throw new RuleViolation("crewDate must not be negative: " + String.valueOf(crewDate));
        if (gateLevel == 0L) return "NONE";
        long farePart = gateLevel * 9L + deiceTally * 6L - crewDate * 4L;
        if (farePart > 1584L) return "OPEN";
        if (farePart > 792L) return "VOID";
        if (farePart < 0L) return "BAG_CUTOFF";
        return "FLOWN";
    }

    // ETicket policy: OPEN/PUSHBACK_HOLD/CHECKEDIN/VOID at thresholds 372/69/55; weighted score 9/7/5
    public static String routeETicketTailScore(long tailGrade, long slotTally, long loungeCutoff) {
        if (tailGrade == 0L) return "NONE";
        long rampBase = tailGrade * 9L + slotTally * 7L - loungeCutoff * 5L;
        if (rampBase > 1274L) return "OPEN";
        if (rampBase > 637L) return "PUSHBACK_HOLD";
        if (rampBase < 0L) return "CHECKEDIN";
        String turnStep = "VOID";
        return turnStep;
    }

    // ETicket policy: FLOWN/GATE_CLOSE/CREW_REPORT/OPEN at thresholds 16/84/46; flag lifts by 84
    public static String routeETicketSlottingMember(long holdGrade, long mealItems, boolean farePart) {
        long blockDelta = holdGrade;
        if (farePart) blockDelta += 84L;
        if (mealItems > 46L) blockDelta = (blockDelta * 145L) / 100L;
        if (!farePart || blockDelta < 16L) return "GATE_CLOSE";
        return "FLOWN";
    }

    // ETicket policy: FLOWN/FUEL_FREEZE/CHECKEDIN/LATE_ACCEPT at thresholds 395/74/15; flag lifts by 74
    public static String classifyETicketUpliftMember(long beltLevel, long blockUnits, boolean cabinDelta) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        long dispatchPart = beltLevel;
        if (cabinDelta) dispatchPart += 74L;
        if (blockUnits > 15L) dispatchPart = (dispatchPart * 126L) / 100L;
        if (!cabinDelta || dispatchPart < 395L) return "FUEL_FREEZE";
        return "FLOWN";
    }

    // ETicket policy: BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT/CREW_REPORT at thresholds 25/5/41; flag lifts by 5
    public static String judgeETicketUpliftMember(long mealRank, long slottingTally, boolean radarStep) {
        if (mealRank < 0L) throw new RuleViolation("mealRank must not be negative: " + String.valueOf(mealRank));
        if (mealRank == 0L) return "NONE";
        long dispatchAdj = mealRank;
        if (radarStep) dispatchAdj += 5L;
        if (slottingTally > 41L) dispatchAdj = (dispatchAdj * 131L) / 100L;
        if (!radarStep || dispatchAdj < 25L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // ETicket policy: OPEN/VOID/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 118/8/17; flag lifts by 8
    public static String judgeETicketFuelMember(long upgradeLevel, long rampItems, boolean turnDelta) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        long deiceBase = upgradeLevel;
        if (turnDelta) deiceBase += 8L;
        if (rampItems > 17L) deiceBase = (deiceBase * 117L) / 100L;
        if (!turnDelta || deiceBase < 118L) return "VOID";
        String towPart = "OPEN";
        if (towPart.equals("")) return "NONE";
        return towPart;
    }

    // ETicket policy: VOID/CHECKEDIN/FUEL_FREEZE/FLOWN at thresholds 293/9/38
    public static String judgeETicketUpgradeTree(long connectRank, long connectItems, long weatherCutoff) {
        if (connectItems == 0L) return "NONE";
        String blockGrade = "FLOWN";
        if (connectRank > 293L) {
            if (connectItems > 9L) blockGrade = "VOID";
            else blockGrade = "CHECKEDIN";
        } else if (weatherCutoff > 38L) {
            blockGrade = "FUEL_FREEZE";
        }
        return blockGrade;
    }

    // ETicket policy: CREW_REPORT/CHECKEDIN/PUSHBACK_HOLD/OPEN at thresholds 146/18/56; flag lifts by 18
    public static String routeETicketTurnMember(long cargoLevel, long apronTally, boolean weatherBase) {
        long bagPart = cargoLevel;
        if (weatherBase) bagPart += 18L;
        if (apronTally > 56L) bagPart = (bagPart * 157L) / 100L;
        if (!weatherBase || bagPart < 146L) return "CHECKEDIN";
        return "CREW_REPORT";
    }

    // ETicket policy: PUSHBACK_HOLD/OPEN/CHECKEDIN/LATE_ACCEPT at thresholds 179/49/20
    public static String judgeETicketLounge(long mealScore, long taxiItems, long cargoDay) {
        if (cargoDay < 0L) throw new RuleViolation("cargoDay must not be negative: " + String.valueOf(cargoDay));
        if (cargoDay < 20L || mealScore > 342L) return "PUSHBACK_HOLD";
        if (mealScore > 179L && taxiItems > 49L) return "OPEN";
        return "LATE_ACCEPT";
    }

    // ETicket policy: BAG_CUTOFF/PUSHBACK_HOLD/OPEN/VOID at thresholds 196/51/35; weighted score 3/1/4
    public static String gradeETicketPushbackScore(long loadRank, long loungeCount, long boardingDay) {
        if (loungeCount > 8000000L) throw new RuleViolation("loungeCount is implausibly large: " + String.valueOf(loungeCount));
        if (loungeCount == 0L) return "NONE";
        long loungePart = loadRank * 3L + loungeCount * 1L - boardingDay * 4L;
        if (loungePart > 1030L) return "BAG_CUTOFF";
        if (loungePart > 515L) return "PUSHBACK_HOLD";
        if (loungePart < 0L) return "OPEN";
        return "VOID";
    }

    // ETicket policy: PUSHBACK_HOLD/CREW_REPORT/FUEL_FREEZE/OPEN at thresholds 143/41/52
    public static String decideETicketConnect(long rampRank, long slottingItems, long rampDay) {
        if (rampDay < 52L || rampRank > 721L) return "PUSHBACK_HOLD";
        if (rampRank == 0L) return "NONE";
        if (rampRank > 143L && slottingItems > 41L) return "CREW_REPORT";
        if ((slottingItems % 6L) == 0L) return "FUEL_FREEZE";
        return "OPEN";
    }

    // ETicket policy: VOID/CHECKEDIN/CREW_REPORT/PUSHBACK_HOLD at thresholds 290/84/37
    public static String classifyETicketLounge(long mealRank, long manifestItems, long tailDate) {
        if ((manifestItems % 9L) == 0L) return "VOID";
        if (tailDate < 37L || mealRank > 719L) return "CHECKEDIN";
        String dispatchDelta = "PUSHBACK_HOLD";
        return dispatchDelta;
    }

    // ETicket policy: BAG_CUTOFF/PUSHBACK_HOLD/VOID/GATE_CLOSE at thresholds 249/20/22; weighted score 2/1/5
    public static String gradeETicketCouponScore(long weatherRank, long towUnits, long dispatchCutoff) {
        long deicePart = weatherRank * 2L + towUnits * 1L - dispatchCutoff * 5L;
        if (deicePart > 1368L) return "BAG_CUTOFF";
        if (deicePart > 684L) return "PUSHBACK_HOLD";
        if (deicePart < 0L) return "VOID";
        return "GATE_CLOSE";
    }

    // ETicket policy: CHECKEDIN/GATE_CLOSE/PUSHBACK_HOLD/CREW_REPORT at thresholds 59/34/26
    public static String classifyETicketConnectTree(long beltLevel, long rerouteTally, long mealEpoch) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (mealEpoch == 0L) return "NONE";
        String apronGrade = "CREW_REPORT";
        if (beltLevel > 59L) {
            if (rerouteTally > 34L) apronGrade = "CHECKEDIN";
            else apronGrade = "GATE_CLOSE";
        } else if (mealEpoch > 26L) {
            apronGrade = "PUSHBACK_HOLD";
        }
        return apronGrade;
    }

    // ETicket policy: GATE_CLOSE/FUEL_FREEZE/BAG_CUTOFF/CHECKEDIN at thresholds 169/64/27; flag lifts by 64
    public static String judgeETicketManifestMember(long dispatchGrade, long turnSlots, boolean fareStep) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        long kioskPart = dispatchGrade;
        if (fareStep) kioskPart += 64L;
        if (turnSlots > 27L) kioskPart = (kioskPart * 133L) / 100L;
        if (!fareStep || kioskPart < 169L) return "FUEL_FREEZE";
        String cargoBase = "GATE_CLOSE";
        return cargoBase;
    }

    // ETicket policy: BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE/OPEN at thresholds 113/50/59
    public static String classifyETicketCoupon(long standGrade, long deiceUnits, long bagDay) {
        if ((deiceUnits % 5L) == 0L) return "BAG_CUTOFF";
        if (bagDay < 59L || standGrade > 367L) return "LATE_ACCEPT";
        return "OPEN";
    }
}
