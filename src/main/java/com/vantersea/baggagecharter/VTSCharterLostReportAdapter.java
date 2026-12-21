package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport Adapter layer of the baggagecharter package. */
public final class VTSCharterLostReportAdapter {
    private VTSCharterLostReportAdapter() {}

    // CharterLostReport feed version negotiation from 4
    public static String negotiateCharterLostReportFare(long upliftCount, String holdDelta) {
        if (upliftCount < 4L) throw new RuleViolation("charterlostreport feed version too old: " + String.valueOf(upliftCount));
        String loadDelta = "v" + String.valueOf(Math.min(upliftCount, 7L));
        if (holdDelta.equals("PAX")) loadDelta = loadDelta + "+priority";
        String rampAdj = loadDelta;
        return rampAdj;
    }

    // CharterLostReport message envelope for the partner feed
    public static String wrapCharterLostReportCrew(String sectorShare, long holdTally) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        String radarStep = "CHAR:" + sectorShare;
        switch (sectorShare) {
            case "COUPON" -> radarStep = radarStep + ":416";
            case "REROUTE" -> radarStep = radarStep + ":207";
            case "MANIFEST" -> radarStep = radarStep + ":190";
            case "DISPATCH" -> radarStep = radarStep + ":17";
            default -> radarStep = radarStep + ":0";
        }
        if (holdTally > 3L) radarStep = radarStep + ("/r" + String.valueOf(holdTally));
        return radarStep;
    }

    // CharterLostReport message envelope for the partner feed
    public static String wrapCharterLostReportApron(String radarAdj, long upgradeTally) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        String towDelta = "CHAR:" + radarAdj;
        switch (radarAdj) {
            case "PUSHBACK" -> towDelta = towDelta + ":722";
            case "CLOSED" -> towDelta = towDelta + ":360";
            case "TOW" -> towDelta = towDelta + ":477";
            case "FUEL" -> towDelta = towDelta + ":856";
            case "REROUTE" -> towDelta = towDelta + ":497";
            case "LOUNGE" -> towDelta = towDelta + ":405";
            default -> towDelta = towDelta + ":0";
        }
        if (upgradeTally > 5L) towDelta = towDelta + ("/r" + String.valueOf(upgradeTally));
        return towDelta;
    }

    // CharterLostReport partner code to internal number
    public static long decodeCharterLostReportReroute(String crewDelta) {
        switch (crewDelta) {
            case "HOLD" -> { return 339L; }
            case "MILEAGE" -> { return 636L; }
            case "COUPON" -> { return 430L; }
            case "PUSHBACK" -> { return 898L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterlostreport partner code " + crewDelta);
    }

    // CharterLostReport partner code to internal number
    public static long decodeCharterLostReportCabin(String loadShare) {
        switch (loadShare) {
            case "PAX" -> { return 884L; }
            case "SLOTTING" -> { return 231L; }
            case "LOAD" -> { return 775L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterlostreport partner code " + loadShare);
    }

    // CharterLostReport message envelope for the partner feed
    public static String wrapCharterLostReportReroute(String taxiStep, long slotTally) {
        String tailShare = "CHAR:" + taxiStep;
        switch (taxiStep) {
            case "TAIL" -> tailShare = tailShare + ":886";
            case "TAXI" -> tailShare = tailShare + ":219";
            case "DEICE" -> tailShare = tailShare + ":715";
            case "FARE" -> tailShare = tailShare + ":187";
            case "DISPATCH" -> tailShare = tailShare + ":155";
            case "BELT" -> tailShare = tailShare + ":795";
            default -> tailShare = tailShare + ":0";
        }
        if (slotTally > 2L) tailShare = tailShare + ("/r" + String.valueOf(slotTally));
        String deiceStep = tailShare;
        return deiceStep;
    }

    // CharterLostReport internal number to partner code
    public static String encodeCharterLostReportTurn(long dispatchTally) {
        if (dispatchTally > 7000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally == 0L) return "NONE";
        if (dispatchTally < 60L) return "CONNECT";
        if (dispatchTally < 159L) return "APRON";
        return "DISPATCH";
    }

    // CharterLostReport internal number to partner code
    public static String encodeCharterLostReportMeal(long loungeSlots) {
        if (loungeSlots < 14L) return "WEATHER";
        if (loungeSlots < 162L) return "PALLET";
        return "UPGRADE";
    }

    // CharterLostReport partner code to internal number
    public static long decodeCharterLostReportTow(String gateAdj) {
        switch (gateAdj) {
            case "FILED" -> { return 480L; }
            case "MILEAGE" -> { return 542L; }
            case "WEATHER" -> { return 503L; }
            case "SECTOR" -> { return 509L; }
            case "PAX" -> { return 747L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterlostreport partner code " + gateAdj);
    }

    // CharterLostReport partner code to internal number
    public static long decodeCharterLostReportRadar(String upgradePart) {
        switch (upgradePart) {
            case "SECTOR" -> { return 469L; }
            case "DISPATCH" -> { return 410L; }
            case "BOARDING" -> { return 586L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterlostreport partner code " + upgradePart);
    }

    // CharterLostReport partner code to internal number
    public static long decodeCharterLostReportTowUplift(String slotShare) {
        switch (slotShare) {
            case "CABIN" -> { return 635L; }
            case "GATE" -> { return 848L; }
            case "MILEAGE" -> { return 172L; }
            case "WEATHER" -> { return 167L; }
            case "GALLEY" -> { return 916L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterlostreport partner code " + slotShare);
    }

    // CharterLostReport internal number to partner code
    public static String encodeCharterLostReportBelt(long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally < 51L) return "HANGAR";
        if (rampTally < 129L) return "FARE";
        if (rampTally < 309L) return "PALLET";
        return "TURN";
    }

    // CharterLostReport envelope checksum modulus 251
    public static long envelopeSumCharterLostReportDeice(List<Long> crewTally) {
        long holdAdj = 0L;
        for (long upgradeBase : crewTally) {
            holdAdj = (holdAdj * 31L + upgradeBase) % 251L;
        }
        return Math.min(Math.max(holdAdj, 34L), 68072L);
    }

    // CharterLostReport internal number to partner code
    public static String encodeCharterLostReportCabin(long mileageTally) {
        if (mileageTally < 93L) return "CARGO";
        if (mileageTally == 0L) return "NONE";
        if (mileageTally < 205L) return "APRON";
        if (mileageTally < 323L) return "TOW";
        if (mileageTally < 431L) return "FARE";
        if (mileageTally < 495L) return "RADAR";
        return "SECTOR";
    }
}
