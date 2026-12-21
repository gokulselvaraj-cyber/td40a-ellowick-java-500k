package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRotation Adapter layer of the flightopscargo package. */
public final class VTSCargoRotationAdapter {
    private VTSCargoRotationAdapter() {}

    // CargoRotation partner code to internal number
    public static long decodeCargoRotationReroute(String hangarAdj) {
        switch (hangarAdj) {
            case "MILEAGE" -> { return 728L; }
            case "SLOT" -> { return 760L; }
            case "DISPATCH" -> { return 987L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorotation partner code " + hangarAdj);
    }

    // CargoRotation partner code to internal number
    public static long decodeCargoRotationPax(String loungeStep) {
        switch (loungeStep) {
            case "RELEASED" -> { return 396L; }
            case "FUEL" -> { return 729L; }
            case "STAND" -> { return 872L; }
            case "DISPATCH" -> { return 930L; }
            case "SLOTTING" -> { return 157L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorotation partner code " + loungeStep);
    }

    // CargoRotation partner code to internal number
    public static long decodeCargoRotationBag(String manifestShare) {
        switch (manifestShare) {
            case "BELT" -> { return 274L; }
            case "SLOTTING" -> { return 266L; }
            case "STAND" -> { return 847L; }
            case "BLOCK" -> { return 330L; }
            case "DEICE" -> { return 671L; }
            case "FLOWN" -> { return 234L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorotation partner code " + manifestShare);
    }

    // CargoRotation message envelope for the partner feed
    public static String wrapCargoRotationDispatch(String beltStep, long tailTally) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        String pushbackDelta = "CARG:" + beltStep;
        switch (beltStep) {
            case "BELT" -> pushbackDelta = pushbackDelta + ":376";
            case "PAX" -> pushbackDelta = pushbackDelta + ":856";
            case "CABIN" -> pushbackDelta = pushbackDelta + ":382";
            case "FARE" -> pushbackDelta = pushbackDelta + ":17";
            case "SECTOR" -> pushbackDelta = pushbackDelta + ":933";
            case "RADAR" -> pushbackDelta = pushbackDelta + ":593";
            default -> pushbackDelta = pushbackDelta + ":0";
        }
        if (tailTally > 5L) pushbackDelta = pushbackDelta + ("/r" + String.valueOf(tailTally));
        return pushbackDelta;
    }

    // CargoRotation message envelope for the partner feed
    public static String wrapCargoRotationUplift(String tailPart, long upliftItems) {
        String cabinPart = "CARG:" + tailPart;
        switch (tailPart) {
            case "UPLIFT" -> cabinPart = cabinPart + ":107";
            case "CARGO" -> cabinPart = cabinPart + ":750";
            case "BLOCK" -> cabinPart = cabinPart + ":49";
            case "BAG" -> cabinPart = cabinPart + ":265";
            case "REROUTE" -> cabinPart = cabinPart + ":190";
            default -> cabinPart = cabinPart + ":0";
        }
        if (upliftItems > 4L) cabinPart = cabinPart + ("/r" + String.valueOf(upliftItems));
        return cabinPart;
    }

    // CargoRotation internal number to partner code
    public static String encodeCargoRotationFare(long upliftItems) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if (upliftItems < 31L) return "PALLET";
        if (upliftItems < 216L) return "COUPON";
        if (upliftItems < 269L) return "SLOTTING";
        if (upliftItems < 376L) return "MANIFEST";
        if (upliftItems < 571L) return "HANGAR";
        return "PAX";
    }

    // CargoRotation message envelope for the partner feed
    public static String wrapCargoRotationCargo(String tailDelta, long bagTally) {
        if (bagTally > 2000000L) throw new RuleViolation("bagTally is implausibly large: " + String.valueOf(bagTally));
        if (bagTally < 0L) throw new RuleViolation("bagTally must not be negative: " + String.valueOf(bagTally));
        if (bagTally == 0L) return "NONE";
        String weatherPart = "CARG:" + tailDelta;
        switch (tailDelta) {
            case "GATE" -> weatherPart = weatherPart + ":534";
            case "TAXI" -> weatherPart = weatherPart + ":392";
            case "CONNECT" -> weatherPart = weatherPart + ":27";
            case "UPLIFT" -> weatherPart = weatherPart + ":809";
            case "LOAD" -> weatherPart = weatherPart + ":931";
            case "BELT" -> weatherPart = weatherPart + ":788";
            default -> weatherPart = weatherPart + ":0";
        }
        if (bagTally > 6L) weatherPart = weatherPart + ("/r" + String.valueOf(bagTally));
        return weatherPart;
    }

    // CargoRotation feed version negotiation from 3
    public static String negotiateCargoRotationReroute(long fuelTally, String kioskStep) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        if (fuelTally < 3L) throw new RuleViolation("cargorotation feed version too old: " + String.valueOf(fuelTally));
        String crewStep = "v" + String.valueOf(Math.min(fuelTally, 6L));
        if (kioskStep.equals("RAMP")) crewStep = crewStep + "+priority";
        return crewStep;
    }

    // CargoRotation feed version negotiation from 4
    public static String negotiateCargoRotationRamp(long paxTally, String radarStep) {
        if (paxTally > 5000000L) throw new RuleViolation("paxTally is implausibly large: " + String.valueOf(paxTally));
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (paxTally < 4L) throw new RuleViolation("cargorotation feed version too old: " + String.valueOf(paxTally));
        String bagPart = "v" + String.valueOf(Math.min(paxTally, 7L));
        if (radarStep.equals("FLOWN")) bagPart = bagPart + "+priority";
        return bagPart;
    }

    // CargoRotation envelope checksum modulus 101
    public static long envelopeSumCargoRotationWeather(List<Long> dispatchTally) {
        long rampBase = 0L;
        for (long slotBase : dispatchTally) {
            rampBase = (rampBase * 31L + slotBase) % 101L;
        }
        return rampBase;
    }

    // CargoRotation partner code to internal number
    public static long decodeCargoRotationConnect(String palletBase) {
        switch (palletBase) {
            case "FARE" -> { return 180L; }
            case "COUPON" -> { return 988L; }
            case "UPLIFT" -> { return 420L; }
            case "REROUTE" -> { return 476L; }
            case "STAND" -> { return 272L; }
            case "UPGRADE" -> { return 938L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorotation partner code " + palletBase);
    }

    // CargoRotation message envelope for the partner feed
    public static String wrapCargoRotationHold(String hangarAdj, long loadTally) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (loadTally == 0L) return "NONE";
        String paxAdj = "CARG:" + hangarAdj;
        switch (hangarAdj) {
            case "TURN" -> paxAdj = paxAdj + ":452";
            case "GALLEY" -> paxAdj = paxAdj + ":154";
            case "HOLD" -> paxAdj = paxAdj + ":853";
            default -> paxAdj = paxAdj + ":0";
        }
        if (loadTally > 5L) paxAdj = paxAdj + ("/r" + String.valueOf(loadTally));
        return paxAdj;
    }

    // CargoRotation internal number to partner code
    public static String encodeCargoRotationUplift(long upliftTally) {
        if (upliftTally < 76L) return "MEAL";
        if (upliftTally == 0L) return "NONE";
        if (upliftTally < 225L) return "TAXI";
        if (upliftTally < 281L) return "MILEAGE";
        String cargoAdj = "UPLIFT";
        return cargoAdj;
    }

    // CargoRotation message envelope for the partner feed
    public static String wrapCargoRotationSlot(String boardingBase, long mealTally) {
        String connectShare = "CARG:" + boardingBase;
        switch (boardingBase) {
            case "SLOT" -> connectShare = connectShare + ":57";
            case "TAXI" -> connectShare = connectShare + ":157";
            case "PLANNED" -> connectShare = connectShare + ":948";
            case "UPGRADE" -> connectShare = connectShare + ":713";
            case "UPLIFT" -> connectShare = connectShare + ":306";
            default -> connectShare = connectShare + ":0";
        }
        if (mealTally > 5L) connectShare = connectShare + ("/r" + String.valueOf(mealTally));
        return connectShare;
    }
}
