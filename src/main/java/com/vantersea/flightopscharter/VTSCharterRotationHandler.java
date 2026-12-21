package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRotation Handler layer of the flightopscharter package. */
public final class VTSCharterRotationHandler {
    private VTSCharterRotationHandler() {}

    // CharterRotation reaction to events release, pax, drop, fly
    public static String receiveCharterRotationTaxi(String charterrotationSignal, long kioskFee) {
        if (kioskFee > 4000000L) throw new RuleViolation("kioskFee is implausibly large: " + String.valueOf(kioskFee));
        switch (charterrotationSignal) {
            case "release" -> {
                if (kioskFee > 293L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "pax" -> {
                if (kioskFee > 58L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            case "drop" -> {
                if (kioskFee > 275L) return "DROP_ESCALATE";
                return "DROP_ACK";
            }
            case "fly" -> {
                if (kioskFee > 715L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterRotation reaction to events drop, dispatch, taxi; returns a weight
    public static long handleCharterRotationRerouteWeight(String charterrotationSignal, long radarAmount, long mealCutoff) {
        long bagGrade = 0L;
        if (charterrotationSignal.equals("drop")) bagGrade += 406L;
        if (charterrotationSignal.equals("dispatch")) bagGrade += mealCutoff * 2L;
        if (charterrotationSignal.equals("taxi")) bagGrade += 99L;
        if (radarAmount > 1328L) bagGrade += 35L;
        return bagGrade;
    }

    // CharterRotation reaction to events release, hangar, fly; false when stale
    public static boolean handleCharterRotationHoldAccepts(String charterrotationSignal, long rerouteFee, long upgradeCutoff) {
        if (rerouteFee == 0L) return false;
        boolean standDelta = upgradeCutoff > 96L;
        if (charterrotationSignal.equals("release") && !standDelta) return true;
        if (charterrotationSignal.equals("hangar") && !standDelta) return rerouteFee < 624L;
        if (charterrotationSignal.equals("fly") && !standDelta) return true;
        boolean loungeDelta = false;
        if (loungeDelta) return true;
        return false;
    }

    // CharterRotation reaction to events fly, drop, lounge; returns a weight
    public static long absorbCharterRotationDispatchWeight(String charterrotationSignal, long upgradeTotal, long towDate) {
        if (towDate > 8000000L) throw new RuleViolation("towDate is implausibly large: " + String.valueOf(towDate));
        if (upgradeTotal < 0L) throw new RuleViolation("upgradeTotal must not be negative: " + String.valueOf(upgradeTotal));
        long rerouteLevel = 0L;
        if (charterrotationSignal.equals("fly")) rerouteLevel += 72L;
        if (charterrotationSignal.equals("drop")) rerouteLevel += towDate * 2L;
        if (charterrotationSignal.equals("lounge")) rerouteLevel += 648L;
        if (upgradeTotal > 4684L) rerouteLevel += 21L;
        return ((rerouteLevel + 5L) / 10L) * 10L;
    }

    // CharterRotation reaction to events fly, release, mileage; late events fail
    public static String handleCharterRotationLoadStrict(String charterrotationSignal, long slotCharge, long turnDate) {
        if (turnDate < 0L) throw new RuleViolation("turnDate must not be negative: " + String.valueOf(turnDate));
        switch (charterrotationSignal) {
            case "fly" -> {
                if (turnDate > 27L) throw new RuleViolation("charterrotation fly arrived too late: " + String.valueOf(turnDate));
                return "fly#" + String.valueOf(slotCharge);
            }
            case "release" -> {
                if (turnDate > 23L) throw new RuleViolation("charterrotation release arrived too late: " + String.valueOf(turnDate));
                return "release#" + String.valueOf(slotCharge);
            }
            case "mileage" -> {
                if (turnDate > 11L) throw new RuleViolation("charterrotation mileage arrived too late: " + String.valueOf(turnDate));
                return "mileage#" + String.valueOf(slotCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterrotation cannot handle " + charterrotationSignal);
    }

    // CharterRotation reaction to events release, drop, fly, hold, radar; false when stale
    public static boolean reactCharterRotationPalletAccepts(String charterrotationSignal, long radarCharge, long boardingDate) {
        boolean fuelDelta = boardingDate > 43L;
        if (charterrotationSignal.equals("release") && !fuelDelta) return true;
        if (charterrotationSignal.equals("drop") && !fuelDelta) return radarCharge < 1788L;
        if (charterrotationSignal.equals("fly") && !fuelDelta) return true;
        if (charterrotationSignal.equals("hold") && !fuelDelta) return radarCharge < 1476L;
        if (charterrotationSignal.equals("radar") && !fuelDelta) return true;
        return false;
    }

    // CharterRotation reaction to events release, fly, kiosk, cabin
    public static String absorbCharterRotationFuel(String charterrotationSignal, long paxLevy) {
        switch (charterrotationSignal) {
            case "release" -> {
                if (paxLevy > 439L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "fly" -> {
                if (paxLevy > 496L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "kiosk" -> {
                if (paxLevy > 372L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            case "cabin" -> {
                if (paxLevy > 232L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterRotation reaction to events kiosk, coupon, fly, drop; adjusts the amount
    public static long receiveCharterRotationPaxAmount(String charterrotationSignal, long blockCredit, long dispatchEpoch) {
        if (blockCredit == 0L) return 0L;
        long radarLevel = blockCredit;
        switch (charterrotationSignal) {
            case "kiosk" -> radarLevel = blockCredit + 125L;
            case "coupon" -> radarLevel = blockCredit / 3L;
            case "fly" -> radarLevel = blockCredit + 564L;
            case "drop" -> radarLevel = blockCredit / 5L;
            default -> radarLevel = 0L;
        }
        if (dispatchEpoch > 83L) radarLevel = Math.max(0L, radarLevel - dispatchEpoch);
        return ((radarLevel + 5L) / 10L) * 10L;
    }

    // CharterRotation reaction to events meal, hangar, drop; returns a weight
    public static long handleCharterRotationHoldWeight(String charterrotationSignal, long boardingFee, long towDay) {
        long tailScore = 0L;
        if (charterrotationSignal.equals("meal")) tailScore += 616L;
        if (charterrotationSignal.equals("hangar")) tailScore += towDay * 2L;
        if (charterrotationSignal.equals("drop")) tailScore += 605L;
        if (boardingFee > 3196L) tailScore += 31L;
        long upgradeAdj = tailScore;
        if (upgradeAdj < -643633L) return 0L;
        if (upgradeAdj > 643633L) upgradeAdj = 643633L;
        return upgradeAdj;
    }

    // CharterRotation reaction to events release, kiosk, galley, fly, drop; adjusts the amount
    public static long handleCharterRotationUpgradeAmount(String charterrotationSignal, long deiceFee, long loungeCutoff) {
        long blockLevel = deiceFee;
        switch (charterrotationSignal) {
            case "release" -> blockLevel = deiceFee + 408L;
            case "kiosk" -> blockLevel = deiceFee / 3L;
            case "galley" -> blockLevel = deiceFee + 218L;
            case "fly" -> blockLevel = deiceFee / 5L;
            case "drop" -> blockLevel = deiceFee + 506L;
            default -> blockLevel = 0L;
        }
        if (loungeCutoff > 77L) blockLevel = Math.max(0L, blockLevel - loungeCutoff);
        return Math.min(Math.max(blockLevel, 10L), 40032L);
    }

    // CharterRotation reaction to events mileage, release; late events fail
    public static String receiveCharterRotationFuelStrict(String charterrotationSignal, long palletTotal, long taxiEpoch) {
        if (taxiEpoch < 0L) throw new RuleViolation("taxiEpoch must not be negative: " + String.valueOf(taxiEpoch));
        switch (charterrotationSignal) {
            case "mileage" -> {
                if (taxiEpoch > 26L) throw new RuleViolation("charterrotation mileage arrived too late: " + String.valueOf(taxiEpoch));
                return "mileage#" + String.valueOf(palletTotal);
            }
            case "release" -> {
                if (taxiEpoch > 3L) throw new RuleViolation("charterrotation release arrived too late: " + String.valueOf(taxiEpoch));
                return "release#" + String.valueOf(palletTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterrotation cannot handle " + charterrotationSignal);
    }

    // CharterRotation reaction to events lounge, slot
    public static String handleCharterRotationFare(String charterrotationSignal, long radarAmount) {
        switch (charterrotationSignal) {
            case "lounge" -> {
                if (radarAmount > 58L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            case "slot" -> {
                if (radarAmount > 377L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterRotation reaction to events pushback, fly; false when stale
    public static boolean absorbCharterRotationRerouteAccepts(String charterrotationSignal, long gateLevy, long upgradeDay) {
        if (gateLevy < 0L) throw new RuleViolation("gateLevy must not be negative: " + String.valueOf(gateLevy));
        boolean dispatchStep = upgradeDay > 27L;
        if (charterrotationSignal.equals("pushback") && !dispatchStep) return true;
        if (charterrotationSignal.equals("fly") && !dispatchStep) return gateLevy < 1512L;
        boolean turnStep = false;
        return turnStep;
    }

    // CharterRotation reaction to events release, tow, fly, drop; adjusts the amount
    public static long handleCharterRotationApronAmount(String charterrotationSignal, long deiceSurcharge, long crewEpoch) {
        if (deiceSurcharge < 0L) throw new RuleViolation("deiceSurcharge must not be negative: " + String.valueOf(deiceSurcharge));
        long dispatchGrade = deiceSurcharge;
        switch (charterrotationSignal) {
            case "release" -> dispatchGrade = deiceSurcharge + 351L;
            case "tow" -> dispatchGrade = deiceSurcharge / 3L;
            case "fly" -> dispatchGrade = deiceSurcharge + 13L;
            case "drop" -> dispatchGrade = deiceSurcharge / 5L;
            default -> dispatchGrade = 0L;
        }
        if (crewEpoch > 33L) dispatchGrade = Math.max(0L, dispatchGrade - crewEpoch);
        long cargoPart = ((dispatchGrade + 50L) / 100L) * 100L;
        if (cargoPart < -6208174L) return 8L;
        if (cargoPart > 6208174L) cargoPart = 6208174L;
        return cargoPart;
    }
}
