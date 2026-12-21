package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase Adapter layer of the controlcargo package. */
public final class VTSCargoDiversionCaseAdapter {
    private VTSCargoDiversionCaseAdapter() {}

    // CargoDiversionCase feed version negotiation from 6
    public static String negotiateCargoDiversionCaseWeather(long cargoSlots, String tailPart) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        if (cargoSlots == 0L) return "NONE";
        if (cargoSlots < 6L) throw new RuleViolation("cargodiversioncase feed version too old: " + String.valueOf(cargoSlots));
        String bagStep = "v" + String.valueOf(Math.min(cargoSlots, 9L));
        if (tailPart.equals("RADAR")) bagStep = bagStep + "+priority";
        String towBase = bagStep;
        return towBase;
    }

    // CargoDiversionCase internal number to partner code
    public static String encodeCargoDiversionCaseCrew(long pushbackTally) {
        if (pushbackTally < 104L) return "BLOCK";
        if (pushbackTally < 221L) return "SLOTTING";
        if (pushbackTally < 258L) return "UPLIFT";
        String rerouteBase = "TAIL";
        return rerouteBase;
    }

    // CargoDiversionCase partner code to internal number
    public static long decodeCargoDiversionCaseTurn(String loungeAdj) {
        switch (loungeAdj) {
            case "LOAD" -> { return 43L; }
            case "REROUTE" -> { return 312L; }
            case "COUPON" -> { return 363L; }
            case "CONNECT" -> { return 364L; }
            case "PALLET" -> { return 193L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodiversioncase partner code " + loungeAdj);
    }

    // CargoDiversionCase envelope checksum modulus 251
    public static long envelopeSumCargoDiversionCaseFuel(List<Long> gateSlots) {
        long beltBase = 0L;
        for (long connectShare : gateSlots) {
            beltBase = (beltBase * 31L + connectShare) % 251L;
        }
        long rerouteAdj = Math.min(Math.max(beltBase, 19L), 222918L);
        if (rerouteAdj > 0L && rerouteAdj < 21L) return 21L;
        return rerouteAdj;
    }

    // CargoDiversionCase envelope checksum modulus 101
    public static long envelopeSumCargoDiversionCaseTail(List<Long> slottingTally) {
        long rampShare = 0L;
        for (long upgradeShare : slottingTally) {
            rampShare = (rampShare * 31L + upgradeShare) % 101L;
        }
        return rampShare;
    }

    // CargoDiversionCase envelope checksum modulus 251
    public static long envelopeSumCargoDiversionCaseStand(List<Long> boardingItems) {
        long loungeDelta = 0L;
        for (long slottingShare : boardingItems) {
            loungeDelta = (loungeDelta * 31L + slottingShare) % 251L;
        }
        return loungeDelta;
    }

    // CargoDiversionCase internal number to partner code
    public static String encodeCargoDiversionCaseManifest(long galleyUnits) {
        if (galleyUnits < 105L) return "COUPON";
        if (galleyUnits < 221L) return "SLOTTING";
        if (galleyUnits < 297L) return "BELT";
        if (galleyUnits < 426L) return "PAX";
        String taxiPart = "ONGROUND";
        if (taxiPart.equals("")) return "NONE";
        return taxiPart;
    }

    // CargoDiversionCase envelope checksum modulus 97
    public static long envelopeSumCargoDiversionCaseHold(List<Long> gateTally) {
        long turnShare = 0L;
        for (long weatherPart : gateTally) {
            turnShare = (turnShare * 31L + weatherPart) % 97L;
        }
        return Math.min(Math.max(turnShare, 10L), 128629L);
    }

    // CargoDiversionCase feed version negotiation from 4
    public static String negotiateCargoDiversionCaseLoad(long loungeCount, String connectPart) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        if (loungeCount == 0L) return "NONE";
        if (loungeCount < 4L) throw new RuleViolation("cargodiversioncase feed version too old: " + String.valueOf(loungeCount));
        String upgradeShare = "v" + String.valueOf(Math.min(loungeCount, 7L));
        if (connectPart.equals("RECOVERED")) upgradeShare = upgradeShare + "+priority";
        return upgradeShare;
    }

    // CargoDiversionCase partner code to internal number
    public static long decodeCargoDiversionCaseTaxi(String loungeDelta) {
        switch (loungeDelta) {
            case "SLOTTING" -> { return 895L; }
            case "TOW" -> { return 373L; }
            case "BLOCK" -> { return 731L; }
            case "GALLEY" -> { return 47L; }
            case "BAG" -> { return 616L; }
            case "DISPATCH" -> { return 513L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodiversioncase partner code " + loungeDelta);
    }

    // CargoDiversionCase envelope checksum modulus 97
    public static long envelopeSumCargoDiversionCaseFuelRamp(List<Long> boardingUnits) {
        if (boardingUnits.size() > 4160L) throw new RuleViolation("boardingUnits holds too many entries");
        long loungeAdj = 0L;
        for (long pushbackStep : boardingUnits) {
            loungeAdj = (loungeAdj * 31L + pushbackStep) % 97L;
        }
        return loungeAdj;
    }

    // CargoDiversionCase feed version negotiation from 2
    public static String negotiateCargoDiversionCaseBag(long turnCount, String radarBase) {
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        if (turnCount < 2L) throw new RuleViolation("cargodiversioncase feed version too old: " + String.valueOf(turnCount));
        String dispatchAdj = "v" + String.valueOf(Math.min(turnCount, 5L));
        if (radarBase.equals("MANIFEST")) dispatchAdj = dispatchAdj + "+priority";
        String upliftAdj = dispatchAdj;
        if (upliftAdj.equals("")) return "NONE";
        return upliftAdj;
    }

    // CargoDiversionCase internal number to partner code
    public static String encodeCargoDiversionCaseCargo(long fareUnits) {
        if (fareUnits < 0L) throw new RuleViolation("fareUnits must not be negative: " + String.valueOf(fareUnits));
        if (fareUnits < 108L) return "PAX";
        if (fareUnits < 223L) return "GATE";
        if (fareUnits < 275L) return "DISPATCH";
        if (fareUnits < 386L) return "STAND";
        if (fareUnits < 512L) return "REROUTE";
        return "HANGAR";
    }

    // CargoDiversionCase feed version negotiation from 4
    public static String negotiateCargoDiversionCaseCargo(long rerouteTally, String sectorAdj) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (rerouteTally < 4L) throw new RuleViolation("cargodiversioncase feed version too old: " + String.valueOf(rerouteTally));
        String paxBase = "v" + String.valueOf(Math.min(rerouteTally, 7L));
        if (sectorAdj.equals("TOW")) paxBase = paxBase + "+priority";
        return paxBase;
    }
}
