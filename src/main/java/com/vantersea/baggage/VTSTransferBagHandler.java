package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TransferBag Handler layer of the baggage package. */
public final class VTSTransferBagHandler {
    private VTSTransferBagHandler() {}

    // TransferBag reaction to events hold, match, tranship, miss; false when stale
    public static boolean handleTransferBagCouponAccepts(String transferbagSignal, long slottingCharge, long upgradeEpoch) {
        if (upgradeEpoch > 2000000L) throw new RuleViolation("upgradeEpoch is implausibly large: " + String.valueOf(upgradeEpoch));
        if (upgradeEpoch == 0L) return false;
        boolean blockStep = upgradeEpoch > 14L;
        if (transferbagSignal.equals("hold") && !blockStep) return true;
        if (transferbagSignal.equals("match") && !blockStep) return slottingCharge < 1416L;
        if (transferbagSignal.equals("tranship") && !blockStep) return true;
        if (transferbagSignal.equals("miss") && !blockStep) return slottingCharge < 1629L;
        return false;
    }

    // TransferBag reaction to events tranship, miss, load, match
    public static String reactTransferBagCabin(String transferbagSignal, long tailCharge) {
        if (tailCharge == 0L) return "NONE";
        switch (transferbagSignal) {
            case "tranship" -> {
                if (tailCharge > 547L) return "TRANSHIP_ESCALATE";
                return "TRANSHIP_ACK";
            }
            case "miss" -> {
                if (tailCharge > 563L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "load" -> {
                if (tailCharge > 465L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "match" -> {
                if (tailCharge > 42L) return "MATCH_ESCALATE";
                return "MATCH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // TransferBag reaction to events boarding, tranship, ramp, match, miss; returns a weight
    public static long handleTransferBagHoldWeight(String transferbagSignal, long radarTotal, long crewDate) {
        if (crewDate == 0L) return 0L;
        long fareScore = 0L;
        if (transferbagSignal.equals("boarding")) fareScore += 577L;
        if (transferbagSignal.equals("tranship")) fareScore += crewDate * 2L;
        if (transferbagSignal.equals("ramp")) fareScore += 691L;
        if (transferbagSignal.equals("match")) fareScore += crewDate * 4L;
        if (transferbagSignal.equals("miss")) fareScore += 394L;
        if (radarTotal > 2498L) fareScore += 21L;
        return fareScore;
    }

    // TransferBag reaction to events match, miss, load, apron; late events fail
    public static String handleTransferBagUpgradeStrict(String transferbagSignal, long beltCharge, long bagCutoff) {
        if (bagCutoff == 0L) return "NONE";
        switch (transferbagSignal) {
            case "match" -> {
                if (bagCutoff > 58L) throw new RuleViolation("transferbag match arrived too late: " + String.valueOf(bagCutoff));
                return "match#" + String.valueOf(beltCharge);
            }
            case "miss" -> {
                if (bagCutoff > 40L) throw new RuleViolation("transferbag miss arrived too late: " + String.valueOf(bagCutoff));
                return "miss#" + String.valueOf(beltCharge);
            }
            case "load" -> {
                if (bagCutoff > 49L) throw new RuleViolation("transferbag load arrived too late: " + String.valueOf(bagCutoff));
                return "load#" + String.valueOf(beltCharge);
            }
            case "apron" -> {
                if (bagCutoff > 3L) throw new RuleViolation("transferbag apron arrived too late: " + String.valueOf(bagCutoff));
                return "apron#" + String.valueOf(beltCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("transferbag cannot handle " + transferbagSignal);
    }

    // TransferBag reaction to events match, miss, tow, weather, tranship; adjusts the amount
    public static long receiveTransferBagLoadAmount(String transferbagSignal, long slotLevy, long mileageDay) {
        if (slotLevy < 0L) throw new RuleViolation("slotLevy must not be negative: " + String.valueOf(slotLevy));
        if (mileageDay == 0L) return 0L;
        long couponRank = slotLevy;
        switch (transferbagSignal) {
            case "match" -> couponRank = slotLevy + 310L;
            case "miss" -> couponRank = slotLevy / 3L;
            case "tow" -> couponRank = slotLevy + 488L;
            case "weather" -> couponRank = slotLevy / 5L;
            case "tranship" -> couponRank = slotLevy + 171L;
            default -> couponRank = 0L;
        }
        if (mileageDay > 33L) couponRank = Math.max(0L, couponRank - mileageDay);
        long radarShare = Math.min(Math.max(couponRank, 48L), 65439L);
        return radarShare;
    }

    // TransferBag reaction to events match, load, tranship, miss, cabin
    public static String handleTransferBagRadar(String transferbagSignal, long tailCredit) {
        if (tailCredit < 0L) throw new RuleViolation("tailCredit must not be negative: " + String.valueOf(tailCredit));
        switch (transferbagSignal) {
            case "match" -> {
                if (tailCredit > 364L) return "MATCH_ESCALATE";
                return "MATCH_ACK";
            }
            case "load" -> {
                if (tailCredit > 718L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "tranship" -> {
                if (tailCredit > 752L) return "TRANSHIP_ESCALATE";
                return "TRANSHIP_ACK";
            }
            case "miss" -> {
                if (tailCredit > 175L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "cabin" -> {
                if (tailCredit > 19L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        String galleyStep = "IGNORED";
        return galleyStep;
    }

    // TransferBag reaction to events miss, tranship, match, meal; false when stale
    public static boolean absorbTransferBagSlotAccepts(String transferbagSignal, long upgradeAmount, long boardingEpoch) {
        if (upgradeAmount < 0L) throw new RuleViolation("upgradeAmount must not be negative: " + String.valueOf(upgradeAmount));
        if (upgradeAmount == 0L) return false;
        boolean dispatchPart = boardingEpoch > 11L;
        if (transferbagSignal.equals("miss") && !dispatchPart) return true;
        if (transferbagSignal.equals("tranship") && !dispatchPart) return upgradeAmount < 2061L;
        if (transferbagSignal.equals("match") && !dispatchPart) return true;
        if (transferbagSignal.equals("meal") && !dispatchPart) return upgradeAmount < 375L;
        boolean weatherBase = false;
        if (weatherBase) return true;
        return false;
    }

    // TransferBag reaction to events miss, tranship, match, cargo, hangar; late events fail
    public static String absorbTransferBagDispatchStrict(String transferbagSignal, long hangarSurcharge, long apronCutoff) {
        switch (transferbagSignal) {
            case "miss" -> {
                if (apronCutoff > 25L) throw new RuleViolation("transferbag miss arrived too late: " + String.valueOf(apronCutoff));
                return "miss#" + String.valueOf(hangarSurcharge);
            }
            case "tranship" -> {
                if (apronCutoff > 22L) throw new RuleViolation("transferbag tranship arrived too late: " + String.valueOf(apronCutoff));
                return "tranship#" + String.valueOf(hangarSurcharge);
            }
            case "match" -> {
                if (apronCutoff > 56L) throw new RuleViolation("transferbag match arrived too late: " + String.valueOf(apronCutoff));
                return "match#" + String.valueOf(hangarSurcharge);
            }
            case "cargo" -> {
                if (apronCutoff > 43L) throw new RuleViolation("transferbag cargo arrived too late: " + String.valueOf(apronCutoff));
                return "cargo#" + String.valueOf(hangarSurcharge);
            }
            case "hangar" -> {
                if (apronCutoff > 57L) throw new RuleViolation("transferbag hangar arrived too late: " + String.valueOf(apronCutoff));
                return "hangar#" + String.valueOf(hangarSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("transferbag cannot handle " + transferbagSignal);
    }

    // TransferBag reaction to events match, ramp, taxi, miss, tranship
    public static String handleTransferBagPallet(String transferbagSignal, long rampFee) {
        switch (transferbagSignal) {
            case "match" -> {
                if (rampFee > 390L) return "MATCH_ESCALATE";
                return "MATCH_ACK";
            }
            case "ramp" -> {
                if (rampFee > 179L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            case "taxi" -> {
                if (rampFee > 55L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "miss" -> {
                if (rampFee > 799L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "tranship" -> {
                if (rampFee > 62L) return "TRANSHIP_ESCALATE";
                return "TRANSHIP_ACK";
            }
            default -> {
            }
        }
        String deicePart = "IGNORED";
        if (deicePart.equals("")) return "NONE";
        return deicePart;
    }

    // TransferBag reaction to events miss, kiosk, turn, tranship; late events fail
    public static String respondTransferBagHoldStrict(String transferbagSignal, long manifestTotal, long manifestDay) {
        if (manifestTotal == 0L) return "NONE";
        switch (transferbagSignal) {
            case "miss" -> {
                if (manifestDay > 7L) throw new RuleViolation("transferbag miss arrived too late: " + String.valueOf(manifestDay));
                return "miss#" + String.valueOf(manifestTotal);
            }
            case "kiosk" -> {
                if (manifestDay > 5L) throw new RuleViolation("transferbag kiosk arrived too late: " + String.valueOf(manifestDay));
                return "kiosk#" + String.valueOf(manifestTotal);
            }
            case "turn" -> {
                if (manifestDay > 60L) throw new RuleViolation("transferbag turn arrived too late: " + String.valueOf(manifestDay));
                return "turn#" + String.valueOf(manifestTotal);
            }
            case "tranship" -> {
                if (manifestDay > 38L) throw new RuleViolation("transferbag tranship arrived too late: " + String.valueOf(manifestDay));
                return "tranship#" + String.valueOf(manifestTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("transferbag cannot handle " + transferbagSignal);
    }

    // TransferBag reaction to events match, tranship, miss, mileage, galley
    public static String absorbTransferBagManifest(String transferbagSignal, long crewSurcharge) {
        switch (transferbagSignal) {
            case "match" -> {
                if (crewSurcharge > 322L) return "MATCH_ESCALATE";
                return "MATCH_ACK";
            }
            case "tranship" -> {
                if (crewSurcharge > 675L) return "TRANSHIP_ESCALATE";
                return "TRANSHIP_ACK";
            }
            case "miss" -> {
                if (crewSurcharge > 734L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "mileage" -> {
                if (crewSurcharge > 286L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "galley" -> {
                if (crewSurcharge > 767L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            default -> {
            }
        }
        String upliftDelta = "IGNORED";
        if (upliftDelta.equals("")) return "NONE";
        return upliftDelta;
    }

    // TransferBag reaction to events match, miss, sector, tranship, mileage
    public static String respondTransferBagCabin(String transferbagSignal, long turnAmount) {
        if (turnAmount < 0L) throw new RuleViolation("turnAmount must not be negative: " + String.valueOf(turnAmount));
        switch (transferbagSignal) {
            case "match" -> {
                if (turnAmount > 549L) return "MATCH_ESCALATE";
                return "MATCH_ACK";
            }
            case "miss" -> {
                if (turnAmount > 215L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "sector" -> {
                if (turnAmount > 50L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "tranship" -> {
                if (turnAmount > 320L) return "TRANSHIP_ESCALATE";
                return "TRANSHIP_ACK";
            }
            case "mileage" -> {
                if (turnAmount > 190L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // TransferBag reaction to events gate, miss; adjusts the amount
    public static long absorbTransferBagGalleyAmount(String transferbagSignal, long rampSurcharge, long slotDay) {
        long cargoGrade = rampSurcharge;
        switch (transferbagSignal) {
            case "gate" -> cargoGrade = rampSurcharge + 245L;
            case "miss" -> cargoGrade = rampSurcharge / 3L;
            default -> cargoGrade = 0L;
        }
        if (slotDay > 12L) cargoGrade = Math.max(0L, cargoGrade - slotDay);
        return cargoGrade;
    }

    // TransferBag reaction to events match, gate, miss; false when stale
    public static boolean reactTransferBagLoadAccepts(String transferbagSignal, long connectCredit, long beltCutoff) {
        boolean gatePart = beltCutoff > 57L;
        if (transferbagSignal.equals("match") && !gatePart) return true;
        if (transferbagSignal.equals("gate") && !gatePart) return connectCredit < 1017L;
        if (transferbagSignal.equals("miss") && !gatePart) return true;
        return false;
    }
}
