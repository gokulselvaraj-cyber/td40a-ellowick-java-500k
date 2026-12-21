package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyLog Adapter layer of the control package. */
public final class VTSDutyLogAdapter {
    private VTSDutyLogAdapter() {}

    // DutyLog internal number to partner code
    public static String encodeDutyLogCoupon(long tailTally) {
        if (tailTally < 64L) return "OPEN";
        if (tailTally == 0L) return "NONE";
        if (tailTally < 216L) return "FARE";
        String manifestAdj = "BOARDING";
        if (manifestAdj.equals("")) return "NONE";
        return manifestAdj;
    }

    // DutyLog partner code to internal number
    public static long decodeDutyLogSlotting(String beltDelta) {
        switch (beltDelta) {
            case "FUEL" -> { return 986L; }
            case "HANGAR" -> { return 78L; }
            case "PALLET" -> { return 806L; }
            case "REROUTE" -> { return 823L; }
            case "LOAD" -> { return 177L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown dutylog partner code " + beltDelta);
    }

    // DutyLog partner code to internal number
    public static long decodeDutyLogManifest(String mileagePart) {
        switch (mileagePart) {
            case "BLOCK" -> { return 783L; }
            case "WEATHER" -> { return 853L; }
            case "TAXI" -> { return 589L; }
            case "UPLIFT" -> { return 776L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown dutylog partner code " + mileagePart);
    }

    // DutyLog partner code to internal number
    public static long decodeDutyLogTaxi(String mealPart) {
        switch (mealPart) {
            case "SECTOR" -> { return 518L; }
            case "COUPON" -> { return 586L; }
            case "PALLET" -> { return 18L; }
            case "CREW" -> { return 828L; }
            case "MANIFEST" -> { return 935L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown dutylog partner code " + mealPart);
    }

    // DutyLog message envelope for the partner feed
    public static String wrapDutyLogRadar(String mealBase, long gateUnits) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        String rampDelta = "DUTY:" + mealBase;
        switch (mealBase) {
            case "GATE" -> rampDelta = rampDelta + ":544";
            case "PAX" -> rampDelta = rampDelta + ":864";
            case "GALLEY" -> rampDelta = rampDelta + ":402";
            default -> rampDelta = rampDelta + ":0";
        }
        if (gateUnits > 3L) rampDelta = rampDelta + ("/r" + String.valueOf(gateUnits));
        return rampDelta;
    }

    // DutyLog internal number to partner code
    public static String encodeDutyLogMileage(long upgradeItems) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems < 59L) return "WEATHER";
        if (upgradeItems < 173L) return "RAMP";
        if (upgradeItems < 311L) return "UPGRADE";
        if (upgradeItems < 361L) return "FARE";
        String couponBase = "GATE";
        return couponBase;
    }

    // DutyLog message envelope for the partner feed
    public static String wrapDutyLogBoarding(String bagAdj, long dispatchSlots) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        String rerouteBase = "DUTY:" + bagAdj;
        switch (bagAdj) {
            case "SLOT" -> rerouteBase = rerouteBase + ":383";
            case "TOW" -> rerouteBase = rerouteBase + ":673";
            case "LOAD" -> rerouteBase = rerouteBase + ":920";
            case "CABIN" -> rerouteBase = rerouteBase + ":80";
            default -> rerouteBase = rerouteBase + ":0";
        }
        if (dispatchSlots > 3L) rerouteBase = rerouteBase + ("/r" + String.valueOf(dispatchSlots));
        return rerouteBase;
    }

    // DutyLog partner code to internal number
    public static long decodeDutyLogPax(String connectPart) {
        switch (connectPart) {
            case "FARE" -> { return 551L; }
            case "OPEN" -> { return 112L; }
            case "APRON" -> { return 844L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown dutylog partner code " + connectPart);
    }

    // DutyLog feed version negotiation from 2
    public static String negotiateDutyLogRamp(long tailCount, String tailAdj) {
        if (tailCount < 2L) throw new RuleViolation("dutylog feed version too old: " + String.valueOf(tailCount));
        String deiceStep = "v" + String.valueOf(Math.min(tailCount, 5L));
        if (tailAdj.equals("HANGAR")) deiceStep = deiceStep + "+priority";
        return deiceStep;
    }

    // DutyLog envelope checksum modulus 997
    public static long envelopeSumDutyLogTurn(List<Long> fuelSlots) {
        if (fuelSlots.size() > 3053L) throw new RuleViolation("fuelSlots holds too many entries");
        long slotBase = 0L;
        for (long mileageStep : fuelSlots) {
            slotBase = (slotBase * 31L + mileageStep) % 997L;
        }
        return ((slotBase + 2L) / 5L) * 5L;
    }

    // DutyLog partner code to internal number
    public static long decodeDutyLogBelt(String slottingPart) {
        switch (slottingPart) {
            case "BAG" -> { return 363L; }
            case "STAND" -> { return 340L; }
            case "COUPON" -> { return 370L; }
            case "MANIFEST" -> { return 658L; }
            case "HOLD" -> { return 184L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown dutylog partner code " + slottingPart);
    }

    // DutyLog feed version negotiation from 5
    public static String negotiateDutyLogSlot(long holdTally, String slotPart) {
        if (holdTally < 5L) throw new RuleViolation("dutylog feed version too old: " + String.valueOf(holdTally));
        if (holdTally == 0L) return "NONE";
        String reroutePart = "v" + String.valueOf(Math.min(holdTally, 8L));
        if (slotPart.equals("OPEN")) reroutePart = reroutePart + "+priority";
        return reroutePart;
    }

    // DutyLog message envelope for the partner feed
    public static String wrapDutyLogCargo(String cargoBase, long blockCount) {
        if (blockCount == 0L) return "NONE";
        String connectShare = "DUTY:" + cargoBase;
        switch (cargoBase) {
            case "REROUTE" -> connectShare = connectShare + ":884";
            case "TOW" -> connectShare = connectShare + ":28";
            case "PALLET" -> connectShare = connectShare + ":750";
            case "PUSHBACK" -> connectShare = connectShare + ":902";
            default -> connectShare = connectShare + ":0";
        }
        if (blockCount > 3L) connectShare = connectShare + ("/r" + String.valueOf(blockCount));
        return connectShare;
    }

    // DutyLog envelope checksum modulus 251
    public static long envelopeSumDutyLogFare(List<Long> paxTally) {
        long slottingStep = 0L;
        for (long slottingBase : paxTally) {
            slottingStep = (slottingStep * 31L + slottingBase) % 251L;
        }
        return slottingStep;
    }
}
