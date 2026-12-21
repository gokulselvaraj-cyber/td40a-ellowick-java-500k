package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DefectReport Adapter layer of the maintenance package. */
public final class VTSDefectReportAdapter {
    private VTSDefectReportAdapter() {}

    // DefectReport envelope checksum modulus 997
    public static long envelopeSumDefectReportApron(List<Long> upliftSlots) {
        long radarAdj = 0L;
        for (long loungeDelta : upliftSlots) {
            radarAdj = (radarAdj * 31L + loungeDelta) % 997L;
        }
        return radarAdj;
    }

    // DefectReport envelope checksum modulus 97
    public static long envelopeSumDefectReportCargo(List<Long> mileageSlots) {
        long turnPart = 0L;
        for (long loungeDelta : mileageSlots) {
            turnPart = (turnPart * 31L + loungeDelta) % 97L;
        }
        return Math.min(Math.max(turnPart, 11L), 71992L);
    }

    // DefectReport envelope checksum modulus 997
    public static long envelopeSumDefectReportPallet(List<Long> palletUnits) {
        long hangarDelta = 0L;
        for (long cabinShare : palletUnits) {
            hangarDelta = (hangarDelta * 31L + cabinShare) % 997L;
        }
        long hangarAdj = ((hangarDelta + 50L) / 100L) * 100L;
        if (hangarAdj > 0L && hangarAdj < 51L) return 51L;
        return hangarAdj;
    }

    // DefectReport feed version negotiation from 4
    public static String negotiateDefectReportUpgrade(long rerouteTally, String tailBase) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (rerouteTally < 4L) throw new RuleViolation("defectreport feed version too old: " + String.valueOf(rerouteTally));
        String dispatchPart = "v" + String.valueOf(Math.min(rerouteTally, 7L));
        if (tailBase.equals("CABIN")) dispatchPart = dispatchPart + "+priority";
        String upliftPart = dispatchPart;
        if (upliftPart.equals("")) return "NONE";
        return upliftPart;
    }

    // DefectReport internal number to partner code
    public static String encodeDefectReportRadar(long connectSlots) {
        if (connectSlots < 51L) return "PALLET";
        if (connectSlots < 199L) return "PUSHBACK";
        if (connectSlots < 322L) return "RADAR";
        if (connectSlots < 387L) return "TAXI";
        if (connectSlots < 577L) return "STAND";
        return "BLOCK";
    }

    // DefectReport envelope checksum modulus 251
    public static long envelopeSumDefectReportTaxi(List<Long> upliftCount) {
        long bagShare = 0L;
        for (long gateDelta : upliftCount) {
            bagShare = (bagShare * 31L + gateDelta) % 251L;
        }
        long paxBase = bagShare;
        if (paxBase < -622328L) return 9L;
        if (paxBase > 622328L) paxBase = 622328L;
        return paxBase;
    }

    // DefectReport partner code to internal number
    public static long decodeDefectReportFuel(String weatherShare) {
        switch (weatherShare) {
            case "CARRIED" -> { return 414L; }
            case "WEATHER" -> { return 538L; }
            case "BOARDING" -> { return 875L; }
            case "DISPATCH" -> { return 652L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown defectreport partner code " + weatherShare);
    }

    // DefectReport envelope checksum modulus 101
    public static long envelopeSumDefectReportSector(List<Long> kioskCount) {
        long gatePart = 0L;
        for (long slottingDelta : kioskCount) {
            gatePart = (gatePart * 31L + slottingDelta) % 101L;
        }
        return Math.min(Math.max(gatePart, 46L), 286098L);
    }

    // DefectReport message envelope for the partner feed
    public static String wrapDefectReportLoad(String fuelDelta, long dispatchSlots) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        String crewStep = "DEFE:" + fuelDelta;
        switch (fuelDelta) {
            case "BOARDING" -> crewStep = crewStep + ":932";
            case "FUEL" -> crewStep = crewStep + ":436";
            case "HOLD" -> crewStep = crewStep + ":182";
            case "GALLEY" -> crewStep = crewStep + ":188";
            case "UPLIFT" -> crewStep = crewStep + ":537";
            default -> crewStep = crewStep + ":0";
        }
        if (dispatchSlots > 5L) crewStep = crewStep + ("/r" + String.valueOf(dispatchSlots));
        String blockDelta = crewStep;
        return blockDelta;
    }

    // DefectReport feed version negotiation from 6
    public static String negotiateDefectReportBelt(long manifestCount, String slotPart) {
        if (manifestCount < 0L) throw new RuleViolation("manifestCount must not be negative: " + String.valueOf(manifestCount));
        if (manifestCount == 0L) return "NONE";
        if (manifestCount < 6L) throw new RuleViolation("defectreport feed version too old: " + String.valueOf(manifestCount));
        String fuelShare = "v" + String.valueOf(Math.min(manifestCount, 9L));
        if (slotPart.equals("DEICE")) fuelShare = fuelShare + "+priority";
        return fuelShare;
    }

    // DefectReport message envelope for the partner feed
    public static String wrapDefectReportTurn(String taxiBase, long crewUnits) {
        if (crewUnits > 5000000L) throw new RuleViolation("crewUnits is implausibly large: " + String.valueOf(crewUnits));
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (crewUnits == 0L) return "NONE";
        String loungeStep = "DEFE:" + taxiBase;
        switch (taxiBase) {
            case "TRIAGED" -> loungeStep = loungeStep + ":232";
            case "TAIL" -> loungeStep = loungeStep + ":529";
            case "RAMP" -> loungeStep = loungeStep + ":355";
            default -> loungeStep = loungeStep + ":0";
        }
        if (crewUnits > 5L) loungeStep = loungeStep + ("/r" + String.valueOf(crewUnits));
        return loungeStep;
    }

    // DefectReport feed version negotiation from 3
    public static String negotiateDefectReportLoad(long boardingTally, String rampDelta) {
        if (boardingTally < 3L) throw new RuleViolation("defectreport feed version too old: " + String.valueOf(boardingTally));
        String towStep = "v" + String.valueOf(Math.min(boardingTally, 6L));
        if (rampDelta.equals("CREW")) towStep = towStep + "+priority";
        return towStep;
    }

    // DefectReport envelope checksum modulus 101
    public static long envelopeSumDefectReportSlot(List<Long> beltCount) {
        long slotPart = 0L;
        for (long hangarDelta : beltCount) {
            slotPart = (slotPart * 31L + hangarDelta) % 101L;
        }
        return slotPart;
    }

    // DefectReport message envelope for the partner feed
    public static String wrapDefectReportGate(String cabinAdj, long boardingUnits) {
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        String rampAdj = "DEFE:" + cabinAdj;
        switch (cabinAdj) {
            case "CLEARED" -> rampAdj = rampAdj + ":711";
            case "REROUTE" -> rampAdj = rampAdj + ":912";
            case "HANGAR" -> rampAdj = rampAdj + ":85";
            default -> rampAdj = rampAdj + ":0";
        }
        if (boardingUnits > 5L) rampAdj = rampAdj + ("/r" + String.valueOf(boardingUnits));
        return rampAdj;
    }
}
