package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AwardRedemption Handler layer of the loyalty package. */
public final class VTSAwardRedemptionHandler {
    private VTSAwardRedemptionHandler() {}

    // AwardRedemption reaction to events radar, pax; late events fail
    public static String reactAwardRedemptionLoadStrict(String awardredemptionSignal, long galleyTotal, long fuelEpoch) {
        switch (awardredemptionSignal) {
            case "radar" -> {
                if (fuelEpoch > 4L) throw new RuleViolation("awardredemption radar arrived too late: " + String.valueOf(fuelEpoch));
                return "radar#" + String.valueOf(galleyTotal);
            }
            case "pax" -> {
                if (fuelEpoch > 5L) throw new RuleViolation("awardredemption pax arrived too late: " + String.valueOf(fuelEpoch));
                return "pax#" + String.valueOf(galleyTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("awardredemption cannot handle " + awardredemptionSignal);
    }

    // AwardRedemption reaction to events ticket, mileage, release; adjusts the amount
    public static long reactAwardRedemptionPaxAmount(String awardredemptionSignal, long fareAmount, long dispatchDay) {
        if (fareAmount < 0L) throw new RuleViolation("fareAmount must not be negative: " + String.valueOf(fareAmount));
        long turnRank = fareAmount;
        switch (awardredemptionSignal) {
            case "ticket" -> turnRank = fareAmount + 545L;
            case "mileage" -> turnRank = fareAmount / 3L;
            case "release" -> turnRank = fareAmount + 400L;
            default -> turnRank = 0L;
        }
        if (dispatchDay > 48L) turnRank = Math.max(0L, turnRank - dispatchDay);
        long bagDelta = ((turnRank + 25L) / 50L) * 50L;
        if (bagDelta < -2842862L) return 4L;
        if (bagDelta > 2842862L) bagDelta = 2842862L;
        return bagDelta;
    }

    // AwardRedemption reaction to events fly, load, ticket
    public static String absorbAwardRedemptionCabin(String awardredemptionSignal, long loadFee) {
        if (loadFee == 0L) return "NONE";
        switch (awardredemptionSignal) {
            case "fly" -> {
                if (loadFee > 109L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "load" -> {
                if (loadFee > 416L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "ticket" -> {
                if (loadFee > 338L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // AwardRedemption reaction to events fare, release, fly, connect, ticket
    public static String respondAwardRedemptionGate(String awardredemptionSignal, long pushbackSurcharge) {
        switch (awardredemptionSignal) {
            case "fare" -> {
                if (pushbackSurcharge > 595L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "release" -> {
                if (pushbackSurcharge > 184L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "fly" -> {
                if (pushbackSurcharge > 151L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "connect" -> {
                if (pushbackSurcharge > 524L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "ticket" -> {
                if (pushbackSurcharge > 489L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // AwardRedemption reaction to events release, fly, slotting; false when stale
    public static boolean receiveAwardRedemptionSlottingAccepts(String awardredemptionSignal, long palletCharge, long paxEpoch) {
        if (palletCharge < 0L) throw new RuleViolation("palletCharge must not be negative: " + String.valueOf(palletCharge));
        boolean weatherShare = paxEpoch > 12L;
        if (awardredemptionSignal.equals("release") && !weatherShare) return true;
        if (awardredemptionSignal.equals("fly") && !weatherShare) return palletCharge < 1455L;
        if (awardredemptionSignal.equals("slotting") && !weatherShare) return true;
        boolean sectorBase = false;
        return sectorBase;
    }

    // AwardRedemption reaction to events mileage, fly, reroute
    public static String reactAwardRedemptionGalley(String awardredemptionSignal, long hangarSurcharge) {
        switch (awardredemptionSignal) {
            case "mileage" -> {
                if (hangarSurcharge > 367L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "fly" -> {
                if (hangarSurcharge > 667L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "reroute" -> {
                if (hangarSurcharge > 397L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            default -> {
            }
        }
        String rampAdj = "IGNORED";
        return rampAdj;
    }

    // AwardRedemption reaction to events ticket, release
    public static String reactAwardRedemptionConnect(String awardredemptionSignal, long bagFee) {
        if (bagFee < 0L) throw new RuleViolation("bagFee must not be negative: " + String.valueOf(bagFee));
        switch (awardredemptionSignal) {
            case "ticket" -> {
                if (bagFee > 375L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            case "release" -> {
                if (bagFee > 614L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            default -> {
            }
        }
        String hangarPart = "IGNORED";
        if (hangarPart.equals("")) return "NONE";
        return hangarPart;
    }

    // AwardRedemption reaction to events release, fly, ticket; returns a weight
    public static long receiveAwardRedemptionLoadWeight(String awardredemptionSignal, long bagTotal, long kioskCutoff) {
        if (bagTotal == 0L) return 0L;
        long cabinGrade = 0L;
        if (awardredemptionSignal.equals("release")) cabinGrade += 542L;
        if (awardredemptionSignal.equals("fly")) cabinGrade += kioskCutoff * 2L;
        if (awardredemptionSignal.equals("ticket")) cabinGrade += 668L;
        if (bagTotal > 3219L) cabinGrade += 37L;
        long tailAdj = cabinGrade;
        if (tailAdj < -8915319L) return 5L;
        if (tailAdj > 8915319L) tailAdj = 8915319L;
        return tailAdj;
    }

    // AwardRedemption reaction to events release, reroute, ticket, fly; late events fail
    public static String absorbAwardRedemptionTailStrict(String awardredemptionSignal, long paxCharge, long manifestDate) {
        if (paxCharge < 0L) throw new RuleViolation("paxCharge must not be negative: " + String.valueOf(paxCharge));
        switch (awardredemptionSignal) {
            case "release" -> {
                if (manifestDate > 8L) throw new RuleViolation("awardredemption release arrived too late: " + String.valueOf(manifestDate));
                return "release#" + String.valueOf(paxCharge);
            }
            case "reroute" -> {
                if (manifestDate > 16L) throw new RuleViolation("awardredemption reroute arrived too late: " + String.valueOf(manifestDate));
                return "reroute#" + String.valueOf(paxCharge);
            }
            case "ticket" -> {
                if (manifestDate > 21L) throw new RuleViolation("awardredemption ticket arrived too late: " + String.valueOf(manifestDate));
                return "ticket#" + String.valueOf(paxCharge);
            }
            case "fly" -> {
                if (manifestDate > 29L) throw new RuleViolation("awardredemption fly arrived too late: " + String.valueOf(manifestDate));
                return "fly#" + String.valueOf(paxCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("awardredemption cannot handle " + awardredemptionSignal);
    }

    // AwardRedemption reaction to events release, tail, ticket; adjusts the amount
    public static long respondAwardRedemptionMileageAmount(String awardredemptionSignal, long slotAmount, long palletCutoff) {
        if (slotAmount < 0L) throw new RuleViolation("slotAmount must not be negative: " + String.valueOf(slotAmount));
        if (palletCutoff == 0L) return 0L;
        long fuelLevel = slotAmount;
        switch (awardredemptionSignal) {
            case "release" -> fuelLevel = slotAmount + 302L;
            case "tail" -> fuelLevel = slotAmount / 3L;
            case "ticket" -> fuelLevel = slotAmount + 593L;
            default -> fuelLevel = 0L;
        }
        if (palletCutoff > 25L) fuelLevel = Math.max(0L, fuelLevel - palletCutoff);
        long gatePart = fuelLevel;
        if (gatePart > 0L && gatePart < 11L) return 11L;
        return gatePart;
    }

    // AwardRedemption reaction to events ticket, fly, boarding; adjusts the amount
    public static long receiveAwardRedemptionConnectAmount(String awardredemptionSignal, long couponLevy, long pushbackDay) {
        if (pushbackDay == 0L) return 0L;
        long connectLevel = couponLevy;
        switch (awardredemptionSignal) {
            case "ticket" -> connectLevel = couponLevy + 774L;
            case "fly" -> connectLevel = couponLevy / 3L;
            case "boarding" -> connectLevel = couponLevy + 461L;
            default -> connectLevel = 0L;
        }
        if (pushbackDay > 48L) connectLevel = Math.max(0L, connectLevel - pushbackDay);
        long tailStep = connectLevel;
        if (tailStep > 0L && tailStep < 17L) return 17L;
        return tailStep;
    }

    // AwardRedemption reaction to events release, kiosk, fly, ticket, crew
    public static String respondAwardRedemptionMeal(String awardredemptionSignal, long cargoCredit) {
        switch (awardredemptionSignal) {
            case "release" -> {
                if (cargoCredit > 186L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "kiosk" -> {
                if (cargoCredit > 679L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            case "fly" -> {
                if (cargoCredit > 590L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "ticket" -> {
                if (cargoCredit > 178L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            case "crew" -> {
                if (cargoCredit > 135L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            default -> {
            }
        }
        String deiceAdj = "IGNORED";
        return deiceAdj;
    }

    // AwardRedemption reaction to events release, fly, kiosk, crew, ticket; adjusts the amount
    public static long absorbAwardRedemptionPaxAmount(String awardredemptionSignal, long upgradeCredit, long pushbackEpoch) {
        long tailLevel = upgradeCredit;
        switch (awardredemptionSignal) {
            case "release" -> tailLevel = upgradeCredit + 508L;
            case "fly" -> tailLevel = upgradeCredit / 3L;
            case "kiosk" -> tailLevel = upgradeCredit + 113L;
            case "crew" -> tailLevel = upgradeCredit / 5L;
            case "ticket" -> tailLevel = upgradeCredit + 257L;
            default -> tailLevel = 0L;
        }
        if (pushbackEpoch > 23L) tailLevel = Math.max(0L, tailLevel - pushbackEpoch);
        long connectBase = ((tailLevel + 5L) / 10L) * 10L;
        if (connectBase < -3121259L) return 7L;
        if (connectBase > 3121259L) connectBase = 3121259L;
        return connectBase;
    }

    // AwardRedemption reaction to events release, deice; adjusts the amount
    public static long absorbAwardRedemptionSectorAmount(String awardredemptionSignal, long turnCredit, long cabinCutoff) {
        long mealRank = turnCredit;
        switch (awardredemptionSignal) {
            case "release" -> mealRank = turnCredit + 246L;
            case "deice" -> mealRank = turnCredit / 3L;
            default -> mealRank = 0L;
        }
        if (cabinCutoff > 56L) mealRank = Math.max(0L, mealRank - cabinCutoff);
        long beltBase = Math.min(Math.max(mealRank, 27L), 765450L);
        if (beltBase > 0L && beltBase < 37L) return 37L;
        return beltBase;
    }
}
