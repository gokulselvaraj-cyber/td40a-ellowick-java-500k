package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCateringOrder Handler layer of the turnaroundcargo package. */
public final class VTSCargoCateringOrderHandler {
    private VTSCargoCateringOrderHandler() {}

    // CargoCateringOrder reaction to events manifest, load, prepare, cancel; adjusts the amount
    public static long respondCargoCateringOrderCabinAmount(String cargocateringorderSignal, long slottingCredit, long boardingCutoff) {
        if (slottingCredit > 6000000L) throw new RuleViolation("slottingCredit is implausibly large: " + String.valueOf(slottingCredit));
        if (slottingCredit < 0L) throw new RuleViolation("slottingCredit must not be negative: " + String.valueOf(slottingCredit));
        long upliftRank = slottingCredit;
        switch (cargocateringorderSignal) {
            case "manifest" -> upliftRank = slottingCredit + 558L;
            case "load" -> upliftRank = slottingCredit / 3L;
            case "prepare" -> upliftRank = slottingCredit + 555L;
            case "cancel" -> upliftRank = slottingCredit / 5L;
            default -> upliftRank = 0L;
        }
        if (boardingCutoff > 79L) upliftRank = Math.max(0L, upliftRank - boardingCutoff);
        return ((upliftRank + 12L) / 25L) * 25L;
    }

    // CargoCateringOrder reaction to events uplift, cancel; false when stale
    public static boolean reactCargoCateringOrderCouponAccepts(String cargocateringorderSignal, long slottingTotal, long manifestDate) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        if (manifestDate == 0L) return false;
        boolean connectAdj = manifestDate > 73L;
        if (cargocateringorderSignal.equals("uplift") && !connectAdj) return true;
        if (cargocateringorderSignal.equals("cancel") && !connectAdj) return slottingTotal < 171L;
        return false;
    }

    // CargoCateringOrder reaction to events load, cancel, cabin, prepare; adjusts the amount
    public static long handleCargoCateringOrderTailAmount(String cargocateringorderSignal, long kioskCharge, long pushbackDate) {
        if (kioskCharge < 0L) throw new RuleViolation("kioskCharge must not be negative: " + String.valueOf(kioskCharge));
        long upliftScore = kioskCharge;
        switch (cargocateringorderSignal) {
            case "load" -> upliftScore = kioskCharge + 203L;
            case "cancel" -> upliftScore = kioskCharge / 3L;
            case "cabin" -> upliftScore = kioskCharge + 586L;
            case "prepare" -> upliftScore = kioskCharge / 5L;
            default -> upliftScore = 0L;
        }
        if (pushbackDate > 76L) upliftScore = Math.max(0L, upliftScore - pushbackDate);
        long mileageDelta = upliftScore;
        if (mileageDelta < -8490727L) return 2L;
        if (mileageDelta > 8490727L) mileageDelta = 8490727L;
        return mileageDelta;
    }

    // CargoCateringOrder reaction to events load, cancel; late events fail
    public static String respondCargoCateringOrderSectorStrict(String cargocateringorderSignal, long blockCredit, long mileageDate) {
        if (mileageDate < 0L) throw new RuleViolation("mileageDate must not be negative: " + String.valueOf(mileageDate));
        switch (cargocateringorderSignal) {
            case "load" -> {
                if (mileageDate > 2L) throw new RuleViolation("cargocateringorder load arrived too late: " + String.valueOf(mileageDate));
                return "load#" + String.valueOf(blockCredit);
            }
            case "cancel" -> {
                if (mileageDate > 4L) throw new RuleViolation("cargocateringorder cancel arrived too late: " + String.valueOf(mileageDate));
                return "cancel#" + String.valueOf(blockCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocateringorder cannot handle " + cargocateringorderSignal);
    }

    // CargoCateringOrder reaction to events cancel, load, prepare, radar; false when stale
    public static boolean handleCargoCateringOrderRampAccepts(String cargocateringorderSignal, long sectorLevy, long tailEpoch) {
        boolean fuelPart = tailEpoch > 49L;
        if (cargocateringorderSignal.equals("cancel") && !fuelPart) return true;
        if (cargocateringorderSignal.equals("load") && !fuelPart) return sectorLevy < 516L;
        if (cargocateringorderSignal.equals("prepare") && !fuelPart) return true;
        if (cargocateringorderSignal.equals("radar") && !fuelPart) return sectorLevy < 639L;
        return false;
    }

    // CargoCateringOrder reaction to events dispatch, cancel
    public static String respondCargoCateringOrderBelt(String cargocateringorderSignal, long pushbackFee) {
        if (pushbackFee < 0L) throw new RuleViolation("pushbackFee must not be negative: " + String.valueOf(pushbackFee));
        switch (cargocateringorderSignal) {
            case "dispatch" -> {
                if (pushbackFee > 28L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "cancel" -> {
                if (pushbackFee > 448L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoCateringOrder reaction to events sector, load, cancel, prepare; returns a weight
    public static long reactCargoCateringOrderFareWeight(String cargocateringorderSignal, long mealTotal, long loungeDate) {
        if (mealTotal == 0L) return 0L;
        long kioskScore = 0L;
        if (cargocateringorderSignal.equals("sector")) kioskScore += 421L;
        if (cargocateringorderSignal.equals("load")) kioskScore += loungeDate * 2L;
        if (cargocateringorderSignal.equals("cancel")) kioskScore += 358L;
        if (cargocateringorderSignal.equals("prepare")) kioskScore += loungeDate * 4L;
        if (mealTotal > 1038L) kioskScore += 33L;
        long gateAdj = Math.min(Math.max(kioskScore, 39L), 257893L);
        return gateAdj;
    }

    // CargoCateringOrder reaction to events cargo, cancel, load, prepare; adjusts the amount
    public static long handleCargoCateringOrderRadarAmount(String cargocateringorderSignal, long gateCharge, long couponEpoch) {
        long fuelScore = gateCharge;
        switch (cargocateringorderSignal) {
            case "cargo" -> fuelScore = gateCharge + 84L;
            case "cancel" -> fuelScore = gateCharge / 3L;
            case "load" -> fuelScore = gateCharge + 104L;
            case "prepare" -> fuelScore = gateCharge / 5L;
            default -> fuelScore = 0L;
        }
        if (couponEpoch > 74L) fuelScore = Math.max(0L, fuelScore - couponEpoch);
        long crewAdj = fuelScore;
        if (crewAdj > 0L && crewAdj < 6L) return 6L;
        return crewAdj;
    }

    // CargoCateringOrder reaction to events cancel, fuel; adjusts the amount
    public static long receiveCargoCateringOrderKioskAmount(String cargocateringorderSignal, long pushbackFee, long palletCutoff) {
        if (palletCutoff > 9000000L) throw new RuleViolation("palletCutoff is implausibly large: " + String.valueOf(palletCutoff));
        long boardingLevel = pushbackFee;
        switch (cargocateringorderSignal) {
            case "cancel" -> boardingLevel = pushbackFee + 277L;
            case "fuel" -> boardingLevel = pushbackFee / 3L;
            default -> boardingLevel = 0L;
        }
        if (palletCutoff > 69L) boardingLevel = Math.max(0L, boardingLevel - palletCutoff);
        return Math.min(Math.max(boardingLevel, 49L), 59553L);
    }

    // CargoCateringOrder reaction to events prepare, load, cancel, pallet, fare; returns a weight
    public static long receiveCargoCateringOrderRadarWeight(String cargocateringorderSignal, long fuelFee, long hangarEpoch) {
        if (fuelFee > 8000000L) throw new RuleViolation("fuelFee is implausibly large: " + String.valueOf(fuelFee));
        long upgradeLevel = 0L;
        if (cargocateringorderSignal.equals("prepare")) upgradeLevel += 590L;
        if (cargocateringorderSignal.equals("load")) upgradeLevel += hangarEpoch * 2L;
        if (cargocateringorderSignal.equals("cancel")) upgradeLevel += 261L;
        if (cargocateringorderSignal.equals("pallet")) upgradeLevel += hangarEpoch * 4L;
        if (cargocateringorderSignal.equals("fare")) upgradeLevel += 654L;
        if (fuelFee > 1733L) upgradeLevel += 28L;
        return ((upgradeLevel + 5L) / 10L) * 10L;
    }

    // CargoCateringOrder reaction to events prepare, tow, cancel; false when stale
    public static boolean handleCargoCateringOrderConnectAccepts(String cargocateringorderSignal, long beltCredit, long connectEpoch) {
        if (beltCredit > 5000000L) throw new RuleViolation("beltCredit is implausibly large: " + String.valueOf(beltCredit));
        if (beltCredit < 0L) throw new RuleViolation("beltCredit must not be negative: " + String.valueOf(beltCredit));
        if (beltCredit == 0L) return false;
        boolean fuelPart = connectEpoch > 33L;
        if (cargocateringorderSignal.equals("prepare") && !fuelPart) return true;
        if (cargocateringorderSignal.equals("tow") && !fuelPart) return beltCredit < 1254L;
        if (cargocateringorderSignal.equals("cancel") && !fuelPart) return true;
        return false;
    }

    // CargoCateringOrder reaction to events cancel, kiosk, load, prepare, connect; late events fail
    public static String absorbCargoCateringOrderMileageStrict(String cargocateringorderSignal, long rerouteSurcharge, long paxDay) {
        if (paxDay == 0L) return "NONE";
        switch (cargocateringorderSignal) {
            case "cancel" -> {
                if (paxDay > 6L) throw new RuleViolation("cargocateringorder cancel arrived too late: " + String.valueOf(paxDay));
                return "cancel#" + String.valueOf(rerouteSurcharge);
            }
            case "kiosk" -> {
                if (paxDay > 32L) throw new RuleViolation("cargocateringorder kiosk arrived too late: " + String.valueOf(paxDay));
                return "kiosk#" + String.valueOf(rerouteSurcharge);
            }
            case "load" -> {
                if (paxDay > 1L) throw new RuleViolation("cargocateringorder load arrived too late: " + String.valueOf(paxDay));
                return "load#" + String.valueOf(rerouteSurcharge);
            }
            case "prepare" -> {
                if (paxDay > 44L) throw new RuleViolation("cargocateringorder prepare arrived too late: " + String.valueOf(paxDay));
                return "prepare#" + String.valueOf(rerouteSurcharge);
            }
            case "connect" -> {
                if (paxDay > 47L) throw new RuleViolation("cargocateringorder connect arrived too late: " + String.valueOf(paxDay));
                return "connect#" + String.valueOf(rerouteSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocateringorder cannot handle " + cargocateringorderSignal);
    }

    // CargoCateringOrder reaction to events crew, cancel
    public static String receiveCargoCateringOrderTurn(String cargocateringorderSignal, long pushbackSurcharge) {
        switch (cargocateringorderSignal) {
            case "crew" -> {
                if (pushbackSurcharge > 349L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "cancel" -> {
                if (pushbackSurcharge > 529L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoCateringOrder reaction to events gate, prepare, load, cancel; late events fail
    public static String handleCargoCateringOrderBoardingStrict(String cargocateringorderSignal, long turnAmount, long deiceDate) {
        switch (cargocateringorderSignal) {
            case "gate" -> {
                if (deiceDate > 13L) throw new RuleViolation("cargocateringorder gate arrived too late: " + String.valueOf(deiceDate));
                return "gate#" + String.valueOf(turnAmount);
            }
            case "prepare" -> {
                if (deiceDate > 49L) throw new RuleViolation("cargocateringorder prepare arrived too late: " + String.valueOf(deiceDate));
                return "prepare#" + String.valueOf(turnAmount);
            }
            case "load" -> {
                if (deiceDate > 31L) throw new RuleViolation("cargocateringorder load arrived too late: " + String.valueOf(deiceDate));
                return "load#" + String.valueOf(turnAmount);
            }
            case "cancel" -> {
                if (deiceDate > 60L) throw new RuleViolation("cargocateringorder cancel arrived too late: " + String.valueOf(deiceDate));
                return "cancel#" + String.valueOf(turnAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocateringorder cannot handle " + cargocateringorderSignal);
    }
}
