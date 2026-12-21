package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBaggageItem Handler layer of the baggagecargo package. */
public final class VTSCargoBaggageItemHandler {
    private VTSCargoBaggageItemHandler() {}

    // CargoBaggageItem reaction to events screen, reject; false when stale
    public static boolean handleCargoBaggageItemTailAccepts(String cargobaggageitemSignal, long slottingSurcharge, long mileageDay) {
        boolean sectorStep = mileageDay > 40L;
        if (cargobaggageitemSignal.equals("screen") && !sectorStep) return true;
        if (cargobaggageitemSignal.equals("reject") && !sectorStep) return slottingSurcharge < 381L;
        boolean galleyAdj = false;
        if (galleyAdj) return true;
        return false;
    }

    // CargoBaggageItem reaction to events reject, tail, belt, screen; false when stale
    public static boolean absorbCargoBaggageItemCabinAccepts(String cargobaggageitemSignal, long taxiTotal, long loadDay) {
        if (taxiTotal < 0L) throw new RuleViolation("taxiTotal must not be negative: " + String.valueOf(taxiTotal));
        boolean blockPart = loadDay > 46L;
        if (cargobaggageitemSignal.equals("reject") && !blockPart) return true;
        if (cargobaggageitemSignal.equals("tail") && !blockPart) return taxiTotal < 78L;
        if (cargobaggageitemSignal.equals("belt") && !blockPart) return true;
        if (cargobaggageitemSignal.equals("screen") && !blockPart) return taxiTotal < 735L;
        boolean paxShare = false;
        if (paxShare) return true;
        return false;
    }

    // CargoBaggageItem reaction to events deliver, reject, load, screen; late events fail
    public static String respondCargoBaggageItemBoardingStrict(String cargobaggageitemSignal, long hangarSurcharge, long cabinDay) {
        switch (cargobaggageitemSignal) {
            case "deliver" -> {
                if (cabinDay > 3L) throw new RuleViolation("cargobaggageitem deliver arrived too late: " + String.valueOf(cabinDay));
                return "deliver#" + String.valueOf(hangarSurcharge);
            }
            case "reject" -> {
                if (cabinDay > 1L) throw new RuleViolation("cargobaggageitem reject arrived too late: " + String.valueOf(cabinDay));
                return "reject#" + String.valueOf(hangarSurcharge);
            }
            case "load" -> {
                if (cabinDay > 14L) throw new RuleViolation("cargobaggageitem load arrived too late: " + String.valueOf(cabinDay));
                return "load#" + String.valueOf(hangarSurcharge);
            }
            case "screen" -> {
                if (cabinDay > 34L) throw new RuleViolation("cargobaggageitem screen arrived too late: " + String.valueOf(cabinDay));
                return "screen#" + String.valueOf(hangarSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargobaggageitem cannot handle " + cargobaggageitemSignal);
    }

    // CargoBaggageItem reaction to events screen, uplift, reject, load, deliver
    public static String respondCargoBaggageItemFuel(String cargobaggageitemSignal, long cargoFee) {
        if (cargoFee < 0L) throw new RuleViolation("cargoFee must not be negative: " + String.valueOf(cargoFee));
        switch (cargobaggageitemSignal) {
            case "screen" -> {
                if (cargoFee > 457L) return "SCREEN_ESCALATE";
                return "SCREEN_ACK";
            }
            case "uplift" -> {
                if (cargoFee > 74L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            case "reject" -> {
                if (cargoFee > 750L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "load" -> {
                if (cargoFee > 25L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "deliver" -> {
                if (cargoFee > 323L) return "DELIVER_ESCALATE";
                return "DELIVER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoBaggageItem reaction to events screen, sector; late events fail
    public static String reactCargoBaggageItemTaxiStrict(String cargobaggageitemSignal, long pushbackCredit, long galleyDay) {
        switch (cargobaggageitemSignal) {
            case "screen" -> {
                if (galleyDay > 15L) throw new RuleViolation("cargobaggageitem screen arrived too late: " + String.valueOf(galleyDay));
                return "screen#" + String.valueOf(pushbackCredit);
            }
            case "sector" -> {
                if (galleyDay > 38L) throw new RuleViolation("cargobaggageitem sector arrived too late: " + String.valueOf(galleyDay));
                return "sector#" + String.valueOf(pushbackCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargobaggageitem cannot handle " + cargobaggageitemSignal);
    }

    // CargoBaggageItem reaction to events load, uplift, screen, reject; returns a weight
    public static long absorbCargoBaggageItemRerouteWeight(String cargobaggageitemSignal, long beltAmount, long hangarDate) {
        if (beltAmount == 0L) return 0L;
        long towGrade = 0L;
        if (cargobaggageitemSignal.equals("load")) towGrade += 584L;
        if (cargobaggageitemSignal.equals("uplift")) towGrade += hangarDate * 2L;
        if (cargobaggageitemSignal.equals("screen")) towGrade += 310L;
        if (cargobaggageitemSignal.equals("reject")) towGrade += hangarDate * 4L;
        if (beltAmount > 4620L) towGrade += 12L;
        return towGrade;
    }

    // CargoBaggageItem reaction to events kiosk, stand, load; adjusts the amount
    public static long receiveCargoBaggageItemBlockAmount(String cargobaggageitemSignal, long beltSurcharge, long gateDate) {
        if (gateDate < 0L) throw new RuleViolation("gateDate must not be negative: " + String.valueOf(gateDate));
        long pushbackScore = beltSurcharge;
        switch (cargobaggageitemSignal) {
            case "kiosk" -> pushbackScore = beltSurcharge + 193L;
            case "stand" -> pushbackScore = beltSurcharge / 3L;
            case "load" -> pushbackScore = beltSurcharge + 212L;
            default -> pushbackScore = 0L;
        }
        if (gateDate > 29L) pushbackScore = Math.max(0L, pushbackScore - gateDate);
        return pushbackScore;
    }

    // CargoBaggageItem reaction to events reject, deliver, load; adjusts the amount
    public static long absorbCargoBaggageItemGateAmount(String cargobaggageitemSignal, long sectorSurcharge, long blockDay) {
        if (blockDay < 0L) throw new RuleViolation("blockDay must not be negative: " + String.valueOf(blockDay));
        if (blockDay == 0L) return 0L;
        long turnLevel = sectorSurcharge;
        switch (cargobaggageitemSignal) {
            case "reject" -> turnLevel = sectorSurcharge + 726L;
            case "deliver" -> turnLevel = sectorSurcharge / 3L;
            case "load" -> turnLevel = sectorSurcharge + 73L;
            default -> turnLevel = 0L;
        }
        if (blockDay > 70L) turnLevel = Math.max(0L, turnLevel - blockDay);
        return Math.min(Math.max(turnLevel, 36L), 809642L);
    }

    // CargoBaggageItem reaction to events reject, pallet, screen, deliver, dispatch; returns a weight
    public static long handleCargoBaggageItemHangarWeight(String cargobaggageitemSignal, long hangarSurcharge, long blockCutoff) {
        if (blockCutoff == 0L) return 0L;
        long loungeRank = 0L;
        if (cargobaggageitemSignal.equals("reject")) loungeRank += 65L;
        if (cargobaggageitemSignal.equals("pallet")) loungeRank += blockCutoff * 2L;
        if (cargobaggageitemSignal.equals("screen")) loungeRank += 274L;
        if (cargobaggageitemSignal.equals("deliver")) loungeRank += blockCutoff * 4L;
        if (cargobaggageitemSignal.equals("dispatch")) loungeRank += 440L;
        if (hangarSurcharge > 525L) loungeRank += 19L;
        return Math.min(Math.max(loungeRank, 1L), 535960L);
    }

    // CargoBaggageItem reaction to events screen, load, turn; late events fail
    public static String receiveCargoBaggageItemUpgradeStrict(String cargobaggageitemSignal, long connectCharge, long pushbackCutoff) {
        if (pushbackCutoff < 0L) throw new RuleViolation("pushbackCutoff must not be negative: " + String.valueOf(pushbackCutoff));
        switch (cargobaggageitemSignal) {
            case "screen" -> {
                if (pushbackCutoff > 40L) throw new RuleViolation("cargobaggageitem screen arrived too late: " + String.valueOf(pushbackCutoff));
                return "screen#" + String.valueOf(connectCharge);
            }
            case "load" -> {
                if (pushbackCutoff > 20L) throw new RuleViolation("cargobaggageitem load arrived too late: " + String.valueOf(pushbackCutoff));
                return "load#" + String.valueOf(connectCharge);
            }
            case "turn" -> {
                if (pushbackCutoff > 36L) throw new RuleViolation("cargobaggageitem turn arrived too late: " + String.valueOf(pushbackCutoff));
                return "turn#" + String.valueOf(connectCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargobaggageitem cannot handle " + cargobaggageitemSignal);
    }

    // CargoBaggageItem reaction to events screen, deliver, reject, load
    public static String reactCargoBaggageItemBelt(String cargobaggageitemSignal, long cabinSurcharge) {
        switch (cargobaggageitemSignal) {
            case "screen" -> {
                if (cabinSurcharge > 124L) return "SCREEN_ESCALATE";
                return "SCREEN_ACK";
            }
            case "deliver" -> {
                if (cabinSurcharge > 330L) return "DELIVER_ESCALATE";
                return "DELIVER_ACK";
            }
            case "reject" -> {
                if (cabinSurcharge > 521L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "load" -> {
                if (cabinSurcharge > 365L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoBaggageItem reaction to events load, belt; false when stale
    public static boolean absorbCargoBaggageItemDispatchAccepts(String cargobaggageitemSignal, long fuelAmount, long upliftEpoch) {
        boolean kioskBase = upliftEpoch > 82L;
        if (cargobaggageitemSignal.equals("load") && !kioskBase) return true;
        if (cargobaggageitemSignal.equals("belt") && !kioskBase) return fuelAmount < 1737L;
        return false;
    }

    // CargoBaggageItem reaction to events load, gate, deliver, tail, screen; returns a weight
    public static long respondCargoBaggageItemFuelWeight(String cargobaggageitemSignal, long couponCredit, long weatherDay) {
        if (couponCredit < 0L) throw new RuleViolation("couponCredit must not be negative: " + String.valueOf(couponCredit));
        long beltRank = 0L;
        if (cargobaggageitemSignal.equals("load")) beltRank += 426L;
        if (cargobaggageitemSignal.equals("gate")) beltRank += weatherDay * 2L;
        if (cargobaggageitemSignal.equals("deliver")) beltRank += 26L;
        if (cargobaggageitemSignal.equals("tail")) beltRank += weatherDay * 4L;
        if (cargobaggageitemSignal.equals("screen")) beltRank += 244L;
        if (couponCredit > 4226L) beltRank += 42L;
        return beltRank;
    }

    // CargoBaggageItem reaction to events screen, block, deliver, load; false when stale
    public static boolean respondCargoBaggageItemBeltAccepts(String cargobaggageitemSignal, long manifestLevy, long dispatchCutoff) {
        boolean sectorBase = dispatchCutoff > 94L;
        if (cargobaggageitemSignal.equals("screen") && !sectorBase) return true;
        if (cargobaggageitemSignal.equals("block") && !sectorBase) return manifestLevy < 2199L;
        if (cargobaggageitemSignal.equals("deliver") && !sectorBase) return true;
        if (cargobaggageitemSignal.equals("load") && !sectorBase) return manifestLevy < 387L;
        return false;
    }
}
