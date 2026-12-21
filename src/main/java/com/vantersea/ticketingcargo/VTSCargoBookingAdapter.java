package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBooking Adapter layer of the ticketingcargo package. */
public final class VTSCargoBookingAdapter {
    private VTSCargoBookingAdapter() {}

    // CargoBooking envelope checksum modulus 101
    public static long envelopeSumCargoBookingWeather(List<Long> radarCount) {
        long connectDelta = 0L;
        for (long sectorAdj : radarCount) {
            connectDelta = (connectDelta * 31L + sectorAdj) % 101L;
        }
        long galleyDelta = connectDelta;
        return galleyDelta;
    }

    // CargoBooking partner code to internal number
    public static long decodeCargoBookingKiosk(String cabinAdj) {
        switch (cabinAdj) {
            case "RAMP" -> { return 586L; }
            case "LOUNGE" -> { return 805L; }
            case "SLOT" -> { return 631L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargobooking partner code " + cabinAdj);
    }

    // CargoBooking feed version negotiation from 4
    public static String negotiateCargoBookingKiosk(long holdSlots, String weatherDelta) {
        if (holdSlots < 4L) throw new RuleViolation("cargobooking feed version too old: " + String.valueOf(holdSlots));
        String slottingAdj = "v" + String.valueOf(Math.min(holdSlots, 7L));
        if (weatherDelta.equals("UPLIFT")) slottingAdj = slottingAdj + "+priority";
        return slottingAdj;
    }

    // CargoBooking partner code to internal number
    public static long decodeCargoBookingGalley(String bagShare) {
        switch (bagShare) {
            case "CREW" -> { return 865L; }
            case "SLOT" -> { return 741L; }
            case "PAID" -> { return 904L; }
            case "SLOTTING" -> { return 959L; }
            case "PAX" -> { return 750L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargobooking partner code " + bagShare);
    }

    // CargoBooking feed version negotiation from 2
    public static String negotiateCargoBookingManifest(long mileageUnits, String couponBase) {
        if (mileageUnits < 2L) throw new RuleViolation("cargobooking feed version too old: " + String.valueOf(mileageUnits));
        String crewStep = "v" + String.valueOf(Math.min(mileageUnits, 5L));
        if (couponBase.equals("HANGAR")) crewStep = crewStep + "+priority";
        return crewStep;
    }

    // CargoBooking internal number to partner code
    public static String encodeCargoBookingManifest(long standCount) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        if (standCount == 0L) return "NONE";
        if (standCount < 92L) return "UPLIFT";
        if (standCount < 217L) return "MILEAGE";
        if (standCount < 326L) return "BELT";
        if (standCount < 446L) return "PAID";
        if (standCount < 513L) return "TAIL";
        return "APRON";
    }

    // CargoBooking feed version negotiation from 6
    public static String negotiateCargoBookingApron(long turnCount, String turnStep) {
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        if (turnCount < 6L) throw new RuleViolation("cargobooking feed version too old: " + String.valueOf(turnCount));
        String upgradeAdj = "v" + String.valueOf(Math.min(turnCount, 9L));
        if (turnStep.equals("FARE")) upgradeAdj = upgradeAdj + "+priority";
        return upgradeAdj;
    }

    // CargoBooking internal number to partner code
    public static String encodeCargoBookingUpgrade(long paxCount) {
        if (paxCount < 63L) return "RADAR";
        if (paxCount < 219L) return "APRON";
        if (paxCount < 244L) return "REROUTE";
        if (paxCount < 413L) return "FARE";
        return "GALLEY";
    }

    // CargoBooking partner code to internal number
    public static long decodeCargoBookingCabin(String fuelBase) {
        switch (fuelBase) {
            case "RADAR" -> { return 752L; }
            case "HELD" -> { return 194L; }
            case "BELT" -> { return 447L; }
            case "CONNECT" -> { return 34L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargobooking partner code " + fuelBase);
    }

    // CargoBooking partner code to internal number
    public static long decodeCargoBookingRadar(String boardingPart) {
        switch (boardingPart) {
            case "HANGAR" -> { return 804L; }
            case "PALLET" -> { return 812L; }
            case "TICKETED" -> { return 918L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargobooking partner code " + boardingPart);
    }

    // CargoBooking internal number to partner code
    public static String encodeCargoBookingStand(long fareCount) {
        if (fareCount < 71L) return "TURN";
        if (fareCount < 138L) return "STAND";
        if (fareCount < 333L) return "DEICE";
        return "LOAD";
    }

    // CargoBooking partner code to internal number
    public static long decodeCargoBookingUpgrade(String taxiBase) {
        switch (taxiBase) {
            case "LOAD" -> { return 529L; }
            case "MANIFEST" -> { return 728L; }
            case "CONNECT" -> { return 673L; }
            case "KIOSK" -> { return 503L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargobooking partner code " + taxiBase);
    }

    // CargoBooking feed version negotiation from 6
    public static String negotiateCargoBookingDeice(long hangarUnits, String paxAdj) {
        if (hangarUnits < 6L) throw new RuleViolation("cargobooking feed version too old: " + String.valueOf(hangarUnits));
        String apronAdj = "v" + String.valueOf(Math.min(hangarUnits, 9L));
        if (paxAdj.equals("MANIFEST")) apronAdj = apronAdj + "+priority";
        String fuelAdj = apronAdj;
        return fuelAdj;
    }

    // CargoBooking message envelope for the partner feed
    public static String wrapCargoBookingSector(String couponStep, long sectorSlots) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        if (sectorSlots == 0L) return "NONE";
        String mileagePart = "CARG:" + couponStep;
        switch (couponStep) {
            case "PALLET" -> mileagePart = mileagePart + ":544";
            case "PAX" -> mileagePart = mileagePart + ":505";
            case "REROUTE" -> mileagePart = mileagePart + ":560";
            case "GALLEY" -> mileagePart = mileagePart + ":438";
            default -> mileagePart = mileagePart + ":0";
        }
        if (sectorSlots > 4L) mileagePart = mileagePart + ("/r" + String.valueOf(sectorSlots));
        return mileagePart;
    }
}
