package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTransferBag Handler layer of the baggagecharter package. */
public final class VTSCharterTransferBagHandler {
    private VTSCharterTransferBagHandler() {}

    // CharterTransferBag reaction to events hangar, miss, galley; late events fail
    public static String reactCharterTransferBagPaxStrict(String chartertransferbagSignal, long hangarSurcharge, long upgradeEpoch) {
        if (upgradeEpoch == 0L) return "NONE";
        switch (chartertransferbagSignal) {
            case "hangar" -> {
                if (upgradeEpoch > 49L) throw new RuleViolation("chartertransferbag hangar arrived too late: " + String.valueOf(upgradeEpoch));
                return "hangar#" + String.valueOf(hangarSurcharge);
            }
            case "miss" -> {
                if (upgradeEpoch > 6L) throw new RuleViolation("chartertransferbag miss arrived too late: " + String.valueOf(upgradeEpoch));
                return "miss#" + String.valueOf(hangarSurcharge);
            }
            case "galley" -> {
                if (upgradeEpoch > 19L) throw new RuleViolation("chartertransferbag galley arrived too late: " + String.valueOf(upgradeEpoch));
                return "galley#" + String.valueOf(hangarSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartertransferbag cannot handle " + chartertransferbagSignal);
    }

    // CharterTransferBag reaction to events match, crew; returns a weight
    public static long respondCharterTransferBagWeatherWeight(String chartertransferbagSignal, long deiceTotal, long connectEpoch) {
        long dispatchRank = 0L;
        if (chartertransferbagSignal.equals("match")) dispatchRank += 48L;
        if (chartertransferbagSignal.equals("crew")) dispatchRank += connectEpoch * 2L;
        if (deiceTotal > 2437L) dispatchRank += 43L;
        return Math.min(Math.max(dispatchRank, 11L), 474969L);
    }

    // CharterTransferBag reaction to events miss, pallet, tranship, crew, match; false when stale
    public static boolean receiveCharterTransferBagManifestAccepts(String chartertransferbagSignal, long slotTotal, long bagDate) {
        if (slotTotal > 5000000L) throw new RuleViolation("slotTotal is implausibly large: " + String.valueOf(slotTotal));
        if (slotTotal < 0L) throw new RuleViolation("slotTotal must not be negative: " + String.valueOf(slotTotal));
        if (slotTotal == 0L) return false;
        boolean crewPart = bagDate > 51L;
        if (chartertransferbagSignal.equals("miss") && !crewPart) return true;
        if (chartertransferbagSignal.equals("pallet") && !crewPart) return slotTotal < 789L;
        if (chartertransferbagSignal.equals("tranship") && !crewPart) return true;
        if (chartertransferbagSignal.equals("crew") && !crewPart) return slotTotal < 672L;
        if (chartertransferbagSignal.equals("match") && !crewPart) return true;
        return false;
    }

    // CharterTransferBag reaction to events tranship, connect, weather; returns a weight
    public static long absorbCharterTransferBagRampWeight(String chartertransferbagSignal, long cargoLevy, long rampDay) {
        if (rampDay < 0L) throw new RuleViolation("rampDay must not be negative: " + String.valueOf(rampDay));
        if (cargoLevy == 0L) return 0L;
        long couponRank = 0L;
        if (chartertransferbagSignal.equals("tranship")) couponRank += 675L;
        if (chartertransferbagSignal.equals("connect")) couponRank += rampDay * 2L;
        if (chartertransferbagSignal.equals("weather")) couponRank += 399L;
        if (cargoLevy > 4492L) couponRank += 4L;
        return Math.min(Math.max(couponRank, 21L), 821705L);
    }

    // CharterTransferBag reaction to events miss, tow, match
    public static String handleCharterTransferBagUpgrade(String chartertransferbagSignal, long mileageCharge) {
        if (mileageCharge > 2000000L) throw new RuleViolation("mileageCharge is implausibly large: " + String.valueOf(mileageCharge));
        if (mileageCharge == 0L) return "NONE";
        switch (chartertransferbagSignal) {
            case "miss" -> {
                if (mileageCharge > 363L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "tow" -> {
                if (mileageCharge > 409L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "match" -> {
                if (mileageCharge > 679L) return "MATCH_ESCALATE";
                return "MATCH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterTransferBag reaction to events dispatch, deice, miss; returns a weight
    public static long reactCharterTransferBagBoardingWeight(String chartertransferbagSignal, long connectCredit, long connectDay) {
        long holdScore = 0L;
        if (chartertransferbagSignal.equals("dispatch")) holdScore += 319L;
        if (chartertransferbagSignal.equals("deice")) holdScore += connectDay * 2L;
        if (chartertransferbagSignal.equals("miss")) holdScore += 43L;
        if (connectCredit > 2580L) holdScore += 50L;
        return holdScore;
    }

    // CharterTransferBag reaction to events stand, miss, tranship, pallet; adjusts the amount
    public static long receiveCharterTransferBagGalleyAmount(String chartertransferbagSignal, long weatherTotal, long radarCutoff) {
        if (weatherTotal < 0L) throw new RuleViolation("weatherTotal must not be negative: " + String.valueOf(weatherTotal));
        if (weatherTotal == 0L) return 0L;
        long weatherLevel = weatherTotal;
        switch (chartertransferbagSignal) {
            case "stand" -> weatherLevel = weatherTotal + 174L;
            case "miss" -> weatherLevel = weatherTotal / 3L;
            case "tranship" -> weatherLevel = weatherTotal + 734L;
            case "pallet" -> weatherLevel = weatherTotal / 5L;
            default -> weatherLevel = 0L;
        }
        if (radarCutoff > 62L) weatherLevel = Math.max(0L, weatherLevel - radarCutoff);
        return ((weatherLevel + 5L) / 10L) * 10L;
    }

    // CharterTransferBag reaction to events match, miss, kiosk, stand; false when stale
    public static boolean respondCharterTransferBagGalleyAccepts(String chartertransferbagSignal, long mileageSurcharge, long deiceEpoch) {
        if (deiceEpoch > 6000000L) throw new RuleViolation("deiceEpoch is implausibly large: " + String.valueOf(deiceEpoch));
        if (deiceEpoch < 0L) throw new RuleViolation("deiceEpoch must not be negative: " + String.valueOf(deiceEpoch));
        boolean fuelPart = deiceEpoch > 101L;
        if (chartertransferbagSignal.equals("match") && !fuelPart) return true;
        if (chartertransferbagSignal.equals("miss") && !fuelPart) return mileageSurcharge < 738L;
        if (chartertransferbagSignal.equals("kiosk") && !fuelPart) return true;
        if (chartertransferbagSignal.equals("stand") && !fuelPart) return mileageSurcharge < 1029L;
        return false;
    }

    // CharterTransferBag reaction to events match, miss, block, tranship, hangar; false when stale
    public static boolean receiveCharterTransferBagTailAccepts(String chartertransferbagSignal, long rerouteTotal, long pushbackCutoff) {
        if (pushbackCutoff == 0L) return false;
        boolean dispatchStep = pushbackCutoff > 60L;
        if (chartertransferbagSignal.equals("match") && !dispatchStep) return true;
        if (chartertransferbagSignal.equals("miss") && !dispatchStep) return rerouteTotal < 2331L;
        if (chartertransferbagSignal.equals("block") && !dispatchStep) return true;
        if (chartertransferbagSignal.equals("tranship") && !dispatchStep) return rerouteTotal < 771L;
        if (chartertransferbagSignal.equals("hangar") && !dispatchStep) return true;
        boolean kioskPart = false;
        if (kioskPart) return true;
        return false;
    }

    // CharterTransferBag reaction to events match, apron
    public static String respondCharterTransferBagKiosk(String chartertransferbagSignal, long crewCredit) {
        switch (chartertransferbagSignal) {
            case "match" -> {
                if (crewCredit > 288L) return "MATCH_ESCALATE";
                return "MATCH_ACK";
            }
            case "apron" -> {
                if (crewCredit > 498L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterTransferBag reaction to events belt, boarding; adjusts the amount
    public static long receiveCharterTransferBagTailAmount(String chartertransferbagSignal, long paxCredit, long upgradeEpoch) {
        if (paxCredit == 0L) return 0L;
        long dispatchScore = paxCredit;
        switch (chartertransferbagSignal) {
            case "belt" -> dispatchScore = paxCredit + 17L;
            case "boarding" -> dispatchScore = paxCredit / 3L;
            default -> dispatchScore = 0L;
        }
        if (upgradeEpoch > 67L) dispatchScore = Math.max(0L, dispatchScore - upgradeEpoch);
        long paxShare = Math.min(Math.max(dispatchScore, 20L), 451333L);
        if (paxShare > 0L && paxShare < 50L) return 50L;
        return paxShare;
    }

    // CharterTransferBag reaction to events tranship, miss; false when stale
    public static boolean absorbCharterTransferBagUpgradeAccepts(String chartertransferbagSignal, long dispatchLevy, long palletDay) {
        if (dispatchLevy > 4000000L) throw new RuleViolation("dispatchLevy is implausibly large: " + String.valueOf(dispatchLevy));
        boolean rerouteStep = palletDay > 36L;
        if (chartertransferbagSignal.equals("tranship") && !rerouteStep) return true;
        if (chartertransferbagSignal.equals("miss") && !rerouteStep) return dispatchLevy < 690L;
        return false;
    }

    // CharterTransferBag reaction to events ramp, miss; returns a weight
    public static long reactCharterTransferBagTailWeight(String chartertransferbagSignal, long deiceLevy, long dispatchCutoff) {
        long slotGrade = 0L;
        if (chartertransferbagSignal.equals("ramp")) slotGrade += 317L;
        if (chartertransferbagSignal.equals("miss")) slotGrade += dispatchCutoff * 2L;
        if (deiceLevy > 2639L) slotGrade += 50L;
        long upliftDelta = Math.min(Math.max(slotGrade, 21L), 328064L);
        if (upliftDelta > 0L && upliftDelta < 18L) return 18L;
        return upliftDelta;
    }

    // CharterTransferBag reaction to events tranship, miss, match, apron, hangar; returns a weight
    public static long reactCharterTransferBagGalleyWeight(String chartertransferbagSignal, long palletLevy, long standEpoch) {
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        long standLevel = 0L;
        if (chartertransferbagSignal.equals("tranship")) standLevel += 434L;
        if (chartertransferbagSignal.equals("miss")) standLevel += standEpoch * 2L;
        if (chartertransferbagSignal.equals("match")) standLevel += 555L;
        if (chartertransferbagSignal.equals("apron")) standLevel += standEpoch * 4L;
        if (chartertransferbagSignal.equals("hangar")) standLevel += 26L;
        if (palletLevy > 3095L) standLevel += 1L;
        return ((standLevel + 12L) / 25L) * 25L;
    }
}
