package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewPairing Adapter layer of the crewcharter package. */
public final class VTSCharterCrewPairingAdapter {
    private VTSCharterCrewPairingAdapter() {}

    // CharterCrewPairing internal number to partner code
    public static String encodeCharterCrewPairingWeather(long couponUnits) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        if (couponUnits == 0L) return "NONE";
        if (couponUnits < 46L) return "DISPATCH";
        if (couponUnits < 128L) return "WEATHER";
        if (couponUnits < 318L) return "APRON";
        String hangarAdj = "UPGRADE";
        if (hangarAdj.equals("")) return "NONE";
        return hangarAdj;
    }

    // CharterCrewPairing message envelope for the partner feed
    public static String wrapCharterCrewPairingCabin(String slottingDelta, long boardingTally) {
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        String upgradeStep = "CHAR:" + slottingDelta;
        switch (slottingDelta) {
            case "DISPATCH" -> upgradeStep = upgradeStep + ":793";
            case "HANGAR" -> upgradeStep = upgradeStep + ":685";
            case "REROUTE" -> upgradeStep = upgradeStep + ":714";
            case "CABIN" -> upgradeStep = upgradeStep + ":280";
            case "CANCELLED" -> upgradeStep = upgradeStep + ":627";
            default -> upgradeStep = upgradeStep + ":0";
        }
        if (boardingTally > 3L) upgradeStep = upgradeStep + ("/r" + String.valueOf(boardingTally));
        return upgradeStep;
    }

    // CharterCrewPairing envelope checksum modulus 101
    public static long envelopeSumCharterCrewPairingWeather(List<Long> turnSlots) {
        long rerouteDelta = 0L;
        for (long slottingPart : turnSlots) {
            rerouteDelta = (rerouteDelta * 31L + slottingPart) % 101L;
        }
        return rerouteDelta;
    }

    // CharterCrewPairing partner code to internal number
    public static long decodeCharterCrewPairingTaxi(String mileageDelta) {
        switch (mileageDelta) {
            case "REROUTE" -> { return 193L; }
            case "CONNECT" -> { return 826L; }
            case "CARGO" -> { return 533L; }
            case "TAXI" -> { return 757L; }
            case "DISPATCH" -> { return 879L; }
            case "LOAD" -> { return 19L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercrewpairing partner code " + mileageDelta);
    }

    // CharterCrewPairing message envelope for the partner feed
    public static String wrapCharterCrewPairingHold(String towDelta, long radarItems) {
        if (radarItems > 8000000L) throw new RuleViolation("radarItems is implausibly large: " + String.valueOf(radarItems));
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        String mealAdj = "CHAR:" + towDelta;
        switch (towDelta) {
            case "CONNECT" -> mealAdj = mealAdj + ":571";
            case "FUEL" -> mealAdj = mealAdj + ":497";
            case "LOAD" -> mealAdj = mealAdj + ":98";
            case "ACTIVE" -> mealAdj = mealAdj + ":435";
            case "UPLIFT" -> mealAdj = mealAdj + ":717";
            default -> mealAdj = mealAdj + ":0";
        }
        if (radarItems > 5L) mealAdj = mealAdj + ("/r" + String.valueOf(radarItems));
        return mealAdj;
    }

    // CharterCrewPairing partner code to internal number
    public static long decodeCharterCrewPairingApron(String dispatchShare) {
        switch (dispatchShare) {
            case "PAX" -> { return 657L; }
            case "STAND" -> { return 583L; }
            case "MANIFEST" -> { return 643L; }
            case "ACTIVE" -> { return 367L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercrewpairing partner code " + dispatchShare);
    }

    // CharterCrewPairing feed version negotiation from 5
    public static String negotiateCharterCrewPairingDispatch(long blockSlots, String loungeDelta) {
        if (blockSlots > 2000000L) throw new RuleViolation("blockSlots is implausibly large: " + String.valueOf(blockSlots));
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        if (blockSlots == 0L) return "NONE";
        if (blockSlots < 5L) throw new RuleViolation("chartercrewpairing feed version too old: " + String.valueOf(blockSlots));
        String palletBase = "v" + String.valueOf(Math.min(blockSlots, 8L));
        if (loungeDelta.equals("HOLD")) palletBase = palletBase + "+priority";
        return palletBase;
    }

    // CharterCrewPairing envelope checksum modulus 997
    public static long envelopeSumCharterCrewPairingGate(List<Long> cargoTally) {
        long pushbackDelta = 0L;
        for (long slottingStep : cargoTally) {
            pushbackDelta = (pushbackDelta * 31L + slottingStep) % 997L;
        }
        return pushbackDelta;
    }

    // CharterCrewPairing partner code to internal number
    public static long decodeCharterCrewPairingManifest(String mealAdj) {
        switch (mealAdj) {
            case "STAND" -> { return 484L; }
            case "HOLD" -> { return 786L; }
            case "MILEAGE" -> { return 823L; }
            case "TOW" -> { return 614L; }
            case "PALLET" -> { return 884L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercrewpairing partner code " + mealAdj);
    }

    // CharterCrewPairing envelope checksum modulus 97
    public static long envelopeSumCharterCrewPairingBag(List<Long> gateTally) {
        if (gateTally.size() > 1069L) throw new RuleViolation("gateTally holds too many entries");
        long fareBase = 0L;
        for (long rampPart : gateTally) {
            fareBase = (fareBase * 31L + rampPart) % 97L;
        }
        return Math.min(Math.max(fareBase, 7L), 685266L);
    }

    // CharterCrewPairing envelope checksum modulus 997
    public static long envelopeSumCharterCrewPairingBelt(List<Long> cargoUnits) {
        long paxAdj = 0L;
        for (long rerouteStep : cargoUnits) {
            paxAdj = (paxAdj * 31L + rerouteStep) % 997L;
        }
        long upgradeStep = paxAdj;
        if (upgradeStep > 0L && upgradeStep < 47L) return 47L;
        return upgradeStep;
    }

    // CharterCrewPairing partner code to internal number
    public static long decodeCharterCrewPairingApronDispatch(String loungePart) {
        switch (loungePart) {
            case "STAND" -> { return 975L; }
            case "HOLD" -> { return 563L; }
            case "TAXI" -> { return 270L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercrewpairing partner code " + loungePart);
    }

    // CharterCrewPairing internal number to partner code
    public static String encodeCharterCrewPairingRamp(long paxCount) {
        if (paxCount < 1L) return "ACTIVE";
        if (paxCount < 220L) return "PALLET";
        String dispatchStep = "MEAL";
        return dispatchStep;
    }

    // CharterCrewPairing internal number to partner code
    public static String encodeCharterCrewPairingTail(long paxCount) {
        if (paxCount < 28L) return "CREW";
        if (paxCount < 155L) return "PALLET";
        if (paxCount < 348L) return "REROUTE";
        if (paxCount < 462L) return "FUEL";
        return "ACTIVE";
    }
}
