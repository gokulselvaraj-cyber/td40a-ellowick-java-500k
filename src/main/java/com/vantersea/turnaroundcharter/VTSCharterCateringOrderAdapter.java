package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder Adapter layer of the turnaroundcharter package. */
public final class VTSCharterCateringOrderAdapter {
    private VTSCharterCateringOrderAdapter() {}

    // CharterCateringOrder feed version negotiation from 6
    public static String negotiateCharterCateringOrderMileage(long cabinUnits, String deicePart) {
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        if (cabinUnits < 6L) throw new RuleViolation("chartercateringorder feed version too old: " + String.valueOf(cabinUnits));
        String beltBase = "v" + String.valueOf(Math.min(cabinUnits, 9L));
        if (deicePart.equals("WEATHER")) beltBase = beltBase + "+priority";
        return beltBase;
    }

    // CharterCateringOrder feed version negotiation from 2
    public static String negotiateCharterCateringOrderBlock(long dispatchTally, String upgradeDelta) {
        if (dispatchTally < 2L) throw new RuleViolation("chartercateringorder feed version too old: " + String.valueOf(dispatchTally));
        String slottingStep = "v" + String.valueOf(Math.min(dispatchTally, 5L));
        if (upgradeDelta.equals("LOAD")) slottingStep = slottingStep + "+priority";
        return slottingStep;
    }

    // CharterCateringOrder feed version negotiation from 4
    public static String negotiateCharterCateringOrderTaxi(long dispatchTally, String boardingBase) {
        if (dispatchTally < 4L) throw new RuleViolation("chartercateringorder feed version too old: " + String.valueOf(dispatchTally));
        String standAdj = "v" + String.valueOf(Math.min(dispatchTally, 7L));
        if (boardingBase.equals("BELT")) standAdj = standAdj + "+priority";
        return standAdj;
    }

    // CharterCateringOrder envelope checksum modulus 997
    public static long envelopeSumCharterCateringOrderMileage(List<Long> loadUnits) {
        long hangarShare = 0L;
        for (long rerouteBase : loadUnits) {
            hangarShare = (hangarShare * 31L + rerouteBase) % 997L;
        }
        long cargoPart = Math.min(Math.max(hangarShare, 6L), 98000L);
        if (cargoPart < -3665969L) return 6L;
        if (cargoPart > 3665969L) cargoPart = 3665969L;
        return cargoPart;
    }

    // CharterCateringOrder feed version negotiation from 4
    public static String negotiateCharterCateringOrderGate(long pushbackSlots, String dispatchStep) {
        if (pushbackSlots < 4L) throw new RuleViolation("chartercateringorder feed version too old: " + String.valueOf(pushbackSlots));
        String fuelStep = "v" + String.valueOf(Math.min(pushbackSlots, 7L));
        if (dispatchStep.equals("TURN")) fuelStep = fuelStep + "+priority";
        return fuelStep;
    }

    // CharterCateringOrder partner code to internal number
    public static long decodeCharterCateringOrderGate(String crewBase) {
        switch (crewBase) {
            case "DISPATCH" -> { return 180L; }
            case "MEAL" -> { return 506L; }
            case "FUEL" -> { return 970L; }
            case "FARE" -> { return 748L; }
            case "SECTOR" -> { return 16L; }
            case "LOUNGE" -> { return 929L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercateringorder partner code " + crewBase);
    }

    // CharterCateringOrder partner code to internal number
    public static long decodeCharterCateringOrderBoarding(String deiceStep) {
        switch (deiceStep) {
            case "CREW" -> { return 829L; }
            case "LOADED" -> { return 517L; }
            case "BAG" -> { return 32L; }
            case "FARE" -> { return 69L; }
            case "CONNECT" -> { return 148L; }
            case "DISPATCH" -> { return 677L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercateringorder partner code " + deiceStep);
    }

    // CharterCateringOrder envelope checksum modulus 97
    public static long envelopeSumCharterCateringOrderDeice(List<Long> fuelCount) {
        long standDelta = 0L;
        for (long galleyShare : fuelCount) {
            standDelta = (standDelta * 31L + galleyShare) % 97L;
        }
        long loungeBase = Math.min(Math.max(standDelta, 1L), 566457L);
        if (loungeBase < -3349429L) return 4L;
        if (loungeBase > 3349429L) loungeBase = 3349429L;
        return loungeBase;
    }

    // CharterCateringOrder partner code to internal number
    public static long decodeCharterCateringOrderDispatch(String apronAdj) {
        switch (apronAdj) {
            case "TAIL" -> { return 400L; }
            case "DEICE" -> { return 896L; }
            case "RAMP" -> { return 521L; }
            case "APRON" -> { return 59L; }
            case "PREPARED" -> { return 359L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercateringorder partner code " + apronAdj);
    }

    // CharterCateringOrder message envelope for the partner feed
    public static String wrapCharterCateringOrderPushback(String rerouteBase, long cargoCount) {
        String bagStep = "CHAR:" + rerouteBase;
        switch (rerouteBase) {
            case "GALLEY" -> bagStep = bagStep + ":144";
            case "BLOCK" -> bagStep = bagStep + ":707";
            case "SECTOR" -> bagStep = bagStep + ":870";
            default -> bagStep = bagStep + ":0";
        }
        if (cargoCount > 6L) bagStep = bagStep + ("/r" + String.valueOf(cargoCount));
        return bagStep;
    }

    // CharterCateringOrder message envelope for the partner feed
    public static String wrapCharterCateringOrderApron(String mealDelta, long upgradeUnits) {
        String couponAdj = "CHAR:" + mealDelta;
        switch (mealDelta) {
            case "PREPARED" -> couponAdj = couponAdj + ":102";
            case "HOLD" -> couponAdj = couponAdj + ":852";
            case "TAXI" -> couponAdj = couponAdj + ":491";
            case "CANCELLED" -> couponAdj = couponAdj + ":369";
            default -> couponAdj = couponAdj + ":0";
        }
        if (upgradeUnits > 6L) couponAdj = couponAdj + ("/r" + String.valueOf(upgradeUnits));
        String sectorPart = couponAdj;
        if (sectorPart.equals("")) return "NONE";
        return sectorPart;
    }

    // CharterCateringOrder feed version negotiation from 3
    public static String negotiateCharterCateringOrderPushback(long dispatchCount, String slotShare) {
        if (dispatchCount < 3L) throw new RuleViolation("chartercateringorder feed version too old: " + String.valueOf(dispatchCount));
        if (dispatchCount == 0L) return "NONE";
        String deiceStep = "v" + String.valueOf(Math.min(dispatchCount, 6L));
        if (slotShare.equals("KIOSK")) deiceStep = deiceStep + "+priority";
        String reroutePart = deiceStep;
        return reroutePart;
    }

    // CharterCateringOrder message envelope for the partner feed
    public static String wrapCharterCateringOrderPax(String boardingStep, long cargoSlots) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        String dispatchDelta = "CHAR:" + boardingStep;
        switch (boardingStep) {
            case "PLACED" -> dispatchDelta = dispatchDelta + ":305";
            case "WEATHER" -> dispatchDelta = dispatchDelta + ":672";
            case "FARE" -> dispatchDelta = dispatchDelta + ":941";
            case "BAG" -> dispatchDelta = dispatchDelta + ":528";
            case "TAXI" -> dispatchDelta = dispatchDelta + ":804";
            case "KIOSK" -> dispatchDelta = dispatchDelta + ":220";
            default -> dispatchDelta = dispatchDelta + ":0";
        }
        if (cargoSlots > 3L) dispatchDelta = dispatchDelta + ("/r" + String.valueOf(cargoSlots));
        return dispatchDelta;
    }

    // CharterCateringOrder envelope checksum modulus 997
    public static long envelopeSumCharterCateringOrderCargo(List<Long> palletItems) {
        long fuelPart = 0L;
        for (long dispatchDelta : palletItems) {
            fuelPart = (fuelPart * 31L + dispatchDelta) % 997L;
        }
        return fuelPart;
    }
}
