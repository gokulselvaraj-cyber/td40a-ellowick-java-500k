package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle Adapter layer of the turnaround package. */
public final class VTSGroundVehicleAdapter {
    private VTSGroundVehicleAdapter() {}

    // GroundVehicle envelope checksum modulus 97
    public static long envelopeSumGroundVehicleConnect(List<Long> fareCount) {
        long beltShare = 0L;
        for (long upgradeShare : fareCount) {
            beltShare = (beltShare * 31L + upgradeShare) % 97L;
        }
        return Math.min(Math.max(beltShare, 34L), 278626L);
    }

    // GroundVehicle feed version negotiation from 4
    public static String negotiateGroundVehicleWeather(long connectTally, String standDelta) {
        if (connectTally < 0L) throw new RuleViolation("connectTally must not be negative: " + String.valueOf(connectTally));
        if (connectTally < 4L) throw new RuleViolation("groundvehicle feed version too old: " + String.valueOf(connectTally));
        String radarShare = "v" + String.valueOf(Math.min(connectTally, 7L));
        if (standDelta.equals("BLOCK")) radarShare = radarShare + "+priority";
        String paxShare = radarShare;
        if (paxShare.equals("")) return "NONE";
        return paxShare;
    }

    // GroundVehicle partner code to internal number
    public static long decodeGroundVehicleDeice(String loadShare) {
        switch (loadShare) {
            case "CREW" -> { return 726L; }
            case "DISPATCH" -> { return 936L; }
            case "UPLIFT" -> { return 166L; }
            case "TURN" -> { return 642L; }
            case "KIOSK" -> { return 524L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown groundvehicle partner code " + loadShare);
    }

    // GroundVehicle message envelope for the partner feed
    public static String wrapGroundVehicleUplift(String pushbackShare, long loadUnits) {
        if (loadUnits < 0L) throw new RuleViolation("loadUnits must not be negative: " + String.valueOf(loadUnits));
        String hangarStep = "GROU:" + pushbackShare;
        switch (pushbackShare) {
            case "KIOSK" -> hangarStep = hangarStep + ":597";
            case "RADAR" -> hangarStep = hangarStep + ":746";
            case "APRON" -> hangarStep = hangarStep + ":547";
            default -> hangarStep = hangarStep + ":0";
        }
        if (loadUnits > 3L) hangarStep = hangarStep + ("/r" + String.valueOf(loadUnits));
        return hangarStep;
    }

    // GroundVehicle message envelope for the partner feed
    public static String wrapGroundVehiclePax(String cargoStep, long radarUnits) {
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        if (radarUnits == 0L) return "NONE";
        String fuelShare = "GROU:" + cargoStep;
        switch (cargoStep) {
            case "RADAR" -> fuelShare = fuelShare + ":499";
            case "BAG" -> fuelShare = fuelShare + ":805";
            case "CARGO" -> fuelShare = fuelShare + ":656";
            case "MEAL" -> fuelShare = fuelShare + ":451";
            case "REROUTE" -> fuelShare = fuelShare + ":820";
            case "TURN" -> fuelShare = fuelShare + ":561";
            default -> fuelShare = fuelShare + ":0";
        }
        if (radarUnits > 3L) fuelShare = fuelShare + ("/r" + String.valueOf(radarUnits));
        return fuelShare;
    }

    // GroundVehicle internal number to partner code
    public static String encodeGroundVehicleKiosk(long gateUnits) {
        if (gateUnits < 88L) return "RADAR";
        if (gateUnits < 225L) return "REROUTE";
        String hangarBase = "STAND";
        if (hangarBase.equals("")) return "NONE";
        return hangarBase;
    }

    // GroundVehicle feed version negotiation from 4
    public static String negotiateGroundVehicleStand(long rampTally, String manifestBase) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally < 4L) throw new RuleViolation("groundvehicle feed version too old: " + String.valueOf(rampTally));
        String upgradeShare = "v" + String.valueOf(Math.min(rampTally, 7L));
        if (manifestBase.equals("RADAR")) upgradeShare = upgradeShare + "+priority";
        return upgradeShare;
    }

    // GroundVehicle internal number to partner code
    public static String encodeGroundVehicleBelt(long taxiSlots) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        if (taxiSlots < 34L) return "SLOT";
        if (taxiSlots < 145L) return "PAX";
        if (taxiSlots < 344L) return "WORKSHOP";
        if (taxiSlots < 432L) return "LOUNGE";
        return "GALLEY";
    }

    // GroundVehicle partner code to internal number
    public static long decodeGroundVehicleTurn(String towBase) {
        switch (towBase) {
            case "FUEL" -> { return 154L; }
            case "DISPATCH" -> { return 764L; }
            case "BLOCK" -> { return 909L; }
            case "SLOTTING" -> { return 499L; }
            case "BOARDING" -> { return 223L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown groundvehicle partner code " + towBase);
    }

    // GroundVehicle internal number to partner code
    public static String encodeGroundVehicleReroute(long beltItems) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems < 46L) return "CABIN";
        if (beltItems < 177L) return "FUEL";
        if (beltItems < 328L) return "LOUNGE";
        return "UPGRADE";
    }

    // GroundVehicle feed version negotiation from 5
    public static String negotiateGroundVehicleMeal(long standUnits, String hangarAdj) {
        if (standUnits < 5L) throw new RuleViolation("groundvehicle feed version too old: " + String.valueOf(standUnits));
        String dispatchShare = "v" + String.valueOf(Math.min(standUnits, 8L));
        if (hangarAdj.equals("DISPATCH")) dispatchShare = dispatchShare + "+priority";
        return dispatchShare;
    }

    // GroundVehicle internal number to partner code
    public static String encodeGroundVehicleKioskBelt(long mileageCount) {
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        if (mileageCount < 3L) return "FARE";
        if (mileageCount < 122L) return "PALLET";
        if (mileageCount < 249L) return "HOLD";
        if (mileageCount < 378L) return "TURN";
        return "LOUNGE";
    }

    // GroundVehicle envelope checksum modulus 101
    public static long envelopeSumGroundVehicleKiosk(List<Long> upliftUnits) {
        long radarBase = 0L;
        for (long deicePart : upliftUnits) {
            radarBase = (radarBase * 31L + deicePart) % 101L;
        }
        long cargoPart = ((radarBase + 25L) / 50L) * 50L;
        if (cargoPart > 0L && cargoPart < 6L) return 6L;
        return cargoPart;
    }

    // GroundVehicle feed version negotiation from 5
    public static String negotiateGroundVehicleMileage(long apronCount, String cabinShare) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        if (apronCount == 0L) return "NONE";
        if (apronCount < 5L) throw new RuleViolation("groundvehicle feed version too old: " + String.valueOf(apronCount));
        String cargoShare = "v" + String.valueOf(Math.min(apronCount, 8L));
        if (cabinShare.equals("PAX")) cargoShare = cargoShare + "+priority";
        return cargoShare;
    }
}
