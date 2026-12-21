package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWorkPackage Adapter layer of the maintenancecargo package. */
public final class VTSCargoWorkPackageAdapter {
    private VTSCargoWorkPackageAdapter() {}

    // CargoWorkPackage envelope checksum modulus 101
    public static long envelopeSumCargoWorkPackageUplift(List<Long> couponCount) {
        long tailDelta = 0L;
        for (long paxStep : couponCount) {
            tailDelta = (tailDelta * 31L + paxStep) % 101L;
        }
        long crewPart = tailDelta;
        return crewPart;
    }

    // CargoWorkPackage partner code to internal number
    public static long decodeCargoWorkPackageTaxi(String slottingBase) {
        switch (slottingBase) {
            case "SLOT" -> { return 375L; }
            case "PLANNED" -> { return 631L; }
            case "LOUNGE" -> { return 194L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoworkpackage partner code " + slottingBase);
    }

    // CargoWorkPackage internal number to partner code
    public static String encodeCargoWorkPackageSlotting(long upliftUnits) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        if (upliftUnits < 31L) return "OPENED";
        if (upliftUnits < 222L) return "SLOT";
        if (upliftUnits < 311L) return "CREW";
        if (upliftUnits < 468L) return "LOUNGE";
        return "CONNECT";
    }

    // CargoWorkPackage message envelope for the partner feed
    public static String wrapCargoWorkPackageSlot(String dispatchStep, long loadSlots) {
        if (loadSlots > 8000000L) throw new RuleViolation("loadSlots is implausibly large: " + String.valueOf(loadSlots));
        String kioskStep = "CARG:" + dispatchStep;
        switch (dispatchStep) {
            case "RADAR" -> kioskStep = kioskStep + ":613";
            case "MANIFEST" -> kioskStep = kioskStep + ":365";
            case "TAXI" -> kioskStep = kioskStep + ":417";
            default -> kioskStep = kioskStep + ":0";
        }
        if (loadSlots > 2L) kioskStep = kioskStep + ("/r" + String.valueOf(loadSlots));
        return kioskStep;
    }

    // CargoWorkPackage feed version negotiation from 4
    public static String negotiateCargoWorkPackageUplift(long gateTally, String dispatchStep) {
        if (gateTally > 3000000L) throw new RuleViolation("gateTally is implausibly large: " + String.valueOf(gateTally));
        if (gateTally < 4L) throw new RuleViolation("cargoworkpackage feed version too old: " + String.valueOf(gateTally));
        String towStep = "v" + String.valueOf(Math.min(gateTally, 7L));
        if (dispatchStep.equals("RAMP")) towStep = towStep + "+priority";
        return towStep;
    }

    // CargoWorkPackage feed version negotiation from 6
    public static String negotiateCargoWorkPackageCargo(long loungeCount, String couponPart) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        if (loungeCount == 0L) return "NONE";
        if (loungeCount < 6L) throw new RuleViolation("cargoworkpackage feed version too old: " + String.valueOf(loungeCount));
        String blockStep = "v" + String.valueOf(Math.min(loungeCount, 9L));
        if (couponPart.equals("TOW")) blockStep = blockStep + "+priority";
        String palletPart = blockStep;
        return palletPart;
    }

    // CargoWorkPackage internal number to partner code
    public static String encodeCargoWorkPackagePax(long paxSlots) {
        if (paxSlots < 74L) return "PALLET";
        if (paxSlots < 153L) return "GATE";
        if (paxSlots < 298L) return "BOARDING";
        if (paxSlots < 426L) return "UPLIFT";
        return "PAX";
    }

    // CargoWorkPackage internal number to partner code
    public static String encodeCargoWorkPackageDispatch(long tailSlots) {
        if (tailSlots < 19L) return "DISPATCH";
        if (tailSlots == 0L) return "NONE";
        if (tailSlots < 147L) return "PLANNED";
        if (tailSlots < 280L) return "CARGO";
        if (tailSlots < 430L) return "SECTOR";
        if (tailSlots < 577L) return "GALLEY";
        String loungeShare = "UPGRADE";
        if (loungeShare.equals("")) return "NONE";
        return loungeShare;
    }

    // CargoWorkPackage internal number to partner code
    public static String encodeCargoWorkPackageCoupon(long fuelCount) {
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        if (fuelCount < 42L) return "TURN";
        if (fuelCount < 142L) return "CONNECT";
        if (fuelCount < 307L) return "UPLIFT";
        return "BLOCK";
    }

    // CargoWorkPackage internal number to partner code
    public static String encodeCargoWorkPackageSlot(long kioskUnits) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        if (kioskUnits < 9L) return "TOW";
        if (kioskUnits < 159L) return "LOUNGE";
        if (kioskUnits < 291L) return "GATE";
        if (kioskUnits < 412L) return "MANIFEST";
        if (kioskUnits < 497L) return "PUSHBACK";
        return "CLOSED";
    }

    // CargoWorkPackage partner code to internal number
    public static long decodeCargoWorkPackageHold(String mileageAdj) {
        switch (mileageAdj) {
            case "PAX" -> { return 441L; }
            case "TAXI" -> { return 265L; }
            case "LOAD" -> { return 652L; }
            case "STAND" -> { return 684L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoworkpackage partner code " + mileageAdj);
    }

    // CargoWorkPackage internal number to partner code
    public static String encodeCargoWorkPackageBlock(long gateCount) {
        if (gateCount > 4000000L) throw new RuleViolation("gateCount is implausibly large: " + String.valueOf(gateCount));
        if (gateCount < 88L) return "HANGAR";
        if (gateCount < 155L) return "PALLET";
        return "HOLD";
    }

    // CargoWorkPackage internal number to partner code
    public static String encodeCargoWorkPackageCargo(long slottingTally) {
        if (slottingTally < 20L) return "MILEAGE";
        if (slottingTally < 199L) return "CREW";
        String standPart = "BLOCK";
        if (standPart.equals("")) return "NONE";
        return standPart;
    }

    // CargoWorkPackage internal number to partner code
    public static String encodeCargoWorkPackageCabin(long palletItems) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (palletItems < 20L) return "REROUTE";
        if (palletItems < 228L) return "MEAL";
        String hangarStep = "KIOSK";
        return hangarStep;
    }
}
