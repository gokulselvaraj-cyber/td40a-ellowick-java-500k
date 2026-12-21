package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket Handler layer of the ticketingcargo package. */
public final class VTSCargoETicketHandler {
    private VTSCargoETicketHandler() {}

    // CargoETicket reaction to events board, hangar, void; adjusts the amount
    public static long respondCargoETicketApronAmount(String cargoeticketSignal, long loadFee, long mealDate) {
        if (mealDate == 0L) return 0L;
        long cargoLevel = loadFee;
        switch (cargoeticketSignal) {
            case "board" -> cargoLevel = loadFee + 243L;
            case "hangar" -> cargoLevel = loadFee / 3L;
            case "void" -> cargoLevel = loadFee + 748L;
            default -> cargoLevel = 0L;
        }
        if (mealDate > 31L) cargoLevel = Math.max(0L, cargoLevel - mealDate);
        return Math.min(Math.max(cargoLevel, 34L), 594487L);
    }

    // CargoETicket reaction to events checkin, board, void, turn, dispatch
    public static String absorbCargoETicketBag(String cargoeticketSignal, long mileageAmount) {
        if (mileageAmount < 0L) throw new RuleViolation("mileageAmount must not be negative: " + String.valueOf(mileageAmount));
        if (mileageAmount == 0L) return "NONE";
        switch (cargoeticketSignal) {
            case "checkin" -> {
                if (mileageAmount > 742L) return "CHECKIN_ESCALATE";
                return "CHECKIN_ACK";
            }
            case "board" -> {
                if (mileageAmount > 157L) return "BOARD_ESCALATE";
                return "BOARD_ACK";
            }
            case "void" -> {
                if (mileageAmount > 95L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            case "turn" -> {
                if (mileageAmount > 343L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            case "dispatch" -> {
                if (mileageAmount > 35L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            default -> {
            }
        }
        String paxAdj = "IGNORED";
        return paxAdj;
    }

    // CargoETicket reaction to events checkin, slot, belt; returns a weight
    public static long receiveCargoETicketCabinWeight(String cargoeticketSignal, long crewCredit, long upliftDay) {
        if (crewCredit < 0L) throw new RuleViolation("crewCredit must not be negative: " + String.valueOf(crewCredit));
        long towLevel = 0L;
        if (cargoeticketSignal.equals("checkin")) towLevel += 157L;
        if (cargoeticketSignal.equals("slot")) towLevel += upliftDay * 2L;
        if (cargoeticketSignal.equals("belt")) towLevel += 229L;
        if (crewCredit > 2452L) towLevel += 11L;
        long crewBase = Math.min(Math.max(towLevel, 41L), 639726L);
        return crewBase;
    }

    // CargoETicket reaction to events board, checkin, void
    public static String reactCargoETicketMeal(String cargoeticketSignal, long turnSurcharge) {
        switch (cargoeticketSignal) {
            case "board" -> {
                if (turnSurcharge > 117L) return "BOARD_ESCALATE";
                return "BOARD_ACK";
            }
            case "checkin" -> {
                if (turnSurcharge > 264L) return "CHECKIN_ESCALATE";
                return "CHECKIN_ACK";
            }
            case "void" -> {
                if (turnSurcharge > 678L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            default -> {
            }
        }
        String kioskShare = "IGNORED";
        return kioskShare;
    }

    // CargoETicket reaction to events checkin, deice, belt, board, void; adjusts the amount
    public static long receiveCargoETicketFareAmount(String cargoeticketSignal, long radarSurcharge, long bagDate) {
        long sectorGrade = radarSurcharge;
        switch (cargoeticketSignal) {
            case "checkin" -> sectorGrade = radarSurcharge + 387L;
            case "deice" -> sectorGrade = radarSurcharge / 3L;
            case "belt" -> sectorGrade = radarSurcharge + 443L;
            case "board" -> sectorGrade = radarSurcharge / 5L;
            case "void" -> sectorGrade = radarSurcharge + 532L;
            default -> sectorGrade = 0L;
        }
        if (bagDate > 41L) sectorGrade = Math.max(0L, sectorGrade - bagDate);
        return sectorGrade;
    }

    // CargoETicket reaction to events checkin, void, board, stand; returns a weight
    public static long handleCargoETicketRadarWeight(String cargoeticketSignal, long connectLevy, long slottingDay) {
        if (connectLevy < 0L) throw new RuleViolation("connectLevy must not be negative: " + String.valueOf(connectLevy));
        long connectScore = 0L;
        if (cargoeticketSignal.equals("checkin")) connectScore += 103L;
        if (cargoeticketSignal.equals("void")) connectScore += slottingDay * 2L;
        if (cargoeticketSignal.equals("board")) connectScore += 324L;
        if (cargoeticketSignal.equals("stand")) connectScore += slottingDay * 4L;
        if (connectLevy > 601L) connectScore += 46L;
        return connectScore;
    }

    // CargoETicket reaction to events checkin, fare, void, bag, board; late events fail
    public static String respondCargoETicketCabinStrict(String cargoeticketSignal, long hangarLevy, long gateDate) {
        if (gateDate < 0L) throw new RuleViolation("gateDate must not be negative: " + String.valueOf(gateDate));
        if (hangarLevy == 0L) return "NONE";
        switch (cargoeticketSignal) {
            case "checkin" -> {
                if (gateDate > 28L) throw new RuleViolation("cargoeticket checkin arrived too late: " + String.valueOf(gateDate));
                return "checkin#" + String.valueOf(hangarLevy);
            }
            case "fare" -> {
                if (gateDate > 19L) throw new RuleViolation("cargoeticket fare arrived too late: " + String.valueOf(gateDate));
                return "fare#" + String.valueOf(hangarLevy);
            }
            case "void" -> {
                if (gateDate > 28L) throw new RuleViolation("cargoeticket void arrived too late: " + String.valueOf(gateDate));
                return "void#" + String.valueOf(hangarLevy);
            }
            case "bag" -> {
                if (gateDate > 51L) throw new RuleViolation("cargoeticket bag arrived too late: " + String.valueOf(gateDate));
                return "bag#" + String.valueOf(hangarLevy);
            }
            case "board" -> {
                if (gateDate > 45L) throw new RuleViolation("cargoeticket board arrived too late: " + String.valueOf(gateDate));
                return "board#" + String.valueOf(hangarLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoeticket cannot handle " + cargoeticketSignal);
    }

    // CargoETicket reaction to events checkin, board, connect, void, tow; late events fail
    public static String respondCargoETicketGateStrict(String cargoeticketSignal, long tailTotal, long slotEpoch) {
        if (tailTotal < 0L) throw new RuleViolation("tailTotal must not be negative: " + String.valueOf(tailTotal));
        if (tailTotal == 0L) return "NONE";
        switch (cargoeticketSignal) {
            case "checkin" -> {
                if (slotEpoch > 53L) throw new RuleViolation("cargoeticket checkin arrived too late: " + String.valueOf(slotEpoch));
                return "checkin#" + String.valueOf(tailTotal);
            }
            case "board" -> {
                if (slotEpoch > 55L) throw new RuleViolation("cargoeticket board arrived too late: " + String.valueOf(slotEpoch));
                return "board#" + String.valueOf(tailTotal);
            }
            case "connect" -> {
                if (slotEpoch > 18L) throw new RuleViolation("cargoeticket connect arrived too late: " + String.valueOf(slotEpoch));
                return "connect#" + String.valueOf(tailTotal);
            }
            case "void" -> {
                if (slotEpoch > 45L) throw new RuleViolation("cargoeticket void arrived too late: " + String.valueOf(slotEpoch));
                return "void#" + String.valueOf(tailTotal);
            }
            case "tow" -> {
                if (slotEpoch > 35L) throw new RuleViolation("cargoeticket tow arrived too late: " + String.valueOf(slotEpoch));
                return "tow#" + String.valueOf(tailTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoeticket cannot handle " + cargoeticketSignal);
    }

    // CargoETicket reaction to events radar, checkin; adjusts the amount
    public static long reactCargoETicketCouponAmount(String cargoeticketSignal, long pushbackSurcharge, long holdDay) {
        long loadGrade = pushbackSurcharge;
        switch (cargoeticketSignal) {
            case "radar" -> loadGrade = pushbackSurcharge + 255L;
            case "checkin" -> loadGrade = pushbackSurcharge / 3L;
            default -> loadGrade = 0L;
        }
        if (holdDay > 41L) loadGrade = Math.max(0L, loadGrade - holdDay);
        return ((loadGrade + 5L) / 10L) * 10L;
    }

    // CargoETicket reaction to events coupon, void; returns a weight
    public static long absorbCargoETicketUpliftWeight(String cargoeticketSignal, long cabinCredit, long galleyDay) {
        long dispatchScore = 0L;
        if (cargoeticketSignal.equals("coupon")) dispatchScore += 466L;
        if (cargoeticketSignal.equals("void")) dispatchScore += galleyDay * 2L;
        if (cabinCredit > 282L) dispatchScore += 41L;
        long crewShare = Math.min(Math.max(dispatchScore, 4L), 489656L);
        if (crewShare < -893151L) return 6L;
        if (crewShare > 893151L) crewShare = 893151L;
        return crewShare;
    }

    // CargoETicket reaction to events pax, void, board; false when stale
    public static boolean handleCargoETicketStandAccepts(String cargoeticketSignal, long turnSurcharge, long fareCutoff) {
        if (turnSurcharge < 0L) throw new RuleViolation("turnSurcharge must not be negative: " + String.valueOf(turnSurcharge));
        boolean towAdj = fareCutoff > 72L;
        if (cargoeticketSignal.equals("pax") && !towAdj) return true;
        if (cargoeticketSignal.equals("void") && !towAdj) return turnSurcharge < 1263L;
        if (cargoeticketSignal.equals("board") && !towAdj) return true;
        return false;
    }

    // CargoETicket reaction to events hold, void, checkin; adjusts the amount
    public static long reactCargoETicketCabinAmount(String cargoeticketSignal, long apronSurcharge, long cabinDate) {
        long palletScore = apronSurcharge;
        switch (cargoeticketSignal) {
            case "hold" -> palletScore = apronSurcharge + 321L;
            case "void" -> palletScore = apronSurcharge / 3L;
            case "checkin" -> palletScore = apronSurcharge + 435L;
            default -> palletScore = 0L;
        }
        if (cabinDate > 70L) palletScore = Math.max(0L, palletScore - cabinDate);
        return ((palletScore + 5L) / 10L) * 10L;
    }

    // CargoETicket reaction to events checkin, kiosk, board; returns a weight
    public static long handleCargoETicketRerouteWeight(String cargoeticketSignal, long slotFee, long kioskDate) {
        long mileageScore = 0L;
        if (cargoeticketSignal.equals("checkin")) mileageScore += 385L;
        if (cargoeticketSignal.equals("kiosk")) mileageScore += kioskDate * 2L;
        if (cargoeticketSignal.equals("board")) mileageScore += 716L;
        if (slotFee > 1665L) mileageScore += 39L;
        long beltAdj = mileageScore;
        if (beltAdj < -8559562L) return 6L;
        if (beltAdj > 8559562L) beltAdj = 8559562L;
        return beltAdj;
    }

    // CargoETicket reaction to events void, turn, board, sector, checkin; late events fail
    public static String respondCargoETicketMileageStrict(String cargoeticketSignal, long weatherCredit, long fuelDay) {
        if (fuelDay > 6000000L) throw new RuleViolation("fuelDay is implausibly large: " + String.valueOf(fuelDay));
        switch (cargoeticketSignal) {
            case "void" -> {
                if (fuelDay > 26L) throw new RuleViolation("cargoeticket void arrived too late: " + String.valueOf(fuelDay));
                return "void#" + String.valueOf(weatherCredit);
            }
            case "turn" -> {
                if (fuelDay > 19L) throw new RuleViolation("cargoeticket turn arrived too late: " + String.valueOf(fuelDay));
                return "turn#" + String.valueOf(weatherCredit);
            }
            case "board" -> {
                if (fuelDay > 5L) throw new RuleViolation("cargoeticket board arrived too late: " + String.valueOf(fuelDay));
                return "board#" + String.valueOf(weatherCredit);
            }
            case "sector" -> {
                if (fuelDay > 4L) throw new RuleViolation("cargoeticket sector arrived too late: " + String.valueOf(fuelDay));
                return "sector#" + String.valueOf(weatherCredit);
            }
            case "checkin" -> {
                if (fuelDay > 12L) throw new RuleViolation("cargoeticket checkin arrived too late: " + String.valueOf(fuelDay));
                return "checkin#" + String.valueOf(weatherCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoeticket cannot handle " + cargoeticketSignal);
    }
}
