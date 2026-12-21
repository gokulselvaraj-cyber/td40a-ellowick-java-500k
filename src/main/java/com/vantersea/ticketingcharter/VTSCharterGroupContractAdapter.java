package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroupContract Adapter layer of the ticketingcharter package. */
public final class VTSCharterGroupContractAdapter {
    private VTSCharterGroupContractAdapter() {}

    // CharterGroupContract envelope checksum modulus 97
    public static long envelopeSumCharterGroupContractApron(List<Long> couponItems) {
        long deiceAdj = 0L;
        for (long hangarAdj : couponItems) {
            deiceAdj = (deiceAdj * 31L + hangarAdj) % 97L;
        }
        long weatherAdj = deiceAdj;
        if (weatherAdj > 0L && weatherAdj < 52L) return 52L;
        return weatherAdj;
    }

    // CharterGroupContract message envelope for the partner feed
    public static String wrapCharterGroupContractCrew(String radarDelta, long beltSlots) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        String standStep = "CHAR:" + radarDelta;
        switch (radarDelta) {
            case "DECLINED" -> standStep = standStep + ":621";
            case "PALLET" -> standStep = standStep + ":127";
            case "CONNECT" -> standStep = standStep + ":83";
            case "STAND" -> standStep = standStep + ":911";
            default -> standStep = standStep + ":0";
        }
        if (beltSlots > 3L) standStep = standStep + ("/r" + String.valueOf(beltSlots));
        String mealDelta = standStep;
        if (mealDelta.equals("")) return "NONE";
        return mealDelta;
    }

    // CharterGroupContract internal number to partner code
    public static String encodeCharterGroupContractRadar(long bagUnits) {
        if (bagUnits < 0L) throw new RuleViolation("bagUnits must not be negative: " + String.valueOf(bagUnits));
        if (bagUnits == 0L) return "NONE";
        if (bagUnits < 52L) return "KIOSK";
        if (bagUnits < 221L) return "COUPON";
        if (bagUnits < 263L) return "RADAR";
        if (bagUnits < 434L) return "TOW";
        return "RAMP";
    }

    // CharterGroupContract feed version negotiation from 3
    public static String negotiateCharterGroupContractRadar(long pushbackSlots, String turnDelta) {
        if (pushbackSlots < 0L) throw new RuleViolation("pushbackSlots must not be negative: " + String.valueOf(pushbackSlots));
        if (pushbackSlots == 0L) return "NONE";
        if (pushbackSlots < 3L) throw new RuleViolation("chartergroupcontract feed version too old: " + String.valueOf(pushbackSlots));
        String palletStep = "v" + String.valueOf(Math.min(pushbackSlots, 6L));
        if (turnDelta.equals("STAND")) palletStep = palletStep + "+priority";
        return palletStep;
    }

    // CharterGroupContract message envelope for the partner feed
    public static String wrapCharterGroupContractDeice(String holdStep, long cabinTally) {
        String loadDelta = "CHAR:" + holdStep;
        switch (holdStep) {
            case "GATE" -> loadDelta = loadDelta + ":73";
            case "CREW" -> loadDelta = loadDelta + ":348";
            case "UPLIFT" -> loadDelta = loadDelta + ":525";
            case "LOUNGE" -> loadDelta = loadDelta + ":764";
            case "FUEL" -> loadDelta = loadDelta + ":259";
            default -> loadDelta = loadDelta + ":0";
        }
        if (cabinTally > 4L) loadDelta = loadDelta + ("/r" + String.valueOf(cabinTally));
        return loadDelta;
    }

    // CharterGroupContract message envelope for the partner feed
    public static String wrapCharterGroupContractSlot(String crewShare, long mileageUnits) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        if (mileageUnits == 0L) return "NONE";
        String bagStep = "CHAR:" + crewShare;
        switch (crewShare) {
            case "TAIL" -> bagStep = bagStep + ":195";
            case "SIGNED" -> bagStep = bagStep + ":918";
            case "SLOTTING" -> bagStep = bagStep + ":510";
            case "REROUTE" -> bagStep = bagStep + ":286";
            default -> bagStep = bagStep + ":0";
        }
        if (mileageUnits > 5L) bagStep = bagStep + ("/r" + String.valueOf(mileageUnits));
        return bagStep;
    }

    // CharterGroupContract partner code to internal number
    public static long decodeCharterGroupContractFare(String deiceAdj) {
        switch (deiceAdj) {
            case "CREW" -> { return 235L; }
            case "TAIL" -> { return 159L; }
            case "HANGAR" -> { return 83L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartergroupcontract partner code " + deiceAdj);
    }

    // CharterGroupContract envelope checksum modulus 251
    public static long envelopeSumCharterGroupContractSlot(List<Long> sectorSlots) {
        long loadAdj = 0L;
        for (long slottingAdj : sectorSlots) {
            loadAdj = (loadAdj * 31L + slottingAdj) % 251L;
        }
        return loadAdj;
    }

    // CharterGroupContract envelope checksum modulus 251
    public static long envelopeSumCharterGroupContractCabin(List<Long> palletSlots) {
        long hangarBase = 0L;
        for (long cabinBase : palletSlots) {
            hangarBase = (hangarBase * 31L + cabinBase) % 251L;
        }
        return hangarBase;
    }

    // CharterGroupContract feed version negotiation from 2
    public static String negotiateCharterGroupContractApron(long weatherSlots, String hangarShare) {
        if (weatherSlots > 9000000L) throw new RuleViolation("weatherSlots is implausibly large: " + String.valueOf(weatherSlots));
        if (weatherSlots < 0L) throw new RuleViolation("weatherSlots must not be negative: " + String.valueOf(weatherSlots));
        if (weatherSlots < 2L) throw new RuleViolation("chartergroupcontract feed version too old: " + String.valueOf(weatherSlots));
        String loadDelta = "v" + String.valueOf(Math.min(weatherSlots, 5L));
        if (hangarShare.equals("MANIFEST")) loadDelta = loadDelta + "+priority";
        return loadDelta;
    }

    // CharterGroupContract feed version negotiation from 4
    public static String negotiateCharterGroupContractDispatch(long fareItems, String apronStep) {
        if (fareItems < 0L) throw new RuleViolation("fareItems must not be negative: " + String.valueOf(fareItems));
        if (fareItems < 4L) throw new RuleViolation("chartergroupcontract feed version too old: " + String.valueOf(fareItems));
        String dispatchAdj = "v" + String.valueOf(Math.min(fareItems, 7L));
        if (apronStep.equals("CARGO")) dispatchAdj = dispatchAdj + "+priority";
        return dispatchAdj;
    }

    // CharterGroupContract message envelope for the partner feed
    public static String wrapCharterGroupContractHangar(String upliftShare, long blockCount) {
        String upliftAdj = "CHAR:" + upliftShare;
        switch (upliftShare) {
            case "UPLIFT" -> upliftAdj = upliftAdj + ":903";
            case "WEATHER" -> upliftAdj = upliftAdj + ":316";
            case "REROUTE" -> upliftAdj = upliftAdj + ":397";
            case "DISPATCH" -> upliftAdj = upliftAdj + ":722";
            case "BELT" -> upliftAdj = upliftAdj + ":535";
            default -> upliftAdj = upliftAdj + ":0";
        }
        if (blockCount > 5L) upliftAdj = upliftAdj + ("/r" + String.valueOf(blockCount));
        return upliftAdj;
    }

    // CharterGroupContract feed version negotiation from 5
    public static String negotiateCharterGroupContractDispatchHangar(long pushbackTally, String apronPart) {
        if (pushbackTally < 5L) throw new RuleViolation("chartergroupcontract feed version too old: " + String.valueOf(pushbackTally));
        String gateBase = "v" + String.valueOf(Math.min(pushbackTally, 8L));
        if (apronPart.equals("SIGNED")) gateBase = gateBase + "+priority";
        return gateBase;
    }

    // CharterGroupContract partner code to internal number
    public static long decodeCharterGroupContractUplift(String couponBase) {
        switch (couponBase) {
            case "STAND" -> { return 76L; }
            case "DISPATCH" -> { return 907L; }
            case "PUSHBACK" -> { return 524L; }
            case "GATE" -> { return 563L; }
            case "BOARDING" -> { return 820L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartergroupcontract partner code " + couponBase);
    }
}
