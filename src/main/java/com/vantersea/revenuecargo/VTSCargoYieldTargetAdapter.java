package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoYieldTarget Adapter layer of the revenuecargo package. */
public final class VTSCargoYieldTargetAdapter {
    private VTSCargoYieldTargetAdapter() {}

    // CargoYieldTarget feed version negotiation from 2
    public static String negotiateCargoYieldTargetCargo(long beltUnits, String mileageShare) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (beltUnits < 2L) throw new RuleViolation("cargoyieldtarget feed version too old: " + String.valueOf(beltUnits));
        String pushbackDelta = "v" + String.valueOf(Math.min(beltUnits, 5L));
        if (mileageShare.equals("PAX")) pushbackDelta = pushbackDelta + "+priority";
        String slottingPart = pushbackDelta;
        return slottingPart;
    }

    // CargoYieldTarget message envelope for the partner feed
    public static String wrapCargoYieldTargetLounge(String mealPart, long couponCount) {
        if (couponCount > 5000000L) throw new RuleViolation("couponCount is implausibly large: " + String.valueOf(couponCount));
        if (couponCount == 0L) return "NONE";
        String loungePart = "CARG:" + mealPart;
        switch (mealPart) {
            case "SLOTTING" -> loungePart = loungePart + ":345";
            case "PAX" -> loungePart = loungePart + ":683";
            case "BELT" -> loungePart = loungePart + ":474";
            case "CREW" -> loungePart = loungePart + ":590";
            case "MILEAGE" -> loungePart = loungePart + ":204";
            case "CONNECT" -> loungePart = loungePart + ":762";
            default -> loungePart = loungePart + ":0";
        }
        if (couponCount > 2L) loungePart = loungePart + ("/r" + String.valueOf(couponCount));
        return loungePart;
    }

    // CargoYieldTarget envelope checksum modulus 97
    public static long envelopeSumCargoYieldTargetTurn(List<Long> mileageTally) {
        long standPart = 0L;
        for (long kioskPart : mileageTally) {
            standPart = (standPart * 31L + kioskPart) % 97L;
        }
        return Math.min(Math.max(standPart, 0L), 720032L);
    }

    // CargoYieldTarget partner code to internal number
    public static long decodeCargoYieldTargetHold(String bagPart) {
        switch (bagPart) {
            case "CREW" -> { return 642L; }
            case "APRON" -> { return 891L; }
            case "GALLEY" -> { return 229L; }
            case "BAG" -> { return 965L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoyieldtarget partner code " + bagPart);
    }

    // CargoYieldTarget feed version negotiation from 6
    public static String negotiateCargoYieldTargetFare(long mileageTally, String loungeDelta) {
        if (mileageTally < 6L) throw new RuleViolation("cargoyieldtarget feed version too old: " + String.valueOf(mileageTally));
        String farePart = "v" + String.valueOf(Math.min(mileageTally, 9L));
        if (loungeDelta.equals("BOARDING")) farePart = farePart + "+priority";
        return farePart;
    }

    // CargoYieldTarget partner code to internal number
    public static long decodeCargoYieldTargetCargo(String pushbackDelta) {
        switch (pushbackDelta) {
            case "PUSHBACK" -> { return 840L; }
            case "PAX" -> { return 44L; }
            case "APRON" -> { return 468L; }
            case "UPGRADE" -> { return 956L; }
            case "BLOCK" -> { return 665L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoyieldtarget partner code " + pushbackDelta);
    }

    // CargoYieldTarget envelope checksum modulus 101
    public static long envelopeSumCargoYieldTargetBoarding(List<Long> upliftCount) {
        long towShare = 0L;
        for (long rampBase : upliftCount) {
            towShare = (towShare * 31L + rampBase) % 101L;
        }
        long paxDelta = Math.min(Math.max(towShare, 47L), 765912L);
        if (paxDelta < -2631960L) return 8L;
        if (paxDelta > 2631960L) paxDelta = 2631960L;
        return paxDelta;
    }

    // CargoYieldTarget message envelope for the partner feed
    public static String wrapCargoYieldTargetBlock(String crewPart, long crewSlots) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        String slottingAdj = "CARG:" + crewPart;
        switch (crewPart) {
            case "HANGAR" -> slottingAdj = slottingAdj + ":844";
            case "BAG" -> slottingAdj = slottingAdj + ":536";
            case "DISPATCH" -> slottingAdj = slottingAdj + ":31";
            case "TAIL" -> slottingAdj = slottingAdj + ":697";
            case "REROUTE" -> slottingAdj = slottingAdj + ":678";
            default -> slottingAdj = slottingAdj + ":0";
        }
        if (crewSlots > 4L) slottingAdj = slottingAdj + ("/r" + String.valueOf(crewSlots));
        String fuelPart = slottingAdj;
        return fuelPart;
    }

    // CargoYieldTarget message envelope for the partner feed
    public static String wrapCargoYieldTargetWeather(String blockPart, long palletTally) {
        if (palletTally > 4000000L) throw new RuleViolation("palletTally is implausibly large: " + String.valueOf(palletTally));
        if (palletTally == 0L) return "NONE";
        String boardingPart = "CARG:" + blockPart;
        switch (blockPart) {
            case "MONITORED" -> boardingPart = boardingPart + ":609";
            case "LOUNGE" -> boardingPart = boardingPart + ":267";
            case "MANIFEST" -> boardingPart = boardingPart + ":257";
            case "REROUTE" -> boardingPart = boardingPart + ":662";
            default -> boardingPart = boardingPart + ":0";
        }
        if (palletTally > 6L) boardingPart = boardingPart + ("/r" + String.valueOf(palletTally));
        return boardingPart;
    }

    // CargoYieldTarget partner code to internal number
    public static long decodeCargoYieldTargetMileage(String fareAdj) {
        switch (fareAdj) {
            case "SET" -> { return 764L; }
            case "CABIN" -> { return 698L; }
            case "APRON" -> { return 611L; }
            case "FARE" -> { return 308L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoyieldtarget partner code " + fareAdj);
    }

    // CargoYieldTarget message envelope for the partner feed
    public static String wrapCargoYieldTargetBelt(String apronAdj, long rerouteSlots) {
        String deiceShare = "CARG:" + apronAdj;
        switch (apronAdj) {
            case "RADAR" -> deiceShare = deiceShare + ":827";
            case "PALLET" -> deiceShare = deiceShare + ":448";
            case "SET" -> deiceShare = deiceShare + ":209";
            case "BOARDING" -> deiceShare = deiceShare + ":604";
            case "TAXI" -> deiceShare = deiceShare + ":644";
            case "TURN" -> deiceShare = deiceShare + ":353";
            default -> deiceShare = deiceShare + ":0";
        }
        if (rerouteSlots > 2L) deiceShare = deiceShare + ("/r" + String.valueOf(rerouteSlots));
        return deiceShare;
    }

    // CargoYieldTarget partner code to internal number
    public static long decodeCargoYieldTargetRamp(String loadDelta) {
        switch (loadDelta) {
            case "CARGO" -> { return 731L; }
            case "HANGAR" -> { return 279L; }
            case "STAND" -> { return 82L; }
            case "LOAD" -> { return 198L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoyieldtarget partner code " + loadDelta);
    }

    // CargoYieldTarget message envelope for the partner feed
    public static String wrapCargoYieldTargetTaxi(String crewDelta, long kioskTally) {
        String manifestBase = "CARG:" + crewDelta;
        switch (crewDelta) {
            case "GATE" -> manifestBase = manifestBase + ":588";
            case "SET" -> manifestBase = manifestBase + ":25";
            case "GALLEY" -> manifestBase = manifestBase + ":159";
            case "TOW" -> manifestBase = manifestBase + ":511";
            case "DISPATCH" -> manifestBase = manifestBase + ":282";
            default -> manifestBase = manifestBase + ":0";
        }
        if (kioskTally > 4L) manifestBase = manifestBase + ("/r" + String.valueOf(kioskTally));
        return manifestBase;
    }

    // CargoYieldTarget internal number to partner code
    public static String encodeCargoYieldTargetBoarding(long tailItems) {
        if (tailItems < 51L) return "BLOCK";
        if (tailItems < 152L) return "PUSHBACK";
        return "PAX";
    }
}
