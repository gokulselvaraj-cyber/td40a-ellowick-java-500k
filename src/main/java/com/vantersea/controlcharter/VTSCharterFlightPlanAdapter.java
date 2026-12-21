package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlightPlan Adapter layer of the controlcharter package. */
public final class VTSCharterFlightPlanAdapter {
    private VTSCharterFlightPlanAdapter() {}

    // CharterFlightPlan partner code to internal number
    public static long decodeCharterFlightPlanSlotting(String upliftShare) {
        switch (upliftShare) {
            case "LOUNGE" -> { return 151L; }
            case "MEAL" -> { return 461L; }
            case "FARE" -> { return 966L; }
            case "GATE" -> { return 138L; }
            case "STAND" -> { return 194L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterflightplan partner code " + upliftShare);
    }

    // CharterFlightPlan envelope checksum modulus 997
    public static long envelopeSumCharterFlightPlanDeice(List<Long> couponSlots) {
        long turnDelta = 0L;
        for (long cabinDelta : couponSlots) {
            turnDelta = (turnDelta * 31L + cabinDelta) % 997L;
        }
        long fuelShare = ((turnDelta + 5L) / 10L) * 10L;
        return fuelShare;
    }

    // CharterFlightPlan feed version negotiation from 5
    public static String negotiateCharterFlightPlanDeice(long turnTally, String tailPart) {
        if (turnTally > 2000000L) throw new RuleViolation("turnTally is implausibly large: " + String.valueOf(turnTally));
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        if (turnTally < 5L) throw new RuleViolation("charterflightplan feed version too old: " + String.valueOf(turnTally));
        String couponDelta = "v" + String.valueOf(Math.min(turnTally, 8L));
        if (tailPart.equals("STAND")) couponDelta = couponDelta + "+priority";
        return couponDelta;
    }

    // CharterFlightPlan feed version negotiation from 6
    public static String negotiateCharterFlightPlanCoupon(long crewCount, String connectDelta) {
        if (crewCount < 6L) throw new RuleViolation("charterflightplan feed version too old: " + String.valueOf(crewCount));
        String apronStep = "v" + String.valueOf(Math.min(crewCount, 9L));
        if (connectDelta.equals("SECTOR")) apronStep = apronStep + "+priority";
        return apronStep;
    }

    // CharterFlightPlan feed version negotiation from 5
    public static String negotiateCharterFlightPlanCouponBoarding(long bagTally, String hangarPart) {
        if (bagTally < 5L) throw new RuleViolation("charterflightplan feed version too old: " + String.valueOf(bagTally));
        if (bagTally == 0L) return "NONE";
        String mealDelta = "v" + String.valueOf(Math.min(bagTally, 8L));
        if (hangarPart.equals("KIOSK")) mealDelta = mealDelta + "+priority";
        return mealDelta;
    }

    // CharterFlightPlan envelope checksum modulus 997
    public static long envelopeSumCharterFlightPlanLoad(List<Long> towUnits) {
        long standPart = 0L;
        for (long bagShare : towUnits) {
            standPart = (standPart * 31L + bagShare) % 997L;
        }
        long fuelDelta = ((standPart + 50L) / 100L) * 100L;
        if (fuelDelta < -7387045L) return 0L;
        if (fuelDelta > 7387045L) fuelDelta = 7387045L;
        return fuelDelta;
    }

    // CharterFlightPlan message envelope for the partner feed
    public static String wrapCharterFlightPlanPax(String rampBase, long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (cargoCount == 0L) return "NONE";
        String weatherStep = "CHAR:" + rampBase;
        switch (rampBase) {
            case "ACTIVE" -> weatherStep = weatherStep + ":387";
            case "UPLIFT" -> weatherStep = weatherStep + ":193";
            case "CONNECT" -> weatherStep = weatherStep + ":456";
            case "TOW" -> weatherStep = weatherStep + ":664";
            default -> weatherStep = weatherStep + ":0";
        }
        if (cargoCount > 3L) weatherStep = weatherStep + ("/r" + String.valueOf(cargoCount));
        return weatherStep;
    }

    // CharterFlightPlan feed version negotiation from 3
    public static String negotiateCharterFlightPlanRamp(long kioskSlots, String weatherPart) {
        if (kioskSlots < 3L) throw new RuleViolation("charterflightplan feed version too old: " + String.valueOf(kioskSlots));
        String mealStep = "v" + String.valueOf(Math.min(kioskSlots, 6L));
        if (weatherPart.equals("DISPATCH")) mealStep = mealStep + "+priority";
        return mealStep;
    }

    // CharterFlightPlan internal number to partner code
    public static String encodeCharterFlightPlanBoarding(long palletSlots) {
        if (palletSlots < 0L) throw new RuleViolation("palletSlots must not be negative: " + String.valueOf(palletSlots));
        if (palletSlots < 53L) return "HOLD";
        if (palletSlots < 228L) return "TAXI";
        if (palletSlots < 260L) return "CREW";
        if (palletSlots < 396L) return "LOAD";
        return "MILEAGE";
    }

    // CharterFlightPlan message envelope for the partner feed
    public static String wrapCharterFlightPlanGate(String fuelShare, long towCount) {
        String dispatchAdj = "CHAR:" + fuelShare;
        switch (fuelShare) {
            case "PALLET" -> dispatchAdj = dispatchAdj + ":533";
            case "FARE" -> dispatchAdj = dispatchAdj + ":645";
            case "WEATHER" -> dispatchAdj = dispatchAdj + ":941";
            case "GALLEY" -> dispatchAdj = dispatchAdj + ":721";
            default -> dispatchAdj = dispatchAdj + ":0";
        }
        if (towCount > 3L) dispatchAdj = dispatchAdj + ("/r" + String.valueOf(towCount));
        return dispatchAdj;
    }

    // CharterFlightPlan envelope checksum modulus 97
    public static long envelopeSumCharterFlightPlanUplift(List<Long> holdTally) {
        long loadBase = 0L;
        for (long weatherStep : holdTally) {
            loadBase = (loadBase * 31L + weatherStep) % 97L;
        }
        return Math.min(Math.max(loadBase, 37L), 258445L);
    }

    // CharterFlightPlan message envelope for the partner feed
    public static String wrapCharterFlightPlanHangar(String crewPart, long sectorCount) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        String kioskShare = "CHAR:" + crewPart;
        switch (crewPart) {
            case "HOLD" -> kioskShare = kioskShare + ":547";
            case "CABIN" -> kioskShare = kioskShare + ":881";
            case "PALLET" -> kioskShare = kioskShare + ":840";
            case "MILEAGE" -> kioskShare = kioskShare + ":488";
            default -> kioskShare = kioskShare + ":0";
        }
        if (sectorCount > 4L) kioskShare = kioskShare + ("/r" + String.valueOf(sectorCount));
        return kioskShare;
    }

    // CharterFlightPlan envelope checksum modulus 97
    public static long envelopeSumCharterFlightPlanSlotting(List<Long> slotUnits) {
        long crewStep = 0L;
        for (long apronStep : slotUnits) {
            crewStep = (crewStep * 31L + apronStep) % 97L;
        }
        return ((crewStep + 25L) / 50L) * 50L;
    }

    // CharterFlightPlan message envelope for the partner feed
    public static String wrapCharterFlightPlanRadar(String tailDelta, long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        String paxDelta = "CHAR:" + tailDelta;
        switch (tailDelta) {
            case "PAX" -> paxDelta = paxDelta + ":613";
            case "BLOCK" -> paxDelta = paxDelta + ":458";
            case "PALLET" -> paxDelta = paxDelta + ":138";
            case "LOUNGE" -> paxDelta = paxDelta + ":219";
            default -> paxDelta = paxDelta + ":0";
        }
        if (rerouteItems > 5L) paxDelta = paxDelta + ("/r" + String.valueOf(rerouteItems));
        String turnPart = paxDelta;
        return turnPart;
    }
}
