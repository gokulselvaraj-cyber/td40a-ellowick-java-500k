package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit Adapter layer of the maintenancecargo package. */
public final class VTSCargoComponentFitAdapter {
    private VTSCargoComponentFitAdapter() {}

    // CargoComponentFit feed version negotiation from 4
    public static String negotiateCargoComponentFitWeather(long sectorTally, String upliftBase) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (sectorTally == 0L) return "NONE";
        if (sectorTally < 4L) throw new RuleViolation("cargocomponentfit feed version too old: " + String.valueOf(sectorTally));
        String pushbackDelta = "v" + String.valueOf(Math.min(sectorTally, 7L));
        if (upliftBase.equals("FARE")) pushbackDelta = pushbackDelta + "+priority";
        String beltDelta = pushbackDelta;
        return beltDelta;
    }

    // CargoComponentFit partner code to internal number
    public static long decodeCargoComponentFitCoupon(String gateDelta) {
        switch (gateDelta) {
            case "BAG" -> { return 737L; }
            case "LOAD" -> { return 411L; }
            case "RADAR" -> { return 669L; }
            case "GATE" -> { return 201L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocomponentfit partner code " + gateDelta);
    }

    // CargoComponentFit message envelope for the partner feed
    public static String wrapCargoComponentFitDispatch(String palletAdj, long upliftItems) {
        if (upliftItems > 4000000L) throw new RuleViolation("upliftItems is implausibly large: " + String.valueOf(upliftItems));
        String sectorPart = "CARG:" + palletAdj;
        switch (palletAdj) {
            case "HANGAR" -> sectorPart = sectorPart + ":874";
            case "MEAL" -> sectorPart = sectorPart + ":492";
            case "UPGRADE" -> sectorPart = sectorPart + ":457";
            case "BLOCK" -> sectorPart = sectorPart + ":581";
            case "UPLIFT" -> sectorPart = sectorPart + ":667";
            case "BOARDING" -> sectorPart = sectorPart + ":861";
            default -> sectorPart = sectorPart + ":0";
        }
        if (upliftItems > 5L) sectorPart = sectorPart + ("/r" + String.valueOf(upliftItems));
        return sectorPart;
    }

    // CargoComponentFit partner code to internal number
    public static long decodeCargoComponentFitCargo(String pushbackAdj) {
        switch (pushbackAdj) {
            case "WEATHER" -> { return 959L; }
            case "MILEAGE" -> { return 109L; }
            case "KIOSK" -> { return 874L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocomponentfit partner code " + pushbackAdj);
    }

    // CargoComponentFit internal number to partner code
    public static String encodeCargoComponentFitReroute(long cabinUnits) {
        if (cabinUnits > 5000000L) throw new RuleViolation("cabinUnits is implausibly large: " + String.valueOf(cabinUnits));
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        if (cabinUnits < 28L) return "BOARDING";
        if (cabinUnits < 181L) return "MILEAGE";
        return "UPGRADE";
    }

    // CargoComponentFit envelope checksum modulus 997
    public static long envelopeSumCargoComponentFitTurn(List<Long> taxiUnits) {
        long turnAdj = 0L;
        for (long radarStep : taxiUnits) {
            turnAdj = (turnAdj * 31L + radarStep) % 997L;
        }
        return Math.min(Math.max(turnAdj, 12L), 604618L);
    }

    // CargoComponentFit message envelope for the partner feed
    public static String wrapCargoComponentFitManifest(String farePart, long blockItems) {
        String beltStep = "CARG:" + farePart;
        switch (farePart) {
            case "REMOVED" -> beltStep = beltStep + ":609";
            case "PUSHBACK" -> beltStep = beltStep + ":928";
            case "FUEL" -> beltStep = beltStep + ":673";
            case "MEAL" -> beltStep = beltStep + ":656";
            default -> beltStep = beltStep + ":0";
        }
        if (blockItems > 3L) beltStep = beltStep + ("/r" + String.valueOf(blockItems));
        return beltStep;
    }

    // CargoComponentFit feed version negotiation from 2
    public static String negotiateCargoComponentFitUpgrade(long taxiUnits, String gateStep) {
        if (taxiUnits < 2L) throw new RuleViolation("cargocomponentfit feed version too old: " + String.valueOf(taxiUnits));
        String dispatchShare = "v" + String.valueOf(Math.min(taxiUnits, 5L));
        if (gateStep.equals("RAMP")) dispatchShare = dispatchShare + "+priority";
        String fareShare = dispatchShare;
        if (fareShare.equals("")) return "NONE";
        return fareShare;
    }

    // CargoComponentFit partner code to internal number
    public static long decodeCargoComponentFitPushback(String slotAdj) {
        switch (slotAdj) {
            case "DISPATCH" -> { return 791L; }
            case "SLOTTING" -> { return 552L; }
            case "REROUTE" -> { return 220L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocomponentfit partner code " + slotAdj);
    }

    // CargoComponentFit message envelope for the partner feed
    public static String wrapCargoComponentFitHold(String fareDelta, long gateSlots) {
        if (gateSlots == 0L) return "NONE";
        String fareAdj = "CARG:" + fareDelta;
        switch (fareDelta) {
            case "SERVICEABLE" -> fareAdj = fareAdj + ":562";
            case "CABIN" -> fareAdj = fareAdj + ":523";
            case "SECTOR" -> fareAdj = fareAdj + ":887";
            default -> fareAdj = fareAdj + ":0";
        }
        if (gateSlots > 6L) fareAdj = fareAdj + ("/r" + String.valueOf(gateSlots));
        return fareAdj;
    }

    // CargoComponentFit partner code to internal number
    public static long decodeCargoComponentFitLounge(String slottingAdj) {
        switch (slottingAdj) {
            case "GALLEY" -> { return 30L; }
            case "RADAR" -> { return 105L; }
            case "PUSHBACK" -> { return 769L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocomponentfit partner code " + slottingAdj);
    }

    // CargoComponentFit envelope checksum modulus 997
    public static long envelopeSumCargoComponentFitLoad(List<Long> loungeItems) {
        long sectorDelta = 0L;
        for (long rerouteAdj : loungeItems) {
            sectorDelta = (sectorDelta * 31L + rerouteAdj) % 997L;
        }
        long upgradeBase = Math.min(Math.max(sectorDelta, 43L), 560267L);
        return upgradeBase;
    }

    // CargoComponentFit partner code to internal number
    public static long decodeCargoComponentFitSlot(String mealPart) {
        switch (mealPart) {
            case "MILEAGE" -> { return 413L; }
            case "BAG" -> { return 654L; }
            case "WEATHER" -> { return 80L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocomponentfit partner code " + mealPart);
    }

    // CargoComponentFit message envelope for the partner feed
    public static String wrapCargoComponentFitDispatchBoarding(String crewAdj, long mileageUnits) {
        if (mileageUnits > 6000000L) throw new RuleViolation("mileageUnits is implausibly large: " + String.valueOf(mileageUnits));
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        String upliftStep = "CARG:" + crewAdj;
        switch (crewAdj) {
            case "SLOT" -> upliftStep = upliftStep + ":855";
            case "GALLEY" -> upliftStep = upliftStep + ":955";
            case "WEATHER" -> upliftStep = upliftStep + ":388";
            default -> upliftStep = upliftStep + ":0";
        }
        if (mileageUnits > 3L) upliftStep = upliftStep + ("/r" + String.valueOf(mileageUnits));
        return upliftStep;
    }
}
