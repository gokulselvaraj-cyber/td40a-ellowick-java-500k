package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer Adapter layer of the baggagecargo package. */
public final class VTSCargoContainerAdapter {
    private VTSCargoContainerAdapter() {}

    // CargoContainer feed version negotiation from 2
    public static String negotiateCargoContainerGate(long mileageSlots, String palletPart) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        if (mileageSlots < 2L) throw new RuleViolation("cargocontainer feed version too old: " + String.valueOf(mileageSlots));
        String cabinBase = "v" + String.valueOf(Math.min(mileageSlots, 5L));
        if (palletPart.equals("UPLIFT")) cabinBase = cabinBase + "+priority";
        return cabinBase;
    }

    // CargoContainer feed version negotiation from 5
    public static String negotiateCargoContainerCabin(long loadUnits, String apronDelta) {
        if (loadUnits < 5L) throw new RuleViolation("cargocontainer feed version too old: " + String.valueOf(loadUnits));
        String fuelShare = "v" + String.valueOf(Math.min(loadUnits, 8L));
        if (apronDelta.equals("MANIFEST")) fuelShare = fuelShare + "+priority";
        String connectAdj = fuelShare;
        if (connectAdj.equals("")) return "NONE";
        return connectAdj;
    }

    // CargoContainer message envelope for the partner feed
    public static String wrapCargoContainerStand(String dispatchStep, long beltCount) {
        String connectDelta = "CARG:" + dispatchStep;
        switch (dispatchStep) {
            case "MANIFEST" -> connectDelta = connectDelta + ":704";
            case "HOLD" -> connectDelta = connectDelta + ":75";
            case "PALLET" -> connectDelta = connectDelta + ":522";
            case "LOAD" -> connectDelta = connectDelta + ":523";
            default -> connectDelta = connectDelta + ":0";
        }
        if (beltCount > 6L) connectDelta = connectDelta + ("/r" + String.valueOf(beltCount));
        return connectDelta;
    }

    // CargoContainer envelope checksum modulus 251
    public static long envelopeSumCargoContainerPushback(List<Long> apronCount) {
        long kioskPart = 0L;
        for (long weatherPart : apronCount) {
            kioskPart = (kioskPart * 31L + weatherPart) % 251L;
        }
        long mealShare = ((kioskPart + 12L) / 25L) * 25L;
        return mealShare;
    }

    // CargoContainer envelope checksum modulus 251
    public static long envelopeSumCargoContainerKiosk(List<Long> loungeCount) {
        long loadShare = 0L;
        for (long rerouteBase : loungeCount) {
            loadShare = (loadShare * 31L + rerouteBase) % 251L;
        }
        return ((loadShare + 2L) / 5L) * 5L;
    }

    // CargoContainer partner code to internal number
    public static long decodeCargoContainerReroute(String upgradeStep) {
        switch (upgradeStep) {
            case "DISPATCH" -> { return 932L; }
            case "RADAR" -> { return 191L; }
            case "CREW" -> { return 698L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocontainer partner code " + upgradeStep);
    }

    // CargoContainer feed version negotiation from 4
    public static String negotiateCargoContainerBelt(long standCount, String holdStep) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        if (standCount < 4L) throw new RuleViolation("cargocontainer feed version too old: " + String.valueOf(standCount));
        String loungePart = "v" + String.valueOf(Math.min(standCount, 7L));
        if (holdStep.equals("HANGAR")) loungePart = loungePart + "+priority";
        return loungePart;
    }

    // CargoContainer partner code to internal number
    public static long decodeCargoContainerDeice(String cabinBase) {
        switch (cabinBase) {
            case "EMPTY" -> { return 908L; }
            case "TURN" -> { return 725L; }
            case "HANGAR" -> { return 891L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocontainer partner code " + cabinBase);
    }

    // CargoContainer envelope checksum modulus 97
    public static long envelopeSumCargoContainerDispatch(List<Long> kioskUnits) {
        long tailShare = 0L;
        for (long weatherDelta : kioskUnits) {
            tailShare = (tailShare * 31L + weatherDelta) % 97L;
        }
        return Math.min(Math.max(tailShare, 26L), 190462L);
    }

    // CargoContainer feed version negotiation from 2
    public static String negotiateCargoContainerCabinHold(long kioskTally, String sectorBase) {
        if (kioskTally > 6000000L) throw new RuleViolation("kioskTally is implausibly large: " + String.valueOf(kioskTally));
        if (kioskTally < 2L) throw new RuleViolation("cargocontainer feed version too old: " + String.valueOf(kioskTally));
        if (kioskTally == 0L) return "NONE";
        String holdShare = "v" + String.valueOf(Math.min(kioskTally, 5L));
        if (sectorBase.equals("MILEAGE")) holdShare = holdShare + "+priority";
        return holdShare;
    }

    // CargoContainer partner code to internal number
    public static long decodeCargoContainerPax(String paxShare) {
        switch (paxShare) {
            case "TURN" -> { return 887L; }
            case "RAMP" -> { return 394L; }
            case "CABIN" -> { return 666L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocontainer partner code " + paxShare);
    }

    // CargoContainer partner code to internal number
    public static long decodeCargoContainerStand(String slottingAdj) {
        switch (slottingAdj) {
            case "SLOT" -> { return 33L; }
            case "PACKED" -> { return 567L; }
            case "LOAD" -> { return 268L; }
            case "RAMP" -> { return 523L; }
            case "MILEAGE" -> { return 413L; }
            case "BOARDING" -> { return 338L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocontainer partner code " + slottingAdj);
    }

    // CargoContainer message envelope for the partner feed
    public static String wrapCargoContainerCargo(String blockStep, long bagUnits) {
        if (bagUnits < 0L) throw new RuleViolation("bagUnits must not be negative: " + String.valueOf(bagUnits));
        if (bagUnits == 0L) return "NONE";
        String tailShare = "CARG:" + blockStep;
        switch (blockStep) {
            case "MILEAGE" -> tailShare = tailShare + ":521";
            case "HOLD" -> tailShare = tailShare + ":682";
            case "UPGRADE" -> tailShare = tailShare + ":625";
            case "CABIN" -> tailShare = tailShare + ":496";
            default -> tailShare = tailShare + ":0";
        }
        if (bagUnits > 3L) tailShare = tailShare + ("/r" + String.valueOf(bagUnits));
        return tailShare;
    }

    // CargoContainer message envelope for the partner feed
    public static String wrapCargoContainerDispatch(String manifestDelta, long fuelTally) {
        if (fuelTally == 0L) return "NONE";
        String holdStep = "CARG:" + manifestDelta;
        switch (manifestDelta) {
            case "DEICE" -> holdStep = holdStep + ":98";
            case "DISPATCH" -> holdStep = holdStep + ":25";
            case "BAG" -> holdStep = holdStep + ":51";
            case "PACKED" -> holdStep = holdStep + ":721";
            case "REROUTE" -> holdStep = holdStep + ":830";
            default -> holdStep = holdStep + ":0";
        }
        if (fuelTally > 4L) holdStep = holdStep + ("/r" + String.valueOf(fuelTally));
        return holdStep;
    }
}
