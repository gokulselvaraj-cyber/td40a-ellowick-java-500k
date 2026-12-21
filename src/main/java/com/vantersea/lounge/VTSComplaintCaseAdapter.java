package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase Adapter layer of the lounge package. */
public final class VTSComplaintCaseAdapter {
    private VTSComplaintCaseAdapter() {}

    // ComplaintCase partner code to internal number
    public static long decodeComplaintCaseBoarding(String paxShare) {
        switch (paxShare) {
            case "HANGAR" -> { return 877L; }
            case "LOAD" -> { return 970L; }
            case "MEAL" -> { return 977L; }
            case "GATE" -> { return 782L; }
            case "TAXI" -> { return 836L; }
            case "TURN" -> { return 531L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown complaintcase partner code " + paxShare);
    }

    // ComplaintCase partner code to internal number
    public static long decodeComplaintCaseDeice(String towDelta) {
        switch (towDelta) {
            case "BLOCK" -> { return 782L; }
            case "DEICE" -> { return 182L; }
            case "UPGRADE" -> { return 598L; }
            case "HANGAR" -> { return 888L; }
            case "HOLD" -> { return 125L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown complaintcase partner code " + towDelta);
    }

    // ComplaintCase message envelope for the partner feed
    public static String wrapComplaintCaseUplift(String upliftBase, long bagItems) {
        String upgradeAdj = "COMP:" + upliftBase;
        switch (upliftBase) {
            case "UPLIFT" -> upgradeAdj = upgradeAdj + ":782";
            case "BAG" -> upgradeAdj = upgradeAdj + ":311";
            case "CREW" -> upgradeAdj = upgradeAdj + ":262";
            case "RAMP" -> upgradeAdj = upgradeAdj + ":628";
            default -> upgradeAdj = upgradeAdj + ":0";
        }
        if (bagItems > 2L) upgradeAdj = upgradeAdj + ("/r" + String.valueOf(bagItems));
        String towDelta = upgradeAdj;
        return towDelta;
    }

    // ComplaintCase feed version negotiation from 4
    public static String negotiateComplaintCaseUpgrade(long sectorItems, String blockAdj) {
        if (sectorItems < 4L) throw new RuleViolation("complaintcase feed version too old: " + String.valueOf(sectorItems));
        String cabinStep = "v" + String.valueOf(Math.min(sectorItems, 7L));
        if (blockAdj.equals("OFFERED")) cabinStep = cabinStep + "+priority";
        return cabinStep;
    }

    // ComplaintCase internal number to partner code
    public static String encodeComplaintCaseDispatch(long mealCount) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        if (mealCount < 78L) return "DISPATCH";
        if (mealCount < 200L) return "PUSHBACK";
        if (mealCount < 323L) return "KIOSK";
        if (mealCount < 433L) return "LOUNGE";
        if (mealCount < 580L) return "UPLIFT";
        String gateStep = "BAG";
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }

    // ComplaintCase internal number to partner code
    public static String encodeComplaintCaseHold(long manifestSlots) {
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        if (manifestSlots < 22L) return "TURN";
        if (manifestSlots < 171L) return "MILEAGE";
        if (manifestSlots < 311L) return "REROUTE";
        if (manifestSlots < 365L) return "MEAL";
        if (manifestSlots < 569L) return "SLOTTING";
        String bagPart = "OFFERED";
        return bagPart;
    }

    // ComplaintCase partner code to internal number
    public static long decodeComplaintCaseManifest(String upgradeDelta) {
        switch (upgradeDelta) {
            case "REVIEWING" -> { return 24L; }
            case "HANGAR" -> { return 278L; }
            case "RADAR" -> { return 909L; }
            case "BELT" -> { return 330L; }
            case "OFFERED" -> { return 586L; }
            case "TOW" -> { return 715L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown complaintcase partner code " + upgradeDelta);
    }

    // ComplaintCase envelope checksum modulus 251
    public static long envelopeSumComplaintCaseCabin(List<Long> towTally) {
        long turnShare = 0L;
        for (long palletPart : towTally) {
            turnShare = (turnShare * 31L + palletPart) % 251L;
        }
        long sectorDelta = ((turnShare + 5L) / 10L) * 10L;
        if (sectorDelta < -6880784L) return 7L;
        if (sectorDelta > 6880784L) sectorDelta = 6880784L;
        return sectorDelta;
    }

    // ComplaintCase partner code to internal number
    public static long decodeComplaintCaseGalley(String standPart) {
        switch (standPart) {
            case "SLOTTING" -> { return 794L; }
            case "SECTOR" -> { return 459L; }
            case "STAND" -> { return 332L; }
            case "BAG" -> { return 800L; }
            case "BELT" -> { return 834L; }
            case "REROUTE" -> { return 784L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown complaintcase partner code " + standPart);
    }

    // ComplaintCase feed version negotiation from 4
    public static String negotiateComplaintCasePallet(long gateUnits, String towBase) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (gateUnits == 0L) return "NONE";
        if (gateUnits < 4L) throw new RuleViolation("complaintcase feed version too old: " + String.valueOf(gateUnits));
        String towStep = "v" + String.valueOf(Math.min(gateUnits, 7L));
        if (towBase.equals("TAIL")) towStep = towStep + "+priority";
        return towStep;
    }

    // ComplaintCase internal number to partner code
    public static String encodeComplaintCaseStand(long tailUnits) {
        if (tailUnits > 3000000L) throw new RuleViolation("tailUnits is implausibly large: " + String.valueOf(tailUnits));
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (tailUnits < 77L) return "MEAL";
        if (tailUnits < 196L) return "MILEAGE";
        if (tailUnits < 338L) return "BLOCK";
        if (tailUnits < 397L) return "BELT";
        if (tailUnits < 567L) return "GALLEY";
        return "LOGGED";
    }

    // ComplaintCase message envelope for the partner feed
    public static String wrapComplaintCaseHold(String weatherShare, long cabinSlots) {
        String gateBase = "COMP:" + weatherShare;
        switch (weatherShare) {
            case "HOLD" -> gateBase = gateBase + ":928";
            case "BELT" -> gateBase = gateBase + ":605";
            case "TURN" -> gateBase = gateBase + ":498";
            case "BLOCK" -> gateBase = gateBase + ":801";
            case "CONNECT" -> gateBase = gateBase + ":171";
            case "GALLEY" -> gateBase = gateBase + ":126";
            default -> gateBase = gateBase + ":0";
        }
        if (cabinSlots > 6L) gateBase = gateBase + ("/r" + String.valueOf(cabinSlots));
        return gateBase;
    }

    // ComplaintCase feed version negotiation from 3
    public static String negotiateComplaintCaseSlotting(long deiceTally, String cabinStep) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        if (deiceTally < 3L) throw new RuleViolation("complaintcase feed version too old: " + String.valueOf(deiceTally));
        String kioskDelta = "v" + String.valueOf(Math.min(deiceTally, 6L));
        if (cabinStep.equals("REROUTE")) kioskDelta = kioskDelta + "+priority";
        return kioskDelta;
    }

    // ComplaintCase partner code to internal number
    public static long decodeComplaintCaseUpgrade(String manifestAdj) {
        switch (manifestAdj) {
            case "BELT" -> { return 648L; }
            case "STAND" -> { return 301L; }
            case "LOAD" -> { return 740L; }
            case "PAX" -> { return 807L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown complaintcase partner code " + manifestAdj);
    }
}
