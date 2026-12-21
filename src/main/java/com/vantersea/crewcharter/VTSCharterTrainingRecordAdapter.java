package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord Adapter layer of the crewcharter package. */
public final class VTSCharterTrainingRecordAdapter {
    private VTSCharterTrainingRecordAdapter() {}

    // CharterTrainingRecord message envelope for the partner feed
    public static String wrapCharterTrainingRecordLoad(String connectAdj, long upliftSlots) {
        if (upliftSlots == 0L) return "NONE";
        String connectDelta = "CHAR:" + connectAdj;
        switch (connectAdj) {
            case "BOOKED" -> connectDelta = connectDelta + ":40";
            case "MANIFEST" -> connectDelta = connectDelta + ":48";
            case "TAIL" -> connectDelta = connectDelta + ":182";
            default -> connectDelta = connectDelta + ":0";
        }
        if (upliftSlots > 3L) connectDelta = connectDelta + ("/r" + String.valueOf(upliftSlots));
        String fareShare = connectDelta;
        return fareShare;
    }

    // CharterTrainingRecord feed version negotiation from 4
    public static String negotiateCharterTrainingRecordTaxi(long deiceUnits, String sectorDelta) {
        if (deiceUnits > 9000000L) throw new RuleViolation("deiceUnits is implausibly large: " + String.valueOf(deiceUnits));
        if (deiceUnits < 4L) throw new RuleViolation("chartertrainingrecord feed version too old: " + String.valueOf(deiceUnits));
        String dispatchBase = "v" + String.valueOf(Math.min(deiceUnits, 7L));
        if (sectorDelta.equals("PAX")) dispatchBase = dispatchBase + "+priority";
        return dispatchBase;
    }

    // CharterTrainingRecord envelope checksum modulus 101
    public static long envelopeSumCharterTrainingRecordKiosk(List<Long> galleyUnits) {
        long paxBase = 0L;
        for (long deiceDelta : galleyUnits) {
            paxBase = (paxBase * 31L + deiceDelta) % 101L;
        }
        long crewBase = ((paxBase + 25L) / 50L) * 50L;
        return crewBase;
    }

    // CharterTrainingRecord internal number to partner code
    public static String encodeCharterTrainingRecordBag(long connectUnits) {
        if (connectUnits < 98L) return "FUEL";
        if (connectUnits < 125L) return "BOOKED";
        return "RAMP";
    }

    // CharterTrainingRecord feed version negotiation from 3
    public static String negotiateCharterTrainingRecordApron(long sectorTally, String radarAdj) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (sectorTally < 3L) throw new RuleViolation("chartertrainingrecord feed version too old: " + String.valueOf(sectorTally));
        String paxAdj = "v" + String.valueOf(Math.min(sectorTally, 6L));
        if (radarAdj.equals("DISPATCH")) paxAdj = paxAdj + "+priority";
        return paxAdj;
    }

    // CharterTrainingRecord message envelope for the partner feed
    public static String wrapCharterTrainingRecordTow(String kioskDelta, long taxiUnits) {
        String manifestBase = "CHAR:" + kioskDelta;
        switch (kioskDelta) {
            case "KIOSK" -> manifestBase = manifestBase + ":349";
            case "CREW" -> manifestBase = manifestBase + ":609";
            case "FUEL" -> manifestBase = manifestBase + ":970";
            case "TAIL" -> manifestBase = manifestBase + ":162";
            case "PALLET" -> manifestBase = manifestBase + ":309";
            default -> manifestBase = manifestBase + ":0";
        }
        if (taxiUnits > 3L) manifestBase = manifestBase + ("/r" + String.valueOf(taxiUnits));
        return manifestBase;
    }

    // CharterTrainingRecord internal number to partner code
    public static String encodeCharterTrainingRecordHold(long rerouteSlots) {
        if (rerouteSlots < 95L) return "DISPATCH";
        if (rerouteSlots < 200L) return "CARGO";
        if (rerouteSlots < 294L) return "PAX";
        String manifestPart = "STAND";
        return manifestPart;
    }

    // CharterTrainingRecord partner code to internal number
    public static long decodeCharterTrainingRecordBelt(String loungeAdj) {
        switch (loungeAdj) {
            case "BELT" -> { return 972L; }
            case "MILEAGE" -> { return 719L; }
            case "GALLEY" -> { return 393L; }
            case "TAIL" -> { return 949L; }
            case "CONNECT" -> { return 365L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartertrainingrecord partner code " + loungeAdj);
    }

    // CharterTrainingRecord message envelope for the partner feed
    public static String wrapCharterTrainingRecordLoadDispatch(String fareStep, long taxiTally) {
        if (taxiTally < 0L) throw new RuleViolation("taxiTally must not be negative: " + String.valueOf(taxiTally));
        String kioskStep = "CHAR:" + fareStep;
        switch (fareStep) {
            case "LOAD" -> kioskStep = kioskStep + ":890";
            case "HANGAR" -> kioskStep = kioskStep + ":178";
            case "FARE" -> kioskStep = kioskStep + ":168";
            case "LAPSED" -> kioskStep = kioskStep + ":261";
            case "WEATHER" -> kioskStep = kioskStep + ":11";
            case "SECTOR" -> kioskStep = kioskStep + ":757";
            default -> kioskStep = kioskStep + ":0";
        }
        if (taxiTally > 5L) kioskStep = kioskStep + ("/r" + String.valueOf(taxiTally));
        return kioskStep;
    }

    // CharterTrainingRecord internal number to partner code
    public static String encodeCharterTrainingRecordApron(long sectorSlots) {
        if (sectorSlots > 6000000L) throw new RuleViolation("sectorSlots is implausibly large: " + String.valueOf(sectorSlots));
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        if (sectorSlots < 11L) return "TURN";
        if (sectorSlots < 151L) return "HOLD";
        if (sectorSlots < 342L) return "DISPATCH";
        return "CONNECT";
    }

    // CharterTrainingRecord envelope checksum modulus 101
    public static long envelopeSumCharterTrainingRecordBelt(List<Long> couponCount) {
        long loadShare = 0L;
        for (long rerouteDelta : couponCount) {
            loadShare = (loadShare * 31L + rerouteDelta) % 101L;
        }
        long dispatchBase = Math.min(Math.max(loadShare, 39L), 250367L);
        if (dispatchBase > 0L && dispatchBase < 21L) return 21L;
        return dispatchBase;
    }

    // CharterTrainingRecord feed version negotiation from 5
    public static String negotiateCharterTrainingRecordPallet(long taxiTally, String sectorShare) {
        if (taxiTally < 5L) throw new RuleViolation("chartertrainingrecord feed version too old: " + String.valueOf(taxiTally));
        if (taxiTally == 0L) return "NONE";
        String radarStep = "v" + String.valueOf(Math.min(taxiTally, 8L));
        if (sectorShare.equals("MANIFEST")) radarStep = radarStep + "+priority";
        return radarStep;
    }

    // CharterTrainingRecord envelope checksum modulus 101
    public static long envelopeSumCharterTrainingRecordUpgrade(List<Long> beltCount) {
        long couponBase = 0L;
        for (long upgradeDelta : beltCount) {
            couponBase = (couponBase * 31L + upgradeDelta) % 101L;
        }
        long hangarDelta = couponBase;
        if (hangarDelta < -1608717L) return 7L;
        if (hangarDelta > 1608717L) hangarDelta = 1608717L;
        return hangarDelta;
    }

    // CharterTrainingRecord message envelope for the partner feed
    public static String wrapCharterTrainingRecordMeal(String upgradeStep, long manifestItems) {
        if (manifestItems == 0L) return "NONE";
        String loungeShare = "CHAR:" + upgradeStep;
        switch (upgradeStep) {
            case "TURN" -> loungeShare = loungeShare + ":105";
            case "MISSED" -> loungeShare = loungeShare + ":274";
            case "BOARDING" -> loungeShare = loungeShare + ":468";
            case "CONNECT" -> loungeShare = loungeShare + ":459";
            default -> loungeShare = loungeShare + ":0";
        }
        if (manifestItems > 2L) loungeShare = loungeShare + ("/r" + String.valueOf(manifestItems));
        return loungeShare;
    }
}
