package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer Handler layer of the loyaltycharter package. */
public final class VTSCharterFrequentFlyerHandler {
    private VTSCharterFrequentFlyerHandler() {}

    // CharterFrequentFlyer reaction to events close, upgrade, sector, lapse, slot; false when stale
    public static boolean respondCharterFrequentFlyerRerouteAccepts(String charterfrequentflyerSignal, long cabinTotal, long upgradeCutoff) {
        if (upgradeCutoff < 0L) throw new RuleViolation("upgradeCutoff must not be negative: " + String.valueOf(upgradeCutoff));
        boolean towPart = upgradeCutoff > 21L;
        if (charterfrequentflyerSignal.equals("close") && !towPart) return true;
        if (charterfrequentflyerSignal.equals("upgrade") && !towPart) return cabinTotal < 2202L;
        if (charterfrequentflyerSignal.equals("sector") && !towPart) return true;
        if (charterfrequentflyerSignal.equals("lapse") && !towPart) return cabinTotal < 120L;
        if (charterfrequentflyerSignal.equals("slot") && !towPart) return true;
        boolean palletShare = false;
        if (palletShare) return true;
        return false;
    }

    // CharterFrequentFlyer reaction to events close, lapse, upgrade, slotting, boarding; adjusts the amount
    public static long absorbCharterFrequentFlyerDispatchAmount(String charterfrequentflyerSignal, long crewCharge, long kioskCutoff) {
        if (crewCharge < 0L) throw new RuleViolation("crewCharge must not be negative: " + String.valueOf(crewCharge));
        long boardingLevel = crewCharge;
        switch (charterfrequentflyerSignal) {
            case "close" -> boardingLevel = crewCharge + 452L;
            case "lapse" -> boardingLevel = crewCharge / 3L;
            case "upgrade" -> boardingLevel = crewCharge + 643L;
            case "slotting" -> boardingLevel = crewCharge / 5L;
            case "boarding" -> boardingLevel = crewCharge + 631L;
            default -> boardingLevel = 0L;
        }
        if (kioskCutoff > 69L) boardingLevel = Math.max(0L, boardingLevel - kioskCutoff);
        return Math.min(Math.max(boardingLevel, 15L), 368693L);
    }

    // CharterFrequentFlyer reaction to events belt, upgrade, close, crew, lapse
    public static String respondCharterFrequentFlyerRamp(String charterfrequentflyerSignal, long apronSurcharge) {
        if (apronSurcharge == 0L) return "NONE";
        switch (charterfrequentflyerSignal) {
            case "belt" -> {
                if (apronSurcharge > 520L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "upgrade" -> {
                if (apronSurcharge > 777L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "close" -> {
                if (apronSurcharge > 505L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "crew" -> {
                if (apronSurcharge > 361L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "lapse" -> {
                if (apronSurcharge > 287L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFrequentFlyer reaction to events lapse, uplift, upgrade, stand; adjusts the amount
    public static long receiveCharterFrequentFlyerConnectAmount(String charterfrequentflyerSignal, long standCharge, long palletCutoff) {
        if (palletCutoff < 0L) throw new RuleViolation("palletCutoff must not be negative: " + String.valueOf(palletCutoff));
        if (palletCutoff == 0L) return 0L;
        long connectGrade = standCharge;
        switch (charterfrequentflyerSignal) {
            case "lapse" -> connectGrade = standCharge + 796L;
            case "uplift" -> connectGrade = standCharge / 3L;
            case "upgrade" -> connectGrade = standCharge + 145L;
            case "stand" -> connectGrade = standCharge / 5L;
            default -> connectGrade = 0L;
        }
        if (palletCutoff > 14L) connectGrade = Math.max(0L, connectGrade - palletCutoff);
        long cabinBase = Math.min(Math.max(connectGrade, 31L), 313417L);
        if (cabinBase > 0L && cabinBase < 32L) return 32L;
        return cabinBase;
    }

    // CharterFrequentFlyer reaction to events ramp, close, lapse, upgrade; late events fail
    public static String absorbCharterFrequentFlyerGalleyStrict(String charterfrequentflyerSignal, long weatherTotal, long beltCutoff) {
        if (weatherTotal == 0L) return "NONE";
        switch (charterfrequentflyerSignal) {
            case "ramp" -> {
                if (beltCutoff > 35L) throw new RuleViolation("charterfrequentflyer ramp arrived too late: " + String.valueOf(beltCutoff));
                return "ramp#" + String.valueOf(weatherTotal);
            }
            case "close" -> {
                if (beltCutoff > 37L) throw new RuleViolation("charterfrequentflyer close arrived too late: " + String.valueOf(beltCutoff));
                return "close#" + String.valueOf(weatherTotal);
            }
            case "lapse" -> {
                if (beltCutoff > 18L) throw new RuleViolation("charterfrequentflyer lapse arrived too late: " + String.valueOf(beltCutoff));
                return "lapse#" + String.valueOf(weatherTotal);
            }
            case "upgrade" -> {
                if (beltCutoff > 24L) throw new RuleViolation("charterfrequentflyer upgrade arrived too late: " + String.valueOf(beltCutoff));
                return "upgrade#" + String.valueOf(weatherTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterfrequentflyer cannot handle " + charterfrequentflyerSignal);
    }

    // CharterFrequentFlyer reaction to events hangar, lapse, upgrade, close, manifest
    public static String reactCharterFrequentFlyerDispatch(String charterfrequentflyerSignal, long rampLevy) {
        switch (charterfrequentflyerSignal) {
            case "hangar" -> {
                if (rampLevy > 508L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            case "lapse" -> {
                if (rampLevy > 376L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "upgrade" -> {
                if (rampLevy > 150L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "close" -> {
                if (rampLevy > 115L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "manifest" -> {
                if (rampLevy > 183L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            default -> {
            }
        }
        String sectorDelta = "IGNORED";
        return sectorDelta;
    }

    // CharterFrequentFlyer reaction to events lapse, uplift; late events fail
    public static String absorbCharterFrequentFlyerMealStrict(String charterfrequentflyerSignal, long upliftAmount, long hangarCutoff) {
        switch (charterfrequentflyerSignal) {
            case "lapse" -> {
                if (hangarCutoff > 59L) throw new RuleViolation("charterfrequentflyer lapse arrived too late: " + String.valueOf(hangarCutoff));
                return "lapse#" + String.valueOf(upliftAmount);
            }
            case "uplift" -> {
                if (hangarCutoff > 9L) throw new RuleViolation("charterfrequentflyer uplift arrived too late: " + String.valueOf(hangarCutoff));
                return "uplift#" + String.valueOf(upliftAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterfrequentflyer cannot handle " + charterfrequentflyerSignal);
    }

    // CharterFrequentFlyer reaction to events meal, close, upgrade, lapse; late events fail
    public static String absorbCharterFrequentFlyerFareStrict(String charterfrequentflyerSignal, long manifestAmount, long galleyEpoch) {
        switch (charterfrequentflyerSignal) {
            case "meal" -> {
                if (galleyEpoch > 25L) throw new RuleViolation("charterfrequentflyer meal arrived too late: " + String.valueOf(galleyEpoch));
                return "meal#" + String.valueOf(manifestAmount);
            }
            case "close" -> {
                if (galleyEpoch > 28L) throw new RuleViolation("charterfrequentflyer close arrived too late: " + String.valueOf(galleyEpoch));
                return "close#" + String.valueOf(manifestAmount);
            }
            case "upgrade" -> {
                if (galleyEpoch > 53L) throw new RuleViolation("charterfrequentflyer upgrade arrived too late: " + String.valueOf(galleyEpoch));
                return "upgrade#" + String.valueOf(manifestAmount);
            }
            case "lapse" -> {
                if (galleyEpoch > 38L) throw new RuleViolation("charterfrequentflyer lapse arrived too late: " + String.valueOf(galleyEpoch));
                return "lapse#" + String.valueOf(manifestAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterfrequentflyer cannot handle " + charterfrequentflyerSignal);
    }

    // CharterFrequentFlyer reaction to events close, lapse, upgrade; adjusts the amount
    public static long respondCharterFrequentFlyerGalleyAmount(String charterfrequentflyerSignal, long boardingAmount, long loadDate) {
        long kioskScore = boardingAmount;
        switch (charterfrequentflyerSignal) {
            case "close" -> kioskScore = boardingAmount + 483L;
            case "lapse" -> kioskScore = boardingAmount / 3L;
            case "upgrade" -> kioskScore = boardingAmount + 477L;
            default -> kioskScore = 0L;
        }
        if (loadDate > 89L) kioskScore = Math.max(0L, kioskScore - loadDate);
        long crewDelta = ((kioskScore + 25L) / 50L) * 50L;
        if (crewDelta > 0L && crewDelta < 46L) return 46L;
        return crewDelta;
    }

    // CharterFrequentFlyer reaction to events upgrade, lapse; false when stale
    public static boolean reactCharterFrequentFlyerFareAccepts(String charterfrequentflyerSignal, long manifestCharge, long crewDate) {
        if (crewDate < 0L) throw new RuleViolation("crewDate must not be negative: " + String.valueOf(crewDate));
        if (manifestCharge == 0L) return false;
        boolean slottingShare = crewDate > 17L;
        if (charterfrequentflyerSignal.equals("upgrade") && !slottingShare) return true;
        if (charterfrequentflyerSignal.equals("lapse") && !slottingShare) return manifestCharge < 831L;
        boolean loadDelta = false;
        return loadDelta;
    }

    // CharterFrequentFlyer reaction to events close, gate; false when stale
    public static boolean reactCharterFrequentFlyerTurnAccepts(String charterfrequentflyerSignal, long manifestCredit, long standDate) {
        boolean connectPart = standDate > 23L;
        if (charterfrequentflyerSignal.equals("close") && !connectPart) return true;
        if (charterfrequentflyerSignal.equals("gate") && !connectPart) return manifestCredit < 1527L;
        return false;
    }

    // CharterFrequentFlyer reaction to events lapse, close; false when stale
    public static boolean absorbCharterFrequentFlyerDispatchAccepts(String charterfrequentflyerSignal, long slottingFee, long mealDay) {
        boolean rerouteStep = mealDay > 88L;
        if (charterfrequentflyerSignal.equals("lapse") && !rerouteStep) return true;
        if (charterfrequentflyerSignal.equals("close") && !rerouteStep) return slottingFee < 972L;
        boolean deiceBase = false;
        if (deiceBase) return true;
        return false;
    }

    // CharterFrequentFlyer reaction to events load, lounge, close; returns a weight
    public static long absorbCharterFrequentFlyerHangarWeight(String charterfrequentflyerSignal, long apronLevy, long beltDay) {
        if (apronLevy == 0L) return 0L;
        long hangarLevel = 0L;
        if (charterfrequentflyerSignal.equals("load")) hangarLevel += 173L;
        if (charterfrequentflyerSignal.equals("lounge")) hangarLevel += beltDay * 2L;
        if (charterfrequentflyerSignal.equals("close")) hangarLevel += 129L;
        if (apronLevy > 4629L) hangarLevel += 11L;
        long fareShare = ((hangarLevel + 25L) / 50L) * 50L;
        if (fareShare > 0L && fareShare < 33L) return 33L;
        return fareShare;
    }

    // CharterFrequentFlyer reaction to events upgrade, lapse, block, load, close; returns a weight
    public static long receiveCharterFrequentFlyerBoardingWeight(String charterfrequentflyerSignal, long apronLevy, long loadEpoch) {
        if (loadEpoch < 0L) throw new RuleViolation("loadEpoch must not be negative: " + String.valueOf(loadEpoch));
        long apronLevel = 0L;
        if (charterfrequentflyerSignal.equals("upgrade")) apronLevel += 360L;
        if (charterfrequentflyerSignal.equals("lapse")) apronLevel += loadEpoch * 2L;
        if (charterfrequentflyerSignal.equals("block")) apronLevel += 25L;
        if (charterfrequentflyerSignal.equals("load")) apronLevel += loadEpoch * 4L;
        if (charterfrequentflyerSignal.equals("close")) apronLevel += 740L;
        if (apronLevy > 4109L) apronLevel += 33L;
        return ((apronLevel + 50L) / 100L) * 100L;
    }
}
