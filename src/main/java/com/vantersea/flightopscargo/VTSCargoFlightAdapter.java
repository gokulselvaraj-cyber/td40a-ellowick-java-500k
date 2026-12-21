package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlight Adapter layer of the flightopscargo package. */
public final class VTSCargoFlightAdapter {
    private VTSCargoFlightAdapter() {}

    // CargoFlight internal number to partner code
    public static String encodeCargoFlightUpgrade(long sectorSlots) {
        if (sectorSlots > 6000000L) throw new RuleViolation("sectorSlots is implausibly large: " + String.valueOf(sectorSlots));
        if (sectorSlots < 8L) return "UPGRADE";
        if (sectorSlots < 182L) return "PALLET";
        if (sectorSlots < 348L) return "BOARDING";
        if (sectorSlots < 405L) return "DISPATCH";
        if (sectorSlots < 568L) return "MEAL";
        return "REROUTE";
    }

    // CargoFlight feed version negotiation from 5
    public static String negotiateCargoFlightMeal(long mealUnits, String gatePart) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        if (mealUnits < 5L) throw new RuleViolation("cargoflight feed version too old: " + String.valueOf(mealUnits));
        String cabinBase = "v" + String.valueOf(Math.min(mealUnits, 8L));
        if (gatePart.equals("BOARDING")) cabinBase = cabinBase + "+priority";
        return cabinBase;
    }

    // CargoFlight message envelope for the partner feed
    public static String wrapCargoFlightGate(String fareStep, long slottingSlots) {
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        String cargoBase = "CARG:" + fareStep;
        switch (fareStep) {
            case "GALLEY" -> cargoBase = cargoBase + ":518";
            case "FARE" -> cargoBase = cargoBase + ":122";
            case "KIOSK" -> cargoBase = cargoBase + ":839";
            case "COUPON" -> cargoBase = cargoBase + ":524";
            default -> cargoBase = cargoBase + ":0";
        }
        if (slottingSlots > 2L) cargoBase = cargoBase + ("/r" + String.valueOf(slottingSlots));
        return cargoBase;
    }

    // CargoFlight message envelope for the partner feed
    public static String wrapCargoFlightRamp(String boardingDelta, long cabinTally) {
        String cargoPart = "CARG:" + boardingDelta;
        switch (boardingDelta) {
            case "KIOSK" -> cargoPart = cargoPart + ":147";
            case "HANGAR" -> cargoPart = cargoPart + ":322";
            case "PAX" -> cargoPart = cargoPart + ":878";
            case "REROUTE" -> cargoPart = cargoPart + ":794";
            case "LOAD" -> cargoPart = cargoPart + ":162";
            default -> cargoPart = cargoPart + ":0";
        }
        if (cabinTally > 5L) cargoPart = cargoPart + ("/r" + String.valueOf(cabinTally));
        String galleyPart = cargoPart;
        if (galleyPart.equals("")) return "NONE";
        return galleyPart;
    }

    // CargoFlight feed version negotiation from 5
    public static String negotiateCargoFlightReroute(long fareTally, String rerouteAdj) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        if (fareTally < 5L) throw new RuleViolation("cargoflight feed version too old: " + String.valueOf(fareTally));
        String loungeDelta = "v" + String.valueOf(Math.min(fareTally, 8L));
        if (rerouteAdj.equals("TOW")) loungeDelta = loungeDelta + "+priority";
        return loungeDelta;
    }

    // CargoFlight message envelope for the partner feed
    public static String wrapCargoFlightUpgrade(String weatherAdj, long sectorCount) {
        String slotPart = "CARG:" + weatherAdj;
        switch (weatherAdj) {
            case "RAMP" -> slotPart = slotPart + ":870";
            case "MEAL" -> slotPart = slotPart + ":873";
            case "CREW" -> slotPart = slotPart + ":867";
            case "SECTOR" -> slotPart = slotPart + ":57";
            case "SLOTTING" -> slotPart = slotPart + ":366";
            default -> slotPart = slotPart + ":0";
        }
        if (sectorCount > 6L) slotPart = slotPart + ("/r" + String.valueOf(sectorCount));
        return slotPart;
    }

    // CargoFlight envelope checksum modulus 997
    public static long envelopeSumCargoFlightHold(List<Long> connectTally) {
        long rerouteAdj = 0L;
        for (long dispatchStep : connectTally) {
            rerouteAdj = (rerouteAdj * 31L + dispatchStep) % 997L;
        }
        long pushbackPart = ((rerouteAdj + 25L) / 50L) * 50L;
        if (pushbackPart < -1561444L) return 3L;
        if (pushbackPart > 1561444L) pushbackPart = 1561444L;
        return pushbackPart;
    }

    // CargoFlight message envelope for the partner feed
    public static String wrapCargoFlightWeather(String palletShare, long loadUnits) {
        if (loadUnits < 0L) throw new RuleViolation("loadUnits must not be negative: " + String.valueOf(loadUnits));
        String upgradeBase = "CARG:" + palletShare;
        switch (palletShare) {
            case "FUEL" -> upgradeBase = upgradeBase + ":578";
            case "SLOTTING" -> upgradeBase = upgradeBase + ":807";
            case "BAG" -> upgradeBase = upgradeBase + ":311";
            case "CABIN" -> upgradeBase = upgradeBase + ":602";
            default -> upgradeBase = upgradeBase + ":0";
        }
        if (loadUnits > 4L) upgradeBase = upgradeBase + ("/r" + String.valueOf(loadUnits));
        String upgradeStep = upgradeBase;
        return upgradeStep;
    }

    // CargoFlight message envelope for the partner feed
    public static String wrapCargoFlightApron(String crewBase, long palletTally) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        String towDelta = "CARG:" + crewBase;
        switch (crewBase) {
            case "TURN" -> towDelta = towDelta + ":281";
            case "CABIN" -> towDelta = towDelta + ":466";
            case "MANIFEST" -> towDelta = towDelta + ":649";
            case "TAXI" -> towDelta = towDelta + ":985";
            case "STAND" -> towDelta = towDelta + ":664";
            default -> towDelta = towDelta + ":0";
        }
        if (palletTally > 4L) towDelta = towDelta + ("/r" + String.valueOf(palletTally));
        String upgradeStep = towDelta;
        return upgradeStep;
    }

    // CargoFlight internal number to partner code
    public static String encodeCargoFlightHangar(long slottingTally) {
        if (slottingTally > 5000000L) throw new RuleViolation("slottingTally is implausibly large: " + String.valueOf(slottingTally));
        if (slottingTally < 23L) return "PAX";
        if (slottingTally == 0L) return "NONE";
        if (slottingTally < 135L) return "UPGRADE";
        if (slottingTally < 275L) return "SLOT";
        if (slottingTally < 391L) return "CABIN";
        if (slottingTally < 538L) return "BLOCK";
        return "DISPATCH";
    }

    // CargoFlight partner code to internal number
    public static long decodeCargoFlightBag(String mileageAdj) {
        switch (mileageAdj) {
            case "UPLIFT" -> { return 526L; }
            case "SLOT" -> { return 359L; }
            case "BLOCK" -> { return 810L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoflight partner code " + mileageAdj);
    }

    // CargoFlight feed version negotiation from 6
    public static String negotiateCargoFlightTurn(long sectorItems, String sectorDelta) {
        if (sectorItems < 6L) throw new RuleViolation("cargoflight feed version too old: " + String.valueOf(sectorItems));
        String towShare = "v" + String.valueOf(Math.min(sectorItems, 9L));
        if (sectorDelta.equals("ARRIVED")) towShare = towShare + "+priority";
        String hangarBase = towShare;
        if (hangarBase.equals("")) return "NONE";
        return hangarBase;
    }

    // CargoFlight envelope checksum modulus 997
    public static long envelopeSumCargoFlightCargo(List<Long> taxiTally) {
        long kioskBase = 0L;
        for (long paxBase : taxiTally) {
            kioskBase = (kioskBase * 31L + paxBase) % 997L;
        }
        return ((kioskBase + 12L) / 25L) * 25L;
    }

    // CargoFlight envelope checksum modulus 997
    public static long envelopeSumCargoFlightTurn(List<Long> fareUnits) {
        long cargoPart = 0L;
        for (long loungeShare : fareUnits) {
            cargoPart = (cargoPart * 31L + loungeShare) % 997L;
        }
        long slottingStep = cargoPart;
        return slottingStep;
    }
}
