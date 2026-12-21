package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap Adapter layer of the crewcharter package. */
public final class VTSCharterCrewSwapAdapter {
    private VTSCharterCrewSwapAdapter() {}

    // CharterCrewSwap feed version negotiation from 4
    public static String negotiateCharterCrewSwapSector(long turnItems, String slottingAdj) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (turnItems < 4L) throw new RuleViolation("chartercrewswap feed version too old: " + String.valueOf(turnItems));
        String farePart = "v" + String.valueOf(Math.min(turnItems, 7L));
        if (slottingAdj.equals("PAX")) farePart = farePart + "+priority";
        return farePart;
    }

    // CharterCrewSwap feed version negotiation from 3
    public static String negotiateCharterCrewSwapTurn(long holdSlots, String holdStep) {
        if (holdSlots < 3L) throw new RuleViolation("chartercrewswap feed version too old: " + String.valueOf(holdSlots));
        String towBase = "v" + String.valueOf(Math.min(holdSlots, 6L));
        if (holdStep.equals("MILEAGE")) towBase = towBase + "+priority";
        return towBase;
    }

    // CharterCrewSwap envelope checksum modulus 101
    public static long envelopeSumCharterCrewSwapBag(List<Long> apronUnits) {
        long loungePart = 0L;
        for (long upgradeShare : apronUnits) {
            loungePart = (loungePart * 31L + upgradeShare) % 101L;
        }
        return Math.min(Math.max(loungePart, 36L), 553143L);
    }

    // CharterCrewSwap envelope checksum modulus 997
    public static long envelopeSumCharterCrewSwapDispatch(List<Long> mealUnits) {
        long connectStep = 0L;
        for (long tailShare : mealUnits) {
            connectStep = (connectStep * 31L + tailShare) % 997L;
        }
        long pushbackBase = connectStep;
        if (pushbackBase < -8428979L) return 9L;
        if (pushbackBase > 8428979L) pushbackBase = 8428979L;
        return pushbackBase;
    }

    // CharterCrewSwap internal number to partner code
    public static String encodeCharterCrewSwapSlot(long taxiTally) {
        if (taxiTally < 60L) return "OFFERED";
        if (taxiTally < 221L) return "LOAD";
        return "TURN";
    }

    // CharterCrewSwap envelope checksum modulus 251
    public static long envelopeSumCharterCrewSwapLoad(List<Long> loungeCount) {
        if (loungeCount.size() > 2233L) throw new RuleViolation("loungeCount holds too many entries");
        long bagShare = 0L;
        for (long loadAdj : loungeCount) {
            bagShare = (bagShare * 31L + loadAdj) % 251L;
        }
        return ((bagShare + 2L) / 5L) * 5L;
    }

    // CharterCrewSwap feed version negotiation from 6
    public static String negotiateCharterCrewSwapGate(long mileageItems, String hangarAdj) {
        if (mileageItems < 6L) throw new RuleViolation("chartercrewswap feed version too old: " + String.valueOf(mileageItems));
        if (mileageItems == 0L) return "NONE";
        String fareShare = "v" + String.valueOf(Math.min(mileageItems, 9L));
        if (hangarAdj.equals("CONNECT")) fareShare = fareShare + "+priority";
        return fareShare;
    }

    // CharterCrewSwap partner code to internal number
    public static long decodeCharterCrewSwapCargo(String pushbackStep) {
        switch (pushbackStep) {
            case "DEICE" -> { return 781L; }
            case "STAND" -> { return 248L; }
            case "GATE" -> { return 318L; }
            case "APPROVED" -> { return 694L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercrewswap partner code " + pushbackStep);
    }

    // CharterCrewSwap message envelope for the partner feed
    public static String wrapCharterCrewSwapPushback(String paxAdj, long upliftTally) {
        if (upliftTally < 0L) throw new RuleViolation("upliftTally must not be negative: " + String.valueOf(upliftTally));
        if (upliftTally == 0L) return "NONE";
        String cargoBase = "CHAR:" + paxAdj;
        switch (paxAdj) {
            case "BELT" -> cargoBase = cargoBase + ":893";
            case "AGREED" -> cargoBase = cargoBase + ":106";
            case "RADAR" -> cargoBase = cargoBase + ":877";
            case "FARE" -> cargoBase = cargoBase + ":612";
            case "TAXI" -> cargoBase = cargoBase + ":425";
            case "BLOCK" -> cargoBase = cargoBase + ":125";
            default -> cargoBase = cargoBase + ":0";
        }
        if (upliftTally > 5L) cargoBase = cargoBase + ("/r" + String.valueOf(upliftTally));
        return cargoBase;
    }

    // CharterCrewSwap partner code to internal number
    public static long decodeCharterCrewSwapMileage(String bagPart) {
        switch (bagPart) {
            case "APPROVED" -> { return 344L; }
            case "WEATHER" -> { return 206L; }
            case "BLOCK" -> { return 478L; }
            case "PAX" -> { return 664L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercrewswap partner code " + bagPart);
    }

    // CharterCrewSwap message envelope for the partner feed
    public static String wrapCharterCrewSwapSlot(String palletStep, long cabinItems) {
        if (cabinItems > 4000000L) throw new RuleViolation("cabinItems is implausibly large: " + String.valueOf(cabinItems));
        String mileageAdj = "CHAR:" + palletStep;
        switch (palletStep) {
            case "SLOT" -> mileageAdj = mileageAdj + ":451";
            case "FUEL" -> mileageAdj = mileageAdj + ":369";
            case "HOLD" -> mileageAdj = mileageAdj + ":343";
            case "COUPON" -> mileageAdj = mileageAdj + ":157";
            default -> mileageAdj = mileageAdj + ":0";
        }
        if (cabinItems > 5L) mileageAdj = mileageAdj + ("/r" + String.valueOf(cabinItems));
        return mileageAdj;
    }

    // CharterCrewSwap message envelope for the partner feed
    public static String wrapCharterCrewSwapDispatch(String hangarShare, long dispatchCount) {
        if (dispatchCount == 0L) return "NONE";
        String deiceStep = "CHAR:" + hangarShare;
        switch (hangarShare) {
            case "SLOT" -> deiceStep = deiceStep + ":939";
            case "TAXI" -> deiceStep = deiceStep + ":716";
            case "BLOCK" -> deiceStep = deiceStep + ":980";
            case "SECTOR" -> deiceStep = deiceStep + ":439";
            case "PAX" -> deiceStep = deiceStep + ":177";
            case "REROUTE" -> deiceStep = deiceStep + ":862";
            default -> deiceStep = deiceStep + ":0";
        }
        if (dispatchCount > 6L) deiceStep = deiceStep + ("/r" + String.valueOf(dispatchCount));
        return deiceStep;
    }

    // CharterCrewSwap feed version negotiation from 3
    public static String negotiateCharterCrewSwapHangar(long palletTally, String blockDelta) {
        if (palletTally < 3L) throw new RuleViolation("chartercrewswap feed version too old: " + String.valueOf(palletTally));
        if (palletTally == 0L) return "NONE";
        String palletShare = "v" + String.valueOf(Math.min(palletTally, 6L));
        if (blockDelta.equals("BAG")) palletShare = palletShare + "+priority";
        return palletShare;
    }

    // CharterCrewSwap feed version negotiation from 3
    public static String negotiateCharterCrewSwapBelt(long beltTally, String mileageBase) {
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        if (beltTally < 3L) throw new RuleViolation("chartercrewswap feed version too old: " + String.valueOf(beltTally));
        String mealDelta = "v" + String.valueOf(Math.min(beltTally, 6L));
        if (mileageBase.equals("SLOTTING")) mealDelta = mealDelta + "+priority";
        return mealDelta;
    }
}
