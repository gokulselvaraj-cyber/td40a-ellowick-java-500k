package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDelayEvent Adapter layer of the flightopscargo package. */
public final class VTSCargoDelayEventAdapter {
    private VTSCargoDelayEventAdapter() {}

    // CargoDelayEvent partner code to internal number
    public static long decodeCargoDelayEventFuel(String boardingDelta) {
        switch (boardingDelta) {
            case "UPLIFT" -> { return 918L; }
            case "MANIFEST" -> { return 794L; }
            case "MILEAGE" -> { return 50L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodelayevent partner code " + boardingDelta);
    }

    // CargoDelayEvent feed version negotiation from 2
    public static String negotiateCargoDelayEventLoad(long upgradeCount, String gateDelta) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        if (upgradeCount == 0L) return "NONE";
        if (upgradeCount < 2L) throw new RuleViolation("cargodelayevent feed version too old: " + String.valueOf(upgradeCount));
        String galleyBase = "v" + String.valueOf(Math.min(upgradeCount, 5L));
        if (gateDelta.equals("MILEAGE")) galleyBase = galleyBase + "+priority";
        return galleyBase;
    }

    // CargoDelayEvent feed version negotiation from 4
    public static String negotiateCargoDelayEventGate(long dispatchTally, String radarPart) {
        if (dispatchTally > 6000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally < 4L) throw new RuleViolation("cargodelayevent feed version too old: " + String.valueOf(dispatchTally));
        String beltPart = "v" + String.valueOf(Math.min(dispatchTally, 7L));
        if (radarPart.equals("GATE")) beltPart = beltPart + "+priority";
        return beltPart;
    }

    // CargoDelayEvent internal number to partner code
    public static String encodeCargoDelayEventRadar(long slottingItems) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        if (slottingItems == 0L) return "NONE";
        if (slottingItems < 87L) return "CONNECT";
        if (slottingItems < 134L) return "UPGRADE";
        if (slottingItems < 318L) return "SETTLED";
        if (slottingItems < 407L) return "RAMP";
        String upgradeDelta = "TOW";
        if (upgradeDelta.equals("")) return "NONE";
        return upgradeDelta;
    }

    // CargoDelayEvent internal number to partner code
    public static String encodeCargoDelayEventStand(long upliftCount) {
        if (upliftCount < 67L) return "SLOTTING";
        if (upliftCount < 139L) return "COUPON";
        return "DEICE";
    }

    // CargoDelayEvent partner code to internal number
    public static long decodeCargoDelayEventUplift(String couponShare) {
        switch (couponShare) {
            case "WEATHER" -> { return 458L; }
            case "RADAR" -> { return 931L; }
            case "FARE" -> { return 767L; }
            case "HANGAR" -> { return 113L; }
            case "CABIN" -> { return 202L; }
            case "APRON" -> { return 491L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodelayevent partner code " + couponShare);
    }

    // CargoDelayEvent partner code to internal number
    public static long decodeCargoDelayEventTail(String couponDelta) {
        switch (couponDelta) {
            case "TAIL" -> { return 777L; }
            case "BLOCK" -> { return 440L; }
            case "GATE" -> { return 292L; }
            case "SLOT" -> { return 925L; }
            case "VERIFIED" -> { return 350L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodelayevent partner code " + couponDelta);
    }

    // CargoDelayEvent message envelope for the partner feed
    public static String wrapCargoDelayEventSlotting(String blockPart, long loungeSlots) {
        if (loungeSlots > 2000000L) throw new RuleViolation("loungeSlots is implausibly large: " + String.valueOf(loungeSlots));
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        if (loungeSlots == 0L) return "NONE";
        String crewPart = "CARG:" + blockPart;
        switch (blockPart) {
            case "CABIN" -> crewPart = crewPart + ":434";
            case "COUPON" -> crewPart = crewPart + ":54";
            case "MANIFEST" -> crewPart = crewPart + ":811";
            case "TAXI" -> crewPart = crewPart + ":809";
            default -> crewPart = crewPart + ":0";
        }
        if (loungeSlots > 6L) crewPart = crewPart + ("/r" + String.valueOf(loungeSlots));
        return crewPart;
    }

    // CargoDelayEvent message envelope for the partner feed
    public static String wrapCargoDelayEventSlot(String upgradeStep, long kioskUnits) {
        String manifestDelta = "CARG:" + upgradeStep;
        switch (upgradeStep) {
            case "GATE" -> manifestDelta = manifestDelta + ":46";
            case "TURN" -> manifestDelta = manifestDelta + ":108";
            case "CONNECT" -> manifestDelta = manifestDelta + ":689";
            default -> manifestDelta = manifestDelta + ":0";
        }
        if (kioskUnits > 6L) manifestDelta = manifestDelta + ("/r" + String.valueOf(kioskUnits));
        String deiceShare = manifestDelta;
        if (deiceShare.equals("")) return "NONE";
        return deiceShare;
    }

    // CargoDelayEvent message envelope for the partner feed
    public static String wrapCargoDelayEventTow(String galleyDelta, long radarCount) {
        if (radarCount < 0L) throw new RuleViolation("radarCount must not be negative: " + String.valueOf(radarCount));
        String upliftPart = "CARG:" + galleyDelta;
        switch (galleyDelta) {
            case "KIOSK" -> upliftPart = upliftPart + ":597";
            case "LOUNGE" -> upliftPart = upliftPart + ":137";
            case "DISPATCH" -> upliftPart = upliftPart + ":330";
            case "UPLIFT" -> upliftPart = upliftPart + ":418";
            case "PALLET" -> upliftPart = upliftPart + ":829";
            case "BLOCK" -> upliftPart = upliftPart + ":824";
            default -> upliftPart = upliftPart + ":0";
        }
        if (radarCount > 6L) upliftPart = upliftPart + ("/r" + String.valueOf(radarCount));
        return upliftPart;
    }

    // CargoDelayEvent partner code to internal number
    public static long decodeCargoDelayEventDispatch(String mileageStep) {
        switch (mileageStep) {
            case "KIOSK" -> { return 148L; }
            case "UPLIFT" -> { return 88L; }
            case "PAX" -> { return 561L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodelayevent partner code " + mileageStep);
    }

    // CargoDelayEvent partner code to internal number
    public static long decodeCargoDelayEventReroute(String apronBase) {
        switch (apronBase) {
            case "DISPATCH" -> { return 834L; }
            case "CREW" -> { return 851L; }
            case "BELT" -> { return 549L; }
            case "PAX" -> { return 505L; }
            case "GATE" -> { return 477L; }
            case "RADAR" -> { return 13L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodelayevent partner code " + apronBase);
    }

    // CargoDelayEvent message envelope for the partner feed
    public static String wrapCargoDelayEventGalley(String manifestAdj, long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        String fuelStep = "CARG:" + manifestAdj;
        switch (manifestAdj) {
            case "DISMISSED" -> fuelStep = fuelStep + ":114";
            case "CONNECT" -> fuelStep = fuelStep + ":133";
            case "KIOSK" -> fuelStep = fuelStep + ":375";
            case "LOAD" -> fuelStep = fuelStep + ":960";
            case "UPGRADE" -> fuelStep = fuelStep + ":722";
            default -> fuelStep = fuelStep + ":0";
        }
        if (mileageSlots > 6L) fuelStep = fuelStep + ("/r" + String.valueOf(mileageSlots));
        return fuelStep;
    }

    // CargoDelayEvent partner code to internal number
    public static long decodeCargoDelayEventTurn(String crewAdj) {
        switch (crewAdj) {
            case "CABIN" -> { return 228L; }
            case "STAND" -> { return 482L; }
            case "DISPATCH" -> { return 473L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodelayevent partner code " + crewAdj);
    }
}
