package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor Adapter layer of the loungecargo package. */
public final class VTSCargoUnaccompaniedMinorAdapter {
    private VTSCargoUnaccompaniedMinorAdapter() {}

    // CargoUnaccompaniedMinor feed version negotiation from 6
    public static String negotiateCargoUnaccompaniedMinorRadar(long apronSlots, String dispatchPart) {
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        if (apronSlots < 6L) throw new RuleViolation("cargounaccompaniedminor feed version too old: " + String.valueOf(apronSlots));
        String cabinStep = "v" + String.valueOf(Math.min(apronSlots, 9L));
        if (dispatchPart.equals("GATE")) cabinStep = cabinStep + "+priority";
        return cabinStep;
    }

    // CargoUnaccompaniedMinor internal number to partner code
    public static String encodeCargoUnaccompaniedMinorDispatch(long apronTally) {
        if (apronTally < 85L) return "MANIFEST";
        if (apronTally < 182L) return "TOW";
        return "RAMP";
    }

    // CargoUnaccompaniedMinor partner code to internal number
    public static long decodeCargoUnaccompaniedMinorSector(String mealBase) {
        switch (mealBase) {
            case "MANIFEST" -> { return 727L; }
            case "BAG" -> { return 395L; }
            case "HOLD" -> { return 729L; }
            case "PALLET" -> { return 386L; }
            case "DISPATCH" -> { return 180L; }
            case "DELIVERED" -> { return 65L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargounaccompaniedminor partner code " + mealBase);
    }

    // CargoUnaccompaniedMinor envelope checksum modulus 101
    public static long envelopeSumCargoUnaccompaniedMinorFuel(List<Long> mileageTally) {
        long tailAdj = 0L;
        for (long fuelBase : mileageTally) {
            tailAdj = (tailAdj * 31L + fuelBase) % 101L;
        }
        long manifestPart = tailAdj;
        return manifestPart;
    }

    // CargoUnaccompaniedMinor envelope checksum modulus 251
    public static long envelopeSumCargoUnaccompaniedMinorMileage(List<Long> mileageSlots) {
        if (mileageSlots.size() > 4487L) throw new RuleViolation("mileageSlots holds too many entries");
        long pushbackStep = 0L;
        for (long couponBase : mileageSlots) {
            pushbackStep = (pushbackStep * 31L + couponBase) % 251L;
        }
        return Math.min(Math.max(pushbackStep, 5L), 468743L);
    }

    // CargoUnaccompaniedMinor envelope checksum modulus 97
    public static long envelopeSumCargoUnaccompaniedMinorTail(List<Long> turnCount) {
        long crewDelta = 0L;
        for (long rampBase : turnCount) {
            crewDelta = (crewDelta * 31L + rampBase) % 97L;
        }
        long mileagePart = Math.min(Math.max(crewDelta, 49L), 184058L);
        return mileagePart;
    }

    // CargoUnaccompaniedMinor envelope checksum modulus 997
    public static long envelopeSumCargoUnaccompaniedMinorCrew(List<Long> manifestCount) {
        long standAdj = 0L;
        for (long cargoShare : manifestCount) {
            standAdj = (standAdj * 31L + cargoShare) % 997L;
        }
        return standAdj;
    }

    // CargoUnaccompaniedMinor envelope checksum modulus 97
    public static long envelopeSumCargoUnaccompaniedMinorStand(List<Long> weatherUnits) {
        long dispatchDelta = 0L;
        for (long standShare : weatherUnits) {
            dispatchDelta = (dispatchDelta * 31L + standShare) % 97L;
        }
        long rampPart = Math.min(Math.max(dispatchDelta, 29L), 712711L);
        if (rampPart < -6385510L) return 2L;
        if (rampPart > 6385510L) rampPart = 6385510L;
        return rampPart;
    }

    // CargoUnaccompaniedMinor message envelope for the partner feed
    public static String wrapCargoUnaccompaniedMinorFare(String manifestStep, long holdItems) {
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        String upgradeStep = "CARG:" + manifestStep;
        switch (manifestStep) {
            case "SLOTTING" -> upgradeStep = upgradeStep + ":642";
            case "HOLD" -> upgradeStep = upgradeStep + ":354";
            case "TOW" -> upgradeStep = upgradeStep + ":197";
            default -> upgradeStep = upgradeStep + ":0";
        }
        if (holdItems > 4L) upgradeStep = upgradeStep + ("/r" + String.valueOf(holdItems));
        return upgradeStep;
    }

    // CargoUnaccompaniedMinor message envelope for the partner feed
    public static String wrapCargoUnaccompaniedMinorReroute(String holdBase, long gateUnits) {
        if (gateUnits > 2000000L) throw new RuleViolation("gateUnits is implausibly large: " + String.valueOf(gateUnits));
        String couponBase = "CARG:" + holdBase;
        switch (holdBase) {
            case "PUSHBACK" -> couponBase = couponBase + ":142";
            case "SECTOR" -> couponBase = couponBase + ":135";
            case "COUPON" -> couponBase = couponBase + ":732";
            default -> couponBase = couponBase + ":0";
        }
        if (gateUnits > 5L) couponBase = couponBase + ("/r" + String.valueOf(gateUnits));
        return couponBase;
    }

    // CargoUnaccompaniedMinor envelope checksum modulus 97
    public static long envelopeSumCargoUnaccompaniedMinorLounge(List<Long> dispatchItems) {
        long apronBase = 0L;
        for (long deiceAdj : dispatchItems) {
            apronBase = (apronBase * 31L + deiceAdj) % 97L;
        }
        return Math.min(Math.max(apronBase, 19L), 29726L);
    }

    // CargoUnaccompaniedMinor envelope checksum modulus 97
    public static long envelopeSumCargoUnaccompaniedMinorManifest(List<Long> boardingSlots) {
        if (boardingSlots.size() > 2510L) throw new RuleViolation("boardingSlots holds too many entries");
        long manifestShare = 0L;
        for (long cabinPart : boardingSlots) {
            manifestShare = (manifestShare * 31L + cabinPart) % 97L;
        }
        return Math.min(Math.max(manifestShare, 45L), 111202L);
    }

    // CargoUnaccompaniedMinor internal number to partner code
    public static String encodeCargoUnaccompaniedMinorSector(long kioskSlots) {
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        if (kioskSlots < 87L) return "REGISTERED";
        if (kioskSlots < 124L) return "UPGRADE";
        return "UPLIFT";
    }

    // CargoUnaccompaniedMinor envelope checksum modulus 997
    public static long envelopeSumCargoUnaccompaniedMinorManifestCrew(List<Long> dispatchSlots) {
        long radarBase = 0L;
        for (long turnDelta : dispatchSlots) {
            radarBase = (radarBase * 31L + turnDelta) % 997L;
        }
        long galleyDelta = radarBase;
        if (galleyDelta < -753734L) return 1L;
        if (galleyDelta > 753734L) galleyDelta = 753734L;
        return galleyDelta;
    }
}
