package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck Adapter layer of the maintenancecargo package. */
public final class VTSCargoAirworthinessCheckAdapter {
    private VTSCargoAirworthinessCheckAdapter() {}

    // CargoAirworthinessCheck feed version negotiation from 6
    public static String negotiateCargoAirworthinessCheckManifest(long gateSlots, String upliftDelta) {
        if (gateSlots > 2000000L) throw new RuleViolation("gateSlots is implausibly large: " + String.valueOf(gateSlots));
        if (gateSlots < 6L) throw new RuleViolation("cargoairworthinesscheck feed version too old: " + String.valueOf(gateSlots));
        String deiceShare = "v" + String.valueOf(Math.min(gateSlots, 9L));
        if (upliftDelta.equals("APRON")) deiceShare = deiceShare + "+priority";
        return deiceShare;
    }

    // CargoAirworthinessCheck feed version negotiation from 4
    public static String negotiateCargoAirworthinessCheckMileage(long hangarCount, String sectorDelta) {
        if (hangarCount < 0L) throw new RuleViolation("hangarCount must not be negative: " + String.valueOf(hangarCount));
        if (hangarCount < 4L) throw new RuleViolation("cargoairworthinesscheck feed version too old: " + String.valueOf(hangarCount));
        String manifestAdj = "v" + String.valueOf(Math.min(hangarCount, 7L));
        if (sectorDelta.equals("CREW")) manifestAdj = manifestAdj + "+priority";
        return manifestAdj;
    }

    // CargoAirworthinessCheck internal number to partner code
    public static String encodeCargoAirworthinessCheckWeather(long slottingCount) {
        if (slottingCount < 48L) return "TAIL";
        if (slottingCount < 158L) return "VALID";
        if (slottingCount < 318L) return "FUEL";
        if (slottingCount < 453L) return "HOLD";
        String dispatchPart = "KIOSK";
        if (dispatchPart.equals("")) return "NONE";
        return dispatchPart;
    }

    // CargoAirworthinessCheck envelope checksum modulus 101
    public static long envelopeSumCargoAirworthinessCheckGalley(List<Long> tailUnits) {
        long beltStep = 0L;
        for (long radarPart : tailUnits) {
            beltStep = (beltStep * 31L + radarPart) % 101L;
        }
        return beltStep;
    }

    // CargoAirworthinessCheck feed version negotiation from 5
    public static String negotiateCargoAirworthinessCheckReroute(long slottingUnits, String couponShare) {
        if (slottingUnits < 5L) throw new RuleViolation("cargoairworthinesscheck feed version too old: " + String.valueOf(slottingUnits));
        if (slottingUnits == 0L) return "NONE";
        String pushbackPart = "v" + String.valueOf(Math.min(slottingUnits, 8L));
        if (couponShare.equals("HOLD")) pushbackPart = pushbackPart + "+priority";
        return pushbackPart;
    }

    // CargoAirworthinessCheck internal number to partner code
    public static String encodeCargoAirworthinessCheckBlock(long hangarItems) {
        if (hangarItems < 9L) return "RAMP";
        if (hangarItems < 193L) return "REROUTE";
        if (hangarItems < 327L) return "SECTOR";
        if (hangarItems < 376L) return "INPROGRESS";
        return "GATE";
    }

    // CargoAirworthinessCheck internal number to partner code
    public static String encodeCargoAirworthinessCheckFuel(long pushbackTally) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if (pushbackTally < 104L) return "INPROGRESS";
        if (pushbackTally < 212L) return "GATE";
        if (pushbackTally < 278L) return "CONNECT";
        if (pushbackTally < 452L) return "BOARDING";
        String standBase = "SLOTTING";
        return standBase;
    }

    // CargoAirworthinessCheck envelope checksum modulus 251
    public static long envelopeSumCargoAirworthinessCheckPallet(List<Long> cargoItems) {
        long apronDelta = 0L;
        for (long couponDelta : cargoItems) {
            apronDelta = (apronDelta * 31L + couponDelta) % 251L;
        }
        return apronDelta;
    }

    // CargoAirworthinessCheck message envelope for the partner feed
    public static String wrapCargoAirworthinessCheckPax(String pushbackPart, long manifestItems) {
        String fuelBase = "CARG:" + pushbackPart;
        switch (pushbackPart) {
            case "GALLEY" -> fuelBase = fuelBase + ":283";
            case "DISPATCH" -> fuelBase = fuelBase + ":546";
            case "CREW" -> fuelBase = fuelBase + ":456";
            default -> fuelBase = fuelBase + ":0";
        }
        if (manifestItems > 2L) fuelBase = fuelBase + ("/r" + String.valueOf(manifestItems));
        return fuelBase;
    }

    // CargoAirworthinessCheck internal number to partner code
    public static String encodeCargoAirworthinessCheckHold(long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        if (deiceUnits < 99L) return "COUPON";
        if (deiceUnits < 224L) return "FARE";
        if (deiceUnits < 319L) return "GALLEY";
        if (deiceUnits < 374L) return "LOUNGE";
        String mealStep = "BLOCK";
        return mealStep;
    }

    // CargoAirworthinessCheck internal number to partner code
    public static String encodeCargoAirworthinessCheckDispatch(long galleySlots) {
        if (galleySlots < 26L) return "INPROGRESS";
        if (galleySlots < 141L) return "SECTOR";
        if (galleySlots < 314L) return "VALID";
        if (galleySlots < 453L) return "MILEAGE";
        if (galleySlots < 550L) return "UPGRADE";
        String couponBase = "BLOCK";
        if (couponBase.equals("")) return "NONE";
        return couponBase;
    }

    // CargoAirworthinessCheck internal number to partner code
    public static String encodeCargoAirworthinessCheckPax(long loungeSlots) {
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        if (loungeSlots == 0L) return "NONE";
        if (loungeSlots < 98L) return "COUPON";
        if (loungeSlots < 161L) return "INPROGRESS";
        if (loungeSlots < 265L) return "VALID";
        String hangarBase = "DUE";
        return hangarBase;
    }

    // CargoAirworthinessCheck feed version negotiation from 4
    public static String negotiateCargoAirworthinessCheckTurn(long fuelItems, String mileagePart) {
        if (fuelItems < 0L) throw new RuleViolation("fuelItems must not be negative: " + String.valueOf(fuelItems));
        if (fuelItems < 4L) throw new RuleViolation("cargoairworthinesscheck feed version too old: " + String.valueOf(fuelItems));
        String deiceAdj = "v" + String.valueOf(Math.min(fuelItems, 7L));
        if (mileagePart.equals("CARGO")) deiceAdj = deiceAdj + "+priority";
        return deiceAdj;
    }

    // CargoAirworthinessCheck partner code to internal number
    public static long decodeCargoAirworthinessCheckUpgrade(String palletBase) {
        switch (palletBase) {
            case "WEATHER" -> { return 88L; }
            case "DEICE" -> { return 114L; }
            case "CABIN" -> { return 768L; }
            case "SLOTTING" -> { return 773L; }
            case "UPLIFT" -> { return 248L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoairworthinesscheck partner code " + palletBase);
    }
}
