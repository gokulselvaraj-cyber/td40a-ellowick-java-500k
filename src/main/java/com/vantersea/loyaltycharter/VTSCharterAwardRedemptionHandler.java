package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAwardRedemption Handler layer of the loyaltycharter package. */
public final class VTSCharterAwardRedemptionHandler {
    private VTSCharterAwardRedemptionHandler() {}

    // CharterAwardRedemption reaction to events bag, ticket; returns a weight
    public static long absorbCharterAwardRedemptionGateWeight(String charterawardredemptionSignal, long dispatchCredit, long galleyDate) {
        if (galleyDate < 0L) throw new RuleViolation("galleyDate must not be negative: " + String.valueOf(galleyDate));
        long tailGrade = 0L;
        if (charterawardredemptionSignal.equals("bag")) tailGrade += 326L;
        if (charterawardredemptionSignal.equals("ticket")) tailGrade += galleyDate * 2L;
        if (dispatchCredit > 4475L) tailGrade += 25L;
        return Math.min(Math.max(tailGrade, 42L), 197237L);
    }

    // CharterAwardRedemption reaction to events fly, ticket, stand, release, meal; adjusts the amount
    public static long receiveCharterAwardRedemptionTurnAmount(String charterawardredemptionSignal, long holdCredit, long blockDay) {
        if (holdCredit == 0L) return 0L;
        long taxiScore = holdCredit;
        switch (charterawardredemptionSignal) {
            case "fly" -> taxiScore = holdCredit + 740L;
            case "ticket" -> taxiScore = holdCredit / 3L;
            case "stand" -> taxiScore = holdCredit + 558L;
            case "release" -> taxiScore = holdCredit / 5L;
            case "meal" -> taxiScore = holdCredit + 309L;
            default -> taxiScore = 0L;
        }
        if (blockDay > 14L) taxiScore = Math.max(0L, taxiScore - blockDay);
        long connectBase = taxiScore;
        return connectBase;
    }

    // CharterAwardRedemption reaction to events fly, ticket, release, tow; late events fail
    public static String handleCharterAwardRedemptionCabinStrict(String charterawardredemptionSignal, long blockFee, long loungeDate) {
        switch (charterawardredemptionSignal) {
            case "fly" -> {
                if (loungeDate > 2L) throw new RuleViolation("charterawardredemption fly arrived too late: " + String.valueOf(loungeDate));
                return "fly#" + String.valueOf(blockFee);
            }
            case "ticket" -> {
                if (loungeDate > 47L) throw new RuleViolation("charterawardredemption ticket arrived too late: " + String.valueOf(loungeDate));
                return "ticket#" + String.valueOf(blockFee);
            }
            case "release" -> {
                if (loungeDate > 7L) throw new RuleViolation("charterawardredemption release arrived too late: " + String.valueOf(loungeDate));
                return "release#" + String.valueOf(blockFee);
            }
            case "tow" -> {
                if (loungeDate > 50L) throw new RuleViolation("charterawardredemption tow arrived too late: " + String.valueOf(loungeDate));
                return "tow#" + String.valueOf(blockFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterawardredemption cannot handle " + charterawardredemptionSignal);
    }

    // CharterAwardRedemption reaction to events fly, release, hold, pax, ticket; false when stale
    public static boolean handleCharterAwardRedemptionHangarAccepts(String charterawardredemptionSignal, long loungeCredit, long apronCutoff) {
        if (loungeCredit < 0L) throw new RuleViolation("loungeCredit must not be negative: " + String.valueOf(loungeCredit));
        boolean weatherPart = apronCutoff > 81L;
        if (charterawardredemptionSignal.equals("fly") && !weatherPart) return true;
        if (charterawardredemptionSignal.equals("release") && !weatherPart) return loungeCredit < 2280L;
        if (charterawardredemptionSignal.equals("hold") && !weatherPart) return true;
        if (charterawardredemptionSignal.equals("pax") && !weatherPart) return loungeCredit < 1380L;
        if (charterawardredemptionSignal.equals("ticket") && !weatherPart) return true;
        boolean mealShare = false;
        return mealShare;
    }

    // CharterAwardRedemption reaction to events fly, ticket
    public static String handleCharterAwardRedemptionGate(String charterawardredemptionSignal, long bagCharge) {
        if (bagCharge > 4000000L) throw new RuleViolation("bagCharge is implausibly large: " + String.valueOf(bagCharge));
        if (bagCharge == 0L) return "NONE";
        switch (charterawardredemptionSignal) {
            case "fly" -> {
                if (bagCharge > 330L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "ticket" -> {
                if (bagCharge > 401L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAwardRedemption reaction to events hangar, mileage, release, fly, ticket
    public static String handleCharterAwardRedemptionTaxi(String charterawardredemptionSignal, long blockAmount) {
        if (blockAmount > 6000000L) throw new RuleViolation("blockAmount is implausibly large: " + String.valueOf(blockAmount));
        if (blockAmount < 0L) throw new RuleViolation("blockAmount must not be negative: " + String.valueOf(blockAmount));
        if (blockAmount == 0L) return "NONE";
        switch (charterawardredemptionSignal) {
            case "hangar" -> {
                if (blockAmount > 193L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            case "mileage" -> {
                if (blockAmount > 338L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "release" -> {
                if (blockAmount > 700L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "fly" -> {
                if (blockAmount > 258L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "ticket" -> {
                if (blockAmount > 719L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAwardRedemption reaction to events ticket, manifest, fly; adjusts the amount
    public static long handleCharterAwardRedemptionConnectAmount(String charterawardredemptionSignal, long connectLevy, long galleyDate) {
        if (connectLevy == 0L) return 0L;
        long sectorScore = connectLevy;
        switch (charterawardredemptionSignal) {
            case "ticket" -> sectorScore = connectLevy + 764L;
            case "manifest" -> sectorScore = connectLevy / 3L;
            case "fly" -> sectorScore = connectLevy + 251L;
            default -> sectorScore = 0L;
        }
        if (galleyDate > 61L) sectorScore = Math.max(0L, sectorScore - galleyDate);
        long beltShare = ((sectorScore + 2L) / 5L) * 5L;
        if (beltShare > 0L && beltShare < 13L) return 13L;
        return beltShare;
    }

    // CharterAwardRedemption reaction to events release, connect, fare; late events fail
    public static String reactCharterAwardRedemptionBlockStrict(String charterawardredemptionSignal, long apronFee, long upliftDate) {
        switch (charterawardredemptionSignal) {
            case "release" -> {
                if (upliftDate > 35L) throw new RuleViolation("charterawardredemption release arrived too late: " + String.valueOf(upliftDate));
                return "release#" + String.valueOf(apronFee);
            }
            case "connect" -> {
                if (upliftDate > 38L) throw new RuleViolation("charterawardredemption connect arrived too late: " + String.valueOf(upliftDate));
                return "connect#" + String.valueOf(apronFee);
            }
            case "fare" -> {
                if (upliftDate > 16L) throw new RuleViolation("charterawardredemption fare arrived too late: " + String.valueOf(upliftDate));
                return "fare#" + String.valueOf(apronFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterawardredemption cannot handle " + charterawardredemptionSignal);
    }

    // CharterAwardRedemption reaction to events fly, release; returns a weight
    public static long handleCharterAwardRedemptionConnectWeight(String charterawardredemptionSignal, long palletFee, long gateDay) {
        long tailScore = 0L;
        if (charterawardredemptionSignal.equals("fly")) tailScore += 252L;
        if (charterawardredemptionSignal.equals("release")) tailScore += gateDay * 2L;
        if (palletFee > 2518L) tailScore += 27L;
        return Math.min(Math.max(tailScore, 16L), 881699L);
    }

    // CharterAwardRedemption reaction to events slot, release, ticket; late events fail
    public static String receiveCharterAwardRedemptionFareStrict(String charterawardredemptionSignal, long weatherCredit, long rampDay) {
        if (weatherCredit < 0L) throw new RuleViolation("weatherCredit must not be negative: " + String.valueOf(weatherCredit));
        switch (charterawardredemptionSignal) {
            case "slot" -> {
                if (rampDay > 29L) throw new RuleViolation("charterawardredemption slot arrived too late: " + String.valueOf(rampDay));
                return "slot#" + String.valueOf(weatherCredit);
            }
            case "release" -> {
                if (rampDay > 59L) throw new RuleViolation("charterawardredemption release arrived too late: " + String.valueOf(rampDay));
                return "release#" + String.valueOf(weatherCredit);
            }
            case "ticket" -> {
                if (rampDay > 45L) throw new RuleViolation("charterawardredemption ticket arrived too late: " + String.valueOf(rampDay));
                return "ticket#" + String.valueOf(weatherCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterawardredemption cannot handle " + charterawardredemptionSignal);
    }

    // CharterAwardRedemption reaction to events ticket, fly, radar, release, taxi; late events fail
    public static String handleCharterAwardRedemptionCabinStrictHold(String charterawardredemptionSignal, long couponCredit, long towEpoch) {
        switch (charterawardredemptionSignal) {
            case "ticket" -> {
                if (towEpoch > 4L) throw new RuleViolation("charterawardredemption ticket arrived too late: " + String.valueOf(towEpoch));
                return "ticket#" + String.valueOf(couponCredit);
            }
            case "fly" -> {
                if (towEpoch > 53L) throw new RuleViolation("charterawardredemption fly arrived too late: " + String.valueOf(towEpoch));
                return "fly#" + String.valueOf(couponCredit);
            }
            case "radar" -> {
                if (towEpoch > 10L) throw new RuleViolation("charterawardredemption radar arrived too late: " + String.valueOf(towEpoch));
                return "radar#" + String.valueOf(couponCredit);
            }
            case "release" -> {
                if (towEpoch > 17L) throw new RuleViolation("charterawardredemption release arrived too late: " + String.valueOf(towEpoch));
                return "release#" + String.valueOf(couponCredit);
            }
            case "taxi" -> {
                if (towEpoch > 7L) throw new RuleViolation("charterawardredemption taxi arrived too late: " + String.valueOf(towEpoch));
                return "taxi#" + String.valueOf(couponCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterawardredemption cannot handle " + charterawardredemptionSignal);
    }

    // CharterAwardRedemption reaction to events fly, galley, ticket, release, lounge
    public static String reactCharterAwardRedemptionCoupon(String charterawardredemptionSignal, long crewCharge) {
        if (crewCharge > 3000000L) throw new RuleViolation("crewCharge is implausibly large: " + String.valueOf(crewCharge));
        switch (charterawardredemptionSignal) {
            case "fly" -> {
                if (crewCharge > 631L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "galley" -> {
                if (crewCharge > 535L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "ticket" -> {
                if (crewCharge > 528L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            case "release" -> {
                if (crewCharge > 91L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "lounge" -> {
                if (crewCharge > 384L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAwardRedemption reaction to events block, ticket, fare, release, fly
    public static String reactCharterAwardRedemptionSector(String charterawardredemptionSignal, long bagLevy) {
        if (bagLevy > 6000000L) throw new RuleViolation("bagLevy is implausibly large: " + String.valueOf(bagLevy));
        if (bagLevy < 0L) throw new RuleViolation("bagLevy must not be negative: " + String.valueOf(bagLevy));
        switch (charterawardredemptionSignal) {
            case "block" -> {
                if (bagLevy > 44L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "ticket" -> {
                if (bagLevy > 626L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            case "fare" -> {
                if (bagLevy > 166L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "release" -> {
                if (bagLevy > 422L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "fly" -> {
                if (bagLevy > 602L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAwardRedemption reaction to events release, block, fly, crew
    public static String reactCharterAwardRedemptionSectorBelt(String charterawardredemptionSignal, long deiceCharge) {
        switch (charterawardredemptionSignal) {
            case "release" -> {
                if (deiceCharge > 755L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "block" -> {
                if (deiceCharge > 431L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "fly" -> {
                if (deiceCharge > 57L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "crew" -> {
                if (deiceCharge > 329L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
