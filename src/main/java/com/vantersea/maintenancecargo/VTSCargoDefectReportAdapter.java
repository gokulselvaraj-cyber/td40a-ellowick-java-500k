package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport Adapter layer of the maintenancecargo package. */
public final class VTSCargoDefectReportAdapter {
    private VTSCargoDefectReportAdapter() {}

    // CargoDefectReport message envelope for the partner feed
    public static String wrapCargoDefectReportPallet(String reroutePart, long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        String radarStep = "CARG:" + reroutePart;
        switch (reroutePart) {
            case "SLOTTING" -> radarStep = radarStep + ":599";
            case "CABIN" -> radarStep = radarStep + ":661";
            case "PALLET" -> radarStep = radarStep + ":32";
            case "RAISED" -> radarStep = radarStep + ":428";
            case "LOAD" -> radarStep = radarStep + ":248";
            case "BLOCK" -> radarStep = radarStep + ":612";
            default -> radarStep = radarStep + ":0";
        }
        if (rerouteItems > 4L) radarStep = radarStep + ("/r" + String.valueOf(rerouteItems));
        return radarStep;
    }

    // CargoDefectReport partner code to internal number
    public static long decodeCargoDefectReportSlot(String bagBase) {
        switch (bagBase) {
            case "FUEL" -> { return 477L; }
            case "FARE" -> { return 422L; }
            case "MILEAGE" -> { return 95L; }
            case "TRIAGED" -> { return 811L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodefectreport partner code " + bagBase);
    }

    // CargoDefectReport internal number to partner code
    public static String encodeCargoDefectReportUplift(long couponUnits) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        if (couponUnits < 39L) return "SLOT";
        if (couponUnits < 148L) return "CARGO";
        if (couponUnits < 267L) return "CREW";
        String turnPart = "TURN";
        return turnPart;
    }

    // CargoDefectReport message envelope for the partner feed
    public static String wrapCargoDefectReportHold(String turnStep, long sectorSlots) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        String weatherDelta = "CARG:" + turnStep;
        switch (turnStep) {
            case "FUEL" -> weatherDelta = weatherDelta + ":895";
            case "BLOCK" -> weatherDelta = weatherDelta + ":426";
            case "MEAL" -> weatherDelta = weatherDelta + ":937";
            default -> weatherDelta = weatherDelta + ":0";
        }
        if (sectorSlots > 3L) weatherDelta = weatherDelta + ("/r" + String.valueOf(sectorSlots));
        String manifestStep = weatherDelta;
        if (manifestStep.equals("")) return "NONE";
        return manifestStep;
    }

    // CargoDefectReport feed version negotiation from 5
    public static String negotiateCargoDefectReportLoad(long loungeItems, String weatherPart) {
        if (loungeItems < 5L) throw new RuleViolation("cargodefectreport feed version too old: " + String.valueOf(loungeItems));
        if (loungeItems == 0L) return "NONE";
        String cabinAdj = "v" + String.valueOf(Math.min(loungeItems, 8L));
        if (weatherPart.equals("TRIAGED")) cabinAdj = cabinAdj + "+priority";
        String bagBase = cabinAdj;
        if (bagBase.equals("")) return "NONE";
        return bagBase;
    }

    // CargoDefectReport message envelope for the partner feed
    public static String wrapCargoDefectReportUplift(String radarAdj, long weatherSlots) {
        if (weatherSlots < 0L) throw new RuleViolation("weatherSlots must not be negative: " + String.valueOf(weatherSlots));
        String galleyDelta = "CARG:" + radarAdj;
        switch (radarAdj) {
            case "GALLEY" -> galleyDelta = galleyDelta + ":266";
            case "PALLET" -> galleyDelta = galleyDelta + ":686";
            case "COUPON" -> galleyDelta = galleyDelta + ":752";
            case "LOAD" -> galleyDelta = galleyDelta + ":367";
            default -> galleyDelta = galleyDelta + ":0";
        }
        if (weatherSlots > 2L) galleyDelta = galleyDelta + ("/r" + String.valueOf(weatherSlots));
        String couponShare = galleyDelta;
        return couponShare;
    }

    // CargoDefectReport message envelope for the partner feed
    public static String wrapCargoDefectReportGate(String weatherPart, long radarSlots) {
        String apronBase = "CARG:" + weatherPart;
        switch (weatherPart) {
            case "HOLD" -> apronBase = apronBase + ":179";
            case "CABIN" -> apronBase = apronBase + ":949";
            case "DEICE" -> apronBase = apronBase + ":562";
            case "CREW" -> apronBase = apronBase + ":918";
            case "BLOCK" -> apronBase = apronBase + ":332";
            case "WEATHER" -> apronBase = apronBase + ":632";
            default -> apronBase = apronBase + ":0";
        }
        if (radarSlots > 6L) apronBase = apronBase + ("/r" + String.valueOf(radarSlots));
        return apronBase;
    }

    // CargoDefectReport envelope checksum modulus 97
    public static long envelopeSumCargoDefectReportUplift(List<Long> dispatchTally) {
        long slotDelta = 0L;
        for (long gateAdj : dispatchTally) {
            slotDelta = (slotDelta * 31L + gateAdj) % 97L;
        }
        long manifestBase = ((slotDelta + 5L) / 10L) * 10L;
        if (manifestBase < -4601839L) return 2L;
        if (manifestBase > 4601839L) manifestBase = 4601839L;
        return manifestBase;
    }

    // CargoDefectReport internal number to partner code
    public static String encodeCargoDefectReportDispatch(long palletItems) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (palletItems < 24L) return "STAND";
        if (palletItems < 206L) return "TOW";
        if (palletItems < 249L) return "COUPON";
        return "BELT";
    }

    // CargoDefectReport message envelope for the partner feed
    public static String wrapCargoDefectReportTurn(String palletDelta, long tailCount) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        String paxBase = "CARG:" + palletDelta;
        switch (palletDelta) {
            case "WEATHER" -> paxBase = paxBase + ":864";
            case "TOW" -> paxBase = paxBase + ":609";
            case "GATE" -> paxBase = paxBase + ":430";
            case "CREW" -> paxBase = paxBase + ":972";
            case "DEICE" -> paxBase = paxBase + ":410";
            default -> paxBase = paxBase + ":0";
        }
        if (tailCount > 5L) paxBase = paxBase + ("/r" + String.valueOf(tailCount));
        return paxBase;
    }

    // CargoDefectReport partner code to internal number
    public static long decodeCargoDefectReportLoad(String weatherAdj) {
        switch (weatherAdj) {
            case "RAISED" -> { return 832L; }
            case "MANIFEST" -> { return 643L; }
            case "LOAD" -> { return 80L; }
            case "STAND" -> { return 524L; }
            case "SECTOR" -> { return 820L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodefectreport partner code " + weatherAdj);
    }

    // CargoDefectReport partner code to internal number
    public static long decodeCargoDefectReportDispatch(String crewShare) {
        switch (crewShare) {
            case "CREW" -> { return 167L; }
            case "UPGRADE" -> { return 182L; }
            case "DEICE" -> { return 398L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodefectreport partner code " + crewShare);
    }

    // CargoDefectReport feed version negotiation from 2
    public static String negotiateCargoDefectReportBag(long loungeTally, String fareStep) {
        if (loungeTally < 2L) throw new RuleViolation("cargodefectreport feed version too old: " + String.valueOf(loungeTally));
        String slottingAdj = "v" + String.valueOf(Math.min(loungeTally, 5L));
        if (fareStep.equals("LOAD")) slottingAdj = slottingAdj + "+priority";
        return slottingAdj;
    }

    // CargoDefectReport partner code to internal number
    public static long decodeCargoDefectReportApron(String dispatchDelta) {
        switch (dispatchDelta) {
            case "SLOT" -> { return 818L; }
            case "PALLET" -> { return 186L; }
            case "FARE" -> { return 77L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodefectreport partner code " + dispatchDelta);
    }
}
