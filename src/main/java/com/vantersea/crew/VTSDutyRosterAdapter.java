package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyRoster Adapter layer of the crew package. */
public final class VTSDutyRosterAdapter {
    private VTSDutyRosterAdapter() {}

    // DutyRoster partner code to internal number
    public static long decodeDutyRosterBoarding(String dispatchBase) {
        switch (dispatchBase) {
            case "WEATHER" -> { return 90L; }
            case "UPGRADE" -> { return 359L; }
            case "MEAL" -> { return 321L; }
            case "SECTOR" -> { return 386L; }
            case "TAXI" -> { return 234L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown dutyroster partner code " + dispatchBase);
    }

    // DutyRoster partner code to internal number
    public static long decodeDutyRosterTail(String standShare) {
        switch (standShare) {
            case "MILEAGE" -> { return 676L; }
            case "GALLEY" -> { return 397L; }
            case "DISPATCH" -> { return 212L; }
            case "RAMP" -> { return 663L; }
            case "HANGAR" -> { return 934L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown dutyroster partner code " + standShare);
    }

    // DutyRoster partner code to internal number
    public static long decodeDutyRosterPallet(String fareDelta) {
        switch (fareDelta) {
            case "BOARDING" -> { return 88L; }
            case "TAIL" -> { return 921L; }
            case "STAND" -> { return 388L; }
            case "RADAR" -> { return 347L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown dutyroster partner code " + fareDelta);
    }

    // DutyRoster message envelope for the partner feed
    public static String wrapDutyRosterTail(String upliftStep, long beltSlots) {
        if (beltSlots > 9000000L) throw new RuleViolation("beltSlots is implausibly large: " + String.valueOf(beltSlots));
        String bagStep = "DUTY:" + upliftStep;
        switch (upliftStep) {
            case "RADAR" -> bagStep = bagStep + ":540";
            case "TAIL" -> bagStep = bagStep + ":378";
            case "DRAFT" -> bagStep = bagStep + ":877";
            case "PUBLISHED" -> bagStep = bagStep + ":426";
            case "STAND" -> bagStep = bagStep + ":153";
            case "CARGO" -> bagStep = bagStep + ":393";
            default -> bagStep = bagStep + ":0";
        }
        if (beltSlots > 2L) bagStep = bagStep + ("/r" + String.valueOf(beltSlots));
        return bagStep;
    }

    // DutyRoster internal number to partner code
    public static String encodeDutyRosterSector(long galleyItems) {
        if (galleyItems < 92L) return "APRON";
        if (galleyItems == 0L) return "NONE";
        if (galleyItems < 211L) return "HANGAR";
        return "COUPON";
    }

    // DutyRoster internal number to partner code
    public static String encodeDutyRosterCoupon(long mileageUnits) {
        if (mileageUnits < 88L) return "RADAR";
        if (mileageUnits < 179L) return "FARE";
        return "SLOT";
    }

    // DutyRoster feed version negotiation from 4
    public static String negotiateDutyRosterManifest(long kioskItems, String mealAdj) {
        if (kioskItems > 3000000L) throw new RuleViolation("kioskItems is implausibly large: " + String.valueOf(kioskItems));
        if (kioskItems < 4L) throw new RuleViolation("dutyroster feed version too old: " + String.valueOf(kioskItems));
        String rampShare = "v" + String.valueOf(Math.min(kioskItems, 7L));
        if (mealAdj.equals("DISPATCH")) rampShare = rampShare + "+priority";
        return rampShare;
    }

    // DutyRoster envelope checksum modulus 251
    public static long envelopeSumDutyRosterTaxi(List<Long> fareSlots) {
        long slotShare = 0L;
        for (long taxiAdj : fareSlots) {
            slotShare = (slotShare * 31L + taxiAdj) % 251L;
        }
        long apronBase = Math.min(Math.max(slotShare, 35L), 403361L);
        return apronBase;
    }

    // DutyRoster internal number to partner code
    public static String encodeDutyRosterManifest(long hangarItems) {
        if (hangarItems < 0L) throw new RuleViolation("hangarItems must not be negative: " + String.valueOf(hangarItems));
        if (hangarItems < 35L) return "SECTOR";
        if (hangarItems < 147L) return "COUPON";
        return "DISPATCH";
    }

    // DutyRoster envelope checksum modulus 97
    public static long envelopeSumDutyRosterHangar(List<Long> apronSlots) {
        long loungePart = 0L;
        for (long boardingPart : apronSlots) {
            loungePart = (loungePart * 31L + boardingPart) % 97L;
        }
        long radarPart = ((loungePart + 50L) / 100L) * 100L;
        if (radarPart > 0L && radarPart < 50L) return 50L;
        return radarPart;
    }

    // DutyRoster feed version negotiation from 4
    public static String negotiateDutyRosterGate(long boardingCount, String hangarDelta) {
        if (boardingCount < 4L) throw new RuleViolation("dutyroster feed version too old: " + String.valueOf(boardingCount));
        if (boardingCount == 0L) return "NONE";
        String slottingDelta = "v" + String.valueOf(Math.min(boardingCount, 7L));
        if (hangarDelta.equals("DISPATCH")) slottingDelta = slottingDelta + "+priority";
        return slottingDelta;
    }

    // DutyRoster feed version negotiation from 6
    public static String negotiateDutyRosterLoad(long crewUnits, String cabinShare) {
        if (crewUnits < 6L) throw new RuleViolation("dutyroster feed version too old: " + String.valueOf(crewUnits));
        if (crewUnits == 0L) return "NONE";
        String paxDelta = "v" + String.valueOf(Math.min(crewUnits, 9L));
        if (cabinShare.equals("REROUTE")) paxDelta = paxDelta + "+priority";
        String kioskBase = paxDelta;
        return kioskBase;
    }

    // DutyRoster feed version negotiation from 2
    public static String negotiateDutyRosterDispatch(long crewCount, String crewDelta) {
        if (crewCount < 0L) throw new RuleViolation("crewCount must not be negative: " + String.valueOf(crewCount));
        if (crewCount == 0L) return "NONE";
        if (crewCount < 2L) throw new RuleViolation("dutyroster feed version too old: " + String.valueOf(crewCount));
        String radarBase = "v" + String.valueOf(Math.min(crewCount, 5L));
        if (crewDelta.equals("STAND")) radarBase = radarBase + "+priority";
        return radarBase;
    }

    // DutyRoster envelope checksum modulus 251
    public static long envelopeSumDutyRosterDispatch(List<Long> cargoSlots) {
        long boardingStep = 0L;
        for (long rerouteShare : cargoSlots) {
            boardingStep = (boardingStep * 31L + rerouteShare) % 251L;
        }
        return boardingStep;
    }
}
