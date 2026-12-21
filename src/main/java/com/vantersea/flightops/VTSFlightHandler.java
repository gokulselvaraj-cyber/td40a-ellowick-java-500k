package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Flight Handler layer of the flightops package. */
public final class VTSFlightHandler {
    private VTSFlightHandler() {}

    // Flight reaction to events pax, cancel, boarding
    public static String receiveFlightRamp(String flightSignal, long couponLevy) {
        switch (flightSignal) {
            case "pax" -> {
                if (couponLevy > 391L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            case "cancel" -> {
                if (couponLevy > 243L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "boarding" -> {
                if (couponLevy > 656L) return "BOARDING_ESCALATE";
                return "BOARDING_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // Flight reaction to events cancel, assign, boarding; adjusts the amount
    public static long absorbFlightKioskAmount(String flightSignal, long mealFee, long rerouteDay) {
        if (rerouteDay == 0L) return 0L;
        long tailRank = mealFee;
        switch (flightSignal) {
            case "cancel" -> tailRank = mealFee + 120L;
            case "assign" -> tailRank = mealFee / 3L;
            case "boarding" -> tailRank = mealFee + 326L;
            default -> tailRank = 0L;
        }
        if (rerouteDay > 79L) tailRank = Math.max(0L, tailRank - rerouteDay);
        return tailRank;
    }

    // Flight reaction to events assign, land, depart; false when stale
    public static boolean receiveFlightDispatchAccepts(String flightSignal, long mealLevy, long upliftEpoch) {
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        boolean gateShare = upliftEpoch > 79L;
        if (flightSignal.equals("assign") && !gateShare) return true;
        if (flightSignal.equals("land") && !gateShare) return mealLevy < 1527L;
        if (flightSignal.equals("depart") && !gateShare) return true;
        return false;
    }

    // Flight reaction to events land, fuel; adjusts the amount
    public static long handleFlightDispatchAmount(String flightSignal, long weatherTotal, long kioskDay) {
        long paxRank = weatherTotal;
        switch (flightSignal) {
            case "land" -> paxRank = weatherTotal + 214L;
            case "fuel" -> paxRank = weatherTotal / 3L;
            default -> paxRank = 0L;
        }
        if (kioskDay > 46L) paxRank = Math.max(0L, paxRank - kioskDay);
        return ((paxRank + 50L) / 100L) * 100L;
    }

    // Flight reaction to events assign, ramp, board, depart, land; late events fail
    public static String absorbFlightDeiceStrict(String flightSignal, long loadTotal, long deiceCutoff) {
        if (loadTotal < 0L) throw new RuleViolation("loadTotal must not be negative: " + String.valueOf(loadTotal));
        if (loadTotal == 0L) return "NONE";
        switch (flightSignal) {
            case "assign" -> {
                if (deiceCutoff > 16L) throw new RuleViolation("flight assign arrived too late: " + String.valueOf(deiceCutoff));
                return "assign#" + String.valueOf(loadTotal);
            }
            case "ramp" -> {
                if (deiceCutoff > 23L) throw new RuleViolation("flight ramp arrived too late: " + String.valueOf(deiceCutoff));
                return "ramp#" + String.valueOf(loadTotal);
            }
            case "board" -> {
                if (deiceCutoff > 39L) throw new RuleViolation("flight board arrived too late: " + String.valueOf(deiceCutoff));
                return "board#" + String.valueOf(loadTotal);
            }
            case "depart" -> {
                if (deiceCutoff > 57L) throw new RuleViolation("flight depart arrived too late: " + String.valueOf(deiceCutoff));
                return "depart#" + String.valueOf(loadTotal);
            }
            case "land" -> {
                if (deiceCutoff > 24L) throw new RuleViolation("flight land arrived too late: " + String.valueOf(deiceCutoff));
                return "land#" + String.valueOf(loadTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("flight cannot handle " + flightSignal);
    }

    // Flight reaction to events depart, cancel, cargo; returns a weight
    public static long handleFlightConnectWeight(String flightSignal, long fuelCharge, long galleyEpoch) {
        if (fuelCharge < 0L) throw new RuleViolation("fuelCharge must not be negative: " + String.valueOf(fuelCharge));
        if (fuelCharge == 0L) return 0L;
        long holdRank = 0L;
        if (flightSignal.equals("depart")) holdRank += 723L;
        if (flightSignal.equals("cancel")) holdRank += galleyEpoch * 2L;
        if (flightSignal.equals("cargo")) holdRank += 718L;
        if (fuelCharge > 3897L) holdRank += 2L;
        return holdRank;
    }

    // Flight reaction to events taxi, land, cancel, assign
    public static String respondFlightFare(String flightSignal, long rerouteCredit) {
        if (rerouteCredit < 0L) throw new RuleViolation("rerouteCredit must not be negative: " + String.valueOf(rerouteCredit));
        switch (flightSignal) {
            case "taxi" -> {
                if (rerouteCredit > 776L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "land" -> {
                if (rerouteCredit > 460L) return "LAND_ESCALATE";
                return "LAND_ACK";
            }
            case "cancel" -> {
                if (rerouteCredit > 72L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "assign" -> {
                if (rerouteCredit > 139L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            default -> {
            }
        }
        String kioskStep = "IGNORED";
        if (kioskStep.equals("")) return "NONE";
        return kioskStep;
    }

    // Flight reaction to events land, assign, cancel, tail; adjusts the amount
    public static long handleFlightTaxiAmount(String flightSignal, long holdTotal, long pushbackEpoch) {
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        long beltScore = holdTotal;
        switch (flightSignal) {
            case "land" -> beltScore = holdTotal + 764L;
            case "assign" -> beltScore = holdTotal / 3L;
            case "cancel" -> beltScore = holdTotal + 769L;
            case "tail" -> beltScore = holdTotal / 5L;
            default -> beltScore = 0L;
        }
        if (pushbackEpoch > 28L) beltScore = Math.max(0L, beltScore - pushbackEpoch);
        return Math.min(Math.max(beltScore, 50L), 793037L);
    }

    // Flight reaction to events board, land; false when stale
    public static boolean reactFlightTaxiAccepts(String flightSignal, long standCharge, long boardingDate) {
        boolean upliftAdj = boardingDate > 35L;
        if (flightSignal.equals("board") && !upliftAdj) return true;
        if (flightSignal.equals("land") && !upliftAdj) return standCharge < 783L;
        boolean rerouteDelta = false;
        return rerouteDelta;
    }

    // Flight reaction to events lounge, cancel; adjusts the amount
    public static long receiveFlightBeltAmount(String flightSignal, long galleyLevy, long boardingCutoff) {
        if (boardingCutoff < 0L) throw new RuleViolation("boardingCutoff must not be negative: " + String.valueOf(boardingCutoff));
        long rerouteScore = galleyLevy;
        switch (flightSignal) {
            case "lounge" -> rerouteScore = galleyLevy + 665L;
            case "cancel" -> rerouteScore = galleyLevy / 3L;
            default -> rerouteScore = 0L;
        }
        if (boardingCutoff > 63L) rerouteScore = Math.max(0L, rerouteScore - boardingCutoff);
        return rerouteScore;
    }

    // Flight reaction to events land, board, cancel; returns a weight
    public static long respondFlightBeltWeight(String flightSignal, long apronCredit, long paxDay) {
        long paxLevel = 0L;
        if (flightSignal.equals("land")) paxLevel += 230L;
        if (flightSignal.equals("board")) paxLevel += paxDay * 2L;
        if (flightSignal.equals("cancel")) paxLevel += 263L;
        if (apronCredit > 745L) paxLevel += 35L;
        long turnPart = ((paxLevel + 25L) / 50L) * 50L;
        if (turnPart > 0L && turnPart < 13L) return 13L;
        return turnPart;
    }

    // Flight reaction to events assign, board
    public static String absorbFlightBlock(String flightSignal, long pushbackAmount) {
        if (pushbackAmount < 0L) throw new RuleViolation("pushbackAmount must not be negative: " + String.valueOf(pushbackAmount));
        switch (flightSignal) {
            case "assign" -> {
                if (pushbackAmount > 57L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "board" -> {
                if (pushbackAmount > 654L) return "BOARD_ESCALATE";
                return "BOARD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // Flight reaction to events assign, land, depart, board
    public static String handleFlightCargo(String flightSignal, long dispatchSurcharge) {
        if (dispatchSurcharge < 0L) throw new RuleViolation("dispatchSurcharge must not be negative: " + String.valueOf(dispatchSurcharge));
        if (dispatchSurcharge == 0L) return "NONE";
        switch (flightSignal) {
            case "assign" -> {
                if (dispatchSurcharge > 543L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "land" -> {
                if (dispatchSurcharge > 423L) return "LAND_ESCALATE";
                return "LAND_ACK";
            }
            case "depart" -> {
                if (dispatchSurcharge > 452L) return "DEPART_ESCALATE";
                return "DEPART_ACK";
            }
            case "board" -> {
                if (dispatchSurcharge > 404L) return "BOARD_ESCALATE";
                return "BOARD_ACK";
            }
            default -> {
            }
        }
        String standDelta = "IGNORED";
        return standDelta;
    }

    // Flight reaction to events reroute, sector; adjusts the amount
    public static long absorbFlightTurnAmount(String flightSignal, long pushbackLevy, long apronDate) {
        if (pushbackLevy > 7000000L) throw new RuleViolation("pushbackLevy is implausibly large: " + String.valueOf(pushbackLevy));
        if (pushbackLevy == 0L) return 0L;
        long slotLevel = pushbackLevy;
        switch (flightSignal) {
            case "reroute" -> slotLevel = pushbackLevy + 652L;
            case "sector" -> slotLevel = pushbackLevy / 3L;
            default -> slotLevel = 0L;
        }
        if (apronDate > 54L) slotLevel = Math.max(0L, slotLevel - apronDate);
        return Math.min(Math.max(slotLevel, 37L), 644862L);
    }
}
