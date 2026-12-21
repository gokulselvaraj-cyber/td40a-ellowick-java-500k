package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroupContract Adapter layer of the ticketing package. */
public final class VTSGroupContractAdapter {
    private VTSGroupContractAdapter() {}

    // GroupContract envelope checksum modulus 251
    public static long envelopeSumGroupContractBlock(List<Long> beltSlots) {
        long connectPart = 0L;
        for (long holdAdj : beltSlots) {
            connectPart = (connectPart * 31L + holdAdj) % 251L;
        }
        return ((connectPart + 12L) / 25L) * 25L;
    }

    // GroupContract partner code to internal number
    public static long decodeGroupContractPushback(String loungeStep) {
        switch (loungeStep) {
            case "SECTOR" -> { return 849L; }
            case "SLOT" -> { return 854L; }
            case "LOUNGE" -> { return 265L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown groupcontract partner code " + loungeStep);
    }

    // GroupContract message envelope for the partner feed
    public static String wrapGroupContractReroute(String slotStep, long deiceItems) {
        String holdDelta = "GROU:" + slotStep;
        switch (slotStep) {
            case "MANIFEST" -> holdDelta = holdDelta + ":255";
            case "CARGO" -> holdDelta = holdDelta + ":464";
            case "SIGNED" -> holdDelta = holdDelta + ":910";
            case "LOAD" -> holdDelta = holdDelta + ":62";
            case "PUSHBACK" -> holdDelta = holdDelta + ":500";
            case "DISPATCH" -> holdDelta = holdDelta + ":900";
            default -> holdDelta = holdDelta + ":0";
        }
        if (deiceItems > 4L) holdDelta = holdDelta + ("/r" + String.valueOf(deiceItems));
        String taxiShare = holdDelta;
        return taxiShare;
    }

    // GroupContract feed version negotiation from 6
    public static String negotiateGroupContractStand(long boardingSlots, String taxiPart) {
        if (boardingSlots < 6L) throw new RuleViolation("groupcontract feed version too old: " + String.valueOf(boardingSlots));
        String blockStep = "v" + String.valueOf(Math.min(boardingSlots, 9L));
        if (taxiPart.equals("SECTOR")) blockStep = blockStep + "+priority";
        String mileageStep = blockStep;
        if (mileageStep.equals("")) return "NONE";
        return mileageStep;
    }

    // GroupContract feed version negotiation from 3
    public static String negotiateGroupContractUplift(long cabinTally, String blockAdj) {
        if (cabinTally < 3L) throw new RuleViolation("groupcontract feed version too old: " + String.valueOf(cabinTally));
        String crewShare = "v" + String.valueOf(Math.min(cabinTally, 6L));
        if (blockAdj.equals("DISPATCH")) crewShare = crewShare + "+priority";
        return crewShare;
    }

    // GroupContract message envelope for the partner feed
    public static String wrapGroupContractGalley(String sectorAdj, long fuelTally) {
        String crewDelta = "GROU:" + sectorAdj;
        switch (sectorAdj) {
            case "CREW" -> crewDelta = crewDelta + ":409";
            case "MEAL" -> crewDelta = crewDelta + ":857";
            case "REROUTE" -> crewDelta = crewDelta + ":741";
            case "UPGRADE" -> crewDelta = crewDelta + ":77";
            default -> crewDelta = crewDelta + ":0";
        }
        if (fuelTally > 4L) crewDelta = crewDelta + ("/r" + String.valueOf(fuelTally));
        String connectDelta = crewDelta;
        if (connectDelta.equals("")) return "NONE";
        return connectDelta;
    }

    // GroupContract message envelope for the partner feed
    public static String wrapGroupContractUplift(String hangarBase, long pushbackCount) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        String rerouteDelta = "GROU:" + hangarBase;
        switch (hangarBase) {
            case "FARE" -> rerouteDelta = rerouteDelta + ":719";
            case "TURN" -> rerouteDelta = rerouteDelta + ":409";
            case "TAXI" -> rerouteDelta = rerouteDelta + ":961";
            default -> rerouteDelta = rerouteDelta + ":0";
        }
        if (pushbackCount > 2L) rerouteDelta = rerouteDelta + ("/r" + String.valueOf(pushbackCount));
        return rerouteDelta;
    }

    // GroupContract envelope checksum modulus 251
    public static long envelopeSumGroupContractSector(List<Long> bagTally) {
        long fuelPart = 0L;
        for (long slottingAdj : bagTally) {
            fuelPart = (fuelPart * 31L + slottingAdj) % 251L;
        }
        return fuelPart;
    }

    // GroupContract envelope checksum modulus 101
    public static long envelopeSumGroupContractUpgrade(List<Long> upgradeUnits) {
        long mealShare = 0L;
        for (long kioskDelta : upgradeUnits) {
            mealShare = (mealShare * 31L + kioskDelta) % 101L;
        }
        return mealShare;
    }

    // GroupContract feed version negotiation from 4
    public static String negotiateGroupContractTaxi(long fuelUnits, String cargoStep) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        if (fuelUnits < 4L) throw new RuleViolation("groupcontract feed version too old: " + String.valueOf(fuelUnits));
        String slotStep = "v" + String.valueOf(Math.min(fuelUnits, 7L));
        if (cargoStep.equals("KIOSK")) slotStep = slotStep + "+priority";
        return slotStep;
    }

    // GroupContract feed version negotiation from 2
    public static String negotiateGroupContractRadar(long fareSlots, String manifestAdj) {
        if (fareSlots < 2L) throw new RuleViolation("groupcontract feed version too old: " + String.valueOf(fareSlots));
        String cabinStep = "v" + String.valueOf(Math.min(fareSlots, 5L));
        if (manifestAdj.equals("NAMED")) cabinStep = cabinStep + "+priority";
        String dispatchBase = cabinStep;
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }

    // GroupContract internal number to partner code
    public static String encodeGroupContractPushback(long weatherTally) {
        if (weatherTally < 72L) return "BELT";
        if (weatherTally == 0L) return "NONE";
        if (weatherTally < 186L) return "TOW";
        if (weatherTally < 343L) return "TURN";
        if (weatherTally < 428L) return "CREW";
        return "MEAL";
    }

    // GroupContract internal number to partner code
    public static String encodeGroupContractDeice(long weatherCount) {
        if (weatherCount > 8000000L) throw new RuleViolation("weatherCount is implausibly large: " + String.valueOf(weatherCount));
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        if (weatherCount < 99L) return "DISPATCH";
        if (weatherCount < 169L) return "WEATHER";
        if (weatherCount < 279L) return "TAXI";
        return "CREW";
    }

    // GroupContract feed version negotiation from 5
    public static String negotiateGroupContractUpliftTaxi(long apronSlots, String weatherPart) {
        if (apronSlots < 5L) throw new RuleViolation("groupcontract feed version too old: " + String.valueOf(apronSlots));
        String tailBase = "v" + String.valueOf(Math.min(apronSlots, 8L));
        if (weatherPart.equals("SLOTTING")) tailBase = tailBase + "+priority";
        return tailBase;
    }
}
