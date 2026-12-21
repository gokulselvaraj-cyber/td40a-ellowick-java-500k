package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ETicket Handler layer of the ticketing package. */
public final class VTSETicketHandler {
    private VTSETicketHandler() {}

    // ETicket reaction to events checkin, void, connect, tow, board; late events fail
    public static String handleETicketWeatherStrict(String eticketSignal, long standLevy, long pushbackCutoff) {
        if (standLevy == 0L) return "NONE";
        switch (eticketSignal) {
            case "checkin" -> {
                if (pushbackCutoff > 9L) throw new RuleViolation("eticket checkin arrived too late: " + String.valueOf(pushbackCutoff));
                return "checkin#" + String.valueOf(standLevy);
            }
            case "void" -> {
                if (pushbackCutoff > 49L) throw new RuleViolation("eticket void arrived too late: " + String.valueOf(pushbackCutoff));
                return "void#" + String.valueOf(standLevy);
            }
            case "connect" -> {
                if (pushbackCutoff > 12L) throw new RuleViolation("eticket connect arrived too late: " + String.valueOf(pushbackCutoff));
                return "connect#" + String.valueOf(standLevy);
            }
            case "tow" -> {
                if (pushbackCutoff > 50L) throw new RuleViolation("eticket tow arrived too late: " + String.valueOf(pushbackCutoff));
                return "tow#" + String.valueOf(standLevy);
            }
            case "board" -> {
                if (pushbackCutoff > 20L) throw new RuleViolation("eticket board arrived too late: " + String.valueOf(pushbackCutoff));
                return "board#" + String.valueOf(standLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("eticket cannot handle " + eticketSignal);
    }

    // ETicket reaction to events checkin, dispatch, block, board, void; returns a weight
    public static long receiveETicketCouponWeight(String eticketSignal, long gateLevy, long dispatchCutoff) {
        if (gateLevy > 5000000L) throw new RuleViolation("gateLevy is implausibly large: " + String.valueOf(gateLevy));
        if (gateLevy < 0L) throw new RuleViolation("gateLevy must not be negative: " + String.valueOf(gateLevy));
        long slottingRank = 0L;
        if (eticketSignal.equals("checkin")) slottingRank += 643L;
        if (eticketSignal.equals("dispatch")) slottingRank += dispatchCutoff * 2L;
        if (eticketSignal.equals("block")) slottingRank += 444L;
        if (eticketSignal.equals("board")) slottingRank += dispatchCutoff * 4L;
        if (eticketSignal.equals("void")) slottingRank += 16L;
        if (gateLevy > 4948L) slottingRank += 11L;
        return slottingRank;
    }

    // ETicket reaction to events void, pax, checkin; late events fail
    public static String respondETicketWeatherStrict(String eticketSignal, long rerouteAmount, long dispatchDay) {
        if (rerouteAmount < 0L) throw new RuleViolation("rerouteAmount must not be negative: " + String.valueOf(rerouteAmount));
        switch (eticketSignal) {
            case "void" -> {
                if (dispatchDay > 3L) throw new RuleViolation("eticket void arrived too late: " + String.valueOf(dispatchDay));
                return "void#" + String.valueOf(rerouteAmount);
            }
            case "pax" -> {
                if (dispatchDay > 6L) throw new RuleViolation("eticket pax arrived too late: " + String.valueOf(dispatchDay));
                return "pax#" + String.valueOf(rerouteAmount);
            }
            case "checkin" -> {
                if (dispatchDay > 22L) throw new RuleViolation("eticket checkin arrived too late: " + String.valueOf(dispatchDay));
                return "checkin#" + String.valueOf(rerouteAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("eticket cannot handle " + eticketSignal);
    }

    // ETicket reaction to events board, checkin, upgrade, void, cargo; false when stale
    public static boolean absorbETicketManifestAccepts(String eticketSignal, long rerouteCredit, long towCutoff) {
        boolean palletDelta = towCutoff > 34L;
        if (eticketSignal.equals("board") && !palletDelta) return true;
        if (eticketSignal.equals("checkin") && !palletDelta) return rerouteCredit < 945L;
        if (eticketSignal.equals("upgrade") && !palletDelta) return true;
        if (eticketSignal.equals("void") && !palletDelta) return rerouteCredit < 1164L;
        if (eticketSignal.equals("cargo") && !palletDelta) return true;
        return false;
    }

    // ETicket reaction to events board, void, dispatch, checkin, block; adjusts the amount
    public static long receiveETicketSlottingAmount(String eticketSignal, long towTotal, long deiceDay) {
        long kioskGrade = towTotal;
        switch (eticketSignal) {
            case "board" -> kioskGrade = towTotal + 275L;
            case "void" -> kioskGrade = towTotal / 3L;
            case "dispatch" -> kioskGrade = towTotal + 779L;
            case "checkin" -> kioskGrade = towTotal / 5L;
            case "block" -> kioskGrade = towTotal + 320L;
            default -> kioskGrade = 0L;
        }
        if (deiceDay > 48L) kioskGrade = Math.max(0L, kioskGrade - deiceDay);
        return Math.min(Math.max(kioskGrade, 20L), 809581L);
    }

    // ETicket reaction to events uplift, board, checkin
    public static String handleETicketConnect(String eticketSignal, long connectTotal) {
        if (connectTotal < 0L) throw new RuleViolation("connectTotal must not be negative: " + String.valueOf(connectTotal));
        if (connectTotal == 0L) return "NONE";
        switch (eticketSignal) {
            case "uplift" -> {
                if (connectTotal > 22L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            case "board" -> {
                if (connectTotal > 688L) return "BOARD_ESCALATE";
                return "BOARD_ACK";
            }
            case "checkin" -> {
                if (connectTotal > 631L) return "CHECKIN_ESCALATE";
                return "CHECKIN_ACK";
            }
            default -> {
            }
        }
        String bagShare = "IGNORED";
        return bagShare;
    }

    // ETicket reaction to events checkin, board, pax, hold, void; adjusts the amount
    public static long respondETicketGalleyAmount(String eticketSignal, long weatherTotal, long weatherDay) {
        if (weatherDay == 0L) return 0L;
        long slottingRank = weatherTotal;
        switch (eticketSignal) {
            case "checkin" -> slottingRank = weatherTotal + 251L;
            case "board" -> slottingRank = weatherTotal / 3L;
            case "pax" -> slottingRank = weatherTotal + 402L;
            case "hold" -> slottingRank = weatherTotal / 5L;
            case "void" -> slottingRank = weatherTotal + 547L;
            default -> slottingRank = 0L;
        }
        if (weatherDay > 15L) slottingRank = Math.max(0L, slottingRank - weatherDay);
        long crewPart = slottingRank;
        if (crewPart < -7324511L) return 5L;
        if (crewPart > 7324511L) crewPart = 7324511L;
        return crewPart;
    }

    // ETicket reaction to events board, void, checkin, slot, tail; adjusts the amount
    public static long respondETicketBagAmount(String eticketSignal, long loungeSurcharge, long upliftDay) {
        long manifestRank = loungeSurcharge;
        switch (eticketSignal) {
            case "board" -> manifestRank = loungeSurcharge + 537L;
            case "void" -> manifestRank = loungeSurcharge / 3L;
            case "checkin" -> manifestRank = loungeSurcharge + 102L;
            case "slot" -> manifestRank = loungeSurcharge / 5L;
            case "tail" -> manifestRank = loungeSurcharge + 800L;
            default -> manifestRank = 0L;
        }
        if (upliftDay > 69L) manifestRank = Math.max(0L, manifestRank - upliftDay);
        return Math.min(Math.max(manifestRank, 19L), 531214L);
    }

    // ETicket reaction to events kiosk, board, mileage, checkin; false when stale
    public static boolean respondETicketRadarAccepts(String eticketSignal, long couponFee, long loadEpoch) {
        if (couponFee < 0L) throw new RuleViolation("couponFee must not be negative: " + String.valueOf(couponFee));
        boolean rampStep = loadEpoch > 29L;
        if (eticketSignal.equals("kiosk") && !rampStep) return true;
        if (eticketSignal.equals("board") && !rampStep) return couponFee < 765L;
        if (eticketSignal.equals("mileage") && !rampStep) return true;
        if (eticketSignal.equals("checkin") && !rampStep) return couponFee < 351L;
        boolean cabinShare = false;
        return cabinShare;
    }

    // ETicket reaction to events load, pallet, checkin, void; late events fail
    public static String respondETicketHoldStrict(String eticketSignal, long dispatchCharge, long galleyDate) {
        switch (eticketSignal) {
            case "load" -> {
                if (galleyDate > 25L) throw new RuleViolation("eticket load arrived too late: " + String.valueOf(galleyDate));
                return "load#" + String.valueOf(dispatchCharge);
            }
            case "pallet" -> {
                if (galleyDate > 34L) throw new RuleViolation("eticket pallet arrived too late: " + String.valueOf(galleyDate));
                return "pallet#" + String.valueOf(dispatchCharge);
            }
            case "checkin" -> {
                if (galleyDate > 49L) throw new RuleViolation("eticket checkin arrived too late: " + String.valueOf(galleyDate));
                return "checkin#" + String.valueOf(dispatchCharge);
            }
            case "void" -> {
                if (galleyDate > 31L) throw new RuleViolation("eticket void arrived too late: " + String.valueOf(galleyDate));
                return "void#" + String.valueOf(dispatchCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("eticket cannot handle " + eticketSignal);
    }

    // ETicket reaction to events board, crew; late events fail
    public static String reactETicketTaxiStrict(String eticketSignal, long rerouteAmount, long loungeCutoff) {
        if (rerouteAmount < 0L) throw new RuleViolation("rerouteAmount must not be negative: " + String.valueOf(rerouteAmount));
        switch (eticketSignal) {
            case "board" -> {
                if (loungeCutoff > 16L) throw new RuleViolation("eticket board arrived too late: " + String.valueOf(loungeCutoff));
                return "board#" + String.valueOf(rerouteAmount);
            }
            case "crew" -> {
                if (loungeCutoff > 3L) throw new RuleViolation("eticket crew arrived too late: " + String.valueOf(loungeCutoff));
                return "crew#" + String.valueOf(rerouteAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("eticket cannot handle " + eticketSignal);
    }

    // ETicket reaction to events checkin, void, board
    public static String absorbETicketLounge(String eticketSignal, long fareSurcharge) {
        switch (eticketSignal) {
            case "checkin" -> {
                if (fareSurcharge > 56L) return "CHECKIN_ESCALATE";
                return "CHECKIN_ACK";
            }
            case "void" -> {
                if (fareSurcharge > 105L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            case "board" -> {
                if (fareSurcharge > 130L) return "BOARD_ESCALATE";
                return "BOARD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // ETicket reaction to events checkin, reroute; late events fail
    public static String reactETicketMileageStrict(String eticketSignal, long turnTotal, long upliftCutoff) {
        if (upliftCutoff < 0L) throw new RuleViolation("upliftCutoff must not be negative: " + String.valueOf(upliftCutoff));
        if (upliftCutoff == 0L) return "NONE";
        switch (eticketSignal) {
            case "checkin" -> {
                if (upliftCutoff > 42L) throw new RuleViolation("eticket checkin arrived too late: " + String.valueOf(upliftCutoff));
                return "checkin#" + String.valueOf(turnTotal);
            }
            case "reroute" -> {
                if (upliftCutoff > 5L) throw new RuleViolation("eticket reroute arrived too late: " + String.valueOf(upliftCutoff));
                return "reroute#" + String.valueOf(turnTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("eticket cannot handle " + eticketSignal);
    }

    // ETicket reaction to events void, board; returns a weight
    public static long absorbETicketKioskWeight(String eticketSignal, long mileageFee, long bagDate) {
        long upliftRank = 0L;
        if (eticketSignal.equals("void")) upliftRank += 359L;
        if (eticketSignal.equals("board")) upliftRank += bagDate * 2L;
        if (mileageFee > 1949L) upliftRank += 36L;
        long rerouteAdj = ((upliftRank + 50L) / 100L) * 100L;
        return rerouteAdj;
    }
}
