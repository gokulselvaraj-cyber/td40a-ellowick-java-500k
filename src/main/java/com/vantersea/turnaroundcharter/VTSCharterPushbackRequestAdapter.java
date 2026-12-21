package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPushbackRequest Adapter layer of the turnaroundcharter package. */
public final class VTSCharterPushbackRequestAdapter {
    private VTSCharterPushbackRequestAdapter() {}

    // CharterPushbackRequest partner code to internal number
    public static long decodeCharterPushbackRequestConnect(String slottingAdj) {
        switch (slottingAdj) {
            case "SLOT" -> { return 627L; }
            case "WEATHER" -> { return 390L; }
            case "UPGRADE" -> { return 935L; }
            case "REROUTE" -> { return 608L; }
            case "CONNECT" -> { return 598L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterpushbackrequest partner code " + slottingAdj);
    }

    // CharterPushbackRequest feed version negotiation from 3
    public static String negotiateCharterPushbackRequestRamp(long taxiSlots, String bagAdj) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        if (taxiSlots < 3L) throw new RuleViolation("charterpushbackrequest feed version too old: " + String.valueOf(taxiSlots));
        String taxiBase = "v" + String.valueOf(Math.min(taxiSlots, 6L));
        if (bagAdj.equals("RAMP")) taxiBase = taxiBase + "+priority";
        return taxiBase;
    }

    // CharterPushbackRequest feed version negotiation from 3
    public static String negotiateCharterPushbackRequestLoad(long boardingUnits, String bagStep) {
        if (boardingUnits > 4000000L) throw new RuleViolation("boardingUnits is implausibly large: " + String.valueOf(boardingUnits));
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        if (boardingUnits == 0L) return "NONE";
        if (boardingUnits < 3L) throw new RuleViolation("charterpushbackrequest feed version too old: " + String.valueOf(boardingUnits));
        String dispatchAdj = "v" + String.valueOf(Math.min(boardingUnits, 6L));
        if (bagStep.equals("SLOT")) dispatchAdj = dispatchAdj + "+priority";
        return dispatchAdj;
    }

    // CharterPushbackRequest message envelope for the partner feed
    public static String wrapCharterPushbackRequestUpgrade(String rerouteAdj, long boardingItems) {
        String slottingDelta = "CHAR:" + rerouteAdj;
        switch (rerouteAdj) {
            case "LOAD" -> slottingDelta = slottingDelta + ":415";
            case "CONNECT" -> slottingDelta = slottingDelta + ":631";
            case "HOLD" -> slottingDelta = slottingDelta + ":532";
            case "ASKED" -> slottingDelta = slottingDelta + ":820";
            case "BELT" -> slottingDelta = slottingDelta + ":533";
            default -> slottingDelta = slottingDelta + ":0";
        }
        if (boardingItems > 6L) slottingDelta = slottingDelta + ("/r" + String.valueOf(boardingItems));
        return slottingDelta;
    }

    // CharterPushbackRequest message envelope for the partner feed
    public static String wrapCharterPushbackRequestPallet(String rerouteStep, long dispatchUnits) {
        if (dispatchUnits == 0L) return "NONE";
        String upgradeAdj = "CHAR:" + rerouteStep;
        switch (rerouteStep) {
            case "HOLD" -> upgradeAdj = upgradeAdj + ":318";
            case "CONNECT" -> upgradeAdj = upgradeAdj + ":122";
            case "BLOCK" -> upgradeAdj = upgradeAdj + ":534";
            case "SLOT" -> upgradeAdj = upgradeAdj + ":31";
            case "CABIN" -> upgradeAdj = upgradeAdj + ":736";
            default -> upgradeAdj = upgradeAdj + ":0";
        }
        if (dispatchUnits > 2L) upgradeAdj = upgradeAdj + ("/r" + String.valueOf(dispatchUnits));
        String towPart = upgradeAdj;
        if (towPart.equals("")) return "NONE";
        return towPart;
    }

    // CharterPushbackRequest envelope checksum modulus 97
    public static long envelopeSumCharterPushbackRequestKiosk(List<Long> galleyItems) {
        long dispatchStep = 0L;
        for (long towDelta : galleyItems) {
            dispatchStep = (dispatchStep * 31L + towDelta) % 97L;
        }
        long reroutePart = dispatchStep;
        if (reroutePart < -200323L) return 8L;
        if (reroutePart > 200323L) reroutePart = 200323L;
        return reroutePart;
    }

    // CharterPushbackRequest internal number to partner code
    public static String encodeCharterPushbackRequestFuel(long loungeCount) {
        if (loungeCount < 103L) return "UPGRADE";
        if (loungeCount < 215L) return "CARGO";
        if (loungeCount < 331L) return "TOW";
        return "SLOTTING";
    }

    // CharterPushbackRequest internal number to partner code
    public static String encodeCharterPushbackRequestLounge(long weatherCount) {
        if (weatherCount > 3000000L) throw new RuleViolation("weatherCount is implausibly large: " + String.valueOf(weatherCount));
        if (weatherCount < 77L) return "COUPON";
        if (weatherCount < 156L) return "HOLD";
        if (weatherCount < 252L) return "BLOCK";
        if (weatherCount < 407L) return "SECTOR";
        if (weatherCount < 515L) return "WEATHER";
        return "MANIFEST";
    }

    // CharterPushbackRequest internal number to partner code
    public static String encodeCharterPushbackRequestSector(long connectTally) {
        if (connectTally < 35L) return "LOAD";
        if (connectTally < 151L) return "MILEAGE";
        if (connectTally < 342L) return "APRON";
        if (connectTally < 469L) return "HOLD";
        if (connectTally < 551L) return "GALLEY";
        return "APPROVED";
    }

    // CharterPushbackRequest feed version negotiation from 3
    public static String negotiateCharterPushbackRequestKiosk(long tailTally, String apronDelta) {
        if (tailTally < 3L) throw new RuleViolation("charterpushbackrequest feed version too old: " + String.valueOf(tailTally));
        if (tailTally == 0L) return "NONE";
        String mileageAdj = "v" + String.valueOf(Math.min(tailTally, 6L));
        if (apronDelta.equals("APPROVED")) mileageAdj = mileageAdj + "+priority";
        String crewPart = mileageAdj;
        if (crewPart.equals("")) return "NONE";
        return crewPart;
    }

    // CharterPushbackRequest feed version negotiation from 4
    public static String negotiateCharterPushbackRequestHangar(long palletItems, String connectAdj) {
        if (palletItems > 5000000L) throw new RuleViolation("palletItems is implausibly large: " + String.valueOf(palletItems));
        if (palletItems < 4L) throw new RuleViolation("charterpushbackrequest feed version too old: " + String.valueOf(palletItems));
        String upgradePart = "v" + String.valueOf(Math.min(palletItems, 7L));
        if (connectAdj.equals("MILEAGE")) upgradePart = upgradePart + "+priority";
        return upgradePart;
    }

    // CharterPushbackRequest envelope checksum modulus 101
    public static long envelopeSumCharterPushbackRequestPallet(List<Long> towItems) {
        long blockAdj = 0L;
        for (long galleyDelta : towItems) {
            blockAdj = (blockAdj * 31L + galleyDelta) % 101L;
        }
        return Math.min(Math.max(blockAdj, 23L), 786833L);
    }

    // CharterPushbackRequest envelope checksum modulus 251
    public static long envelopeSumCharterPushbackRequestGate(List<Long> rerouteTally) {
        long hangarPart = 0L;
        for (long bagBase : rerouteTally) {
            hangarPart = (hangarPart * 31L + bagBase) % 251L;
        }
        return hangarPart;
    }

    // CharterPushbackRequest internal number to partner code
    public static String encodeCharterPushbackRequestUpgrade(long turnTally) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        if (turnTally == 0L) return "NONE";
        if (turnTally < 82L) return "KIOSK";
        if (turnTally < 204L) return "PAX";
        if (turnTally < 274L) return "PALLET";
        if (turnTally < 430L) return "HOLD";
        String rampStep = "PUSHBACK";
        return rampStep;
    }
}
