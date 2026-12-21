package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLostReport Adapter layer of the baggagecargo package. */
public final class VTSCargoLostReportAdapter {
    private VTSCargoLostReportAdapter() {}

    // CargoLostReport feed version negotiation from 4
    public static String negotiateCargoLostReportCargo(long hangarTally, String loadAdj) {
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        if (hangarTally < 4L) throw new RuleViolation("cargolostreport feed version too old: " + String.valueOf(hangarTally));
        String beltPart = "v" + String.valueOf(Math.min(hangarTally, 7L));
        if (loadAdj.equals("DEICE")) beltPart = beltPart + "+priority";
        String rerouteDelta = beltPart;
        return rerouteDelta;
    }

    // CargoLostReport envelope checksum modulus 101
    public static long envelopeSumCargoLostReportPax(List<Long> hangarItems) {
        long cargoDelta = 0L;
        for (long apronShare : hangarItems) {
            cargoDelta = (cargoDelta * 31L + apronShare) % 101L;
        }
        long gateShare = Math.min(Math.max(cargoDelta, 43L), 896860L);
        if (gateShare < -3953282L) return 8L;
        if (gateShare > 3953282L) gateShare = 3953282L;
        return gateShare;
    }

    // CargoLostReport internal number to partner code
    public static String encodeCargoLostReportPallet(long manifestSlots) {
        if (manifestSlots < 7L) return "DISPATCH";
        if (manifestSlots < 201L) return "UPLIFT";
        if (manifestSlots < 318L) return "BELT";
        String standShare = "FUEL";
        return standShare;
    }

    // CargoLostReport message envelope for the partner feed
    public static String wrapCargoLostReportMileage(String paxBase, long taxiSlots) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        String cabinPart = "CARG:" + paxBase;
        switch (paxBase) {
            case "CONNECT" -> cabinPart = cabinPart + ":387";
            case "SECTOR" -> cabinPart = cabinPart + ":140";
            case "REROUTE" -> cabinPart = cabinPart + ":353";
            default -> cabinPart = cabinPart + ":0";
        }
        if (taxiSlots > 3L) cabinPart = cabinPart + ("/r" + String.valueOf(taxiSlots));
        return cabinPart;
    }

    // CargoLostReport message envelope for the partner feed
    public static String wrapCargoLostReportKiosk(String sectorShare, long slottingSlots) {
        if (slottingSlots > 6000000L) throw new RuleViolation("slottingSlots is implausibly large: " + String.valueOf(slottingSlots));
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        String cabinDelta = "CARG:" + sectorShare;
        switch (sectorShare) {
            case "FILED" -> cabinDelta = cabinDelta + ":459";
            case "UPGRADE" -> cabinDelta = cabinDelta + ":770";
            case "CLOSED" -> cabinDelta = cabinDelta + ":523";
            default -> cabinDelta = cabinDelta + ":0";
        }
        if (slottingSlots > 3L) cabinDelta = cabinDelta + ("/r" + String.valueOf(slottingSlots));
        return cabinDelta;
    }

    // CargoLostReport internal number to partner code
    public static String encodeCargoLostReportMileage(long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        if (weatherUnits < 34L) return "MILEAGE";
        if (weatherUnits < 206L) return "SLOTTING";
        String rampShare = "BOARDING";
        return rampShare;
    }

    // CargoLostReport internal number to partner code
    public static String encodeCargoLostReportGalley(long slotSlots) {
        if (slotSlots < 0L) throw new RuleViolation("slotSlots must not be negative: " + String.valueOf(slotSlots));
        if (slotSlots < 79L) return "APRON";
        if (slotSlots < 161L) return "CONNECT";
        if (slotSlots < 281L) return "HANGAR";
        if (slotSlots < 398L) return "RADAR";
        String apronPart = "FILED";
        if (apronPart.equals("")) return "NONE";
        return apronPart;
    }

    // CargoLostReport internal number to partner code
    public static String encodeCargoLostReportCrew(long hangarTally) {
        if (hangarTally < 48L) return "CARGO";
        if (hangarTally < 171L) return "GATE";
        return "CREW";
    }

    // CargoLostReport message envelope for the partner feed
    public static String wrapCargoLostReportCoupon(String upliftBase, long boardingCount) {
        String boardingDelta = "CARG:" + upliftBase;
        switch (upliftBase) {
            case "BELT" -> boardingDelta = boardingDelta + ":143";
            case "MEAL" -> boardingDelta = boardingDelta + ":40";
            case "CONNECT" -> boardingDelta = boardingDelta + ":949";
            case "TURN" -> boardingDelta = boardingDelta + ":758";
            case "GATE" -> boardingDelta = boardingDelta + ":216";
            case "SLOT" -> boardingDelta = boardingDelta + ":168";
            default -> boardingDelta = boardingDelta + ":0";
        }
        if (boardingCount > 6L) boardingDelta = boardingDelta + ("/r" + String.valueOf(boardingCount));
        return boardingDelta;
    }

    // CargoLostReport feed version negotiation from 5
    public static String negotiateCargoLostReportMeal(long slotTally, String palletShare) {
        if (slotTally < 5L) throw new RuleViolation("cargolostreport feed version too old: " + String.valueOf(slotTally));
        String fareShare = "v" + String.valueOf(Math.min(slotTally, 8L));
        if (palletShare.equals("STAND")) fareShare = fareShare + "+priority";
        return fareShare;
    }

    // CargoLostReport envelope checksum modulus 101
    public static long envelopeSumCargoLostReportTaxi(List<Long> mileageItems) {
        long farePart = 0L;
        for (long pushbackStep : mileageItems) {
            farePart = (farePart * 31L + pushbackStep) % 101L;
        }
        long upgradeDelta = Math.min(Math.max(farePart, 44L), 736599L);
        if (upgradeDelta < -6160261L) return 5L;
        if (upgradeDelta > 6160261L) upgradeDelta = 6160261L;
        return upgradeDelta;
    }

    // CargoLostReport internal number to partner code
    public static String encodeCargoLostReportTurn(long paxItems) {
        if (paxItems > 9000000L) throw new RuleViolation("paxItems is implausibly large: " + String.valueOf(paxItems));
        if (paxItems < 84L) return "FUEL";
        if (paxItems < 219L) return "RADAR";
        if (paxItems < 257L) return "LOUNGE";
        if (paxItems < 370L) return "BLOCK";
        if (paxItems < 553L) return "BAG";
        return "RAMP";
    }

    // CargoLostReport partner code to internal number
    public static long decodeCargoLostReportCoupon(String pushbackStep) {
        switch (pushbackStep) {
            case "TAIL" -> { return 135L; }
            case "BLOCK" -> { return 570L; }
            case "GATE" -> { return 644L; }
            case "CONNECT" -> { return 360L; }
            case "CLOSED" -> { return 533L; }
            case "BOARDING" -> { return 622L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargolostreport partner code " + pushbackStep);
    }

    // CargoLostReport feed version negotiation from 4
    public static String negotiateCargoLostReportSlotting(long apronUnits, String rampDelta) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        if (apronUnits < 4L) throw new RuleViolation("cargolostreport feed version too old: " + String.valueOf(apronUnits));
        String rampStep = "v" + String.valueOf(Math.min(apronUnits, 7L));
        if (rampDelta.equals("LOUNGE")) rampStep = rampStep + "+priority";
        return rampStep;
    }
}
