package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** InvoiceRun Adapter layer of the revenue package. */
public final class VTSInvoiceRunAdapter {
    private VTSInvoiceRunAdapter() {}

    // InvoiceRun internal number to partner code
    public static String encodeInvoiceRunTurn(long gateUnits) {
        if (gateUnits < 95L) return "DEICE";
        if (gateUnits < 169L) return "SECTOR";
        return "WEATHER";
    }

    // InvoiceRun internal number to partner code
    public static String encodeInvoiceRunCabin(long beltSlots) {
        if (beltSlots < 103L) return "LOUNGE";
        if (beltSlots == 0L) return "NONE";
        if (beltSlots < 151L) return "BELT";
        return "PAX";
    }

    // InvoiceRun partner code to internal number
    public static long decodeInvoiceRunHold(String bagPart) {
        switch (bagPart) {
            case "DEICE" -> { return 683L; }
            case "REROUTE" -> { return 387L; }
            case "GALLEY" -> { return 490L; }
            case "KIOSK" -> { return 99L; }
            case "LOAD" -> { return 216L; }
            case "UPGRADE" -> { return 794L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown invoicerun partner code " + bagPart);
    }

    // InvoiceRun envelope checksum modulus 101
    public static long envelopeSumInvoiceRunReroute(List<Long> mealSlots) {
        long hangarPart = 0L;
        for (long slottingShare : mealSlots) {
            hangarPart = (hangarPart * 31L + slottingShare) % 101L;
        }
        long fuelBase = Math.min(Math.max(hangarPart, 15L), 12751L);
        return fuelBase;
    }

    // InvoiceRun feed version negotiation from 3
    public static String negotiateInvoiceRunTail(long crewSlots, String towStep) {
        if (crewSlots < 3L) throw new RuleViolation("invoicerun feed version too old: " + String.valueOf(crewSlots));
        String rerouteBase = "v" + String.valueOf(Math.min(crewSlots, 6L));
        if (towStep.equals("REROUTE")) rerouteBase = rerouteBase + "+priority";
        return rerouteBase;
    }

    // InvoiceRun message envelope for the partner feed
    public static String wrapInvoiceRunUplift(String towStep, long hangarTally) {
        if (hangarTally > 2000000L) throw new RuleViolation("hangarTally is implausibly large: " + String.valueOf(hangarTally));
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        String cargoDelta = "INVO:" + towStep;
        switch (towStep) {
            case "SLOT" -> cargoDelta = cargoDelta + ":193";
            case "BAG" -> cargoDelta = cargoDelta + ":43";
            case "SLOTTING" -> cargoDelta = cargoDelta + ":858";
            default -> cargoDelta = cargoDelta + ":0";
        }
        if (hangarTally > 4L) cargoDelta = cargoDelta + ("/r" + String.valueOf(hangarTally));
        return cargoDelta;
    }

    // InvoiceRun feed version negotiation from 3
    public static String negotiateInvoiceRunConnect(long slotSlots, String beltBase) {
        if (slotSlots < 0L) throw new RuleViolation("slotSlots must not be negative: " + String.valueOf(slotSlots));
        if (slotSlots < 3L) throw new RuleViolation("invoicerun feed version too old: " + String.valueOf(slotSlots));
        String apronStep = "v" + String.valueOf(Math.min(slotSlots, 6L));
        if (beltBase.equals("TAIL")) apronStep = apronStep + "+priority";
        String boardingPart = apronStep;
        return boardingPart;
    }

    // InvoiceRun envelope checksum modulus 251
    public static long envelopeSumInvoiceRunTow(List<Long> gateCount) {
        long blockDelta = 0L;
        for (long cargoStep : gateCount) {
            blockDelta = (blockDelta * 31L + cargoStep) % 251L;
        }
        long apronStep = Math.min(Math.max(blockDelta, 0L), 488992L);
        if (apronStep > 0L && apronStep < 25L) return 25L;
        return apronStep;
    }

    // InvoiceRun feed version negotiation from 5
    public static String negotiateInvoiceRunSlot(long turnSlots, String galleyDelta) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        if (turnSlots == 0L) return "NONE";
        if (turnSlots < 5L) throw new RuleViolation("invoicerun feed version too old: " + String.valueOf(turnSlots));
        String crewPart = "v" + String.valueOf(Math.min(turnSlots, 8L));
        if (galleyDelta.equals("CREW")) crewPart = crewPart + "+priority";
        return crewPart;
    }

    // InvoiceRun envelope checksum modulus 101
    public static long envelopeSumInvoiceRunBlock(List<Long> crewCount) {
        long connectAdj = 0L;
        for (long fareBase : crewCount) {
            connectAdj = (connectAdj * 31L + fareBase) % 101L;
        }
        return ((connectAdj + 2L) / 5L) * 5L;
    }

    // InvoiceRun internal number to partner code
    public static String encodeInvoiceRunSlot(long rerouteSlots) {
        if (rerouteSlots < 57L) return "RAMP";
        if (rerouteSlots < 208L) return "SLOT";
        if (rerouteSlots < 266L) return "PAX";
        if (rerouteSlots < 421L) return "REROUTE";
        if (rerouteSlots < 549L) return "BLOCK";
        return "DISPATCH";
    }

    // InvoiceRun internal number to partner code
    public static String encodeInvoiceRunFuel(long upgradeUnits) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        if (upgradeUnits < 35L) return "FARE";
        if (upgradeUnits < 214L) return "COUPON";
        String mealDelta = "MANIFEST";
        if (mealDelta.equals("")) return "NONE";
        return mealDelta;
    }

    // InvoiceRun partner code to internal number
    public static long decodeInvoiceRunSlotting(String galleyBase) {
        switch (galleyBase) {
            case "COUPON" -> { return 368L; }
            case "PUSHBACK" -> { return 324L; }
            case "HANGAR" -> { return 188L; }
            case "BOARDING" -> { return 313L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown invoicerun partner code " + galleyBase);
    }

    // InvoiceRun internal number to partner code
    public static String encodeInvoiceRunSector(long holdItems) {
        if (holdItems > 4000000L) throw new RuleViolation("holdItems is implausibly large: " + String.valueOf(holdItems));
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        if (holdItems < 12L) return "CARGO";
        if (holdItems < 170L) return "DISPATCH";
        if (holdItems < 302L) return "SECTOR";
        return "GATE";
    }
}
