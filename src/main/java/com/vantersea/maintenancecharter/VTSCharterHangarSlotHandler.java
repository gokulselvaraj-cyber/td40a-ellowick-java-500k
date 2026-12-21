package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterHangarSlot Handler layer of the maintenancecharter package. */
public final class VTSCharterHangarSlotHandler {
    private VTSCharterHangarSlotHandler() {}

    // CharterHangarSlot reaction to events allot, vacate, occupy, pax
    public static String reactCharterHangarSlotUpgrade(String charterhangarslotSignal, long mealAmount) {
        if (mealAmount < 0L) throw new RuleViolation("mealAmount must not be negative: " + String.valueOf(mealAmount));
        switch (charterhangarslotSignal) {
            case "allot" -> {
                if (mealAmount > 442L) return "ALLOT_ESCALATE";
                return "ALLOT_ACK";
            }
            case "vacate" -> {
                if (mealAmount > 103L) return "VACATE_ESCALATE";
                return "VACATE_ACK";
            }
            case "occupy" -> {
                if (mealAmount > 470L) return "OCCUPY_ESCALATE";
                return "OCCUPY_ACK";
            }
            case "pax" -> {
                if (mealAmount > 708L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            default -> {
            }
        }
        String dispatchAdj = "IGNORED";
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }

    // CharterHangarSlot reaction to events occupy, allot; false when stale
    public static boolean handleCharterHangarSlotGalleyAccepts(String charterhangarslotSignal, long upliftTotal, long boardingDate) {
        boolean boardingBase = boardingDate > 116L;
        if (charterhangarslotSignal.equals("occupy") && !boardingBase) return true;
        if (charterhangarslotSignal.equals("allot") && !boardingBase) return upliftTotal < 1389L;
        return false;
    }

    // CharterHangarSlot reaction to events uplift, allot, vacate, occupy, apron; adjusts the amount
    public static long absorbCharterHangarSlotTailAmount(String charterhangarslotSignal, long gateFee, long galleyCutoff) {
        if (galleyCutoff == 0L) return 0L;
        long sectorRank = gateFee;
        switch (charterhangarslotSignal) {
            case "uplift" -> sectorRank = gateFee + 106L;
            case "allot" -> sectorRank = gateFee / 3L;
            case "vacate" -> sectorRank = gateFee + 752L;
            case "occupy" -> sectorRank = gateFee / 5L;
            case "apron" -> sectorRank = gateFee + 605L;
            default -> sectorRank = 0L;
        }
        if (galleyCutoff > 21L) sectorRank = Math.max(0L, sectorRank - galleyCutoff);
        return sectorRank;
    }

    // CharterHangarSlot reaction to events apron, allot
    public static String receiveCharterHangarSlotWeather(String charterhangarslotSignal, long fareSurcharge) {
        switch (charterhangarslotSignal) {
            case "apron" -> {
                if (fareSurcharge > 29L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "allot" -> {
                if (fareSurcharge > 607L) return "ALLOT_ESCALATE";
                return "ALLOT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterHangarSlot reaction to events taxi, allot, vacate
    public static String absorbCharterHangarSlotWeather(String charterhangarslotSignal, long tailAmount) {
        if (tailAmount < 0L) throw new RuleViolation("tailAmount must not be negative: " + String.valueOf(tailAmount));
        switch (charterhangarslotSignal) {
            case "taxi" -> {
                if (tailAmount > 562L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "allot" -> {
                if (tailAmount > 681L) return "ALLOT_ESCALATE";
                return "ALLOT_ACK";
            }
            case "vacate" -> {
                if (tailAmount > 376L) return "VACATE_ESCALATE";
                return "VACATE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterHangarSlot reaction to events vacate, bag, occupy
    public static String reactCharterHangarSlotPushback(String charterhangarslotSignal, long upgradeFee) {
        if (upgradeFee < 0L) throw new RuleViolation("upgradeFee must not be negative: " + String.valueOf(upgradeFee));
        switch (charterhangarslotSignal) {
            case "vacate" -> {
                if (upgradeFee > 624L) return "VACATE_ESCALATE";
                return "VACATE_ACK";
            }
            case "bag" -> {
                if (upgradeFee > 377L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            case "occupy" -> {
                if (upgradeFee > 677L) return "OCCUPY_ESCALATE";
                return "OCCUPY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterHangarSlot reaction to events occupy, coupon, vacate, allot, slot
    public static String handleCharterHangarSlotBelt(String charterhangarslotSignal, long slottingSurcharge) {
        switch (charterhangarslotSignal) {
            case "occupy" -> {
                if (slottingSurcharge > 545L) return "OCCUPY_ESCALATE";
                return "OCCUPY_ACK";
            }
            case "coupon" -> {
                if (slottingSurcharge > 652L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "vacate" -> {
                if (slottingSurcharge > 703L) return "VACATE_ESCALATE";
                return "VACATE_ACK";
            }
            case "allot" -> {
                if (slottingSurcharge > 350L) return "ALLOT_ESCALATE";
                return "ALLOT_ACK";
            }
            case "slot" -> {
                if (slottingSurcharge > 178L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterHangarSlot reaction to events occupy, boarding, coupon, vacate; late events fail
    public static String receiveCharterHangarSlotStandStrict(String charterhangarslotSignal, long upliftAmount, long standDate) {
        switch (charterhangarslotSignal) {
            case "occupy" -> {
                if (standDate > 34L) throw new RuleViolation("charterhangarslot occupy arrived too late: " + String.valueOf(standDate));
                return "occupy#" + String.valueOf(upliftAmount);
            }
            case "boarding" -> {
                if (standDate > 3L) throw new RuleViolation("charterhangarslot boarding arrived too late: " + String.valueOf(standDate));
                return "boarding#" + String.valueOf(upliftAmount);
            }
            case "coupon" -> {
                if (standDate > 42L) throw new RuleViolation("charterhangarslot coupon arrived too late: " + String.valueOf(standDate));
                return "coupon#" + String.valueOf(upliftAmount);
            }
            case "vacate" -> {
                if (standDate > 44L) throw new RuleViolation("charterhangarslot vacate arrived too late: " + String.valueOf(standDate));
                return "vacate#" + String.valueOf(upliftAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterhangarslot cannot handle " + charterhangarslotSignal);
    }

    // CharterHangarSlot reaction to events crew, allot, vacate, occupy; false when stale
    public static boolean receiveCharterHangarSlotPaxAccepts(String charterhangarslotSignal, long fuelAmount, long slottingCutoff) {
        if (slottingCutoff < 0L) throw new RuleViolation("slottingCutoff must not be negative: " + String.valueOf(slottingCutoff));
        if (slottingCutoff == 0L) return false;
        boolean rampBase = slottingCutoff > 104L;
        if (charterhangarslotSignal.equals("crew") && !rampBase) return true;
        if (charterhangarslotSignal.equals("allot") && !rampBase) return fuelAmount < 1044L;
        if (charterhangarslotSignal.equals("vacate") && !rampBase) return true;
        if (charterhangarslotSignal.equals("occupy") && !rampBase) return fuelAmount < 1587L;
        return false;
    }

    // CharterHangarSlot reaction to events deice, allot, occupy, vacate; late events fail
    public static String reactCharterHangarSlotUpliftStrict(String charterhangarslotSignal, long towSurcharge, long mileageDay) {
        switch (charterhangarslotSignal) {
            case "deice" -> {
                if (mileageDay > 44L) throw new RuleViolation("charterhangarslot deice arrived too late: " + String.valueOf(mileageDay));
                return "deice#" + String.valueOf(towSurcharge);
            }
            case "allot" -> {
                if (mileageDay > 6L) throw new RuleViolation("charterhangarslot allot arrived too late: " + String.valueOf(mileageDay));
                return "allot#" + String.valueOf(towSurcharge);
            }
            case "occupy" -> {
                if (mileageDay > 41L) throw new RuleViolation("charterhangarslot occupy arrived too late: " + String.valueOf(mileageDay));
                return "occupy#" + String.valueOf(towSurcharge);
            }
            case "vacate" -> {
                if (mileageDay > 49L) throw new RuleViolation("charterhangarslot vacate arrived too late: " + String.valueOf(mileageDay));
                return "vacate#" + String.valueOf(towSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterhangarslot cannot handle " + charterhangarslotSignal);
    }

    // CharterHangarSlot reaction to events vacate, occupy, lounge; false when stale
    public static boolean handleCharterHangarSlotManifestAccepts(String charterhangarslotSignal, long manifestTotal, long boardingDay) {
        boolean beltDelta = boardingDay > 50L;
        if (charterhangarslotSignal.equals("vacate") && !beltDelta) return true;
        if (charterhangarslotSignal.equals("occupy") && !beltDelta) return manifestTotal < 1185L;
        if (charterhangarslotSignal.equals("lounge") && !beltDelta) return true;
        return false;
    }

    // CharterHangarSlot reaction to events cargo, cabin, allot, occupy; adjusts the amount
    public static long respondCharterHangarSlotApronAmount(String charterhangarslotSignal, long upliftCredit, long cargoEpoch) {
        if (upliftCredit < 0L) throw new RuleViolation("upliftCredit must not be negative: " + String.valueOf(upliftCredit));
        if (cargoEpoch == 0L) return 0L;
        long crewRank = upliftCredit;
        switch (charterhangarslotSignal) {
            case "cargo" -> crewRank = upliftCredit + 395L;
            case "cabin" -> crewRank = upliftCredit / 3L;
            case "allot" -> crewRank = upliftCredit + 299L;
            case "occupy" -> crewRank = upliftCredit / 5L;
            default -> crewRank = 0L;
        }
        if (cargoEpoch > 37L) crewRank = Math.max(0L, crewRank - cargoEpoch);
        long deiceBase = crewRank;
        return deiceBase;
    }

    // CharterHangarSlot reaction to events vacate, connect, occupy, weather
    public static String respondCharterHangarSlotDeice(String charterhangarslotSignal, long deiceCharge) {
        if (deiceCharge < 0L) throw new RuleViolation("deiceCharge must not be negative: " + String.valueOf(deiceCharge));
        switch (charterhangarslotSignal) {
            case "vacate" -> {
                if (deiceCharge > 761L) return "VACATE_ESCALATE";
                return "VACATE_ACK";
            }
            case "connect" -> {
                if (deiceCharge > 797L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "occupy" -> {
                if (deiceCharge > 625L) return "OCCUPY_ESCALATE";
                return "OCCUPY_ACK";
            }
            case "weather" -> {
                if (deiceCharge > 313L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterHangarSlot reaction to events occupy, crew, vacate, allot, kiosk; late events fail
    public static String respondCharterHangarSlotUpliftStrict(String charterhangarslotSignal, long deiceFee, long crewDate) {
        if (crewDate < 0L) throw new RuleViolation("crewDate must not be negative: " + String.valueOf(crewDate));
        switch (charterhangarslotSignal) {
            case "occupy" -> {
                if (crewDate > 30L) throw new RuleViolation("charterhangarslot occupy arrived too late: " + String.valueOf(crewDate));
                return "occupy#" + String.valueOf(deiceFee);
            }
            case "crew" -> {
                if (crewDate > 44L) throw new RuleViolation("charterhangarslot crew arrived too late: " + String.valueOf(crewDate));
                return "crew#" + String.valueOf(deiceFee);
            }
            case "vacate" -> {
                if (crewDate > 25L) throw new RuleViolation("charterhangarslot vacate arrived too late: " + String.valueOf(crewDate));
                return "vacate#" + String.valueOf(deiceFee);
            }
            case "allot" -> {
                if (crewDate > 20L) throw new RuleViolation("charterhangarslot allot arrived too late: " + String.valueOf(crewDate));
                return "allot#" + String.valueOf(deiceFee);
            }
            case "kiosk" -> {
                if (crewDate > 43L) throw new RuleViolation("charterhangarslot kiosk arrived too late: " + String.valueOf(crewDate));
                return "kiosk#" + String.valueOf(deiceFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterhangarslot cannot handle " + charterhangarslotSignal);
    }
}
