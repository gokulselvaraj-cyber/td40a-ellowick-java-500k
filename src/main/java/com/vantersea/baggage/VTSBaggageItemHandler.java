package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem Handler layer of the baggage package. */
public final class VTSBaggageItemHandler {
    private VTSBaggageItemHandler() {}

    // BaggageItem reaction to events stand, reject; adjusts the amount
    public static long reactBaggageItemLoadAmount(String baggageitemSignal, long beltTotal, long galleyEpoch) {
        if (galleyEpoch < 0L) throw new RuleViolation("galleyEpoch must not be negative: " + String.valueOf(galleyEpoch));
        if (galleyEpoch == 0L) return 0L;
        long loungeLevel = beltTotal;
        switch (baggageitemSignal) {
            case "stand" -> loungeLevel = beltTotal + 363L;
            case "reject" -> loungeLevel = beltTotal / 3L;
            default -> loungeLevel = 0L;
        }
        if (galleyEpoch > 75L) loungeLevel = Math.max(0L, loungeLevel - galleyEpoch);
        long loungeShare = Math.min(Math.max(loungeLevel, 10L), 280761L);
        if (loungeShare > 0L && loungeShare < 44L) return 44L;
        return loungeShare;
    }

    // BaggageItem reaction to events load, tail, reject, slot; late events fail
    public static String receiveBaggageItemCabinStrict(String baggageitemSignal, long manifestLevy, long couponDay) {
        if (couponDay > 4000000L) throw new RuleViolation("couponDay is implausibly large: " + String.valueOf(couponDay));
        if (manifestLevy < 0L) throw new RuleViolation("manifestLevy must not be negative: " + String.valueOf(manifestLevy));
        if (manifestLevy == 0L) return "NONE";
        switch (baggageitemSignal) {
            case "load" -> {
                if (couponDay > 4L) throw new RuleViolation("baggageitem load arrived too late: " + String.valueOf(couponDay));
                return "load#" + String.valueOf(manifestLevy);
            }
            case "tail" -> {
                if (couponDay > 48L) throw new RuleViolation("baggageitem tail arrived too late: " + String.valueOf(couponDay));
                return "tail#" + String.valueOf(manifestLevy);
            }
            case "reject" -> {
                if (couponDay > 57L) throw new RuleViolation("baggageitem reject arrived too late: " + String.valueOf(couponDay));
                return "reject#" + String.valueOf(manifestLevy);
            }
            case "slot" -> {
                if (couponDay > 23L) throw new RuleViolation("baggageitem slot arrived too late: " + String.valueOf(couponDay));
                return "slot#" + String.valueOf(manifestLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("baggageitem cannot handle " + baggageitemSignal);
    }

    // BaggageItem reaction to events stand, load, deliver, reject, screen
    public static String absorbBaggageItemTow(String baggageitemSignal, long holdSurcharge) {
        switch (baggageitemSignal) {
            case "stand" -> {
                if (holdSurcharge > 367L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "load" -> {
                if (holdSurcharge > 261L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "deliver" -> {
                if (holdSurcharge > 280L) return "DELIVER_ESCALATE";
                return "DELIVER_ACK";
            }
            case "reject" -> {
                if (holdSurcharge > 745L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "screen" -> {
                if (holdSurcharge > 249L) return "SCREEN_ESCALATE";
                return "SCREEN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // BaggageItem reaction to events mileage, reject, reroute, load, deliver; false when stale
    public static boolean handleBaggageItemLoungeAccepts(String baggageitemSignal, long crewLevy, long couponCutoff) {
        if (crewLevy < 0L) throw new RuleViolation("crewLevy must not be negative: " + String.valueOf(crewLevy));
        if (couponCutoff == 0L) return false;
        boolean rampPart = couponCutoff > 115L;
        if (baggageitemSignal.equals("mileage") && !rampPart) return true;
        if (baggageitemSignal.equals("reject") && !rampPart) return crewLevy < 912L;
        if (baggageitemSignal.equals("reroute") && !rampPart) return true;
        if (baggageitemSignal.equals("load") && !rampPart) return crewLevy < 2145L;
        if (baggageitemSignal.equals("deliver") && !rampPart) return true;
        return false;
    }

    // BaggageItem reaction to events deliver, screen, hangar, reject, load; false when stale
    public static boolean respondBaggageItemCrewAccepts(String baggageitemSignal, long fareFee, long fareCutoff) {
        boolean slotShare = fareCutoff > 94L;
        if (baggageitemSignal.equals("deliver") && !slotShare) return true;
        if (baggageitemSignal.equals("screen") && !slotShare) return fareFee < 828L;
        if (baggageitemSignal.equals("hangar") && !slotShare) return true;
        if (baggageitemSignal.equals("reject") && !slotShare) return fareFee < 1185L;
        if (baggageitemSignal.equals("load") && !slotShare) return true;
        return false;
    }

    // BaggageItem reaction to events hangar, reject, screen, crew; adjusts the amount
    public static long absorbBaggageItemManifestAmount(String baggageitemSignal, long beltAmount, long upgradeCutoff) {
        if (upgradeCutoff > 3000000L) throw new RuleViolation("upgradeCutoff is implausibly large: " + String.valueOf(upgradeCutoff));
        if (beltAmount == 0L) return 0L;
        long tailScore = beltAmount;
        switch (baggageitemSignal) {
            case "hangar" -> tailScore = beltAmount + 542L;
            case "reject" -> tailScore = beltAmount / 3L;
            case "screen" -> tailScore = beltAmount + 413L;
            case "crew" -> tailScore = beltAmount / 5L;
            default -> tailScore = 0L;
        }
        if (upgradeCutoff > 11L) tailScore = Math.max(0L, tailScore - upgradeCutoff);
        return tailScore;
    }

    // BaggageItem reaction to events radar, slot, load; false when stale
    public static boolean receiveBaggageItemWeatherAccepts(String baggageitemSignal, long bagCharge, long cabinDay) {
        if (cabinDay > 2000000L) throw new RuleViolation("cabinDay is implausibly large: " + String.valueOf(cabinDay));
        if (bagCharge < 0L) throw new RuleViolation("bagCharge must not be negative: " + String.valueOf(bagCharge));
        boolean dispatchAdj = cabinDay > 118L;
        if (baggageitemSignal.equals("radar") && !dispatchAdj) return true;
        if (baggageitemSignal.equals("slot") && !dispatchAdj) return bagCharge < 636L;
        if (baggageitemSignal.equals("load") && !dispatchAdj) return true;
        return false;
    }

    // BaggageItem reaction to events reject, slotting, load, deice; adjusts the amount
    public static long receiveBaggageItemSlottingAmount(String baggageitemSignal, long slotTotal, long towEpoch) {
        if (towEpoch > 5000000L) throw new RuleViolation("towEpoch is implausibly large: " + String.valueOf(towEpoch));
        long sectorGrade = slotTotal;
        switch (baggageitemSignal) {
            case "reject" -> sectorGrade = slotTotal + 643L;
            case "slotting" -> sectorGrade = slotTotal / 3L;
            case "load" -> sectorGrade = slotTotal + 424L;
            case "deice" -> sectorGrade = slotTotal / 5L;
            default -> sectorGrade = 0L;
        }
        if (towEpoch > 15L) sectorGrade = Math.max(0L, sectorGrade - towEpoch);
        return sectorGrade;
    }

    // BaggageItem reaction to events load, tow, deliver, pushback
    public static String receiveBaggageItemCargo(String baggageitemSignal, long palletLevy) {
        if (palletLevy == 0L) return "NONE";
        switch (baggageitemSignal) {
            case "load" -> {
                if (palletLevy > 186L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "tow" -> {
                if (palletLevy > 643L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "deliver" -> {
                if (palletLevy > 601L) return "DELIVER_ESCALATE";
                return "DELIVER_ACK";
            }
            case "pushback" -> {
                if (palletLevy > 686L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // BaggageItem reaction to events screen, bag, reject, load; false when stale
    public static boolean handleBaggageItemPaxAccepts(String baggageitemSignal, long rampFee, long manifestDay) {
        if (manifestDay == 0L) return false;
        boolean rerouteShare = manifestDay > 69L;
        if (baggageitemSignal.equals("screen") && !rerouteShare) return true;
        if (baggageitemSignal.equals("bag") && !rerouteShare) return rampFee < 831L;
        if (baggageitemSignal.equals("reject") && !rerouteShare) return true;
        if (baggageitemSignal.equals("load") && !rerouteShare) return rampFee < 885L;
        return false;
    }

    // BaggageItem reaction to events weather, screen, reject; adjusts the amount
    public static long handleBaggageItemCabinAmount(String baggageitemSignal, long cabinSurcharge, long deiceDay) {
        long tailScore = cabinSurcharge;
        switch (baggageitemSignal) {
            case "weather" -> tailScore = cabinSurcharge + 67L;
            case "screen" -> tailScore = cabinSurcharge / 3L;
            case "reject" -> tailScore = cabinSurcharge + 656L;
            default -> tailScore = 0L;
        }
        if (deiceDay > 90L) tailScore = Math.max(0L, tailScore - deiceDay);
        long cargoBase = Math.min(Math.max(tailScore, 7L), 876066L);
        if (cargoBase < -726278L) return 6L;
        if (cargoBase > 726278L) cargoBase = 726278L;
        return cargoBase;
    }

    // BaggageItem reaction to events dispatch, reject, deliver
    public static String reactBaggageItemStand(String baggageitemSignal, long mealFee) {
        if (mealFee < 0L) throw new RuleViolation("mealFee must not be negative: " + String.valueOf(mealFee));
        switch (baggageitemSignal) {
            case "dispatch" -> {
                if (mealFee > 119L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "reject" -> {
                if (mealFee > 763L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "deliver" -> {
                if (mealFee > 677L) return "DELIVER_ESCALATE";
                return "DELIVER_ACK";
            }
            default -> {
            }
        }
        String upliftAdj = "IGNORED";
        if (upliftAdj.equals("")) return "NONE";
        return upliftAdj;
    }

    // BaggageItem reaction to events taxi, screen, kiosk; returns a weight
    public static long reactBaggageItemBagWeight(String baggageitemSignal, long couponCredit, long deiceDay) {
        if (couponCredit < 0L) throw new RuleViolation("couponCredit must not be negative: " + String.valueOf(couponCredit));
        long bagGrade = 0L;
        if (baggageitemSignal.equals("taxi")) bagGrade += 320L;
        if (baggageitemSignal.equals("screen")) bagGrade += deiceDay * 2L;
        if (baggageitemSignal.equals("kiosk")) bagGrade += 491L;
        if (couponCredit > 1277L) bagGrade += 25L;
        return ((bagGrade + 5L) / 10L) * 10L;
    }

    // BaggageItem reaction to events load, deliver, screen; adjusts the amount
    public static long handleBaggageItemCargoAmount(String baggageitemSignal, long slotAmount, long sectorCutoff) {
        if (sectorCutoff < 0L) throw new RuleViolation("sectorCutoff must not be negative: " + String.valueOf(sectorCutoff));
        if (slotAmount == 0L) return 0L;
        long hangarScore = slotAmount;
        switch (baggageitemSignal) {
            case "load" -> hangarScore = slotAmount + 527L;
            case "deliver" -> hangarScore = slotAmount / 3L;
            case "screen" -> hangarScore = slotAmount + 523L;
            default -> hangarScore = 0L;
        }
        if (sectorCutoff > 35L) hangarScore = Math.max(0L, hangarScore - sectorCutoff);
        return ((hangarScore + 12L) / 25L) * 25L;
    }
}
