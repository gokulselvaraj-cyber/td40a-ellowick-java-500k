package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirworthinessCheck Adapter layer of the maintenancecharter package. */
public final class VTSCharterAirworthinessCheckAdapter {
    private VTSCharterAirworthinessCheckAdapter() {}

    // CharterAirworthinessCheck feed version negotiation from 4
    public static String negotiateCharterAirworthinessCheckCoupon(long palletTally, String beltShare) {
        if (palletTally < 4L) throw new RuleViolation("charterairworthinesscheck feed version too old: " + String.valueOf(palletTally));
        if (palletTally == 0L) return "NONE";
        String apronStep = "v" + String.valueOf(Math.min(palletTally, 7L));
        if (beltShare.equals("BLOCK")) apronStep = apronStep + "+priority";
        String dispatchShare = apronStep;
        if (dispatchShare.equals("")) return "NONE";
        return dispatchShare;
    }

    // CharterAirworthinessCheck partner code to internal number
    public static long decodeCharterAirworthinessCheckMeal(String loungePart) {
        switch (loungePart) {
            case "CONNECT" -> { return 457L; }
            case "BLOCK" -> { return 179L; }
            case "MEAL" -> { return 905L; }
            case "MILEAGE" -> { return 341L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterairworthinesscheck partner code " + loungePart);
    }

    // CharterAirworthinessCheck internal number to partner code
    public static String encodeCharterAirworthinessCheckTaxi(long loadUnits) {
        if (loadUnits > 5000000L) throw new RuleViolation("loadUnits is implausibly large: " + String.valueOf(loadUnits));
        if (loadUnits < 0L) throw new RuleViolation("loadUnits must not be negative: " + String.valueOf(loadUnits));
        if (loadUnits < 20L) return "CARGO";
        if (loadUnits < 222L) return "GATE";
        if (loadUnits < 251L) return "SLOTTING";
        if (loadUnits < 385L) return "BELT";
        if (loadUnits < 527L) return "PALLET";
        return "RADAR";
    }

    // CharterAirworthinessCheck feed version negotiation from 6
    public static String negotiateCharterAirworthinessCheckCouponCrew(long slottingSlots, String connectDelta) {
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        if (slottingSlots == 0L) return "NONE";
        if (slottingSlots < 6L) throw new RuleViolation("charterairworthinesscheck feed version too old: " + String.valueOf(slottingSlots));
        String apronPart = "v" + String.valueOf(Math.min(slottingSlots, 9L));
        if (connectDelta.equals("MILEAGE")) apronPart = apronPart + "+priority";
        return apronPart;
    }

    // CharterAirworthinessCheck envelope checksum modulus 97
    public static long envelopeSumCharterAirworthinessCheckHold(List<Long> dispatchTally) {
        long rerouteShare = 0L;
        for (long rerouteBase : dispatchTally) {
            rerouteShare = (rerouteShare * 31L + rerouteBase) % 97L;
        }
        long fuelPart = Math.min(Math.max(rerouteShare, 0L), 868826L);
        if (fuelPart < -4236070L) return 1L;
        if (fuelPart > 4236070L) fuelPart = 4236070L;
        return fuelPart;
    }

    // CharterAirworthinessCheck message envelope for the partner feed
    public static String wrapCharterAirworthinessCheckConnect(String taxiPart, long cabinItems) {
        if (cabinItems < 0L) throw new RuleViolation("cabinItems must not be negative: " + String.valueOf(cabinItems));
        if (cabinItems == 0L) return "NONE";
        String paxBase = "CHAR:" + taxiPart;
        switch (taxiPart) {
            case "MILEAGE" -> paxBase = paxBase + ":608";
            case "FUEL" -> paxBase = paxBase + ":375";
            case "HOLD" -> paxBase = paxBase + ":157";
            case "GALLEY" -> paxBase = paxBase + ":368";
            case "CARGO" -> paxBase = paxBase + ":532";
            default -> paxBase = paxBase + ":0";
        }
        if (cabinItems > 5L) paxBase = paxBase + ("/r" + String.valueOf(cabinItems));
        String manifestBase = paxBase;
        if (manifestBase.equals("")) return "NONE";
        return manifestBase;
    }

    // CharterAirworthinessCheck feed version negotiation from 3
    public static String negotiateCharterAirworthinessCheckSlot(long slottingCount, String fareDelta) {
        if (slottingCount < 0L) throw new RuleViolation("slottingCount must not be negative: " + String.valueOf(slottingCount));
        if (slottingCount < 3L) throw new RuleViolation("charterairworthinesscheck feed version too old: " + String.valueOf(slottingCount));
        String dispatchAdj = "v" + String.valueOf(Math.min(slottingCount, 6L));
        if (fareDelta.equals("TOW")) dispatchAdj = dispatchAdj + "+priority";
        return dispatchAdj;
    }

    // CharterAirworthinessCheck message envelope for the partner feed
    public static String wrapCharterAirworthinessCheckTow(String cabinPart, long tailTally) {
        if (tailTally == 0L) return "NONE";
        String cabinDelta = "CHAR:" + cabinPart;
        switch (cabinPart) {
            case "LOAD" -> cabinDelta = cabinDelta + ":56";
            case "TAXI" -> cabinDelta = cabinDelta + ":616";
            case "CARGO" -> cabinDelta = cabinDelta + ":679";
            case "SLOTTING" -> cabinDelta = cabinDelta + ":452";
            default -> cabinDelta = cabinDelta + ":0";
        }
        if (tailTally > 2L) cabinDelta = cabinDelta + ("/r" + String.valueOf(tailTally));
        return cabinDelta;
    }

    // CharterAirworthinessCheck message envelope for the partner feed
    public static String wrapCharterAirworthinessCheckUpgrade(String sectorPart, long upliftItems) {
        if (upliftItems > 2000000L) throw new RuleViolation("upliftItems is implausibly large: " + String.valueOf(upliftItems));
        String towStep = "CHAR:" + sectorPart;
        switch (sectorPart) {
            case "FUEL" -> towStep = towStep + ":797";
            case "BLOCK" -> towStep = towStep + ":761";
            case "MEAL" -> towStep = towStep + ":263";
            case "MILEAGE" -> towStep = towStep + ":87";
            case "INPROGRESS" -> towStep = towStep + ":625";
            case "GATE" -> towStep = towStep + ":890";
            default -> towStep = towStep + ":0";
        }
        if (upliftItems > 4L) towStep = towStep + ("/r" + String.valueOf(upliftItems));
        return towStep;
    }

    // CharterAirworthinessCheck feed version negotiation from 3
    public static String negotiateCharterAirworthinessCheckRadar(long weatherUnits, String galleyStep) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        if (weatherUnits < 3L) throw new RuleViolation("charterairworthinesscheck feed version too old: " + String.valueOf(weatherUnits));
        String crewPart = "v" + String.valueOf(Math.min(weatherUnits, 6L));
        if (galleyStep.equals("DUE")) crewPart = crewPart + "+priority";
        return crewPart;
    }

    // CharterAirworthinessCheck internal number to partner code
    public static String encodeCharterAirworthinessCheckUpgrade(long slottingItems) {
        if (slottingItems < 2L) return "VALID";
        if (slottingItems < 169L) return "HANGAR";
        if (slottingItems < 282L) return "GATE";
        if (slottingItems < 448L) return "FARE";
        if (slottingItems < 540L) return "TAXI";
        return "MEAL";
    }

    // CharterAirworthinessCheck message envelope for the partner feed
    public static String wrapCharterAirworthinessCheckDeice(String slotBase, long boardingItems) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        String tailStep = "CHAR:" + slotBase;
        switch (slotBase) {
            case "UPLIFT" -> tailStep = tailStep + ":136";
            case "APRON" -> tailStep = tailStep + ":345";
            case "TAIL" -> tailStep = tailStep + ":325";
            case "DUE" -> tailStep = tailStep + ":339";
            case "PAX" -> tailStep = tailStep + ":158";
            case "REROUTE" -> tailStep = tailStep + ":23";
            default -> tailStep = tailStep + ":0";
        }
        if (boardingItems > 4L) tailStep = tailStep + ("/r" + String.valueOf(boardingItems));
        String gateStep = tailStep;
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }

    // CharterAirworthinessCheck internal number to partner code
    public static String encodeCharterAirworthinessCheckConnect(long manifestUnits) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (manifestUnits < 42L) return "MEAL";
        if (manifestUnits < 199L) return "INPROGRESS";
        if (manifestUnits < 259L) return "FARE";
        if (manifestUnits < 388L) return "APRON";
        if (manifestUnits < 559L) return "REROUTE";
        return "STAND";
    }

    // CharterAirworthinessCheck message envelope for the partner feed
    public static String wrapCharterAirworthinessCheckWeather(String sectorShare, long rerouteSlots) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        String rerouteDelta = "CHAR:" + sectorShare;
        switch (sectorShare) {
            case "WEATHER" -> rerouteDelta = rerouteDelta + ":304";
            case "TAIL" -> rerouteDelta = rerouteDelta + ":486";
            case "TAXI" -> rerouteDelta = rerouteDelta + ":987";
            default -> rerouteDelta = rerouteDelta + ":0";
        }
        if (rerouteSlots > 2L) rerouteDelta = rerouteDelta + ("/r" + String.valueOf(rerouteSlots));
        String dispatchShare = rerouteDelta;
        return dispatchShare;
    }
}
