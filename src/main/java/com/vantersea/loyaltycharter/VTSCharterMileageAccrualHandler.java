package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual Handler layer of the loyaltycharter package. */
public final class VTSCharterMileageAccrualHandler {
    private VTSCharterMileageAccrualHandler() {}

    // CharterMileageAccrual reaction to events block, coupon, post, reject
    public static String absorbCharterMileageAccrualGalley(String chartermileageaccrualSignal, long boardingAmount) {
        switch (chartermileageaccrualSignal) {
            case "block" -> {
                if (boardingAmount > 470L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "coupon" -> {
                if (boardingAmount > 770L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "post" -> {
                if (boardingAmount > 411L) return "POST_ESCALATE";
                return "POST_ACK";
            }
            case "reject" -> {
                if (boardingAmount > 703L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterMileageAccrual reaction to events post, reverse; returns a weight
    public static long reactCharterMileageAccrualLoadWeight(String chartermileageaccrualSignal, long slotLevy, long dispatchCutoff) {
        if (slotLevy < 0L) throw new RuleViolation("slotLevy must not be negative: " + String.valueOf(slotLevy));
        long beltLevel = 0L;
        if (chartermileageaccrualSignal.equals("post")) beltLevel += 796L;
        if (chartermileageaccrualSignal.equals("reverse")) beltLevel += dispatchCutoff * 2L;
        if (slotLevy > 4229L) beltLevel += 21L;
        long rerouteStep = beltLevel;
        return rerouteStep;
    }

    // CharterMileageAccrual reaction to events reject, reverse, manifest, connect; adjusts the amount
    public static long reactCharterMileageAccrualSlotAmount(String chartermileageaccrualSignal, long manifestCharge, long galleyCutoff) {
        if (manifestCharge < 0L) throw new RuleViolation("manifestCharge must not be negative: " + String.valueOf(manifestCharge));
        if (manifestCharge == 0L) return 0L;
        long boardingLevel = manifestCharge;
        switch (chartermileageaccrualSignal) {
            case "reject" -> boardingLevel = manifestCharge + 153L;
            case "reverse" -> boardingLevel = manifestCharge / 3L;
            case "manifest" -> boardingLevel = manifestCharge + 472L;
            case "connect" -> boardingLevel = manifestCharge / 5L;
            default -> boardingLevel = 0L;
        }
        if (galleyCutoff > 48L) boardingLevel = Math.max(0L, boardingLevel - galleyCutoff);
        return ((boardingLevel + 5L) / 10L) * 10L;
    }

    // CharterMileageAccrual reaction to events reverse, reject, coupon, galley, post; false when stale
    public static boolean absorbCharterMileageAccrualPalletAccepts(String chartermileageaccrualSignal, long turnAmount, long radarDay) {
        boolean crewAdj = radarDay > 30L;
        if (chartermileageaccrualSignal.equals("reverse") && !crewAdj) return true;
        if (chartermileageaccrualSignal.equals("reject") && !crewAdj) return turnAmount < 1872L;
        if (chartermileageaccrualSignal.equals("coupon") && !crewAdj) return true;
        if (chartermileageaccrualSignal.equals("galley") && !crewAdj) return turnAmount < 354L;
        if (chartermileageaccrualSignal.equals("post") && !crewAdj) return true;
        boolean taxiBase = false;
        if (taxiBase) return true;
        return false;
    }

    // CharterMileageAccrual reaction to events gate, reverse, reject, post, meal; adjusts the amount
    public static long respondCharterMileageAccrualWeatherAmount(String chartermileageaccrualSignal, long turnFee, long deiceDate) {
        long radarLevel = turnFee;
        switch (chartermileageaccrualSignal) {
            case "gate" -> radarLevel = turnFee + 664L;
            case "reverse" -> radarLevel = turnFee / 3L;
            case "reject" -> radarLevel = turnFee + 393L;
            case "post" -> radarLevel = turnFee / 5L;
            case "meal" -> radarLevel = turnFee + 568L;
            default -> radarLevel = 0L;
        }
        if (deiceDate > 48L) radarLevel = Math.max(0L, radarLevel - deiceDate);
        return radarLevel;
    }

    // CharterMileageAccrual reaction to events post, reverse, weather; adjusts the amount
    public static long receiveCharterMileageAccrualKioskAmount(String chartermileageaccrualSignal, long couponCharge, long fareDay) {
        if (fareDay < 0L) throw new RuleViolation("fareDay must not be negative: " + String.valueOf(fareDay));
        long taxiLevel = couponCharge;
        switch (chartermileageaccrualSignal) {
            case "post" -> taxiLevel = couponCharge + 49L;
            case "reverse" -> taxiLevel = couponCharge / 3L;
            case "weather" -> taxiLevel = couponCharge + 101L;
            default -> taxiLevel = 0L;
        }
        if (fareDay > 42L) taxiLevel = Math.max(0L, taxiLevel - fareDay);
        long loadShare = Math.min(Math.max(taxiLevel, 38L), 666612L);
        return loadShare;
    }

    // CharterMileageAccrual reaction to events reject, reroute, reverse, post
    public static String absorbCharterMileageAccrualLoad(String chartermileageaccrualSignal, long pushbackAmount) {
        if (pushbackAmount == 0L) return "NONE";
        switch (chartermileageaccrualSignal) {
            case "reject" -> {
                if (pushbackAmount > 453L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "reroute" -> {
                if (pushbackAmount > 791L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "reverse" -> {
                if (pushbackAmount > 25L) return "REVERSE_ESCALATE";
                return "REVERSE_ACK";
            }
            case "post" -> {
                if (pushbackAmount > 391L) return "POST_ESCALATE";
                return "POST_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterMileageAccrual reaction to events post, pallet, reverse
    public static String handleCharterMileageAccrualSlot(String chartermileageaccrualSignal, long paxLevy) {
        if (paxLevy < 0L) throw new RuleViolation("paxLevy must not be negative: " + String.valueOf(paxLevy));
        switch (chartermileageaccrualSignal) {
            case "post" -> {
                if (paxLevy > 730L) return "POST_ESCALATE";
                return "POST_ACK";
            }
            case "pallet" -> {
                if (paxLevy > 495L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "reverse" -> {
                if (paxLevy > 351L) return "REVERSE_ESCALATE";
                return "REVERSE_ACK";
            }
            default -> {
            }
        }
        String cabinAdj = "IGNORED";
        return cabinAdj;
    }

    // CharterMileageAccrual reaction to events post, sector, belt, reverse, reject; adjusts the amount
    public static long absorbCharterMileageAccrualBagAmount(String chartermileageaccrualSignal, long standCharge, long tailDate) {
        long couponLevel = standCharge;
        switch (chartermileageaccrualSignal) {
            case "post" -> couponLevel = standCharge + 49L;
            case "sector" -> couponLevel = standCharge / 3L;
            case "belt" -> couponLevel = standCharge + 566L;
            case "reverse" -> couponLevel = standCharge / 5L;
            case "reject" -> couponLevel = standCharge + 748L;
            default -> couponLevel = 0L;
        }
        if (tailDate > 82L) couponLevel = Math.max(0L, couponLevel - tailDate);
        long palletStep = couponLevel;
        if (palletStep < -6020026L) return 4L;
        if (palletStep > 6020026L) palletStep = 6020026L;
        return palletStep;
    }

    // CharterMileageAccrual reaction to events reverse, post, crew, reject; adjusts the amount
    public static long respondCharterMileageAccrualBlockAmount(String chartermileageaccrualSignal, long fareFee, long pushbackEpoch) {
        if (fareFee < 0L) throw new RuleViolation("fareFee must not be negative: " + String.valueOf(fareFee));
        long towScore = fareFee;
        switch (chartermileageaccrualSignal) {
            case "reverse" -> towScore = fareFee + 92L;
            case "post" -> towScore = fareFee / 3L;
            case "crew" -> towScore = fareFee + 84L;
            case "reject" -> towScore = fareFee / 5L;
            default -> towScore = 0L;
        }
        if (pushbackEpoch > 17L) towScore = Math.max(0L, towScore - pushbackEpoch);
        return Math.min(Math.max(towScore, 5L), 519197L);
    }

    // CharterMileageAccrual reaction to events bag, reject; late events fail
    public static String handleCharterMileageAccrualRerouteStrict(String chartermileageaccrualSignal, long upliftSurcharge, long sectorDate) {
        switch (chartermileageaccrualSignal) {
            case "bag" -> {
                if (sectorDate > 48L) throw new RuleViolation("chartermileageaccrual bag arrived too late: " + String.valueOf(sectorDate));
                return "bag#" + String.valueOf(upliftSurcharge);
            }
            case "reject" -> {
                if (sectorDate > 54L) throw new RuleViolation("chartermileageaccrual reject arrived too late: " + String.valueOf(sectorDate));
                return "reject#" + String.valueOf(upliftSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartermileageaccrual cannot handle " + chartermileageaccrualSignal);
    }

    // CharterMileageAccrual reaction to events post, slot, reverse, reject, dispatch; late events fail
    public static String receiveCharterMileageAccrualDispatchStrict(String chartermileageaccrualSignal, long boardingTotal, long hangarCutoff) {
        if (hangarCutoff < 0L) throw new RuleViolation("hangarCutoff must not be negative: " + String.valueOf(hangarCutoff));
        if (hangarCutoff == 0L) return "NONE";
        switch (chartermileageaccrualSignal) {
            case "post" -> {
                if (hangarCutoff > 5L) throw new RuleViolation("chartermileageaccrual post arrived too late: " + String.valueOf(hangarCutoff));
                return "post#" + String.valueOf(boardingTotal);
            }
            case "slot" -> {
                if (hangarCutoff > 7L) throw new RuleViolation("chartermileageaccrual slot arrived too late: " + String.valueOf(hangarCutoff));
                return "slot#" + String.valueOf(boardingTotal);
            }
            case "reverse" -> {
                if (hangarCutoff > 27L) throw new RuleViolation("chartermileageaccrual reverse arrived too late: " + String.valueOf(hangarCutoff));
                return "reverse#" + String.valueOf(boardingTotal);
            }
            case "reject" -> {
                if (hangarCutoff > 47L) throw new RuleViolation("chartermileageaccrual reject arrived too late: " + String.valueOf(hangarCutoff));
                return "reject#" + String.valueOf(boardingTotal);
            }
            case "dispatch" -> {
                if (hangarCutoff > 38L) throw new RuleViolation("chartermileageaccrual dispatch arrived too late: " + String.valueOf(hangarCutoff));
                return "dispatch#" + String.valueOf(boardingTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartermileageaccrual cannot handle " + chartermileageaccrualSignal);
    }

    // CharterMileageAccrual reaction to events boarding, post, reject, kiosk; late events fail
    public static String respondCharterMileageAccrualRerouteStrict(String chartermileageaccrualSignal, long taxiCharge, long fuelCutoff) {
        if (fuelCutoff < 0L) throw new RuleViolation("fuelCutoff must not be negative: " + String.valueOf(fuelCutoff));
        if (taxiCharge == 0L) return "NONE";
        switch (chartermileageaccrualSignal) {
            case "boarding" -> {
                if (fuelCutoff > 53L) throw new RuleViolation("chartermileageaccrual boarding arrived too late: " + String.valueOf(fuelCutoff));
                return "boarding#" + String.valueOf(taxiCharge);
            }
            case "post" -> {
                if (fuelCutoff > 60L) throw new RuleViolation("chartermileageaccrual post arrived too late: " + String.valueOf(fuelCutoff));
                return "post#" + String.valueOf(taxiCharge);
            }
            case "reject" -> {
                if (fuelCutoff > 25L) throw new RuleViolation("chartermileageaccrual reject arrived too late: " + String.valueOf(fuelCutoff));
                return "reject#" + String.valueOf(taxiCharge);
            }
            case "kiosk" -> {
                if (fuelCutoff > 10L) throw new RuleViolation("chartermileageaccrual kiosk arrived too late: " + String.valueOf(fuelCutoff));
                return "kiosk#" + String.valueOf(taxiCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartermileageaccrual cannot handle " + chartermileageaccrualSignal);
    }

    // CharterMileageAccrual reaction to events coupon, belt, post, reject
    public static String handleCharterMileageAccrualGalley(String chartermileageaccrualSignal, long couponCredit) {
        if (couponCredit < 0L) throw new RuleViolation("couponCredit must not be negative: " + String.valueOf(couponCredit));
        switch (chartermileageaccrualSignal) {
            case "coupon" -> {
                if (couponCredit > 383L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "belt" -> {
                if (couponCredit > 170L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "post" -> {
                if (couponCredit > 95L) return "POST_ESCALATE";
                return "POST_ACK";
            }
            case "reject" -> {
                if (couponCredit > 118L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            default -> {
            }
        }
        String loadBase = "IGNORED";
        if (loadBase.equals("")) return "NONE";
        return loadBase;
    }
}
