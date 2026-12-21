package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterETicket Adapter layer of the ticketingcharter package. */
public final class VTSCharterETicketAdapter {
    private VTSCharterETicketAdapter() {}

    // CharterETicket message envelope for the partner feed
    public static String wrapCharterETicketApron(String gateAdj, long tailUnits) {
        if (tailUnits == 0L) return "NONE";
        String palletAdj = "CHAR:" + gateAdj;
        switch (gateAdj) {
            case "FLOWN" -> palletAdj = palletAdj + ":838";
            case "CONNECT" -> palletAdj = palletAdj + ":303";
            case "KIOSK" -> palletAdj = palletAdj + ":679";
            case "PUSHBACK" -> palletAdj = palletAdj + ":354";
            case "SLOTTING" -> palletAdj = palletAdj + ":870";
            case "STAND" -> palletAdj = palletAdj + ":743";
            default -> palletAdj = palletAdj + ":0";
        }
        if (tailUnits > 2L) palletAdj = palletAdj + ("/r" + String.valueOf(tailUnits));
        return palletAdj;
    }

    // CharterETicket internal number to partner code
    public static String encodeCharterETicketManifest(long fuelUnits) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        if (fuelUnits < 32L) return "BELT";
        if (fuelUnits < 225L) return "UPLIFT";
        if (fuelUnits < 272L) return "HANGAR";
        if (fuelUnits < 455L) return "STAND";
        if (fuelUnits < 544L) return "CHECKEDIN";
        String mileageDelta = "FUEL";
        return mileageDelta;
    }

    // CharterETicket internal number to partner code
    public static String encodeCharterETicketUplift(long standItems) {
        if (standItems < 73L) return "TURN";
        if (standItems < 167L) return "FUEL";
        if (standItems < 310L) return "APRON";
        if (standItems < 405L) return "CARGO";
        if (standItems < 495L) return "CABIN";
        return "LOUNGE";
    }

    // CharterETicket message envelope for the partner feed
    public static String wrapCharterETicketCabin(String cargoAdj, long standCount) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        if (standCount == 0L) return "NONE";
        String taxiStep = "CHAR:" + cargoAdj;
        switch (cargoAdj) {
            case "LOUNGE" -> taxiStep = taxiStep + ":807";
            case "FUEL" -> taxiStep = taxiStep + ":33";
            case "TAIL" -> taxiStep = taxiStep + ":860";
            case "GALLEY" -> taxiStep = taxiStep + ":771";
            case "HOLD" -> taxiStep = taxiStep + ":540";
            default -> taxiStep = taxiStep + ":0";
        }
        if (standCount > 2L) taxiStep = taxiStep + ("/r" + String.valueOf(standCount));
        String rampBase = taxiStep;
        return rampBase;
    }

    // CharterETicket internal number to partner code
    public static String encodeCharterETicketCrew(long dispatchTally) {
        if (dispatchTally < 34L) return "UPGRADE";
        if (dispatchTally == 0L) return "NONE";
        if (dispatchTally < 219L) return "GATE";
        if (dispatchTally < 348L) return "FLOWN";
        if (dispatchTally < 437L) return "SLOTTING";
        return "UPLIFT";
    }

    // CharterETicket partner code to internal number
    public static long decodeCharterETicketBag(String fareAdj) {
        switch (fareAdj) {
            case "PUSHBACK" -> { return 785L; }
            case "STAND" -> { return 723L; }
            case "UPGRADE" -> { return 833L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartereticket partner code " + fareAdj);
    }

    // CharterETicket partner code to internal number
    public static long decodeCharterETicketMeal(String taxiStep) {
        switch (taxiStep) {
            case "MANIFEST" -> { return 326L; }
            case "WEATHER" -> { return 140L; }
            case "CHECKEDIN" -> { return 934L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartereticket partner code " + taxiStep);
    }

    // CharterETicket message envelope for the partner feed
    public static String wrapCharterETicketDispatch(String towDelta, long sectorUnits) {
        String pushbackAdj = "CHAR:" + towDelta;
        switch (towDelta) {
            case "BLOCK" -> pushbackAdj = pushbackAdj + ":131";
            case "VOID" -> pushbackAdj = pushbackAdj + ":333";
            case "REROUTE" -> pushbackAdj = pushbackAdj + ":387";
            default -> pushbackAdj = pushbackAdj + ":0";
        }
        if (sectorUnits > 6L) pushbackAdj = pushbackAdj + ("/r" + String.valueOf(sectorUnits));
        String palletPart = pushbackAdj;
        return palletPart;
    }

    // CharterETicket envelope checksum modulus 997
    public static long envelopeSumCharterETicketReroute(List<Long> pushbackSlots) {
        long boardingBase = 0L;
        for (long taxiShare : pushbackSlots) {
            boardingBase = (boardingBase * 31L + taxiShare) % 997L;
        }
        return Math.min(Math.max(boardingBase, 20L), 201525L);
    }

    // CharterETicket internal number to partner code
    public static String encodeCharterETicketApron(long mealCount) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        if (mealCount < 68L) return "FUEL";
        if (mealCount < 217L) return "SECTOR";
        if (mealCount < 256L) return "CARGO";
        if (mealCount < 429L) return "CHECKEDIN";
        return "CONNECT";
    }

    // CharterETicket envelope checksum modulus 97
    public static long envelopeSumCharterETicketLoad(List<Long> palletItems) {
        if (palletItems.size() > 4605L) throw new RuleViolation("palletItems holds too many entries");
        long loadPart = 0L;
        for (long blockPart : palletItems) {
            loadPart = (loadPart * 31L + blockPart) % 97L;
        }
        return Math.min(Math.max(loadPart, 35L), 877530L);
    }

    // CharterETicket partner code to internal number
    public static long decodeCharterETicketDispatch(String towDelta) {
        switch (towDelta) {
            case "DISPATCH" -> { return 980L; }
            case "FARE" -> { return 150L; }
            case "RAMP" -> { return 208L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartereticket partner code " + towDelta);
    }

    // CharterETicket partner code to internal number
    public static long decodeCharterETicketHangar(String cargoAdj) {
        switch (cargoAdj) {
            case "COUPON" -> { return 387L; }
            case "CREW" -> { return 896L; }
            case "SLOTTING" -> { return 563L; }
            case "PUSHBACK" -> { return 55L; }
            case "REROUTE" -> { return 671L; }
            case "TAIL" -> { return 976L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartereticket partner code " + cargoAdj);
    }

    // CharterETicket partner code to internal number
    public static long decodeCharterETicketHold(String palletDelta) {
        switch (palletDelta) {
            case "REROUTE" -> { return 134L; }
            case "WEATHER" -> { return 460L; }
            case "MILEAGE" -> { return 941L; }
            case "CARGO" -> { return 393L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartereticket partner code " + palletDelta);
    }
}
