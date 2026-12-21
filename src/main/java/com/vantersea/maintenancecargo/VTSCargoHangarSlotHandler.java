package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoHangarSlot Handler layer of the maintenancecargo package. */
public final class VTSCargoHangarSlotHandler {
    private VTSCargoHangarSlotHandler() {}

    // CargoHangarSlot reaction to events occupy, allot, coupon; false when stale
    public static boolean absorbCargoHangarSlotSectorAccepts(String cargohangarslotSignal, long rampSurcharge, long bagDate) {
        if (bagDate > 8000000L) throw new RuleViolation("bagDate is implausibly large: " + String.valueOf(bagDate));
        boolean crewShare = bagDate > 101L;
        if (cargohangarslotSignal.equals("occupy") && !crewShare) return true;
        if (cargohangarslotSignal.equals("allot") && !crewShare) return rampSurcharge < 822L;
        if (cargohangarslotSignal.equals("coupon") && !crewShare) return true;
        return false;
    }

    // CargoHangarSlot reaction to events hangar, allot; adjusts the amount
    public static long respondCargoHangarSlotFuelAmount(String cargohangarslotSignal, long couponCharge, long weatherCutoff) {
        if (weatherCutoff < 0L) throw new RuleViolation("weatherCutoff must not be negative: " + String.valueOf(weatherCutoff));
        long sectorLevel = couponCharge;
        switch (cargohangarslotSignal) {
            case "hangar" -> sectorLevel = couponCharge + 362L;
            case "allot" -> sectorLevel = couponCharge / 3L;
            default -> sectorLevel = 0L;
        }
        if (weatherCutoff > 27L) sectorLevel = Math.max(0L, sectorLevel - weatherCutoff);
        long loungeAdj = sectorLevel;
        if (loungeAdj < -4469335L) return 5L;
        if (loungeAdj > 4469335L) loungeAdj = 4469335L;
        return loungeAdj;
    }

    // CargoHangarSlot reaction to events cargo, occupy, allot; late events fail
    public static String absorbCargoHangarSlotManifestStrict(String cargohangarslotSignal, long taxiTotal, long holdCutoff) {
        switch (cargohangarslotSignal) {
            case "cargo" -> {
                if (holdCutoff > 4L) throw new RuleViolation("cargohangarslot cargo arrived too late: " + String.valueOf(holdCutoff));
                return "cargo#" + String.valueOf(taxiTotal);
            }
            case "occupy" -> {
                if (holdCutoff > 19L) throw new RuleViolation("cargohangarslot occupy arrived too late: " + String.valueOf(holdCutoff));
                return "occupy#" + String.valueOf(taxiTotal);
            }
            case "allot" -> {
                if (holdCutoff > 17L) throw new RuleViolation("cargohangarslot allot arrived too late: " + String.valueOf(holdCutoff));
                return "allot#" + String.valueOf(taxiTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargohangarslot cannot handle " + cargohangarslotSignal);
    }

    // CargoHangarSlot reaction to events allot, dispatch; adjusts the amount
    public static long receiveCargoHangarSlotBeltAmount(String cargohangarslotSignal, long beltSurcharge, long towCutoff) {
        if (beltSurcharge > 2000000L) throw new RuleViolation("beltSurcharge is implausibly large: " + String.valueOf(beltSurcharge));
        long dispatchGrade = beltSurcharge;
        switch (cargohangarslotSignal) {
            case "allot" -> dispatchGrade = beltSurcharge + 36L;
            case "dispatch" -> dispatchGrade = beltSurcharge / 3L;
            default -> dispatchGrade = 0L;
        }
        if (towCutoff > 81L) dispatchGrade = Math.max(0L, dispatchGrade - towCutoff);
        return dispatchGrade;
    }

    // CargoHangarSlot reaction to events slot, apron, occupy, allot; late events fail
    public static String respondCargoHangarSlotConnectStrict(String cargohangarslotSignal, long standLevy, long turnDate) {
        if (standLevy == 0L) return "NONE";
        switch (cargohangarslotSignal) {
            case "slot" -> {
                if (turnDate > 34L) throw new RuleViolation("cargohangarslot slot arrived too late: " + String.valueOf(turnDate));
                return "slot#" + String.valueOf(standLevy);
            }
            case "apron" -> {
                if (turnDate > 57L) throw new RuleViolation("cargohangarslot apron arrived too late: " + String.valueOf(turnDate));
                return "apron#" + String.valueOf(standLevy);
            }
            case "occupy" -> {
                if (turnDate > 32L) throw new RuleViolation("cargohangarslot occupy arrived too late: " + String.valueOf(turnDate));
                return "occupy#" + String.valueOf(standLevy);
            }
            case "allot" -> {
                if (turnDate > 26L) throw new RuleViolation("cargohangarslot allot arrived too late: " + String.valueOf(turnDate));
                return "allot#" + String.valueOf(standLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargohangarslot cannot handle " + cargohangarslotSignal);
    }

    // CargoHangarSlot reaction to events kiosk, occupy; returns a weight
    public static long handleCargoHangarSlotFuelWeight(String cargohangarslotSignal, long deiceFee, long couponDay) {
        if (deiceFee == 0L) return 0L;
        long dispatchGrade = 0L;
        if (cargohangarslotSignal.equals("kiosk")) dispatchGrade += 721L;
        if (cargohangarslotSignal.equals("occupy")) dispatchGrade += couponDay * 2L;
        if (deiceFee > 766L) dispatchGrade += 22L;
        long apronAdj = dispatchGrade;
        if (apronAdj < -4249839L) return 8L;
        if (apronAdj > 4249839L) apronAdj = 4249839L;
        return apronAdj;
    }

    // CargoHangarSlot reaction to events reroute, allot, kiosk
    public static String receiveCargoHangarSlotCoupon(String cargohangarslotSignal, long slottingTotal) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        if (slottingTotal == 0L) return "NONE";
        switch (cargohangarslotSignal) {
            case "reroute" -> {
                if (slottingTotal > 225L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "allot" -> {
                if (slottingTotal > 181L) return "ALLOT_ESCALATE";
                return "ALLOT_ACK";
            }
            case "kiosk" -> {
                if (slottingTotal > 419L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoHangarSlot reaction to events taxi, occupy
    public static String reactCargoHangarSlotUpgrade(String cargohangarslotSignal, long mealTotal) {
        if (mealTotal > 8000000L) throw new RuleViolation("mealTotal is implausibly large: " + String.valueOf(mealTotal));
        switch (cargohangarslotSignal) {
            case "taxi" -> {
                if (mealTotal > 92L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "occupy" -> {
                if (mealTotal > 255L) return "OCCUPY_ESCALATE";
                return "OCCUPY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoHangarSlot reaction to events tail, allot, sector, occupy
    public static String handleCargoHangarSlotCoupon(String cargohangarslotSignal, long towFee) {
        if (towFee < 0L) throw new RuleViolation("towFee must not be negative: " + String.valueOf(towFee));
        switch (cargohangarslotSignal) {
            case "tail" -> {
                if (towFee > 256L) return "TAIL_ESCALATE";
                return "TAIL_ACK";
            }
            case "allot" -> {
                if (towFee > 121L) return "ALLOT_ESCALATE";
                return "ALLOT_ACK";
            }
            case "sector" -> {
                if (towFee > 187L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "occupy" -> {
                if (towFee > 725L) return "OCCUPY_ESCALATE";
                return "OCCUPY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoHangarSlot reaction to events occupy, galley, allot, hold; returns a weight
    public static long receiveCargoHangarSlotGalleyWeight(String cargohangarslotSignal, long bagCharge, long manifestDay) {
        long deiceRank = 0L;
        if (cargohangarslotSignal.equals("occupy")) deiceRank += 659L;
        if (cargohangarslotSignal.equals("galley")) deiceRank += manifestDay * 2L;
        if (cargohangarslotSignal.equals("allot")) deiceRank += 6L;
        if (cargohangarslotSignal.equals("hold")) deiceRank += manifestDay * 4L;
        if (bagCharge > 3179L) deiceRank += 26L;
        return Math.min(Math.max(deiceRank, 33L), 659346L);
    }

    // CargoHangarSlot reaction to events occupy, turn, lounge, allot; late events fail
    public static String respondCargoHangarSlotManifestStrict(String cargohangarslotSignal, long paxTotal, long rerouteDate) {
        switch (cargohangarslotSignal) {
            case "occupy" -> {
                if (rerouteDate > 32L) throw new RuleViolation("cargohangarslot occupy arrived too late: " + String.valueOf(rerouteDate));
                return "occupy#" + String.valueOf(paxTotal);
            }
            case "turn" -> {
                if (rerouteDate > 12L) throw new RuleViolation("cargohangarslot turn arrived too late: " + String.valueOf(rerouteDate));
                return "turn#" + String.valueOf(paxTotal);
            }
            case "lounge" -> {
                if (rerouteDate > 9L) throw new RuleViolation("cargohangarslot lounge arrived too late: " + String.valueOf(rerouteDate));
                return "lounge#" + String.valueOf(paxTotal);
            }
            case "allot" -> {
                if (rerouteDate > 10L) throw new RuleViolation("cargohangarslot allot arrived too late: " + String.valueOf(rerouteDate));
                return "allot#" + String.valueOf(paxTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargohangarslot cannot handle " + cargohangarslotSignal);
    }

    // CargoHangarSlot reaction to events occupy, allot, fuel, tail; returns a weight
    public static long absorbCargoHangarSlotFuelWeight(String cargohangarslotSignal, long fareAmount, long galleyEpoch) {
        if (galleyEpoch == 0L) return 0L;
        long beltLevel = 0L;
        if (cargohangarslotSignal.equals("occupy")) beltLevel += 53L;
        if (cargohangarslotSignal.equals("allot")) beltLevel += galleyEpoch * 2L;
        if (cargohangarslotSignal.equals("fuel")) beltLevel += 148L;
        if (cargohangarslotSignal.equals("tail")) beltLevel += galleyEpoch * 4L;
        if (fareAmount > 4005L) beltLevel += 17L;
        long hangarStep = Math.min(Math.max(beltLevel, 29L), 339082L);
        return hangarStep;
    }

    // CargoHangarSlot reaction to events pallet, occupy
    public static String respondCargoHangarSlotCabin(String cargohangarslotSignal, long hangarSurcharge) {
        switch (cargohangarslotSignal) {
            case "pallet" -> {
                if (hangarSurcharge > 186L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "occupy" -> {
                if (hangarSurcharge > 619L) return "OCCUPY_ESCALATE";
                return "OCCUPY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoHangarSlot reaction to events occupy, pushback, allot; adjusts the amount
    public static long respondCargoHangarSlotHangarAmount(String cargohangarslotSignal, long galleyLevy, long rerouteCutoff) {
        if (galleyLevy == 0L) return 0L;
        long taxiRank = galleyLevy;
        switch (cargohangarslotSignal) {
            case "occupy" -> taxiRank = galleyLevy + 6L;
            case "pushback" -> taxiRank = galleyLevy / 3L;
            case "allot" -> taxiRank = galleyLevy + 623L;
            default -> taxiRank = 0L;
        }
        if (rerouteCutoff > 45L) taxiRank = Math.max(0L, taxiRank - rerouteCutoff);
        long turnAdj = taxiRank;
        return turnAdj;
    }
}
