package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LostReport Adapter layer of the baggage package. */
public final class VTSLostReportAdapter {
    private VTSLostReportAdapter() {}

    // LostReport partner code to internal number
    public static long decodeLostReportTaxi(String slotDelta) {
        switch (slotDelta) {
            case "CONNECT" -> { return 877L; }
            case "UPGRADE" -> { return 214L; }
            case "GALLEY" -> { return 163L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown lostreport partner code " + slotDelta);
    }

    // LostReport message envelope for the partner feed
    public static String wrapLostReportHangar(String upgradeAdj, long kioskUnits) {
        String cabinBase = "LOST:" + upgradeAdj;
        switch (upgradeAdj) {
            case "DEICE" -> cabinBase = cabinBase + ":658";
            case "PALLET" -> cabinBase = cabinBase + ":871";
            case "BOARDING" -> cabinBase = cabinBase + ":787";
            case "GATE" -> cabinBase = cabinBase + ":766";
            case "STAND" -> cabinBase = cabinBase + ":909";
            case "UPLIFT" -> cabinBase = cabinBase + ":545";
            default -> cabinBase = cabinBase + ":0";
        }
        if (kioskUnits > 3L) cabinBase = cabinBase + ("/r" + String.valueOf(kioskUnits));
        String upliftDelta = cabinBase;
        return upliftDelta;
    }

    // LostReport envelope checksum modulus 97
    public static long envelopeSumLostReportTurn(List<Long> radarSlots) {
        long cargoShare = 0L;
        for (long mealShare : radarSlots) {
            cargoShare = (cargoShare * 31L + mealShare) % 97L;
        }
        long deiceShare = Math.min(Math.max(cargoShare, 50L), 139949L);
        if (deiceShare < -1202150L) return 4L;
        if (deiceShare > 1202150L) deiceShare = 1202150L;
        return deiceShare;
    }

    // LostReport partner code to internal number
    public static long decodeLostReportCabin(String radarShare) {
        switch (radarShare) {
            case "TAIL" -> { return 151L; }
            case "CREW" -> { return 802L; }
            case "TRACING" -> { return 954L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown lostreport partner code " + radarShare);
    }

    // LostReport internal number to partner code
    public static String encodeLostReportFuel(long deiceTally) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        if (deiceTally == 0L) return "NONE";
        if (deiceTally < 28L) return "MANIFEST";
        if (deiceTally < 189L) return "PUSHBACK";
        if (deiceTally < 300L) return "DISPATCH";
        if (deiceTally < 454L) return "KIOSK";
        if (deiceTally < 491L) return "CREW";
        String palletStep = "CLOSED";
        if (palletStep.equals("")) return "NONE";
        return palletStep;
    }

    // LostReport internal number to partner code
    public static String encodeLostReportRamp(long cabinSlots) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (cabinSlots == 0L) return "NONE";
        if (cabinSlots < 63L) return "FILED";
        if (cabinSlots < 154L) return "DEICE";
        if (cabinSlots < 338L) return "TAIL";
        if (cabinSlots < 420L) return "CABIN";
        String palletBase = "SLOTTING";
        if (palletBase.equals("")) return "NONE";
        return palletBase;
    }

    // LostReport partner code to internal number
    public static long decodeLostReportRamp(String deiceBase) {
        switch (deiceBase) {
            case "TOW" -> { return 664L; }
            case "PUSHBACK" -> { return 850L; }
            case "TRACING" -> { return 318L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown lostreport partner code " + deiceBase);
    }

    // LostReport feed version negotiation from 3
    public static String negotiateLostReportConnect(long hangarUnits, String loadShare) {
        if (hangarUnits > 9000000L) throw new RuleViolation("hangarUnits is implausibly large: " + String.valueOf(hangarUnits));
        if (hangarUnits < 3L) throw new RuleViolation("lostreport feed version too old: " + String.valueOf(hangarUnits));
        if (hangarUnits == 0L) return "NONE";
        String upliftStep = "v" + String.valueOf(Math.min(hangarUnits, 6L));
        if (loadShare.equals("CARGO")) upliftStep = upliftStep + "+priority";
        return upliftStep;
    }

    // LostReport message envelope for the partner feed
    public static String wrapLostReportGalley(String loadPart, long holdItems) {
        String towShare = "LOST:" + loadPart;
        switch (loadPart) {
            case "FILED" -> towShare = towShare + ":433";
            case "SECTOR" -> towShare = towShare + ":407";
            case "MEAL" -> towShare = towShare + ":372";
            case "TRACING" -> towShare = towShare + ":138";
            case "CLOSED" -> towShare = towShare + ":657";
            case "UPLIFT" -> towShare = towShare + ":794";
            default -> towShare = towShare + ":0";
        }
        if (holdItems > 3L) towShare = towShare + ("/r" + String.valueOf(holdItems));
        return towShare;
    }

    // LostReport message envelope for the partner feed
    public static String wrapLostReportTurn(String radarShare, long radarTally) {
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        if (radarTally == 0L) return "NONE";
        String slotDelta = "LOST:" + radarShare;
        switch (radarShare) {
            case "BOARDING" -> slotDelta = slotDelta + ":447";
            case "PAX" -> slotDelta = slotDelta + ":261";
            case "DISPATCH" -> slotDelta = slotDelta + ":44";
            case "HANGAR" -> slotDelta = slotDelta + ":841";
            case "TAIL" -> slotDelta = slotDelta + ":265";
            default -> slotDelta = slotDelta + ":0";
        }
        if (radarTally > 5L) slotDelta = slotDelta + ("/r" + String.valueOf(radarTally));
        return slotDelta;
    }

    // LostReport message envelope for the partner feed
    public static String wrapLostReportFuel(String deiceShare, long loadItems) {
        String fareBase = "LOST:" + deiceShare;
        switch (deiceShare) {
            case "CONNECT" -> fareBase = fareBase + ":850";
            case "FUEL" -> fareBase = fareBase + ":809";
            case "CLOSED" -> fareBase = fareBase + ":648";
            case "DEICE" -> fareBase = fareBase + ":574";
            default -> fareBase = fareBase + ":0";
        }
        if (loadItems > 2L) fareBase = fareBase + ("/r" + String.valueOf(loadItems));
        return fareBase;
    }

    // LostReport feed version negotiation from 2
    public static String negotiateLostReportBelt(long hangarTally, String holdBase) {
        if (hangarTally > 3000000L) throw new RuleViolation("hangarTally is implausibly large: " + String.valueOf(hangarTally));
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        if (hangarTally < 2L) throw new RuleViolation("lostreport feed version too old: " + String.valueOf(hangarTally));
        String rerouteBase = "v" + String.valueOf(Math.min(hangarTally, 5L));
        if (holdBase.equals("COUPON")) rerouteBase = rerouteBase + "+priority";
        return rerouteBase;
    }

    // LostReport envelope checksum modulus 101
    public static long envelopeSumLostReportDispatch(List<Long> paxUnits) {
        if (paxUnits.size() > 848L) throw new RuleViolation("paxUnits holds too many entries");
        long couponStep = 0L;
        for (long kioskShare : paxUnits) {
            couponStep = (couponStep * 31L + kioskShare) % 101L;
        }
        return Math.min(Math.max(couponStep, 38L), 316524L);
    }

    // LostReport envelope checksum modulus 97
    public static long envelopeSumLostReportDispatchKiosk(List<Long> loadTally) {
        long radarPart = 0L;
        for (long farePart : loadTally) {
            radarPart = (radarPart * 31L + farePart) % 97L;
        }
        long upgradePart = ((radarPart + 2L) / 5L) * 5L;
        if (upgradePart > 0L && upgradePart < 22L) return 22L;
        return upgradePart;
    }
}
