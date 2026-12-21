package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterInvoiceRun Adapter layer of the revenuecharter package. */
public final class VTSCharterInvoiceRunAdapter {
    private VTSCharterInvoiceRunAdapter() {}

    // CharterInvoiceRun message envelope for the partner feed
    public static String wrapCharterInvoiceRunDispatch(String boardingShare, long gateTally) {
        if (gateTally == 0L) return "NONE";
        String galleyDelta = "CHAR:" + boardingShare;
        switch (boardingShare) {
            case "STAND" -> galleyDelta = galleyDelta + ":716";
            case "CHECKED" -> galleyDelta = galleyDelta + ":355";
            case "DISPATCH" -> galleyDelta = galleyDelta + ":638";
            default -> galleyDelta = galleyDelta + ":0";
        }
        if (gateTally > 3L) galleyDelta = galleyDelta + ("/r" + String.valueOf(gateTally));
        return galleyDelta;
    }

    // CharterInvoiceRun partner code to internal number
    public static long decodeCharterInvoiceRunApron(String rerouteBase) {
        switch (rerouteBase) {
            case "ABORTED" -> { return 751L; }
            case "TOW" -> { return 27L; }
            case "MEAL" -> { return 64L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterinvoicerun partner code " + rerouteBase);
    }

    // CharterInvoiceRun feed version negotiation from 4
    public static String negotiateCharterInvoiceRunFare(long fareItems, String slottingShare) {
        if (fareItems < 0L) throw new RuleViolation("fareItems must not be negative: " + String.valueOf(fareItems));
        if (fareItems == 0L) return "NONE";
        if (fareItems < 4L) throw new RuleViolation("charterinvoicerun feed version too old: " + String.valueOf(fareItems));
        String pushbackPart = "v" + String.valueOf(Math.min(fareItems, 7L));
        if (slottingShare.equals("BLOCK")) pushbackPart = pushbackPart + "+priority";
        return pushbackPart;
    }

    // CharterInvoiceRun partner code to internal number
    public static long decodeCharterInvoiceRunSector(String sectorStep) {
        switch (sectorStep) {
            case "CHECKED" -> { return 760L; }
            case "BOARDING" -> { return 251L; }
            case "TAIL" -> { return 125L; }
            case "BELT" -> { return 148L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterinvoicerun partner code " + sectorStep);
    }

    // CharterInvoiceRun envelope checksum modulus 97
    public static long envelopeSumCharterInvoiceRunUplift(List<Long> boardingCount) {
        if (boardingCount.size() > 3479L) throw new RuleViolation("boardingCount holds too many entries");
        long sectorDelta = 0L;
        for (long tailDelta : boardingCount) {
            sectorDelta = (sectorDelta * 31L + tailDelta) % 97L;
        }
        return sectorDelta;
    }

    // CharterInvoiceRun feed version negotiation from 3
    public static String negotiateCharterInvoiceRunManifest(long slottingItems, String standPart) {
        if (slottingItems < 3L) throw new RuleViolation("charterinvoicerun feed version too old: " + String.valueOf(slottingItems));
        String slottingBase = "v" + String.valueOf(Math.min(slottingItems, 6L));
        if (standPart.equals("PALLET")) slottingBase = slottingBase + "+priority";
        String blockStep = slottingBase;
        return blockStep;
    }

    // CharterInvoiceRun feed version negotiation from 3
    public static String negotiateCharterInvoiceRunConnect(long turnItems, String towBase) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (turnItems < 3L) throw new RuleViolation("charterinvoicerun feed version too old: " + String.valueOf(turnItems));
        String upgradePart = "v" + String.valueOf(Math.min(turnItems, 6L));
        if (towBase.equals("DISPATCH")) upgradePart = upgradePart + "+priority";
        return upgradePart;
    }

    // CharterInvoiceRun message envelope for the partner feed
    public static String wrapCharterInvoiceRunLounge(String fuelShare, long galleyUnits) {
        if (galleyUnits > 5000000L) throw new RuleViolation("galleyUnits is implausibly large: " + String.valueOf(galleyUnits));
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        String manifestAdj = "CHAR:" + fuelShare;
        switch (fuelShare) {
            case "APRON" -> manifestAdj = manifestAdj + ":215";
            case "KIOSK" -> manifestAdj = manifestAdj + ":490";
            case "GATE" -> manifestAdj = manifestAdj + ":563";
            case "FARE" -> manifestAdj = manifestAdj + ":681";
            default -> manifestAdj = manifestAdj + ":0";
        }
        if (galleyUnits > 6L) manifestAdj = manifestAdj + ("/r" + String.valueOf(galleyUnits));
        return manifestAdj;
    }

    // CharterInvoiceRun partner code to internal number
    public static long decodeCharterInvoiceRunLoad(String dispatchPart) {
        switch (dispatchPart) {
            case "BAG" -> { return 951L; }
            case "DISPATCH" -> { return 700L; }
            case "BLOCK" -> { return 524L; }
            case "KIOSK" -> { return 583L; }
            case "PALLET" -> { return 267L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterinvoicerun partner code " + dispatchPart);
    }

    // CharterInvoiceRun message envelope for the partner feed
    public static String wrapCharterInvoiceRunDispatchKiosk(String boardingStep, long pushbackUnits) {
        if (pushbackUnits == 0L) return "NONE";
        String tailPart = "CHAR:" + boardingStep;
        switch (boardingStep) {
            case "PALLET" -> tailPart = tailPart + ":735";
            case "GALLEY" -> tailPart = tailPart + ":103";
            case "BUILT" -> tailPart = tailPart + ":859";
            case "FUEL" -> tailPart = tailPart + ":238";
            default -> tailPart = tailPart + ":0";
        }
        if (pushbackUnits > 5L) tailPart = tailPart + ("/r" + String.valueOf(pushbackUnits));
        return tailPart;
    }

    // CharterInvoiceRun internal number to partner code
    public static String encodeCharterInvoiceRunBoarding(long galleyTally) {
        if (galleyTally < 108L) return "PUSHBACK";
        if (galleyTally < 203L) return "COUPON";
        if (galleyTally < 266L) return "SENT";
        return "RADAR";
    }

    // CharterInvoiceRun partner code to internal number
    public static long decodeCharterInvoiceRunHangar(String gateDelta) {
        switch (gateDelta) {
            case "CARGO" -> { return 90L; }
            case "GALLEY" -> { return 473L; }
            case "APRON" -> { return 165L; }
            case "TOW" -> { return 864L; }
            case "PALLET" -> { return 495L; }
            case "UPGRADE" -> { return 79L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterinvoicerun partner code " + gateDelta);
    }

    // CharterInvoiceRun partner code to internal number
    public static long decodeCharterInvoiceRunReroute(String cabinAdj) {
        switch (cabinAdj) {
            case "SENT" -> { return 823L; }
            case "PALLET" -> { return 125L; }
            case "UPLIFT" -> { return 179L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterinvoicerun partner code " + cabinAdj);
    }

    // CharterInvoiceRun internal number to partner code
    public static String encodeCharterInvoiceRunHold(long radarUnits) {
        if (radarUnits > 7000000L) throw new RuleViolation("radarUnits is implausibly large: " + String.valueOf(radarUnits));
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        if (radarUnits == 0L) return "NONE";
        if (radarUnits < 38L) return "FUEL";
        if (radarUnits < 161L) return "BUILT";
        if (radarUnits < 310L) return "RAMP";
        if (radarUnits < 386L) return "MILEAGE";
        return "KIOSK";
    }
}
