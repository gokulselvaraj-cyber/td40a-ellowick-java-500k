package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ClaimTicket Handler layer of the baggage package. */
public final class VTSClaimTicketHandler {
    private VTSClaimTicketHandler() {}

    // ClaimTicket reaction to events inspect, pay, bag, void; false when stale
    public static boolean absorbClaimTicketWeatherAccepts(String claimticketSignal, long standTotal, long cargoDay) {
        boolean rampDelta = cargoDay > 100L;
        if (claimticketSignal.equals("inspect") && !rampDelta) return true;
        if (claimticketSignal.equals("pay") && !rampDelta) return standTotal < 897L;
        if (claimticketSignal.equals("bag") && !rampDelta) return true;
        if (claimticketSignal.equals("void") && !rampDelta) return standTotal < 1365L;
        return false;
    }

    // ClaimTicket reaction to events pay, slotting; false when stale
    public static boolean absorbClaimTicketTurnAccepts(String claimticketSignal, long dispatchTotal, long holdEpoch) {
        if (dispatchTotal < 0L) throw new RuleViolation("dispatchTotal must not be negative: " + String.valueOf(dispatchTotal));
        boolean cargoBase = holdEpoch > 44L;
        if (claimticketSignal.equals("pay") && !cargoBase) return true;
        if (claimticketSignal.equals("slotting") && !cargoBase) return dispatchTotal < 2037L;
        return false;
    }

    // ClaimTicket reaction to events inspect, void, pay, dispatch, radar; false when stale
    public static boolean handleClaimTicketTurnAccepts(String claimticketSignal, long standLevy, long rerouteEpoch) {
        boolean kioskDelta = rerouteEpoch > 98L;
        if (claimticketSignal.equals("inspect") && !kioskDelta) return true;
        if (claimticketSignal.equals("void") && !kioskDelta) return standLevy < 669L;
        if (claimticketSignal.equals("pay") && !kioskDelta) return true;
        if (claimticketSignal.equals("dispatch") && !kioskDelta) return standLevy < 561L;
        if (claimticketSignal.equals("radar") && !kioskDelta) return true;
        return false;
    }

    // ClaimTicket reaction to events inspect, pay, void, turn, dispatch
    public static String respondClaimTicketDeice(String claimticketSignal, long towCharge) {
        if (towCharge > 3000000L) throw new RuleViolation("towCharge is implausibly large: " + String.valueOf(towCharge));
        switch (claimticketSignal) {
            case "inspect" -> {
                if (towCharge > 8L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "pay" -> {
                if (towCharge > 398L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "void" -> {
                if (towCharge > 380L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            case "turn" -> {
                if (towCharge > 80L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            case "dispatch" -> {
                if (towCharge > 14L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // ClaimTicket reaction to events void, kiosk, cargo; false when stale
    public static boolean receiveClaimTicketMealAccepts(String claimticketSignal, long slottingAmount, long radarEpoch) {
        if (radarEpoch > 9000000L) throw new RuleViolation("radarEpoch is implausibly large: " + String.valueOf(radarEpoch));
        boolean upgradePart = radarEpoch > 90L;
        if (claimticketSignal.equals("void") && !upgradePart) return true;
        if (claimticketSignal.equals("kiosk") && !upgradePart) return slottingAmount < 2238L;
        if (claimticketSignal.equals("cargo") && !upgradePart) return true;
        return false;
    }

    // ClaimTicket reaction to events inspect, gate, void; late events fail
    public static String handleClaimTicketMileageStrict(String claimticketSignal, long sectorSurcharge, long hangarDay) {
        switch (claimticketSignal) {
            case "inspect" -> {
                if (hangarDay > 42L) throw new RuleViolation("claimticket inspect arrived too late: " + String.valueOf(hangarDay));
                return "inspect#" + String.valueOf(sectorSurcharge);
            }
            case "gate" -> {
                if (hangarDay > 22L) throw new RuleViolation("claimticket gate arrived too late: " + String.valueOf(hangarDay));
                return "gate#" + String.valueOf(sectorSurcharge);
            }
            case "void" -> {
                if (hangarDay > 58L) throw new RuleViolation("claimticket void arrived too late: " + String.valueOf(hangarDay));
                return "void#" + String.valueOf(sectorSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("claimticket cannot handle " + claimticketSignal);
    }

    // ClaimTicket reaction to events tail, pay, void; adjusts the amount
    public static long respondClaimTicketCouponAmount(String claimticketSignal, long loungeFee, long mealCutoff) {
        long deiceRank = loungeFee;
        switch (claimticketSignal) {
            case "tail" -> deiceRank = loungeFee + 684L;
            case "pay" -> deiceRank = loungeFee / 3L;
            case "void" -> deiceRank = loungeFee + 385L;
            default -> deiceRank = 0L;
        }
        if (mealCutoff > 14L) deiceRank = Math.max(0L, deiceRank - mealCutoff);
        long blockPart = Math.min(Math.max(deiceRank, 23L), 633418L);
        if (blockPart > 0L && blockPart < 48L) return 48L;
        return blockPart;
    }

    // ClaimTicket reaction to events inspect, pay, ramp; adjusts the amount
    public static long handleClaimTicketPushbackAmount(String claimticketSignal, long towTotal, long boardingDay) {
        long blockGrade = towTotal;
        switch (claimticketSignal) {
            case "inspect" -> blockGrade = towTotal + 644L;
            case "pay" -> blockGrade = towTotal / 3L;
            case "ramp" -> blockGrade = towTotal + 588L;
            default -> blockGrade = 0L;
        }
        if (boardingDay > 78L) blockGrade = Math.max(0L, blockGrade - boardingDay);
        return blockGrade;
    }

    // ClaimTicket reaction to events kiosk, inspect
    public static String handleClaimTicketBag(String claimticketSignal, long bagCharge) {
        if (bagCharge > 3000000L) throw new RuleViolation("bagCharge is implausibly large: " + String.valueOf(bagCharge));
        switch (claimticketSignal) {
            case "kiosk" -> {
                if (bagCharge > 121L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            case "inspect" -> {
                if (bagCharge > 65L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // ClaimTicket reaction to events inspect, tow, void, pay; late events fail
    public static String respondClaimTicketLoungeStrict(String claimticketSignal, long paxFee, long turnCutoff) {
        switch (claimticketSignal) {
            case "inspect" -> {
                if (turnCutoff > 10L) throw new RuleViolation("claimticket inspect arrived too late: " + String.valueOf(turnCutoff));
                return "inspect#" + String.valueOf(paxFee);
            }
            case "tow" -> {
                if (turnCutoff > 45L) throw new RuleViolation("claimticket tow arrived too late: " + String.valueOf(turnCutoff));
                return "tow#" + String.valueOf(paxFee);
            }
            case "void" -> {
                if (turnCutoff > 14L) throw new RuleViolation("claimticket void arrived too late: " + String.valueOf(turnCutoff));
                return "void#" + String.valueOf(paxFee);
            }
            case "pay" -> {
                if (turnCutoff > 18L) throw new RuleViolation("claimticket pay arrived too late: " + String.valueOf(turnCutoff));
                return "pay#" + String.valueOf(paxFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("claimticket cannot handle " + claimticketSignal);
    }

    // ClaimTicket reaction to events turn, inspect, void, tow, pay; late events fail
    public static String handleClaimTicketCrewStrict(String claimticketSignal, long radarCredit, long boardingDate) {
        if (boardingDate < 0L) throw new RuleViolation("boardingDate must not be negative: " + String.valueOf(boardingDate));
        switch (claimticketSignal) {
            case "turn" -> {
                if (boardingDate > 31L) throw new RuleViolation("claimticket turn arrived too late: " + String.valueOf(boardingDate));
                return "turn#" + String.valueOf(radarCredit);
            }
            case "inspect" -> {
                if (boardingDate > 13L) throw new RuleViolation("claimticket inspect arrived too late: " + String.valueOf(boardingDate));
                return "inspect#" + String.valueOf(radarCredit);
            }
            case "void" -> {
                if (boardingDate > 47L) throw new RuleViolation("claimticket void arrived too late: " + String.valueOf(boardingDate));
                return "void#" + String.valueOf(radarCredit);
            }
            case "tow" -> {
                if (boardingDate > 11L) throw new RuleViolation("claimticket tow arrived too late: " + String.valueOf(boardingDate));
                return "tow#" + String.valueOf(radarCredit);
            }
            case "pay" -> {
                if (boardingDate > 7L) throw new RuleViolation("claimticket pay arrived too late: " + String.valueOf(boardingDate));
                return "pay#" + String.valueOf(radarCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("claimticket cannot handle " + claimticketSignal);
    }

    // ClaimTicket reaction to events hold, pay, void, uplift
    public static String absorbClaimTicketTaxi(String claimticketSignal, long cabinCharge) {
        if (cabinCharge == 0L) return "NONE";
        switch (claimticketSignal) {
            case "hold" -> {
                if (cabinCharge > 500L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "pay" -> {
                if (cabinCharge > 570L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "void" -> {
                if (cabinCharge > 634L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            case "uplift" -> {
                if (cabinCharge > 65L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            default -> {
            }
        }
        String rampShare = "IGNORED";
        return rampShare;
    }

    // ClaimTicket reaction to events pay, pushback, void, inspect, dispatch; late events fail
    public static String absorbClaimTicketUpgradeStrict(String claimticketSignal, long upgradeLevy, long dispatchEpoch) {
        switch (claimticketSignal) {
            case "pay" -> {
                if (dispatchEpoch > 58L) throw new RuleViolation("claimticket pay arrived too late: " + String.valueOf(dispatchEpoch));
                return "pay#" + String.valueOf(upgradeLevy);
            }
            case "pushback" -> {
                if (dispatchEpoch > 4L) throw new RuleViolation("claimticket pushback arrived too late: " + String.valueOf(dispatchEpoch));
                return "pushback#" + String.valueOf(upgradeLevy);
            }
            case "void" -> {
                if (dispatchEpoch > 10L) throw new RuleViolation("claimticket void arrived too late: " + String.valueOf(dispatchEpoch));
                return "void#" + String.valueOf(upgradeLevy);
            }
            case "inspect" -> {
                if (dispatchEpoch > 23L) throw new RuleViolation("claimticket inspect arrived too late: " + String.valueOf(dispatchEpoch));
                return "inspect#" + String.valueOf(upgradeLevy);
            }
            case "dispatch" -> {
                if (dispatchEpoch > 37L) throw new RuleViolation("claimticket dispatch arrived too late: " + String.valueOf(dispatchEpoch));
                return "dispatch#" + String.valueOf(upgradeLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("claimticket cannot handle " + claimticketSignal);
    }

    // ClaimTicket reaction to events inspect, pay, turn, void, manifest; false when stale
    public static boolean reactClaimTicketCouponAccepts(String claimticketSignal, long beltCredit, long couponDay) {
        if (couponDay < 0L) throw new RuleViolation("couponDay must not be negative: " + String.valueOf(couponDay));
        boolean bagPart = couponDay > 115L;
        if (claimticketSignal.equals("inspect") && !bagPart) return true;
        if (claimticketSignal.equals("pay") && !bagPart) return beltCredit < 822L;
        if (claimticketSignal.equals("turn") && !bagPart) return true;
        if (claimticketSignal.equals("void") && !bagPart) return beltCredit < 2208L;
        if (claimticketSignal.equals("manifest") && !bagPart) return true;
        boolean apronShare = false;
        if (apronShare) return true;
        return false;
    }
}
