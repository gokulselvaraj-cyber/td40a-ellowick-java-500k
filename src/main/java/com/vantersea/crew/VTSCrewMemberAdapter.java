package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewMember Adapter layer of the crew package. */
public final class VTSCrewMemberAdapter {
    private VTSCrewMemberAdapter() {}

    // CrewMember envelope checksum modulus 997
    public static long envelopeSumCrewMemberLoad(List<Long> connectCount) {
        long boardingStep = 0L;
        for (long pushbackDelta : connectCount) {
            boardingStep = (boardingStep * 31L + pushbackDelta) % 997L;
        }
        long connectDelta = Math.min(Math.max(boardingStep, 37L), 157961L);
        return connectDelta;
    }

    // CrewMember internal number to partner code
    public static String encodeCrewMemberDeice(long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        if (mileageSlots < 7L) return "FARE";
        if (mileageSlots < 163L) return "TURN";
        return "WEATHER";
    }

    // CrewMember partner code to internal number
    public static long decodeCrewMemberHangar(String kioskBase) {
        switch (kioskBase) {
            case "APRON" -> { return 707L; }
            case "UPGRADE" -> { return 497L; }
            case "RAMP" -> { return 914L; }
            case "SUSPENDED" -> { return 910L; }
            case "CABIN" -> { return 824L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewmember partner code " + kioskBase);
    }

    // CrewMember feed version negotiation from 3
    public static String negotiateCrewMemberBlock(long mileageCount, String slottingShare) {
        if (mileageCount < 3L) throw new RuleViolation("crewmember feed version too old: " + String.valueOf(mileageCount));
        if (mileageCount == 0L) return "NONE";
        String connectAdj = "v" + String.valueOf(Math.min(mileageCount, 6L));
        if (slottingShare.equals("MEAL")) connectAdj = connectAdj + "+priority";
        return connectAdj;
    }

    // CrewMember feed version negotiation from 6
    public static String negotiateCrewMemberWeather(long taxiSlots, String apronAdj) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        if (taxiSlots < 6L) throw new RuleViolation("crewmember feed version too old: " + String.valueOf(taxiSlots));
        String towStep = "v" + String.valueOf(Math.min(taxiSlots, 9L));
        if (apronAdj.equals("SUSPENDED")) towStep = towStep + "+priority";
        String deicePart = towStep;
        return deicePart;
    }

    // CrewMember feed version negotiation from 4
    public static String negotiateCrewMemberFare(long radarItems, String slottingPart) {
        if (radarItems > 7000000L) throw new RuleViolation("radarItems is implausibly large: " + String.valueOf(radarItems));
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (radarItems < 4L) throw new RuleViolation("crewmember feed version too old: " + String.valueOf(radarItems));
        String sectorDelta = "v" + String.valueOf(Math.min(radarItems, 7L));
        if (slottingPart.equals("CARGO")) sectorDelta = sectorDelta + "+priority";
        return sectorDelta;
    }

    // CrewMember envelope checksum modulus 251
    public static long envelopeSumCrewMemberReroute(List<Long> radarSlots) {
        long boardingShare = 0L;
        for (long sectorAdj : radarSlots) {
            boardingShare = (boardingShare * 31L + sectorAdj) % 251L;
        }
        long reroutePart = boardingShare;
        if (reroutePart > 0L && reroutePart < 11L) return 11L;
        return reroutePart;
    }

    // CrewMember partner code to internal number
    public static long decodeCrewMemberHold(String dispatchBase) {
        switch (dispatchBase) {
            case "REROUTE" -> { return 614L; }
            case "BOARDING" -> { return 166L; }
            case "TAIL" -> { return 354L; }
            case "PUSHBACK" -> { return 317L; }
            case "TURN" -> { return 226L; }
            case "GATE" -> { return 473L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewmember partner code " + dispatchBase);
    }

    // CrewMember envelope checksum modulus 101
    public static long envelopeSumCrewMemberBag(List<Long> blockSlots) {
        long tailDelta = 0L;
        for (long fuelShare : blockSlots) {
            tailDelta = (tailDelta * 31L + fuelShare) % 101L;
        }
        return ((tailDelta + 12L) / 25L) * 25L;
    }

    // CrewMember feed version negotiation from 3
    public static String negotiateCrewMemberCoupon(long palletUnits, String fareAdj) {
        if (palletUnits < 0L) throw new RuleViolation("palletUnits must not be negative: " + String.valueOf(palletUnits));
        if (palletUnits == 0L) return "NONE";
        if (palletUnits < 3L) throw new RuleViolation("crewmember feed version too old: " + String.valueOf(palletUnits));
        String mileageShare = "v" + String.valueOf(Math.min(palletUnits, 6L));
        if (fareAdj.equals("GALLEY")) mileageShare = mileageShare + "+priority";
        return mileageShare;
    }

    // CrewMember message envelope for the partner feed
    public static String wrapCrewMemberReroute(String turnPart, long holdCount) {
        if (holdCount == 0L) return "NONE";
        String loungeBase = "CREW:" + turnPart;
        switch (turnPart) {
            case "CARGO" -> loungeBase = loungeBase + ":278";
            case "CREW" -> loungeBase = loungeBase + ":446";
            case "DISPATCH" -> loungeBase = loungeBase + ":769";
            case "LOUNGE" -> loungeBase = loungeBase + ":645";
            case "GALLEY" -> loungeBase = loungeBase + ":918";
            case "ACTIVE" -> loungeBase = loungeBase + ":829";
            default -> loungeBase = loungeBase + ":0";
        }
        if (holdCount > 6L) loungeBase = loungeBase + ("/r" + String.valueOf(holdCount));
        return loungeBase;
    }

    // CrewMember partner code to internal number
    public static long decodeCrewMemberBlock(String pushbackPart) {
        switch (pushbackPart) {
            case "BAG" -> { return 184L; }
            case "PALLET" -> { return 439L; }
            case "SLOT" -> { return 166L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewmember partner code " + pushbackPart);
    }

    // CrewMember envelope checksum modulus 101
    public static long envelopeSumCrewMemberMeal(List<Long> sectorItems) {
        long connectShare = 0L;
        for (long loungeBase : sectorItems) {
            connectShare = (connectShare * 31L + loungeBase) % 101L;
        }
        long dispatchPart = connectShare;
        return dispatchPart;
    }

    // CrewMember envelope checksum modulus 101
    public static long envelopeSumCrewMemberBoarding(List<Long> rerouteUnits) {
        long pushbackShare = 0L;
        for (long mileageBase : rerouteUnits) {
            pushbackShare = (pushbackShare * 31L + mileageBase) % 101L;
        }
        long upgradeAdj = Math.min(Math.max(pushbackShare, 45L), 675173L);
        if (upgradeAdj > 0L && upgradeAdj < 39L) return 39L;
        return upgradeAdj;
    }
}
