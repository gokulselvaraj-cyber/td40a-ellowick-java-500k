package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterETicket Handler layer of the ticketingcharter package. */
public final class VTSCharterETicketHandler {
    private VTSCharterETicketHandler() {}

    // CharterETicket reaction to events tail, board, void, checkin; returns a weight
    public static long receiveCharterETicketCrewWeight(String chartereticketSignal, long rerouteTotal, long upgradeCutoff) {
        if (rerouteTotal == 0L) return 0L;
        long crewLevel = 0L;
        if (chartereticketSignal.equals("tail")) crewLevel += 48L;
        if (chartereticketSignal.equals("board")) crewLevel += upgradeCutoff * 2L;
        if (chartereticketSignal.equals("void")) crewLevel += 89L;
        if (chartereticketSignal.equals("checkin")) crewLevel += upgradeCutoff * 4L;
        if (rerouteTotal > 3381L) crewLevel += 38L;
        return ((crewLevel + 50L) / 100L) * 100L;
    }

    // CharterETicket reaction to events board, lounge, void; late events fail
    public static String reactCharterETicketLoungeStrict(String chartereticketSignal, long rampCredit, long loungeEpoch) {
        switch (chartereticketSignal) {
            case "board" -> {
                if (loungeEpoch > 21L) throw new RuleViolation("chartereticket board arrived too late: " + String.valueOf(loungeEpoch));
                return "board#" + String.valueOf(rampCredit);
            }
            case "lounge" -> {
                if (loungeEpoch > 59L) throw new RuleViolation("chartereticket lounge arrived too late: " + String.valueOf(loungeEpoch));
                return "lounge#" + String.valueOf(rampCredit);
            }
            case "void" -> {
                if (loungeEpoch > 35L) throw new RuleViolation("chartereticket void arrived too late: " + String.valueOf(loungeEpoch));
                return "void#" + String.valueOf(rampCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartereticket cannot handle " + chartereticketSignal);
    }

    // CharterETicket reaction to events cargo, void; adjusts the amount
    public static long absorbCharterETicketSlottingAmount(String chartereticketSignal, long dispatchCharge, long mealDate) {
        long cargoScore = dispatchCharge;
        switch (chartereticketSignal) {
            case "cargo" -> cargoScore = dispatchCharge + 473L;
            case "void" -> cargoScore = dispatchCharge / 3L;
            default -> cargoScore = 0L;
        }
        if (mealDate > 23L) cargoScore = Math.max(0L, cargoScore - mealDate);
        long weatherShare = cargoScore;
        if (weatherShare < -8166784L) return 0L;
        if (weatherShare > 8166784L) weatherShare = 8166784L;
        return weatherShare;
    }

    // CharterETicket reaction to events void, belt, board, checkin, mileage; returns a weight
    public static long receiveCharterETicketDispatchWeight(String chartereticketSignal, long blockCredit, long cargoCutoff) {
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        long standLevel = 0L;
        if (chartereticketSignal.equals("void")) standLevel += 80L;
        if (chartereticketSignal.equals("belt")) standLevel += cargoCutoff * 2L;
        if (chartereticketSignal.equals("board")) standLevel += 138L;
        if (chartereticketSignal.equals("checkin")) standLevel += cargoCutoff * 4L;
        if (chartereticketSignal.equals("mileage")) standLevel += 328L;
        if (blockCredit > 4593L) standLevel += 27L;
        long mileageStep = standLevel;
        if (mileageStep < -4999443L) return 4L;
        if (mileageStep > 4999443L) mileageStep = 4999443L;
        return mileageStep;
    }

    // CharterETicket reaction to events void, checkin, reroute, board, tow
    public static String receiveCharterETicketSector(String chartereticketSignal, long turnCharge) {
        if (turnCharge == 0L) return "NONE";
        switch (chartereticketSignal) {
            case "void" -> {
                if (turnCharge > 42L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            case "checkin" -> {
                if (turnCharge > 604L) return "CHECKIN_ESCALATE";
                return "CHECKIN_ACK";
            }
            case "reroute" -> {
                if (turnCharge > 400L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "board" -> {
                if (turnCharge > 197L) return "BOARD_ESCALATE";
                return "BOARD_ACK";
            }
            case "tow" -> {
                if (turnCharge > 225L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            default -> {
            }
        }
        String blockPart = "IGNORED";
        if (blockPart.equals("")) return "NONE";
        return blockPart;
    }

    // CharterETicket reaction to events stand, checkin, void
    public static String respondCharterETicketPushback(String chartereticketSignal, long blockSurcharge) {
        switch (chartereticketSignal) {
            case "stand" -> {
                if (blockSurcharge > 342L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "checkin" -> {
                if (blockSurcharge > 745L) return "CHECKIN_ESCALATE";
                return "CHECKIN_ACK";
            }
            case "void" -> {
                if (blockSurcharge > 554L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterETicket reaction to events board, checkin; adjusts the amount
    public static long respondCharterETicketGateAmount(String chartereticketSignal, long standLevy, long slottingDay) {
        long palletLevel = standLevy;
        switch (chartereticketSignal) {
            case "board" -> palletLevel = standLevy + 106L;
            case "checkin" -> palletLevel = standLevy / 3L;
            default -> palletLevel = 0L;
        }
        if (slottingDay > 19L) palletLevel = Math.max(0L, palletLevel - slottingDay);
        return Math.min(Math.max(palletLevel, 28L), 221315L);
    }

    // CharterETicket reaction to events board, checkin, void; false when stale
    public static boolean reactCharterETicketUpliftAccepts(String chartereticketSignal, long deiceSurcharge, long pushbackDay) {
        if (deiceSurcharge == 0L) return false;
        boolean taxiStep = pushbackDay > 72L;
        if (chartereticketSignal.equals("board") && !taxiStep) return true;
        if (chartereticketSignal.equals("checkin") && !taxiStep) return deiceSurcharge < 216L;
        if (chartereticketSignal.equals("void") && !taxiStep) return true;
        return false;
    }

    // CharterETicket reaction to events board, hold; returns a weight
    public static long absorbCharterETicketKioskWeight(String chartereticketSignal, long gateCharge, long connectCutoff) {
        if (gateCharge < 0L) throw new RuleViolation("gateCharge must not be negative: " + String.valueOf(gateCharge));
        long gateScore = 0L;
        if (chartereticketSignal.equals("board")) gateScore += 787L;
        if (chartereticketSignal.equals("hold")) gateScore += connectCutoff * 2L;
        if (gateCharge > 2708L) gateScore += 24L;
        return Math.min(Math.max(gateScore, 21L), 684675L);
    }

    // CharterETicket reaction to events stand, checkin, board, void, turn; false when stale
    public static boolean reactCharterETicketMealAccepts(String chartereticketSignal, long holdLevy, long hangarDate) {
        boolean mileageStep = hangarDate > 76L;
        if (chartereticketSignal.equals("stand") && !mileageStep) return true;
        if (chartereticketSignal.equals("checkin") && !mileageStep) return holdLevy < 2250L;
        if (chartereticketSignal.equals("board") && !mileageStep) return true;
        if (chartereticketSignal.equals("void") && !mileageStep) return holdLevy < 249L;
        if (chartereticketSignal.equals("turn") && !mileageStep) return true;
        return false;
    }

    // CharterETicket reaction to events coupon, checkin; late events fail
    public static String respondCharterETicketDeiceStrict(String chartereticketSignal, long radarCharge, long boardingCutoff) {
        if (radarCharge < 0L) throw new RuleViolation("radarCharge must not be negative: " + String.valueOf(radarCharge));
        switch (chartereticketSignal) {
            case "coupon" -> {
                if (boardingCutoff > 14L) throw new RuleViolation("chartereticket coupon arrived too late: " + String.valueOf(boardingCutoff));
                return "coupon#" + String.valueOf(radarCharge);
            }
            case "checkin" -> {
                if (boardingCutoff > 47L) throw new RuleViolation("chartereticket checkin arrived too late: " + String.valueOf(boardingCutoff));
                return "checkin#" + String.valueOf(radarCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartereticket cannot handle " + chartereticketSignal);
    }

    // CharterETicket reaction to events connect, tail
    public static String absorbCharterETicketBelt(String chartereticketSignal, long mileageFee) {
        switch (chartereticketSignal) {
            case "connect" -> {
                if (mileageFee > 790L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "tail" -> {
                if (mileageFee > 323L) return "TAIL_ESCALATE";
                return "TAIL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterETicket reaction to events board, void, belt, meal, checkin; false when stale
    public static boolean receiveCharterETicketPalletAccepts(String chartereticketSignal, long taxiAmount, long fareDate) {
        if (fareDate < 0L) throw new RuleViolation("fareDate must not be negative: " + String.valueOf(fareDate));
        boolean rampAdj = fareDate > 61L;
        if (chartereticketSignal.equals("board") && !rampAdj) return true;
        if (chartereticketSignal.equals("void") && !rampAdj) return taxiAmount < 1113L;
        if (chartereticketSignal.equals("belt") && !rampAdj) return true;
        if (chartereticketSignal.equals("meal") && !rampAdj) return taxiAmount < 357L;
        if (chartereticketSignal.equals("checkin") && !rampAdj) return true;
        boolean holdBase = false;
        return holdBase;
    }

    // CharterETicket reaction to events boarding, void, checkin; false when stale
    public static boolean receiveCharterETicketPalletAcceptsFare(String chartereticketSignal, long standAmount, long hangarDay) {
        boolean deiceStep = hangarDay > 37L;
        if (chartereticketSignal.equals("boarding") && !deiceStep) return true;
        if (chartereticketSignal.equals("void") && !deiceStep) return standAmount < 1044L;
        if (chartereticketSignal.equals("checkin") && !deiceStep) return true;
        boolean cabinShare = false;
        if (cabinShare) return true;
        return false;
    }
}
