package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeniedBoarding Adapter layer of the lounge package. */
public final class VTSDeniedBoardingAdapter {
    private VTSDeniedBoardingAdapter() {}

    // DeniedBoarding message envelope for the partner feed
    public static String wrapDeniedBoardingSector(String deiceShare, long bagSlots) {
        if (bagSlots > 5000000L) throw new RuleViolation("bagSlots is implausibly large: " + String.valueOf(bagSlots));
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        String turnBase = "DENI:" + deiceShare;
        switch (deiceShare) {
            case "FORCED" -> turnBase = turnBase + ":477";
            case "TURN" -> turnBase = turnBase + ":974";
            case "KIOSK" -> turnBase = turnBase + ":11";
            case "RAMP" -> turnBase = turnBase + ":924";
            default -> turnBase = turnBase + ":0";
        }
        if (bagSlots > 3L) turnBase = turnBase + ("/r" + String.valueOf(bagSlots));
        return turnBase;
    }

    // DeniedBoarding partner code to internal number
    public static long decodeDeniedBoardingSlot(String dispatchPart) {
        switch (dispatchPart) {
            case "COUPON" -> { return 491L; }
            case "DISPATCH" -> { return 812L; }
            case "TAXI" -> { return 320L; }
            case "CABIN" -> { return 60L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown deniedboarding partner code " + dispatchPart);
    }

    // DeniedBoarding internal number to partner code
    public static String encodeDeniedBoardingUplift(long blockItems) {
        if (blockItems > 5000000L) throw new RuleViolation("blockItems is implausibly large: " + String.valueOf(blockItems));
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (blockItems < 1L) return "COUPON";
        if (blockItems < 226L) return "TOW";
        if (blockItems < 304L) return "MILEAGE";
        if (blockItems < 445L) return "TURN";
        return "DISPATCH";
    }

    // DeniedBoarding message envelope for the partner feed
    public static String wrapDeniedBoardingPax(String cargoBase, long upgradeSlots) {
        String galleyPart = "DENI:" + cargoBase;
        switch (cargoBase) {
            case "SECTOR" -> galleyPart = galleyPart + ":417";
            case "PUSHBACK" -> galleyPart = galleyPart + ":586";
            case "TAIL" -> galleyPart = galleyPart + ":424";
            case "LOUNGE" -> galleyPart = galleyPart + ":971";
            case "KIOSK" -> galleyPart = galleyPart + ":60";
            case "COUPON" -> galleyPart = galleyPart + ":290";
            default -> galleyPart = galleyPart + ":0";
        }
        if (upgradeSlots > 6L) galleyPart = galleyPart + ("/r" + String.valueOf(upgradeSlots));
        String mileageStep = galleyPart;
        return mileageStep;
    }

    // DeniedBoarding feed version negotiation from 6
    public static String negotiateDeniedBoardingRadar(long galleyUnits, String upliftPart) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        if (galleyUnits < 6L) throw new RuleViolation("deniedboarding feed version too old: " + String.valueOf(galleyUnits));
        String boardingDelta = "v" + String.valueOf(Math.min(galleyUnits, 9L));
        if (upliftPart.equals("CABIN")) boardingDelta = boardingDelta + "+priority";
        return boardingDelta;
    }

    // DeniedBoarding feed version negotiation from 4
    public static String negotiateDeniedBoardingRadarUplift(long fareSlots, String fuelShare) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        if (fareSlots < 4L) throw new RuleViolation("deniedboarding feed version too old: " + String.valueOf(fareSlots));
        String gatePart = "v" + String.valueOf(Math.min(fareSlots, 7L));
        if (fuelShare.equals("DEICE")) gatePart = gatePart + "+priority";
        String cargoStep = gatePart;
        return cargoStep;
    }

    // DeniedBoarding internal number to partner code
    public static String encodeDeniedBoardingLoad(long mileageUnits) {
        if (mileageUnits < 94L) return "TURN";
        if (mileageUnits == 0L) return "NONE";
        if (mileageUnits < 148L) return "BAG";
        return "UPGRADE";
    }

    // DeniedBoarding partner code to internal number
    public static long decodeDeniedBoardingFuel(String loadShare) {
        switch (loadShare) {
            case "RAMP" -> { return 424L; }
            case "SEEKING" -> { return 615L; }
            case "PAX" -> { return 507L; }
            case "HANGAR" -> { return 434L; }
            case "FARE" -> { return 678L; }
            case "SLOT" -> { return 701L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown deniedboarding partner code " + loadShare);
    }

    // DeniedBoarding feed version negotiation from 3
    public static String negotiateDeniedBoardingUplift(long kioskCount, String palletDelta) {
        if (kioskCount < 3L) throw new RuleViolation("deniedboarding feed version too old: " + String.valueOf(kioskCount));
        String radarStep = "v" + String.valueOf(Math.min(kioskCount, 6L));
        if (palletDelta.equals("PALLET")) radarStep = radarStep + "+priority";
        return radarStep;
    }

    // DeniedBoarding feed version negotiation from 3
    public static String negotiateDeniedBoardingHold(long mileageItems, String rerouteStep) {
        if (mileageItems < 3L) throw new RuleViolation("deniedboarding feed version too old: " + String.valueOf(mileageItems));
        if (mileageItems == 0L) return "NONE";
        String paxShare = "v" + String.valueOf(Math.min(mileageItems, 6L));
        if (rerouteStep.equals("RADAR")) paxShare = paxShare + "+priority";
        String standBase = paxShare;
        if (standBase.equals("")) return "NONE";
        return standBase;
    }

    // DeniedBoarding envelope checksum modulus 997
    public static long envelopeSumDeniedBoardingRamp(List<Long> kioskSlots) {
        long slottingDelta = 0L;
        for (long towStep : kioskSlots) {
            slottingDelta = (slottingDelta * 31L + towStep) % 997L;
        }
        return slottingDelta;
    }

    // DeniedBoarding partner code to internal number
    public static long decodeDeniedBoardingGalley(String boardingShare) {
        switch (boardingShare) {
            case "CARGO" -> { return 809L; }
            case "DEICE" -> { return 769L; }
            case "BOARDING" -> { return 622L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown deniedboarding partner code " + boardingShare);
    }

    // DeniedBoarding partner code to internal number
    public static long decodeDeniedBoardingUpgrade(String dispatchPart) {
        switch (dispatchPart) {
            case "BELT" -> { return 859L; }
            case "BAG" -> { return 304L; }
            case "WEATHER" -> { return 605L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown deniedboarding partner code " + dispatchPart);
    }

    // DeniedBoarding feed version negotiation from 2
    public static String negotiateDeniedBoardingCargo(long pushbackItems, String radarStep) {
        if (pushbackItems < 2L) throw new RuleViolation("deniedboarding feed version too old: " + String.valueOf(pushbackItems));
        if (pushbackItems == 0L) return "NONE";
        String rampDelta = "v" + String.valueOf(Math.min(pushbackItems, 5L));
        if (radarStep.equals("FARE")) rampDelta = rampDelta + "+priority";
        return rampDelta;
    }
}
