package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewPairing Adapter layer of the crewcargo package. */
public final class VTSCargoCrewPairingAdapter {
    private VTSCargoCrewPairingAdapter() {}

    // CargoCrewPairing message envelope for the partner feed
    public static String wrapCargoCrewPairingReroute(String mileageDelta, long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        String reroutePart = "CARG:" + mileageDelta;
        switch (mileageDelta) {
            case "SLOTTING" -> reroutePart = reroutePart + ":984";
            case "BOARDING" -> reroutePart = reroutePart + ":42";
            case "BLOCK" -> reroutePart = reroutePart + ":968";
            case "WEATHER" -> reroutePart = reroutePart + ":547";
            case "UPLIFT" -> reroutePart = reroutePart + ":571";
            case "STAFFED" -> reroutePart = reroutePart + ":51";
            default -> reroutePart = reroutePart + ":0";
        }
        if (weatherUnits > 5L) reroutePart = reroutePart + ("/r" + String.valueOf(weatherUnits));
        String dispatchBase = reroutePart;
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }

    // CargoCrewPairing internal number to partner code
    public static String encodeCargoCrewPairingWeather(long boardingCount) {
        if (boardingCount < 70L) return "LOAD";
        if (boardingCount < 167L) return "PUSHBACK";
        if (boardingCount < 346L) return "DEICE";
        if (boardingCount < 445L) return "BOARDING";
        return "CARGO";
    }

    // CargoCrewPairing internal number to partner code
    public static String encodeCargoCrewPairingTaxi(long boardingCount) {
        if (boardingCount < 74L) return "BAG";
        if (boardingCount < 206L) return "COUPON";
        if (boardingCount < 348L) return "DEICE";
        if (boardingCount < 382L) return "RAMP";
        return "CREW";
    }

    // CargoCrewPairing message envelope for the partner feed
    public static String wrapCargoCrewPairingCabin(String fuelDelta, long upgradeUnits) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        String slottingShare = "CARG:" + fuelDelta;
        switch (fuelDelta) {
            case "TAXI" -> slottingShare = slottingShare + ":241";
            case "APRON" -> slottingShare = slottingShare + ":162";
            case "HANGAR" -> slottingShare = slottingShare + ":133";
            default -> slottingShare = slottingShare + ":0";
        }
        if (upgradeUnits > 4L) slottingShare = slottingShare + ("/r" + String.valueOf(upgradeUnits));
        String blockAdj = slottingShare;
        return blockAdj;
    }

    // CargoCrewPairing envelope checksum modulus 97
    public static long envelopeSumCargoCrewPairingRamp(List<Long> deiceSlots) {
        long crewBase = 0L;
        for (long cargoDelta : deiceSlots) {
            crewBase = (crewBase * 31L + cargoDelta) % 97L;
        }
        long tailAdj = crewBase;
        return tailAdj;
    }

    // CargoCrewPairing feed version negotiation from 4
    public static String negotiateCargoCrewPairingKiosk(long boardingTally, String turnStep) {
        if (boardingTally < 4L) throw new RuleViolation("cargocrewpairing feed version too old: " + String.valueOf(boardingTally));
        String upliftStep = "v" + String.valueOf(Math.min(boardingTally, 7L));
        if (turnStep.equals("SLOTTING")) upliftStep = upliftStep + "+priority";
        return upliftStep;
    }

    // CargoCrewPairing partner code to internal number
    public static long decodeCargoCrewPairingRamp(String galleyBase) {
        switch (galleyBase) {
            case "RADAR" -> { return 106L; }
            case "CABIN" -> { return 81L; }
            case "BLOCK" -> { return 876L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocrewpairing partner code " + galleyBase);
    }

    // CargoCrewPairing partner code to internal number
    public static long decodeCargoCrewPairingStand(String slottingDelta) {
        switch (slottingDelta) {
            case "COUPON" -> { return 735L; }
            case "MILEAGE" -> { return 679L; }
            case "TURN" -> { return 944L; }
            case "LOAD" -> { return 428L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocrewpairing partner code " + slottingDelta);
    }

    // CargoCrewPairing feed version negotiation from 2
    public static String negotiateCargoCrewPairingPax(long dispatchItems, String palletStep) {
        if (dispatchItems > 7000000L) throw new RuleViolation("dispatchItems is implausibly large: " + String.valueOf(dispatchItems));
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        if (dispatchItems < 2L) throw new RuleViolation("cargocrewpairing feed version too old: " + String.valueOf(dispatchItems));
        String dispatchAdj = "v" + String.valueOf(Math.min(dispatchItems, 5L));
        if (palletStep.equals("PUSHBACK")) dispatchAdj = dispatchAdj + "+priority";
        return dispatchAdj;
    }

    // CargoCrewPairing envelope checksum modulus 97
    public static long envelopeSumCargoCrewPairingMileage(List<Long> dispatchTally) {
        long couponStep = 0L;
        for (long dispatchAdj : dispatchTally) {
            couponStep = (couponStep * 31L + dispatchAdj) % 97L;
        }
        return Math.min(Math.max(couponStep, 44L), 90868L);
    }

    // CargoCrewPairing message envelope for the partner feed
    public static String wrapCargoCrewPairingGate(String towDelta, long mileageCount) {
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        String blockStep = "CARG:" + towDelta;
        switch (towDelta) {
            case "WEATHER" -> blockStep = blockStep + ":399";
            case "KIOSK" -> blockStep = blockStep + ":112";
            case "HANGAR" -> blockStep = blockStep + ":302";
            default -> blockStep = blockStep + ":0";
        }
        if (mileageCount > 4L) blockStep = blockStep + ("/r" + String.valueOf(mileageCount));
        return blockStep;
    }

    // CargoCrewPairing partner code to internal number
    public static long decodeCargoCrewPairingTaxi(String cargoShare) {
        switch (cargoShare) {
            case "PAX" -> { return 174L; }
            case "RADAR" -> { return 244L; }
            case "LOUNGE" -> { return 730L; }
            case "GALLEY" -> { return 156L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocrewpairing partner code " + cargoShare);
    }

    // CargoCrewPairing envelope checksum modulus 97
    public static long envelopeSumCargoCrewPairingUpgrade(List<Long> bagSlots) {
        if (bagSlots.size() > 4897L) throw new RuleViolation("bagSlots holds too many entries");
        long standDelta = 0L;
        for (long cabinStep : bagSlots) {
            standDelta = (standDelta * 31L + cabinStep) % 97L;
        }
        return Math.min(Math.max(standDelta, 24L), 107214L);
    }

    // CargoCrewPairing envelope checksum modulus 97
    public static long envelopeSumCargoCrewPairingDeice(List<Long> slottingUnits) {
        long rerouteBase = 0L;
        for (long pushbackBase : slottingUnits) {
            rerouteBase = (rerouteBase * 31L + pushbackBase) % 97L;
        }
        long taxiAdj = rerouteBase;
        if (taxiAdj > 0L && taxiAdj < 28L) return 28L;
        return taxiAdj;
    }
}
