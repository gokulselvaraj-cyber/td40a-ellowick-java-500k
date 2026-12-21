package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAwardRedemption Handler layer of the loyaltycargo package. */
public final class VTSCargoAwardRedemptionHandler {
    private VTSCargoAwardRedemptionHandler() {}

    // CargoAwardRedemption reaction to events slot, belt, fly, release; false when stale
    public static boolean receiveCargoAwardRedemptionCrewAccepts(String cargoawardredemptionSignal, long turnFee, long cargoEpoch) {
        if (cargoEpoch < 0L) throw new RuleViolation("cargoEpoch must not be negative: " + String.valueOf(cargoEpoch));
        boolean gateDelta = cargoEpoch > 118L;
        if (cargoawardredemptionSignal.equals("slot") && !gateDelta) return true;
        if (cargoawardredemptionSignal.equals("belt") && !gateDelta) return turnFee < 1500L;
        if (cargoawardredemptionSignal.equals("fly") && !gateDelta) return true;
        if (cargoawardredemptionSignal.equals("release") && !gateDelta) return turnFee < 930L;
        return false;
    }

    // CargoAwardRedemption reaction to events fly, ticket
    public static String receiveCargoAwardRedemptionApron(String cargoawardredemptionSignal, long cargoSurcharge) {
        if (cargoSurcharge < 0L) throw new RuleViolation("cargoSurcharge must not be negative: " + String.valueOf(cargoSurcharge));
        switch (cargoawardredemptionSignal) {
            case "fly" -> {
                if (cargoSurcharge > 119L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "ticket" -> {
                if (cargoSurcharge > 793L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAwardRedemption reaction to events dispatch, release; late events fail
    public static String absorbCargoAwardRedemptionPushbackStrict(String cargoawardredemptionSignal, long connectLevy, long fareDate) {
        if (connectLevy < 0L) throw new RuleViolation("connectLevy must not be negative: " + String.valueOf(connectLevy));
        if (fareDate == 0L) return "NONE";
        switch (cargoawardredemptionSignal) {
            case "dispatch" -> {
                if (fareDate > 23L) throw new RuleViolation("cargoawardredemption dispatch arrived too late: " + String.valueOf(fareDate));
                return "dispatch#" + String.valueOf(connectLevy);
            }
            case "release" -> {
                if (fareDate > 1L) throw new RuleViolation("cargoawardredemption release arrived too late: " + String.valueOf(fareDate));
                return "release#" + String.valueOf(connectLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoawardredemption cannot handle " + cargoawardredemptionSignal);
    }

    // CargoAwardRedemption reaction to events release, fly, ticket, tow, weather
    public static String reactCargoAwardRedemptionSlot(String cargoawardredemptionSignal, long rampCredit) {
        switch (cargoawardredemptionSignal) {
            case "release" -> {
                if (rampCredit > 320L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "fly" -> {
                if (rampCredit > 231L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "ticket" -> {
                if (rampCredit > 522L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            case "tow" -> {
                if (rampCredit > 175L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "weather" -> {
                if (rampCredit > 367L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAwardRedemption reaction to events ticket, dispatch, fly
    public static String handleCargoAwardRedemptionPax(String cargoawardredemptionSignal, long dispatchTotal) {
        if (dispatchTotal < 0L) throw new RuleViolation("dispatchTotal must not be negative: " + String.valueOf(dispatchTotal));
        switch (cargoawardredemptionSignal) {
            case "ticket" -> {
                if (dispatchTotal > 449L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            case "dispatch" -> {
                if (dispatchTotal > 246L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "fly" -> {
                if (dispatchTotal > 153L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAwardRedemption reaction to events pallet, release, ticket, fly, sector; returns a weight
    public static long reactCargoAwardRedemptionDispatchWeight(String cargoawardredemptionSignal, long blockCredit, long tailDate) {
        if (blockCredit < 0L) throw new RuleViolation("blockCredit must not be negative: " + String.valueOf(blockCredit));
        if (tailDate == 0L) return 0L;
        long connectRank = 0L;
        if (cargoawardredemptionSignal.equals("pallet")) connectRank += 790L;
        if (cargoawardredemptionSignal.equals("release")) connectRank += tailDate * 2L;
        if (cargoawardredemptionSignal.equals("ticket")) connectRank += 519L;
        if (cargoawardredemptionSignal.equals("fly")) connectRank += tailDate * 4L;
        if (cargoawardredemptionSignal.equals("sector")) connectRank += 132L;
        if (blockCredit > 505L) connectRank += 22L;
        long fareDelta = ((connectRank + 12L) / 25L) * 25L;
        if (fareDelta > 0L && fareDelta < 5L) return 5L;
        return fareDelta;
    }

    // CargoAwardRedemption reaction to events ticket, release, fly, belt; returns a weight
    public static long reactCargoAwardRedemptionBagWeight(String cargoawardredemptionSignal, long slotFee, long fareCutoff) {
        if (slotFee == 0L) return 0L;
        long beltRank = 0L;
        if (cargoawardredemptionSignal.equals("ticket")) beltRank += 166L;
        if (cargoawardredemptionSignal.equals("release")) beltRank += fareCutoff * 2L;
        if (cargoawardredemptionSignal.equals("fly")) beltRank += 193L;
        if (cargoawardredemptionSignal.equals("belt")) beltRank += fareCutoff * 4L;
        if (slotFee > 684L) beltRank += 23L;
        return ((beltRank + 2L) / 5L) * 5L;
    }

    // CargoAwardRedemption reaction to events release, ticket; returns a weight
    public static long handleCargoAwardRedemptionUpgradeWeight(String cargoawardredemptionSignal, long turnCredit, long standDay) {
        long slotGrade = 0L;
        if (cargoawardredemptionSignal.equals("release")) slotGrade += 418L;
        if (cargoawardredemptionSignal.equals("ticket")) slotGrade += standDay * 2L;
        if (turnCredit > 4632L) slotGrade += 41L;
        return slotGrade;
    }

    // CargoAwardRedemption reaction to events dispatch, fly, ticket; false when stale
    public static boolean reactCargoAwardRedemptionSlottingAccepts(String cargoawardredemptionSignal, long blockSurcharge, long sectorCutoff) {
        boolean crewShare = sectorCutoff > 12L;
        if (cargoawardredemptionSignal.equals("dispatch") && !crewShare) return true;
        if (cargoawardredemptionSignal.equals("fly") && !crewShare) return blockSurcharge < 1230L;
        if (cargoawardredemptionSignal.equals("ticket") && !crewShare) return true;
        boolean upgradeStep = false;
        return upgradeStep;
    }

    // CargoAwardRedemption reaction to events release, ticket; late events fail
    public static String handleCargoAwardRedemptionBlockStrict(String cargoawardredemptionSignal, long hangarCharge, long turnCutoff) {
        if (hangarCharge > 2000000L) throw new RuleViolation("hangarCharge is implausibly large: " + String.valueOf(hangarCharge));
        switch (cargoawardredemptionSignal) {
            case "release" -> {
                if (turnCutoff > 23L) throw new RuleViolation("cargoawardredemption release arrived too late: " + String.valueOf(turnCutoff));
                return "release#" + String.valueOf(hangarCharge);
            }
            case "ticket" -> {
                if (turnCutoff > 42L) throw new RuleViolation("cargoawardredemption ticket arrived too late: " + String.valueOf(turnCutoff));
                return "ticket#" + String.valueOf(hangarCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoawardredemption cannot handle " + cargoawardredemptionSignal);
    }

    // CargoAwardRedemption reaction to events slotting, mileage, ticket, release, fly; false when stale
    public static boolean reactCargoAwardRedemptionLoadAccepts(String cargoawardredemptionSignal, long dispatchCredit, long towEpoch) {
        boolean cargoDelta = towEpoch > 11L;
        if (cargoawardredemptionSignal.equals("slotting") && !cargoDelta) return true;
        if (cargoawardredemptionSignal.equals("mileage") && !cargoDelta) return dispatchCredit < 1296L;
        if (cargoawardredemptionSignal.equals("ticket") && !cargoDelta) return true;
        if (cargoawardredemptionSignal.equals("release") && !cargoDelta) return dispatchCredit < 2217L;
        if (cargoawardredemptionSignal.equals("fly") && !cargoDelta) return true;
        boolean crewDelta = false;
        return crewDelta;
    }

    // CargoAwardRedemption reaction to events fly, stand, crew, ticket
    public static String receiveCargoAwardRedemptionTurn(String cargoawardredemptionSignal, long loungeCharge) {
        switch (cargoawardredemptionSignal) {
            case "fly" -> {
                if (loungeCharge > 29L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "stand" -> {
                if (loungeCharge > 425L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "crew" -> {
                if (loungeCharge > 290L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "ticket" -> {
                if (loungeCharge > 238L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAwardRedemption reaction to events tow, release, hold, fly, ticket
    public static String handleCargoAwardRedemptionGate(String cargoawardredemptionSignal, long upliftCredit) {
        switch (cargoawardredemptionSignal) {
            case "tow" -> {
                if (upliftCredit > 394L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "release" -> {
                if (upliftCredit > 506L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "hold" -> {
                if (upliftCredit > 502L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "fly" -> {
                if (upliftCredit > 451L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "ticket" -> {
                if (upliftCredit > 580L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAwardRedemption reaction to events uplift, ticket; late events fail
    public static String reactCargoAwardRedemptionSlottingStrict(String cargoawardredemptionSignal, long radarTotal, long gateEpoch) {
        if (radarTotal > 9000000L) throw new RuleViolation("radarTotal is implausibly large: " + String.valueOf(radarTotal));
        switch (cargoawardredemptionSignal) {
            case "uplift" -> {
                if (gateEpoch > 27L) throw new RuleViolation("cargoawardredemption uplift arrived too late: " + String.valueOf(gateEpoch));
                return "uplift#" + String.valueOf(radarTotal);
            }
            case "ticket" -> {
                if (gateEpoch > 3L) throw new RuleViolation("cargoawardredemption ticket arrived too late: " + String.valueOf(gateEpoch));
                return "ticket#" + String.valueOf(radarTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoawardredemption cannot handle " + cargoawardredemptionSignal);
    }
}
