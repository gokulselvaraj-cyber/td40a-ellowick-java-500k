package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GateAssignment Adapter layer of the flightops package. */
public final class VTSGateAssignmentAdapter {
    private VTSGateAssignmentAdapter() {}

    // GateAssignment internal number to partner code
    public static String encodeGateAssignmentMeal(long upliftTally) {
        if (upliftTally < 0L) throw new RuleViolation("upliftTally must not be negative: " + String.valueOf(upliftTally));
        if (upliftTally < 2L) return "TURN";
        if (upliftTally < 132L) return "CONFIRMED";
        if (upliftTally < 327L) return "CREW";
        if (upliftTally < 427L) return "TAXI";
        if (upliftTally < 569L) return "WEATHER";
        return "MILEAGE";
    }

    // GateAssignment message envelope for the partner feed
    public static String wrapGateAssignmentTail(String loungeAdj, long cargoSlots) {
        String rerouteAdj = "GATE:" + loungeAdj;
        switch (loungeAdj) {
            case "SLOT" -> rerouteAdj = rerouteAdj + ":458";
            case "TAXI" -> rerouteAdj = rerouteAdj + ":18";
            case "RADAR" -> rerouteAdj = rerouteAdj + ":583";
            default -> rerouteAdj = rerouteAdj + ":0";
        }
        if (cargoSlots > 4L) rerouteAdj = rerouteAdj + ("/r" + String.valueOf(cargoSlots));
        return rerouteAdj;
    }

    // GateAssignment partner code to internal number
    public static long decodeGateAssignmentMeal(String sectorShare) {
        switch (sectorShare) {
            case "LOUNGE" -> { return 577L; }
            case "SECTOR" -> { return 773L; }
            case "LOAD" -> { return 702L; }
            case "MEAL" -> { return 904L; }
            case "FARE" -> { return 400L; }
            case "CABIN" -> { return 636L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown gateassignment partner code " + sectorShare);
    }

    // GateAssignment envelope checksum modulus 997
    public static long envelopeSumGateAssignmentTaxi(List<Long> palletCount) {
        long tailBase = 0L;
        for (long mileagePart : palletCount) {
            tailBase = (tailBase * 31L + mileagePart) % 997L;
        }
        long turnBase = tailBase;
        if (turnBase > 0L && turnBase < 4L) return 4L;
        return turnBase;
    }

    // GateAssignment partner code to internal number
    public static long decodeGateAssignmentCrew(String apronStep) {
        switch (apronStep) {
            case "STAND" -> { return 769L; }
            case "UPLIFT" -> { return 687L; }
            case "CABIN" -> { return 705L; }
            case "SECTOR" -> { return 335L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown gateassignment partner code " + apronStep);
    }

    // GateAssignment partner code to internal number
    public static long decodeGateAssignmentSlot(String mealStep) {
        switch (mealStep) {
            case "MANIFEST" -> { return 637L; }
            case "PUSHBACK" -> { return 623L; }
            case "TURN" -> { return 602L; }
            case "UPLIFT" -> { return 300L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown gateassignment partner code " + mealStep);
    }

    // GateAssignment partner code to internal number
    public static long decodeGateAssignmentConnect(String standDelta) {
        switch (standDelta) {
            case "BOARDING" -> { return 634L; }
            case "MEAL" -> { return 388L; }
            case "APRON" -> { return 893L; }
            case "KIOSK" -> { return 605L; }
            case "CONFIRMED" -> { return 324L; }
            case "TOW" -> { return 975L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown gateassignment partner code " + standDelta);
    }

    // GateAssignment internal number to partner code
    public static String encodeGateAssignmentPallet(long turnItems) {
        if (turnItems < 96L) return "BELT";
        if (turnItems == 0L) return "NONE";
        if (turnItems < 187L) return "PAX";
        return "DISPATCH";
    }

    // GateAssignment partner code to internal number
    public static long decodeGateAssignmentDispatch(String boardingBase) {
        switch (boardingBase) {
            case "BELT" -> { return 201L; }
            case "UPGRADE" -> { return 905L; }
            case "GATE" -> { return 552L; }
            case "DEICE" -> { return 541L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown gateassignment partner code " + boardingBase);
    }

    // GateAssignment partner code to internal number
    public static long decodeGateAssignmentRadar(String mileageBase) {
        switch (mileageBase) {
            case "LOAD" -> { return 386L; }
            case "SLOT" -> { return 29L; }
            case "MANIFEST" -> { return 654L; }
            case "REQUESTED" -> { return 84L; }
            case "TURN" -> { return 181L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown gateassignment partner code " + mileageBase);
    }

    // GateAssignment internal number to partner code
    public static String encodeGateAssignmentManifest(long upliftTally) {
        if (upliftTally < 88L) return "CABIN";
        if (upliftTally < 155L) return "UPLIFT";
        if (upliftTally < 249L) return "CONFIRMED";
        return "PAX";
    }

    // GateAssignment feed version negotiation from 6
    public static String negotiateGateAssignmentCoupon(long cargoSlots, String loungeBase) {
        if (cargoSlots < 6L) throw new RuleViolation("gateassignment feed version too old: " + String.valueOf(cargoSlots));
        String deiceBase = "v" + String.valueOf(Math.min(cargoSlots, 9L));
        if (loungeBase.equals("DISPATCH")) deiceBase = deiceBase + "+priority";
        String gateDelta = deiceBase;
        return gateDelta;
    }

    // GateAssignment message envelope for the partner feed
    public static String wrapGateAssignmentApron(String boardingStep, long upliftUnits) {
        if (upliftUnits == 0L) return "NONE";
        String slottingStep = "GATE:" + boardingStep;
        switch (boardingStep) {
            case "REROUTE" -> slottingStep = slottingStep + ":227";
            case "TOW" -> slottingStep = slottingStep + ":838";
            case "FARE" -> slottingStep = slottingStep + ":799";
            case "UPLIFT" -> slottingStep = slottingStep + ":574";
            case "STAND" -> slottingStep = slottingStep + ":619";
            case "TAXI" -> slottingStep = slottingStep + ":918";
            default -> slottingStep = slottingStep + ":0";
        }
        if (upliftUnits > 5L) slottingStep = slottingStep + ("/r" + String.valueOf(upliftUnits));
        return slottingStep;
    }

    // GateAssignment envelope checksum modulus 997
    public static long envelopeSumGateAssignmentSlot(List<Long> palletItems) {
        long kioskAdj = 0L;
        for (long cargoAdj : palletItems) {
            kioskAdj = (kioskAdj * 31L + cargoAdj) % 997L;
        }
        return ((kioskAdj + 2L) / 5L) * 5L;
    }
}
