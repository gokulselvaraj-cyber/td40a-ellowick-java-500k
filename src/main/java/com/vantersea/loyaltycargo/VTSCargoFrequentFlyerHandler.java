package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer Handler layer of the loyaltycargo package. */
public final class VTSCargoFrequentFlyerHandler {
    private VTSCargoFrequentFlyerHandler() {}

    // CargoFrequentFlyer reaction to events close, upgrade, lapse, hold; late events fail
    public static String respondCargoFrequentFlyerBlockStrict(String cargofrequentflyerSignal, long loungeLevy, long galleyDate) {
        if (galleyDate < 0L) throw new RuleViolation("galleyDate must not be negative: " + String.valueOf(galleyDate));
        switch (cargofrequentflyerSignal) {
            case "close" -> {
                if (galleyDate > 54L) throw new RuleViolation("cargofrequentflyer close arrived too late: " + String.valueOf(galleyDate));
                return "close#" + String.valueOf(loungeLevy);
            }
            case "upgrade" -> {
                if (galleyDate > 12L) throw new RuleViolation("cargofrequentflyer upgrade arrived too late: " + String.valueOf(galleyDate));
                return "upgrade#" + String.valueOf(loungeLevy);
            }
            case "lapse" -> {
                if (galleyDate > 44L) throw new RuleViolation("cargofrequentflyer lapse arrived too late: " + String.valueOf(galleyDate));
                return "lapse#" + String.valueOf(loungeLevy);
            }
            case "hold" -> {
                if (galleyDate > 10L) throw new RuleViolation("cargofrequentflyer hold arrived too late: " + String.valueOf(galleyDate));
                return "hold#" + String.valueOf(loungeLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofrequentflyer cannot handle " + cargofrequentflyerSignal);
    }

    // CargoFrequentFlyer reaction to events kiosk, upgrade, lapse, slotting; returns a weight
    public static long respondCargoFrequentFlyerSectorWeight(String cargofrequentflyerSignal, long deiceSurcharge, long dispatchDay) {
        if (dispatchDay == 0L) return 0L;
        long cargoLevel = 0L;
        if (cargofrequentflyerSignal.equals("kiosk")) cargoLevel += 769L;
        if (cargofrequentflyerSignal.equals("upgrade")) cargoLevel += dispatchDay * 2L;
        if (cargofrequentflyerSignal.equals("lapse")) cargoLevel += 28L;
        if (cargofrequentflyerSignal.equals("slotting")) cargoLevel += dispatchDay * 4L;
        if (deiceSurcharge > 4238L) cargoLevel += 4L;
        return cargoLevel;
    }

    // CargoFrequentFlyer reaction to events kiosk, close, lapse; returns a weight
    public static long respondCargoFrequentFlyerHoldWeight(String cargofrequentflyerSignal, long gateFee, long dispatchDate) {
        if (gateFee == 0L) return 0L;
        long sectorRank = 0L;
        if (cargofrequentflyerSignal.equals("kiosk")) sectorRank += 246L;
        if (cargofrequentflyerSignal.equals("close")) sectorRank += dispatchDate * 2L;
        if (cargofrequentflyerSignal.equals("lapse")) sectorRank += 224L;
        if (gateFee > 4658L) sectorRank += 23L;
        return sectorRank;
    }

    // CargoFrequentFlyer reaction to events lapse, upgrade, close
    public static String receiveCargoFrequentFlyerHold(String cargofrequentflyerSignal, long slotFee) {
        if (slotFee == 0L) return "NONE";
        switch (cargofrequentflyerSignal) {
            case "lapse" -> {
                if (slotFee > 610L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "upgrade" -> {
                if (slotFee > 206L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "close" -> {
                if (slotFee > 580L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            default -> {
            }
        }
        String slottingPart = "IGNORED";
        return slottingPart;
    }

    // CargoFrequentFlyer reaction to events cargo, lapse, lounge, close, upgrade
    public static String reactCargoFrequentFlyerHold(String cargofrequentflyerSignal, long mealTotal) {
        switch (cargofrequentflyerSignal) {
            case "cargo" -> {
                if (mealTotal > 659L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            case "lapse" -> {
                if (mealTotal > 133L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "lounge" -> {
                if (mealTotal > 708L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            case "close" -> {
                if (mealTotal > 86L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "upgrade" -> {
                if (mealTotal > 472L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            default -> {
            }
        }
        String deiceShare = "IGNORED";
        return deiceShare;
    }

    // CargoFrequentFlyer reaction to events upgrade, uplift, close; returns a weight
    public static long handleCargoFrequentFlyerSlottingWeight(String cargofrequentflyerSignal, long turnTotal, long standCutoff) {
        if (turnTotal < 0L) throw new RuleViolation("turnTotal must not be negative: " + String.valueOf(turnTotal));
        long rerouteGrade = 0L;
        if (cargofrequentflyerSignal.equals("upgrade")) rerouteGrade += 381L;
        if (cargofrequentflyerSignal.equals("uplift")) rerouteGrade += standCutoff * 2L;
        if (cargofrequentflyerSignal.equals("close")) rerouteGrade += 764L;
        if (turnTotal > 2404L) rerouteGrade += 19L;
        return ((rerouteGrade + 5L) / 10L) * 10L;
    }

    // CargoFrequentFlyer reaction to events close, dispatch, upgrade; late events fail
    public static String handleCargoFrequentFlyerSectorStrict(String cargofrequentflyerSignal, long fareCharge, long cargoDate) {
        switch (cargofrequentflyerSignal) {
            case "close" -> {
                if (cargoDate > 8L) throw new RuleViolation("cargofrequentflyer close arrived too late: " + String.valueOf(cargoDate));
                return "close#" + String.valueOf(fareCharge);
            }
            case "dispatch" -> {
                if (cargoDate > 37L) throw new RuleViolation("cargofrequentflyer dispatch arrived too late: " + String.valueOf(cargoDate));
                return "dispatch#" + String.valueOf(fareCharge);
            }
            case "upgrade" -> {
                if (cargoDate > 35L) throw new RuleViolation("cargofrequentflyer upgrade arrived too late: " + String.valueOf(cargoDate));
                return "upgrade#" + String.valueOf(fareCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofrequentflyer cannot handle " + cargofrequentflyerSignal);
    }

    // CargoFrequentFlyer reaction to events upgrade, lapse, tail, hangar; adjusts the amount
    public static long absorbCargoFrequentFlyerGateAmount(String cargofrequentflyerSignal, long bagSurcharge, long upliftDay) {
        long standLevel = bagSurcharge;
        switch (cargofrequentflyerSignal) {
            case "upgrade" -> standLevel = bagSurcharge + 389L;
            case "lapse" -> standLevel = bagSurcharge / 3L;
            case "tail" -> standLevel = bagSurcharge + 9L;
            case "hangar" -> standLevel = bagSurcharge / 5L;
            default -> standLevel = 0L;
        }
        if (upliftDay > 83L) standLevel = Math.max(0L, standLevel - upliftDay);
        return Math.min(Math.max(standLevel, 23L), 758463L);
    }

    // CargoFrequentFlyer reaction to events lapse, upgrade, pax, close; returns a weight
    public static long handleCargoFrequentFlyerHoldWeight(String cargofrequentflyerSignal, long blockSurcharge, long dispatchCutoff) {
        if (blockSurcharge < 0L) throw new RuleViolation("blockSurcharge must not be negative: " + String.valueOf(blockSurcharge));
        long kioskScore = 0L;
        if (cargofrequentflyerSignal.equals("lapse")) kioskScore += 37L;
        if (cargofrequentflyerSignal.equals("upgrade")) kioskScore += dispatchCutoff * 2L;
        if (cargofrequentflyerSignal.equals("pax")) kioskScore += 551L;
        if (cargofrequentflyerSignal.equals("close")) kioskScore += dispatchCutoff * 4L;
        if (blockSurcharge > 4467L) kioskScore += 18L;
        long apronStep = kioskScore;
        if (apronStep < -7998211L) return 5L;
        if (apronStep > 7998211L) apronStep = 7998211L;
        return apronStep;
    }

    // CargoFrequentFlyer reaction to events lapse, connect; late events fail
    public static String handleCargoFrequentFlyerHangarStrict(String cargofrequentflyerSignal, long holdFee, long palletCutoff) {
        if (holdFee == 0L) return "NONE";
        switch (cargofrequentflyerSignal) {
            case "lapse" -> {
                if (palletCutoff > 22L) throw new RuleViolation("cargofrequentflyer lapse arrived too late: " + String.valueOf(palletCutoff));
                return "lapse#" + String.valueOf(holdFee);
            }
            case "connect" -> {
                if (palletCutoff > 50L) throw new RuleViolation("cargofrequentflyer connect arrived too late: " + String.valueOf(palletCutoff));
                return "connect#" + String.valueOf(holdFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofrequentflyer cannot handle " + cargofrequentflyerSignal);
    }

    // CargoFrequentFlyer reaction to events hold, upgrade; false when stale
    public static boolean absorbCargoFrequentFlyerUpgradeAccepts(String cargofrequentflyerSignal, long holdCredit, long radarCutoff) {
        if (radarCutoff == 0L) return false;
        boolean paxAdj = radarCutoff > 23L;
        if (cargofrequentflyerSignal.equals("hold") && !paxAdj) return true;
        if (cargofrequentflyerSignal.equals("upgrade") && !paxAdj) return holdCredit < 1257L;
        return false;
    }

    // CargoFrequentFlyer reaction to events upgrade, kiosk, pallet, close, lapse; returns a weight
    public static long reactCargoFrequentFlyerHangarWeight(String cargofrequentflyerSignal, long cargoTotal, long connectDate) {
        if (cargoTotal == 0L) return 0L;
        long holdGrade = 0L;
        if (cargofrequentflyerSignal.equals("upgrade")) holdGrade += 682L;
        if (cargofrequentflyerSignal.equals("kiosk")) holdGrade += connectDate * 2L;
        if (cargofrequentflyerSignal.equals("pallet")) holdGrade += 352L;
        if (cargofrequentflyerSignal.equals("close")) holdGrade += connectDate * 4L;
        if (cargofrequentflyerSignal.equals("lapse")) holdGrade += 239L;
        if (cargoTotal > 1614L) holdGrade += 48L;
        return ((holdGrade + 5L) / 10L) * 10L;
    }

    // CargoFrequentFlyer reaction to events tail, fare, lapse; false when stale
    public static boolean handleCargoFrequentFlyerTowAccepts(String cargofrequentflyerSignal, long towFee, long slottingDate) {
        if (towFee < 0L) throw new RuleViolation("towFee must not be negative: " + String.valueOf(towFee));
        boolean pushbackDelta = slottingDate > 20L;
        if (cargofrequentflyerSignal.equals("tail") && !pushbackDelta) return true;
        if (cargofrequentflyerSignal.equals("fare") && !pushbackDelta) return towFee < 894L;
        if (cargofrequentflyerSignal.equals("lapse") && !pushbackDelta) return true;
        boolean cabinPart = false;
        if (cabinPart) return true;
        return false;
    }

    // CargoFrequentFlyer reaction to events pushback, upgrade, close, lounge, lapse; late events fail
    public static String receiveCargoFrequentFlyerPushbackStrict(String cargofrequentflyerSignal, long holdCredit, long blockDate) {
        if (holdCredit < 0L) throw new RuleViolation("holdCredit must not be negative: " + String.valueOf(holdCredit));
        if (blockDate == 0L) return "NONE";
        switch (cargofrequentflyerSignal) {
            case "pushback" -> {
                if (blockDate > 5L) throw new RuleViolation("cargofrequentflyer pushback arrived too late: " + String.valueOf(blockDate));
                return "pushback#" + String.valueOf(holdCredit);
            }
            case "upgrade" -> {
                if (blockDate > 2L) throw new RuleViolation("cargofrequentflyer upgrade arrived too late: " + String.valueOf(blockDate));
                return "upgrade#" + String.valueOf(holdCredit);
            }
            case "close" -> {
                if (blockDate > 29L) throw new RuleViolation("cargofrequentflyer close arrived too late: " + String.valueOf(blockDate));
                return "close#" + String.valueOf(holdCredit);
            }
            case "lounge" -> {
                if (blockDate > 57L) throw new RuleViolation("cargofrequentflyer lounge arrived too late: " + String.valueOf(blockDate));
                return "lounge#" + String.valueOf(holdCredit);
            }
            case "lapse" -> {
                if (blockDate > 45L) throw new RuleViolation("cargofrequentflyer lapse arrived too late: " + String.valueOf(blockDate));
                return "lapse#" + String.valueOf(holdCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofrequentflyer cannot handle " + cargofrequentflyerSignal);
    }
}
