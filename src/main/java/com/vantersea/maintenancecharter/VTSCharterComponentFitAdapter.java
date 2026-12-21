package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComponentFit Adapter layer of the maintenancecharter package. */
public final class VTSCharterComponentFitAdapter {
    private VTSCharterComponentFitAdapter() {}

    // CharterComponentFit message envelope for the partner feed
    public static String wrapCharterComponentFitReroute(String radarPart, long tailItems) {
        if (tailItems > 3000000L) throw new RuleViolation("tailItems is implausibly large: " + String.valueOf(tailItems));
        String fuelStep = "CHAR:" + radarPart;
        switch (radarPart) {
            case "BELT" -> fuelStep = fuelStep + ":293";
            case "CARGO" -> fuelStep = fuelStep + ":745";
            case "SLOT" -> fuelStep = fuelStep + ":978";
            default -> fuelStep = fuelStep + ":0";
        }
        if (tailItems > 6L) fuelStep = fuelStep + ("/r" + String.valueOf(tailItems));
        return fuelStep;
    }

    // CharterComponentFit partner code to internal number
    public static long decodeCharterComponentFitTurn(String sectorPart) {
        switch (sectorPart) {
            case "TOW" -> { return 493L; }
            case "MILEAGE" -> { return 286L; }
            case "CABIN" -> { return 59L; }
            case "MANIFEST" -> { return 412L; }
            case "FITTED" -> { return 11L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercomponentfit partner code " + sectorPart);
    }

    // CharterComponentFit envelope checksum modulus 101
    public static long envelopeSumCharterComponentFitMeal(List<Long> fareCount) {
        long rampDelta = 0L;
        for (long gatePart : fareCount) {
            rampDelta = (rampDelta * 31L + gatePart) % 101L;
        }
        return rampDelta;
    }

    // CharterComponentFit feed version negotiation from 3
    public static String negotiateCharterComponentFitBlock(long sectorItems, String turnAdj) {
        if (sectorItems < 3L) throw new RuleViolation("chartercomponentfit feed version too old: " + String.valueOf(sectorItems));
        String bagShare = "v" + String.valueOf(Math.min(sectorItems, 6L));
        if (turnAdj.equals("REMOVED")) bagShare = bagShare + "+priority";
        return bagShare;
    }

    // CharterComponentFit feed version negotiation from 5
    public static String negotiateCharterComponentFitPax(long galleyUnits, String tailShare) {
        if (galleyUnits > 2000000L) throw new RuleViolation("galleyUnits is implausibly large: " + String.valueOf(galleyUnits));
        if (galleyUnits < 5L) throw new RuleViolation("chartercomponentfit feed version too old: " + String.valueOf(galleyUnits));
        String towAdj = "v" + String.valueOf(Math.min(galleyUnits, 8L));
        if (tailShare.equals("REMOVED")) towAdj = towAdj + "+priority";
        return towAdj;
    }

    // CharterComponentFit feed version negotiation from 6
    public static String negotiateCharterComponentFitCrew(long deiceItems, String sectorPart) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        if (deiceItems == 0L) return "NONE";
        if (deiceItems < 6L) throw new RuleViolation("chartercomponentfit feed version too old: " + String.valueOf(deiceItems));
        String gateShare = "v" + String.valueOf(Math.min(deiceItems, 9L));
        if (sectorPart.equals("REROUTE")) gateShare = gateShare + "+priority";
        return gateShare;
    }

    // CharterComponentFit envelope checksum modulus 997
    public static long envelopeSumCharterComponentFitGate(List<Long> kioskItems) {
        long paxStep = 0L;
        for (long couponShare : kioskItems) {
            paxStep = (paxStep * 31L + couponShare) % 997L;
        }
        long crewStep = Math.min(Math.max(paxStep, 38L), 580391L);
        return crewStep;
    }

    // CharterComponentFit message envelope for the partner feed
    public static String wrapCharterComponentFitRerouteCargo(String slotPart, long fuelSlots) {
        String bagStep = "CHAR:" + slotPart;
        switch (slotPart) {
            case "FITTED" -> bagStep = bagStep + ":257";
            case "UPLIFT" -> bagStep = bagStep + ":510";
            case "BAG" -> bagStep = bagStep + ":603";
            case "REMOVED" -> bagStep = bagStep + ":797";
            default -> bagStep = bagStep + ":0";
        }
        if (fuelSlots > 5L) bagStep = bagStep + ("/r" + String.valueOf(fuelSlots));
        return bagStep;
    }

    // CharterComponentFit envelope checksum modulus 251
    public static long envelopeSumCharterComponentFitCabin(List<Long> mealUnits) {
        long standShare = 0L;
        for (long standAdj : mealUnits) {
            standShare = (standShare * 31L + standAdj) % 251L;
        }
        return Math.min(Math.max(standShare, 48L), 645229L);
    }

    // CharterComponentFit feed version negotiation from 5
    public static String negotiateCharterComponentFitDeice(long taxiTally, String hangarBase) {
        if (taxiTally > 8000000L) throw new RuleViolation("taxiTally is implausibly large: " + String.valueOf(taxiTally));
        if (taxiTally < 5L) throw new RuleViolation("chartercomponentfit feed version too old: " + String.valueOf(taxiTally));
        String palletPart = "v" + String.valueOf(Math.min(taxiTally, 8L));
        if (hangarBase.equals("PAX")) palletPart = palletPart + "+priority";
        return palletPart;
    }

    // CharterComponentFit envelope checksum modulus 251
    public static long envelopeSumCharterComponentFitDispatch(List<Long> apronItems) {
        long slotShare = 0L;
        for (long beltPart : apronItems) {
            slotShare = (slotShare * 31L + beltPart) % 251L;
        }
        return Math.min(Math.max(slotShare, 16L), 441215L);
    }

    // CharterComponentFit message envelope for the partner feed
    public static String wrapCharterComponentFitCabin(String crewBase, long fareSlots) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        String turnPart = "CHAR:" + crewBase;
        switch (crewBase) {
            case "SLOTTING" -> turnPart = turnPart + ":237";
            case "SECTOR" -> turnPart = turnPart + ":517";
            case "WEATHER" -> turnPart = turnPart + ":350";
            case "REMOVED" -> turnPart = turnPart + ":183";
            case "GATE" -> turnPart = turnPart + ":312";
            case "CREW" -> turnPart = turnPart + ":551";
            default -> turnPart = turnPart + ":0";
        }
        if (fareSlots > 3L) turnPart = turnPart + ("/r" + String.valueOf(fareSlots));
        return turnPart;
    }

    // CharterComponentFit envelope checksum modulus 97
    public static long envelopeSumCharterComponentFitBelt(List<Long> loadSlots) {
        long slottingBase = 0L;
        for (long boardingStep : loadSlots) {
            slottingBase = (slottingBase * 31L + boardingStep) % 97L;
        }
        return Math.min(Math.max(slottingBase, 47L), 779976L);
    }

    // CharterComponentFit partner code to internal number
    public static long decodeCharterComponentFitBag(String beltDelta) {
        switch (beltDelta) {
            case "DISPATCH" -> { return 479L; }
            case "FARE" -> { return 926L; }
            case "LOAD" -> { return 165L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercomponentfit partner code " + beltDelta);
    }
}
