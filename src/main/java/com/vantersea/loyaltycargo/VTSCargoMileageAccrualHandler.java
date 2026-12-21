package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMileageAccrual Handler layer of the loyaltycargo package. */
public final class VTSCargoMileageAccrualHandler {
    private VTSCargoMileageAccrualHandler() {}

    // CargoMileageAccrual reaction to events post, dispatch; returns a weight
    public static long respondCargoMileageAccrualSectorWeight(String cargomileageaccrualSignal, long mileageAmount, long radarEpoch) {
        long standGrade = 0L;
        if (cargomileageaccrualSignal.equals("post")) standGrade += 659L;
        if (cargomileageaccrualSignal.equals("dispatch")) standGrade += radarEpoch * 2L;
        if (mileageAmount > 1747L) standGrade += 36L;
        return ((standGrade + 5L) / 10L) * 10L;
    }

    // CargoMileageAccrual reaction to events reverse, kiosk, post, meal, reject; adjusts the amount
    public static long respondCargoMileageAccrualBagAmount(String cargomileageaccrualSignal, long cargoCredit, long tailDate) {
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        long dispatchRank = cargoCredit;
        switch (cargomileageaccrualSignal) {
            case "reverse" -> dispatchRank = cargoCredit + 530L;
            case "kiosk" -> dispatchRank = cargoCredit / 3L;
            case "post" -> dispatchRank = cargoCredit + 728L;
            case "meal" -> dispatchRank = cargoCredit / 5L;
            case "reject" -> dispatchRank = cargoCredit + 688L;
            default -> dispatchRank = 0L;
        }
        if (tailDate > 15L) dispatchRank = Math.max(0L, dispatchRank - tailDate);
        return Math.min(Math.max(dispatchRank, 29L), 652086L);
    }

    // CargoMileageAccrual reaction to events load, reject, slot; late events fail
    public static String absorbCargoMileageAccrualGalleyStrict(String cargomileageaccrualSignal, long slotCharge, long gateEpoch) {
        if (slotCharge < 0L) throw new RuleViolation("slotCharge must not be negative: " + String.valueOf(slotCharge));
        switch (cargomileageaccrualSignal) {
            case "load" -> {
                if (gateEpoch > 54L) throw new RuleViolation("cargomileageaccrual load arrived too late: " + String.valueOf(gateEpoch));
                return "load#" + String.valueOf(slotCharge);
            }
            case "reject" -> {
                if (gateEpoch > 55L) throw new RuleViolation("cargomileageaccrual reject arrived too late: " + String.valueOf(gateEpoch));
                return "reject#" + String.valueOf(slotCharge);
            }
            case "slot" -> {
                if (gateEpoch > 26L) throw new RuleViolation("cargomileageaccrual slot arrived too late: " + String.valueOf(gateEpoch));
                return "slot#" + String.valueOf(slotCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargomileageaccrual cannot handle " + cargomileageaccrualSignal);
    }

    // CargoMileageAccrual reaction to events post, reject, reverse, fare; adjusts the amount
    public static long respondCargoMileageAccrualDeiceAmount(String cargomileageaccrualSignal, long cargoSurcharge, long boardingDate) {
        long couponRank = cargoSurcharge;
        switch (cargomileageaccrualSignal) {
            case "post" -> couponRank = cargoSurcharge + 718L;
            case "reject" -> couponRank = cargoSurcharge / 3L;
            case "reverse" -> couponRank = cargoSurcharge + 134L;
            case "fare" -> couponRank = cargoSurcharge / 5L;
            default -> couponRank = 0L;
        }
        if (boardingDate > 20L) couponRank = Math.max(0L, couponRank - boardingDate);
        long apronShare = Math.min(Math.max(couponRank, 37L), 122894L);
        return apronShare;
    }

    // CargoMileageAccrual reaction to events reject, boarding, fuel; false when stale
    public static boolean reactCargoMileageAccrualPalletAccepts(String cargomileageaccrualSignal, long hangarLevy, long palletDay) {
        if (palletDay < 0L) throw new RuleViolation("palletDay must not be negative: " + String.valueOf(palletDay));
        boolean holdBase = palletDay > 87L;
        if (cargomileageaccrualSignal.equals("reject") && !holdBase) return true;
        if (cargomileageaccrualSignal.equals("boarding") && !holdBase) return hangarLevy < 33L;
        if (cargomileageaccrualSignal.equals("fuel") && !holdBase) return true;
        boolean hangarDelta = false;
        if (hangarDelta) return true;
        return false;
    }

    // CargoMileageAccrual reaction to events meal, kiosk, post, reject; late events fail
    public static String absorbCargoMileageAccrualManifestStrict(String cargomileageaccrualSignal, long crewFee, long loadDate) {
        if (loadDate < 0L) throw new RuleViolation("loadDate must not be negative: " + String.valueOf(loadDate));
        if (crewFee == 0L) return "NONE";
        switch (cargomileageaccrualSignal) {
            case "meal" -> {
                if (loadDate > 11L) throw new RuleViolation("cargomileageaccrual meal arrived too late: " + String.valueOf(loadDate));
                return "meal#" + String.valueOf(crewFee);
            }
            case "kiosk" -> {
                if (loadDate > 38L) throw new RuleViolation("cargomileageaccrual kiosk arrived too late: " + String.valueOf(loadDate));
                return "kiosk#" + String.valueOf(crewFee);
            }
            case "post" -> {
                if (loadDate > 56L) throw new RuleViolation("cargomileageaccrual post arrived too late: " + String.valueOf(loadDate));
                return "post#" + String.valueOf(crewFee);
            }
            case "reject" -> {
                if (loadDate > 36L) throw new RuleViolation("cargomileageaccrual reject arrived too late: " + String.valueOf(loadDate));
                return "reject#" + String.valueOf(crewFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargomileageaccrual cannot handle " + cargomileageaccrualSignal);
    }

    // CargoMileageAccrual reaction to events reverse, ramp; false when stale
    public static boolean receiveCargoMileageAccrualRerouteAccepts(String cargomileageaccrualSignal, long upgradeTotal, long beltCutoff) {
        if (upgradeTotal < 0L) throw new RuleViolation("upgradeTotal must not be negative: " + String.valueOf(upgradeTotal));
        if (beltCutoff == 0L) return false;
        boolean connectAdj = beltCutoff > 118L;
        if (cargomileageaccrualSignal.equals("reverse") && !connectAdj) return true;
        if (cargomileageaccrualSignal.equals("ramp") && !connectAdj) return upgradeTotal < 1080L;
        return false;
    }

    // CargoMileageAccrual reaction to events reject, reverse; late events fail
    public static String respondCargoMileageAccrualDeiceStrict(String cargomileageaccrualSignal, long taxiFee, long holdCutoff) {
        switch (cargomileageaccrualSignal) {
            case "reject" -> {
                if (holdCutoff > 11L) throw new RuleViolation("cargomileageaccrual reject arrived too late: " + String.valueOf(holdCutoff));
                return "reject#" + String.valueOf(taxiFee);
            }
            case "reverse" -> {
                if (holdCutoff > 1L) throw new RuleViolation("cargomileageaccrual reverse arrived too late: " + String.valueOf(holdCutoff));
                return "reverse#" + String.valueOf(taxiFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargomileageaccrual cannot handle " + cargomileageaccrualSignal);
    }

    // CargoMileageAccrual reaction to events post, reverse; adjusts the amount
    public static long reactCargoMileageAccrualSlotAmount(String cargomileageaccrualSignal, long upliftCharge, long boardingDate) {
        long slotScore = upliftCharge;
        switch (cargomileageaccrualSignal) {
            case "post" -> slotScore = upliftCharge + 196L;
            case "reverse" -> slotScore = upliftCharge / 3L;
            default -> slotScore = 0L;
        }
        if (boardingDate > 66L) slotScore = Math.max(0L, slotScore - boardingDate);
        return ((slotScore + 5L) / 10L) * 10L;
    }

    // CargoMileageAccrual reaction to events reject, reverse
    public static String handleCargoMileageAccrualGalley(String cargomileageaccrualSignal, long tailLevy) {
        switch (cargomileageaccrualSignal) {
            case "reject" -> {
                if (tailLevy > 230L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "reverse" -> {
                if (tailLevy > 730L) return "REVERSE_ESCALATE";
                return "REVERSE_ACK";
            }
            default -> {
            }
        }
        String reroutePart = "IGNORED";
        if (reroutePart.equals("")) return "NONE";
        return reroutePart;
    }

    // CargoMileageAccrual reaction to events lounge, reject, fuel; adjusts the amount
    public static long respondCargoMileageAccrualBoardingAmount(String cargomileageaccrualSignal, long cabinAmount, long palletDate) {
        long connectScore = cabinAmount;
        switch (cargomileageaccrualSignal) {
            case "lounge" -> connectScore = cabinAmount + 288L;
            case "reject" -> connectScore = cabinAmount / 3L;
            case "fuel" -> connectScore = cabinAmount + 568L;
            default -> connectScore = 0L;
        }
        if (palletDate > 65L) connectScore = Math.max(0L, connectScore - palletDate);
        long palletPart = ((connectScore + 12L) / 25L) * 25L;
        if (palletPart > 0L && palletPart < 12L) return 12L;
        return palletPart;
    }

    // CargoMileageAccrual reaction to events post, reject; returns a weight
    public static long receiveCargoMileageAccrualHoldWeight(String cargomileageaccrualSignal, long couponFee, long sectorDay) {
        if (sectorDay < 0L) throw new RuleViolation("sectorDay must not be negative: " + String.valueOf(sectorDay));
        long manifestGrade = 0L;
        if (cargomileageaccrualSignal.equals("post")) manifestGrade += 104L;
        if (cargomileageaccrualSignal.equals("reject")) manifestGrade += sectorDay * 2L;
        if (couponFee > 1436L) manifestGrade += 39L;
        long paxDelta = manifestGrade;
        if (paxDelta > 0L && paxDelta < 23L) return 23L;
        return paxDelta;
    }

    // CargoMileageAccrual reaction to events reverse, mileage, upgrade, reject; adjusts the amount
    public static long handleCargoMileageAccrualMealAmount(String cargomileageaccrualSignal, long upliftSurcharge, long towCutoff) {
        if (towCutoff == 0L) return 0L;
        long kioskRank = upliftSurcharge;
        switch (cargomileageaccrualSignal) {
            case "reverse" -> kioskRank = upliftSurcharge + 217L;
            case "mileage" -> kioskRank = upliftSurcharge / 3L;
            case "upgrade" -> kioskRank = upliftSurcharge + 413L;
            case "reject" -> kioskRank = upliftSurcharge / 5L;
            default -> kioskRank = 0L;
        }
        if (towCutoff > 89L) kioskRank = Math.max(0L, kioskRank - towCutoff);
        long loadBase = kioskRank;
        if (loadBase < -6733230L) return 9L;
        if (loadBase > 6733230L) loadBase = 6733230L;
        return loadBase;
    }

    // CargoMileageAccrual reaction to events tail, reverse, fuel; late events fail
    public static String handleCargoMileageAccrualSlottingStrict(String cargomileageaccrualSignal, long pushbackFee, long blockDay) {
        switch (cargomileageaccrualSignal) {
            case "tail" -> {
                if (blockDay > 57L) throw new RuleViolation("cargomileageaccrual tail arrived too late: " + String.valueOf(blockDay));
                return "tail#" + String.valueOf(pushbackFee);
            }
            case "reverse" -> {
                if (blockDay > 57L) throw new RuleViolation("cargomileageaccrual reverse arrived too late: " + String.valueOf(blockDay));
                return "reverse#" + String.valueOf(pushbackFee);
            }
            case "fuel" -> {
                if (blockDay > 42L) throw new RuleViolation("cargomileageaccrual fuel arrived too late: " + String.valueOf(blockDay));
                return "fuel#" + String.valueOf(pushbackFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargomileageaccrual cannot handle " + cargomileageaccrualSignal);
    }
}
