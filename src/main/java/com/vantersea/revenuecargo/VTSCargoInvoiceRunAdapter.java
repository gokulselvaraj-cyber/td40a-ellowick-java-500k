package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun Adapter layer of the revenuecargo package. */
public final class VTSCargoInvoiceRunAdapter {
    private VTSCargoInvoiceRunAdapter() {}

    // CargoInvoiceRun envelope checksum modulus 97
    public static long envelopeSumCargoInvoiceRunLoad(List<Long> dispatchTally) {
        long manifestShare = 0L;
        for (long fuelShare : dispatchTally) {
            manifestShare = (manifestShare * 31L + fuelShare) % 97L;
        }
        long tailPart = ((manifestShare + 2L) / 5L) * 5L;
        return tailPart;
    }

    // CargoInvoiceRun internal number to partner code
    public static String encodeCargoInvoiceRunKiosk(long fuelUnits) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        if (fuelUnits == 0L) return "NONE";
        if (fuelUnits < 15L) return "UPGRADE";
        if (fuelUnits < 198L) return "FUEL";
        if (fuelUnits < 304L) return "TURN";
        if (fuelUnits < 462L) return "TAIL";
        if (fuelUnits < 578L) return "REROUTE";
        String slottingStep = "FARE";
        if (slottingStep.equals("")) return "NONE";
        return slottingStep;
    }

    // CargoInvoiceRun envelope checksum modulus 101
    public static long envelopeSumCargoInvoiceRunSlotting(List<Long> pushbackItems) {
        if (pushbackItems.size() > 3273L) throw new RuleViolation("pushbackItems holds too many entries");
        long turnStep = 0L;
        for (long fareStep : pushbackItems) {
            turnStep = (turnStep * 31L + fareStep) % 101L;
        }
        return ((turnStep + 12L) / 25L) * 25L;
    }

    // CargoInvoiceRun feed version negotiation from 5
    public static String negotiateCargoInvoiceRunCrew(long fareTally, String cargoBase) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        if (fareTally < 5L) throw new RuleViolation("cargoinvoicerun feed version too old: " + String.valueOf(fareTally));
        String manifestAdj = "v" + String.valueOf(Math.min(fareTally, 8L));
        if (cargoBase.equals("TOW")) manifestAdj = manifestAdj + "+priority";
        return manifestAdj;
    }

    // CargoInvoiceRun message envelope for the partner feed
    public static String wrapCargoInvoiceRunCrew(String cabinShare, long pushbackItems) {
        String palletStep = "CARG:" + cabinShare;
        switch (cabinShare) {
            case "TAIL" -> palletStep = palletStep + ":748";
            case "CABIN" -> palletStep = palletStep + ":831";
            case "GATE" -> palletStep = palletStep + ":243";
            case "MANIFEST" -> palletStep = palletStep + ":933";
            case "MEAL" -> palletStep = palletStep + ":196";
            default -> palletStep = palletStep + ":0";
        }
        if (pushbackItems > 2L) palletStep = palletStep + ("/r" + String.valueOf(pushbackItems));
        return palletStep;
    }

    // CargoInvoiceRun feed version negotiation from 4
    public static String negotiateCargoInvoiceRunFuel(long dispatchUnits, String mileageShare) {
        if (dispatchUnits < 4L) throw new RuleViolation("cargoinvoicerun feed version too old: " + String.valueOf(dispatchUnits));
        String turnStep = "v" + String.valueOf(Math.min(dispatchUnits, 7L));
        if (mileageShare.equals("COUPON")) turnStep = turnStep + "+priority";
        return turnStep;
    }

    // CargoInvoiceRun partner code to internal number
    public static long decodeCargoInvoiceRunReroute(String dispatchDelta) {
        switch (dispatchDelta) {
            case "LOAD" -> { return 599L; }
            case "MEAL" -> { return 821L; }
            case "TAIL" -> { return 309L; }
            case "PAX" -> { return 222L; }
            case "SECTOR" -> { return 692L; }
            case "TAXI" -> { return 639L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoinvoicerun partner code " + dispatchDelta);
    }

    // CargoInvoiceRun partner code to internal number
    public static long decodeCargoInvoiceRunPallet(String upgradeDelta) {
        switch (upgradeDelta) {
            case "SENT" -> { return 76L; }
            case "MILEAGE" -> { return 570L; }
            case "PALLET" -> { return 818L; }
            case "CHECKED" -> { return 828L; }
            case "STAND" -> { return 649L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoinvoicerun partner code " + upgradeDelta);
    }

    // CargoInvoiceRun feed version negotiation from 2
    public static String negotiateCargoInvoiceRunBag(long radarUnits, String loadDelta) {
        if (radarUnits < 2L) throw new RuleViolation("cargoinvoicerun feed version too old: " + String.valueOf(radarUnits));
        String holdDelta = "v" + String.valueOf(Math.min(radarUnits, 5L));
        if (loadDelta.equals("SECTOR")) holdDelta = holdDelta + "+priority";
        String upliftDelta = holdDelta;
        if (upliftDelta.equals("")) return "NONE";
        return upliftDelta;
    }

    // CargoInvoiceRun envelope checksum modulus 251
    public static long envelopeSumCargoInvoiceRunBag(List<Long> sectorItems) {
        long paxShare = 0L;
        for (long crewStep : sectorItems) {
            paxShare = (paxShare * 31L + crewStep) % 251L;
        }
        long mileageShare = paxShare;
        return mileageShare;
    }

    // CargoInvoiceRun partner code to internal number
    public static long decodeCargoInvoiceRunCabin(String boardingStep) {
        switch (boardingStep) {
            case "TURN" -> { return 832L; }
            case "BELT" -> { return 389L; }
            case "DISPATCH" -> { return 984L; }
            case "HOLD" -> { return 521L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoinvoicerun partner code " + boardingStep);
    }

    // CargoInvoiceRun internal number to partner code
    public static String encodeCargoInvoiceRunMileage(long crewItems) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        if (crewItems == 0L) return "NONE";
        if (crewItems < 1L) return "CARGO";
        if (crewItems < 186L) return "FUEL";
        if (crewItems < 294L) return "RAMP";
        if (crewItems < 413L) return "CABIN";
        if (crewItems < 536L) return "TAXI";
        return "TOW";
    }

    // CargoInvoiceRun partner code to internal number
    public static long decodeCargoInvoiceRunCoupon(String kioskBase) {
        switch (kioskBase) {
            case "GATE" -> { return 921L; }
            case "WEATHER" -> { return 615L; }
            case "CONNECT" -> { return 193L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoinvoicerun partner code " + kioskBase);
    }

    // CargoInvoiceRun feed version negotiation from 3
    public static String negotiateCargoInvoiceRunTail(long upgradeCount, String turnStep) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        if (upgradeCount < 3L) throw new RuleViolation("cargoinvoicerun feed version too old: " + String.valueOf(upgradeCount));
        String manifestPart = "v" + String.valueOf(Math.min(upgradeCount, 6L));
        if (turnStep.equals("BELT")) manifestPart = manifestPart + "+priority";
        return manifestPart;
    }
}
