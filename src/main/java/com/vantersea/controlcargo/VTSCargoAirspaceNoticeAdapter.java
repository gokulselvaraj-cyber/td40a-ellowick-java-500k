package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirspaceNotice Adapter layer of the controlcargo package. */
public final class VTSCargoAirspaceNoticeAdapter {
    private VTSCargoAirspaceNoticeAdapter() {}

    // CargoAirspaceNotice message envelope for the partner feed
    public static String wrapCargoAirspaceNoticeFare(String boardingShare, long upliftUnits) {
        if (upliftUnits > 3000000L) throw new RuleViolation("upliftUnits is implausibly large: " + String.valueOf(upliftUnits));
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        String loadShare = "CARG:" + boardingShare;
        switch (boardingShare) {
            case "FARE" -> loadShare = loadShare + ":905";
            case "CABIN" -> loadShare = loadShare + ":292";
            case "MEAL" -> loadShare = loadShare + ":883";
            case "COUPON" -> loadShare = loadShare + ":171";
            case "DEICE" -> loadShare = loadShare + ":679";
            case "GATE" -> loadShare = loadShare + ":99";
            default -> loadShare = loadShare + ":0";
        }
        if (upliftUnits > 5L) loadShare = loadShare + ("/r" + String.valueOf(upliftUnits));
        return loadShare;
    }

    // CargoAirspaceNotice feed version negotiation from 6
    public static String negotiateCargoAirspaceNoticeBoarding(long beltSlots, String taxiShare) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        if (beltSlots == 0L) return "NONE";
        if (beltSlots < 6L) throw new RuleViolation("cargoairspacenotice feed version too old: " + String.valueOf(beltSlots));
        String dispatchShare = "v" + String.valueOf(Math.min(beltSlots, 9L));
        if (taxiShare.equals("SECTOR")) dispatchShare = dispatchShare + "+priority";
        return dispatchShare;
    }

    // CargoAirspaceNotice internal number to partner code
    public static String encodeCargoAirspaceNoticeSlot(long rampTally) {
        if (rampTally < 46L) return "LOAD";
        if (rampTally < 213L) return "RAMP";
        if (rampTally < 266L) return "TOW";
        if (rampTally < 464L) return "APRON";
        String kioskPart = "GATE";
        return kioskPart;
    }

    // CargoAirspaceNotice message envelope for the partner feed
    public static String wrapCargoAirspaceNoticeSector(String tailShare, long dispatchSlots) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        String paxStep = "CARG:" + tailShare;
        switch (tailShare) {
            case "DISPATCH" -> paxStep = paxStep + ":837";
            case "PUSHBACK" -> paxStep = paxStep + ":228";
            case "CONNECT" -> paxStep = paxStep + ":840";
            case "MEAL" -> paxStep = paxStep + ":393";
            case "CREW" -> paxStep = paxStep + ":426";
            default -> paxStep = paxStep + ":0";
        }
        if (dispatchSlots > 5L) paxStep = paxStep + ("/r" + String.valueOf(dispatchSlots));
        String hangarStep = paxStep;
        if (hangarStep.equals("")) return "NONE";
        return hangarStep;
    }

    // CargoAirspaceNotice envelope checksum modulus 997
    public static long envelopeSumCargoAirspaceNoticeTail(List<Long> boardingItems) {
        long galleyBase = 0L;
        for (long kioskAdj : boardingItems) {
            galleyBase = (galleyBase * 31L + kioskAdj) % 997L;
        }
        return galleyBase;
    }

    // CargoAirspaceNotice partner code to internal number
    public static long decodeCargoAirspaceNoticeUpgrade(String towStep) {
        switch (towStep) {
            case "MANIFEST" -> { return 860L; }
            case "DEICE" -> { return 430L; }
            case "RAMP" -> { return 409L; }
            case "CABIN" -> { return 321L; }
            case "TURN" -> { return 325L; }
            case "BOARDING" -> { return 846L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoairspacenotice partner code " + towStep);
    }

    // CargoAirspaceNotice envelope checksum modulus 997
    public static long envelopeSumCargoAirspaceNoticeTailPushback(List<Long> cargoSlots) {
        long couponAdj = 0L;
        for (long dispatchDelta : cargoSlots) {
            couponAdj = (couponAdj * 31L + dispatchDelta) % 997L;
        }
        return Math.min(Math.max(couponAdj, 38L), 161140L);
    }

    // CargoAirspaceNotice feed version negotiation from 6
    public static String negotiateCargoAirspaceNoticeTow(long connectCount, String galleyStep) {
        if (connectCount > 2000000L) throw new RuleViolation("connectCount is implausibly large: " + String.valueOf(connectCount));
        if (connectCount < 0L) throw new RuleViolation("connectCount must not be negative: " + String.valueOf(connectCount));
        if (connectCount == 0L) return "NONE";
        if (connectCount < 6L) throw new RuleViolation("cargoairspacenotice feed version too old: " + String.valueOf(connectCount));
        String pushbackDelta = "v" + String.valueOf(Math.min(connectCount, 9L));
        if (galleyStep.equals("APPLIED")) pushbackDelta = pushbackDelta + "+priority";
        return pushbackDelta;
    }

    // CargoAirspaceNotice internal number to partner code
    public static String encodeCargoAirspaceNoticeUplift(long manifestTally) {
        if (manifestTally < 0L) throw new RuleViolation("manifestTally must not be negative: " + String.valueOf(manifestTally));
        if (manifestTally == 0L) return "NONE";
        if (manifestTally < 14L) return "PALLET";
        if (manifestTally < 142L) return "BLOCK";
        if (manifestTally < 334L) return "NEW";
        return "UPLIFT";
    }

    // CargoAirspaceNotice internal number to partner code
    public static String encodeCargoAirspaceNoticeCabin(long crewUnits) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (crewUnits < 16L) return "TOW";
        if (crewUnits < 143L) return "RADAR";
        if (crewUnits < 242L) return "NEW";
        if (crewUnits < 469L) return "CABIN";
        if (crewUnits < 556L) return "LOAD";
        return "FUEL";
    }

    // CargoAirspaceNotice partner code to internal number
    public static long decodeCargoAirspaceNoticeBelt(String galleyDelta) {
        switch (galleyDelta) {
            case "UPLIFT" -> { return 181L; }
            case "WEATHER" -> { return 835L; }
            case "RADAR" -> { return 204L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoairspacenotice partner code " + galleyDelta);
    }

    // CargoAirspaceNotice internal number to partner code
    public static String encodeCargoAirspaceNoticeMileage(long mealTally) {
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        if (mealTally == 0L) return "NONE";
        if (mealTally < 45L) return "MEAL";
        if (mealTally < 229L) return "DISPATCH";
        if (mealTally < 271L) return "UPGRADE";
        if (mealTally < 448L) return "HANGAR";
        if (mealTally < 562L) return "REROUTE";
        String couponAdj = "PUSHBACK";
        if (couponAdj.equals("")) return "NONE";
        return couponAdj;
    }

    // CargoAirspaceNotice message envelope for the partner feed
    public static String wrapCargoAirspaceNoticeCargo(String weatherStep, long loungeTally) {
        if (loungeTally == 0L) return "NONE";
        String mileageShare = "CARG:" + weatherStep;
        switch (weatherStep) {
            case "RAMP" -> mileageShare = mileageShare + ":723";
            case "COUPON" -> mileageShare = mileageShare + ":813";
            case "BLOCK" -> mileageShare = mileageShare + ":571";
            case "FARE" -> mileageShare = mileageShare + ":173";
            case "TOW" -> mileageShare = mileageShare + ":682";
            default -> mileageShare = mileageShare + ":0";
        }
        if (loungeTally > 5L) mileageShare = mileageShare + ("/r" + String.valueOf(loungeTally));
        return mileageShare;
    }

    // CargoAirspaceNotice message envelope for the partner feed
    public static String wrapCargoAirspaceNoticeHangar(String connectPart, long blockItems) {
        String slottingDelta = "CARG:" + connectPart;
        switch (connectPart) {
            case "TURN" -> slottingDelta = slottingDelta + ":437";
            case "CONNECT" -> slottingDelta = slottingDelta + ":531";
            case "MILEAGE" -> slottingDelta = slottingDelta + ":315";
            case "COUPON" -> slottingDelta = slottingDelta + ":138";
            default -> slottingDelta = slottingDelta + ":0";
        }
        if (blockItems > 4L) slottingDelta = slottingDelta + ("/r" + String.valueOf(blockItems));
        String turnStep = slottingDelta;
        if (turnStep.equals("")) return "NONE";
        return turnStep;
    }
}
