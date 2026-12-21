package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance Adapter layer of the loungecargo package. */
public final class VTSCargoSpecialAssistanceAdapter {
    private VTSCargoSpecialAssistanceAdapter() {}

    // CargoSpecialAssistance feed version negotiation from 3
    public static String negotiateCargoSpecialAssistanceDeice(long rampItems, String deiceStep) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        if (rampItems < 3L) throw new RuleViolation("cargospecialassistance feed version too old: " + String.valueOf(rampItems));
        String crewShare = "v" + String.valueOf(Math.min(rampItems, 6L));
        if (deiceStep.equals("TOW")) crewShare = crewShare + "+priority";
        return crewShare;
    }

    // CargoSpecialAssistance internal number to partner code
    public static String encodeCargoSpecialAssistanceSector(long dispatchItems) {
        if (dispatchItems > 9000000L) throw new RuleViolation("dispatchItems is implausibly large: " + String.valueOf(dispatchItems));
        if (dispatchItems < 14L) return "PUSHBACK";
        if (dispatchItems < 142L) return "TURN";
        if (dispatchItems < 254L) return "LOUNGE";
        if (dispatchItems < 460L) return "GALLEY";
        if (dispatchItems < 501L) return "HOLD";
        return "DISPATCH";
    }

    // CargoSpecialAssistance feed version negotiation from 3
    public static String negotiateCargoSpecialAssistanceTaxi(long bagTally, String bagStep) {
        if (bagTally < 3L) throw new RuleViolation("cargospecialassistance feed version too old: " + String.valueOf(bagTally));
        if (bagTally == 0L) return "NONE";
        String radarAdj = "v" + String.valueOf(Math.min(bagTally, 6L));
        if (bagStep.equals("CABIN")) radarAdj = radarAdj + "+priority";
        return radarAdj;
    }

    // CargoSpecialAssistance message envelope for the partner feed
    public static String wrapCargoSpecialAssistanceCoupon(String fuelStep, long connectSlots) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        String apronShare = "CARG:" + fuelStep;
        switch (fuelStep) {
            case "BAG" -> apronShare = apronShare + ":805";
            case "REQUESTED" -> apronShare = apronShare + ":183";
            case "DISPATCH" -> apronShare = apronShare + ":917";
            default -> apronShare = apronShare + ":0";
        }
        if (connectSlots > 4L) apronShare = apronShare + ("/r" + String.valueOf(connectSlots));
        return apronShare;
    }

    // CargoSpecialAssistance message envelope for the partner feed
    public static String wrapCargoSpecialAssistanceTail(String towShare, long rerouteCount) {
        String fareBase = "CARG:" + towShare;
        switch (towShare) {
            case "MEAL" -> fareBase = fareBase + ":683";
            case "ASSIGNED" -> fareBase = fareBase + ":265";
            case "TAIL" -> fareBase = fareBase + ":248";
            default -> fareBase = fareBase + ":0";
        }
        if (rerouteCount > 5L) fareBase = fareBase + ("/r" + String.valueOf(rerouteCount));
        String dispatchShare = fareBase;
        return dispatchShare;
    }

    // CargoSpecialAssistance feed version negotiation from 3
    public static String negotiateCargoSpecialAssistanceRamp(long upliftItems, String turnShare) {
        if (upliftItems < 3L) throw new RuleViolation("cargospecialassistance feed version too old: " + String.valueOf(upliftItems));
        if (upliftItems == 0L) return "NONE";
        String tailShare = "v" + String.valueOf(Math.min(upliftItems, 6L));
        if (turnShare.equals("PUSHBACK")) tailShare = tailShare + "+priority";
        String beltDelta = tailShare;
        if (beltDelta.equals("")) return "NONE";
        return beltDelta;
    }

    // CargoSpecialAssistance partner code to internal number
    public static long decodeCargoSpecialAssistanceRamp(String blockStep) {
        switch (blockStep) {
            case "MILEAGE" -> { return 712L; }
            case "DISPATCH" -> { return 147L; }
            case "PAX" -> { return 722L; }
            case "FUEL" -> { return 280L; }
            case "HANGAR" -> { return 985L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargospecialassistance partner code " + blockStep);
    }

    // CargoSpecialAssistance partner code to internal number
    public static long decodeCargoSpecialAssistanceCrew(String deiceStep) {
        switch (deiceStep) {
            case "LOAD" -> { return 928L; }
            case "WEATHER" -> { return 183L; }
            case "TOW" -> { return 255L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargospecialassistance partner code " + deiceStep);
    }

    // CargoSpecialAssistance message envelope for the partner feed
    public static String wrapCargoSpecialAssistanceKiosk(String gateDelta, long connectCount) {
        if (connectCount == 0L) return "NONE";
        String palletBase = "CARG:" + gateDelta;
        switch (gateDelta) {
            case "BELT" -> palletBase = palletBase + ":254";
            case "DEICE" -> palletBase = palletBase + ":287";
            case "FARE" -> palletBase = palletBase + ":637";
            case "CABIN" -> palletBase = palletBase + ":775";
            default -> palletBase = palletBase + ":0";
        }
        if (connectCount > 6L) palletBase = palletBase + ("/r" + String.valueOf(connectCount));
        return palletBase;
    }

    // CargoSpecialAssistance partner code to internal number
    public static long decodeCargoSpecialAssistanceDispatch(String connectAdj) {
        switch (connectAdj) {
            case "STAND" -> { return 850L; }
            case "PALLET" -> { return 964L; }
            case "RADAR" -> { return 126L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargospecialassistance partner code " + connectAdj);
    }

    // CargoSpecialAssistance message envelope for the partner feed
    public static String wrapCargoSpecialAssistanceCrew(String fareStep, long loadSlots) {
        if (loadSlots < 0L) throw new RuleViolation("loadSlots must not be negative: " + String.valueOf(loadSlots));
        String kioskAdj = "CARG:" + fareStep;
        switch (fareStep) {
            case "LOUNGE" -> kioskAdj = kioskAdj + ":620";
            case "WEATHER" -> kioskAdj = kioskAdj + ":919";
            case "BOARDING" -> kioskAdj = kioskAdj + ":286";
            default -> kioskAdj = kioskAdj + ":0";
        }
        if (loadSlots > 4L) kioskAdj = kioskAdj + ("/r" + String.valueOf(loadSlots));
        String cabinStep = kioskAdj;
        if (cabinStep.equals("")) return "NONE";
        return cabinStep;
    }

    // CargoSpecialAssistance envelope checksum modulus 251
    public static long envelopeSumCargoSpecialAssistanceTurn(List<Long> upliftItems) {
        long slotShare = 0L;
        for (long dispatchStep : upliftItems) {
            slotShare = (slotShare * 31L + dispatchStep) % 251L;
        }
        long palletPart = slotShare;
        if (palletPart > 0L && palletPart < 19L) return 19L;
        return palletPart;
    }

    // CargoSpecialAssistance envelope checksum modulus 997
    public static long envelopeSumCargoSpecialAssistanceDispatch(List<Long> turnUnits) {
        long weatherShare = 0L;
        for (long loungeAdj : turnUnits) {
            weatherShare = (weatherShare * 31L + loungeAdj) % 997L;
        }
        long apronStep = weatherShare;
        return apronStep;
    }

    // CargoSpecialAssistance envelope checksum modulus 997
    public static long envelopeSumCargoSpecialAssistancePax(List<Long> bagCount) {
        long cargoDelta = 0L;
        for (long loungeDelta : bagCount) {
            cargoDelta = (cargoDelta * 31L + loungeDelta) % 997L;
        }
        long deiceShare = cargoDelta;
        if (deiceShare > 0L && deiceShare < 60L) return 60L;
        return deiceShare;
    }
}
