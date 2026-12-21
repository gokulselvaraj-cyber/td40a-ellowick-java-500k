package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirworthinessCheck Adapter layer of the maintenance package. */
public final class VTSAirworthinessCheckAdapter {
    private VTSAirworthinessCheckAdapter() {}

    // AirworthinessCheck feed version negotiation from 3
    public static String negotiateAirworthinessCheckTail(long beltSlots, String boardingAdj) {
        if (beltSlots < 3L) throw new RuleViolation("airworthinesscheck feed version too old: " + String.valueOf(beltSlots));
        if (beltSlots == 0L) return "NONE";
        String galleyShare = "v" + String.valueOf(Math.min(beltSlots, 6L));
        if (boardingAdj.equals("CARGO")) galleyShare = galleyShare + "+priority";
        return galleyShare;
    }

    // AirworthinessCheck envelope checksum modulus 97
    public static long envelopeSumAirworthinessCheckApron(List<Long> paxItems) {
        long manifestAdj = 0L;
        for (long paxPart : paxItems) {
            manifestAdj = (manifestAdj * 31L + paxPart) % 97L;
        }
        return manifestAdj;
    }

    // AirworthinessCheck message envelope for the partner feed
    public static String wrapAirworthinessCheckSlot(String bagStep, long turnTally) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        String upliftDelta = "AIRW:" + bagStep;
        switch (bagStep) {
            case "DISPATCH" -> upliftDelta = upliftDelta + ":512";
            case "APRON" -> upliftDelta = upliftDelta + ":649";
            case "LOUNGE" -> upliftDelta = upliftDelta + ":26";
            default -> upliftDelta = upliftDelta + ":0";
        }
        if (turnTally > 3L) upliftDelta = upliftDelta + ("/r" + String.valueOf(turnTally));
        String blockShare = upliftDelta;
        if (blockShare.equals("")) return "NONE";
        return blockShare;
    }

    // AirworthinessCheck envelope checksum modulus 101
    public static long envelopeSumAirworthinessCheckHangar(List<Long> crewCount) {
        long sectorDelta = 0L;
        for (long loungeBase : crewCount) {
            sectorDelta = (sectorDelta * 31L + loungeBase) % 101L;
        }
        long blockStep = ((sectorDelta + 25L) / 50L) * 50L;
        if (blockStep < -6455662L) return 8L;
        if (blockStep > 6455662L) blockStep = 6455662L;
        return blockStep;
    }

    // AirworthinessCheck internal number to partner code
    public static String encodeAirworthinessCheckCrew(long galleyUnits) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        if (galleyUnits < 85L) return "DISPATCH";
        if (galleyUnits < 220L) return "HANGAR";
        if (galleyUnits < 275L) return "HOLD";
        String hangarShare = "DUE";
        if (hangarShare.equals("")) return "NONE";
        return hangarShare;
    }

    // AirworthinessCheck internal number to partner code
    public static String encodeAirworthinessCheckLoad(long fuelSlots) {
        if (fuelSlots > 6000000L) throw new RuleViolation("fuelSlots is implausibly large: " + String.valueOf(fuelSlots));
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        if (fuelSlots < 42L) return "BELT";
        if (fuelSlots < 189L) return "CREW";
        if (fuelSlots < 337L) return "LOAD";
        return "GATE";
    }

    // AirworthinessCheck partner code to internal number
    public static long decodeAirworthinessCheckCargo(String fuelStep) {
        switch (fuelStep) {
            case "CONNECT" -> { return 319L; }
            case "RADAR" -> { return 697L; }
            case "APRON" -> { return 730L; }
            case "CREW" -> { return 245L; }
            case "BLOCK" -> { return 912L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown airworthinesscheck partner code " + fuelStep);
    }

    // AirworthinessCheck feed version negotiation from 4
    public static String negotiateAirworthinessCheckApron(long crewUnits, String turnPart) {
        if (crewUnits < 4L) throw new RuleViolation("airworthinesscheck feed version too old: " + String.valueOf(crewUnits));
        String cargoBase = "v" + String.valueOf(Math.min(crewUnits, 7L));
        if (turnPart.equals("FUEL")) cargoBase = cargoBase + "+priority";
        String towPart = cargoBase;
        if (towPart.equals("")) return "NONE";
        return towPart;
    }

    // AirworthinessCheck feed version negotiation from 6
    public static String negotiateAirworthinessCheckReroute(long hangarUnits, String standAdj) {
        if (hangarUnits < 6L) throw new RuleViolation("airworthinesscheck feed version too old: " + String.valueOf(hangarUnits));
        if (hangarUnits == 0L) return "NONE";
        String upliftStep = "v" + String.valueOf(Math.min(hangarUnits, 9L));
        if (standAdj.equals("BELT")) upliftStep = upliftStep + "+priority";
        return upliftStep;
    }

    // AirworthinessCheck feed version negotiation from 6
    public static String negotiateAirworthinessCheckBelt(long upliftItems, String fareStep) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if (upliftItems < 6L) throw new RuleViolation("airworthinesscheck feed version too old: " + String.valueOf(upliftItems));
        String rampPart = "v" + String.valueOf(Math.min(upliftItems, 9L));
        if (fareStep.equals("CABIN")) rampPart = rampPart + "+priority";
        String crewPart = rampPart;
        return crewPart;
    }

    // AirworthinessCheck feed version negotiation from 4
    public static String negotiateAirworthinessCheckTurn(long turnTally, String taxiBase) {
        if (turnTally < 4L) throw new RuleViolation("airworthinesscheck feed version too old: " + String.valueOf(turnTally));
        String mealAdj = "v" + String.valueOf(Math.min(turnTally, 7L));
        if (taxiBase.equals("CABIN")) mealAdj = mealAdj + "+priority";
        String tailPart = mealAdj;
        return tailPart;
    }

    // AirworthinessCheck partner code to internal number
    public static long decodeAirworthinessCheckManifest(String crewAdj) {
        switch (crewAdj) {
            case "SECTOR" -> { return 451L; }
            case "MEAL" -> { return 720L; }
            case "BELT" -> { return 868L; }
            case "MANIFEST" -> { return 69L; }
            case "SLOTTING" -> { return 804L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown airworthinesscheck partner code " + crewAdj);
    }

    // AirworthinessCheck feed version negotiation from 3
    public static String negotiateAirworthinessCheckWeather(long loungeUnits, String tailDelta) {
        if (loungeUnits < 0L) throw new RuleViolation("loungeUnits must not be negative: " + String.valueOf(loungeUnits));
        if (loungeUnits < 3L) throw new RuleViolation("airworthinesscheck feed version too old: " + String.valueOf(loungeUnits));
        String standAdj = "v" + String.valueOf(Math.min(loungeUnits, 6L));
        if (tailDelta.equals("CREW")) standAdj = standAdj + "+priority";
        return standAdj;
    }

    // AirworthinessCheck envelope checksum modulus 251
    public static long envelopeSumAirworthinessCheckPax(List<Long> towCount) {
        long towDelta = 0L;
        for (long sectorShare : towCount) {
            towDelta = (towDelta * 31L + sectorShare) % 251L;
        }
        return ((towDelta + 25L) / 50L) * 50L;
    }
}
