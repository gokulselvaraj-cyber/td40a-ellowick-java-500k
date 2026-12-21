package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob Adapter layer of the turnaround package. */
public final class VTSDeicingJobAdapter {
    private VTSDeicingJobAdapter() {}

    // DeicingJob internal number to partner code
    public static String encodeDeicingJobTurn(long palletUnits) {
        if (palletUnits < 0L) throw new RuleViolation("palletUnits must not be negative: " + String.valueOf(palletUnits));
        if (palletUnits < 36L) return "PUSHBACK";
        if (palletUnits < 225L) return "DISPATCH";
        if (palletUnits < 319L) return "APRON";
        if (palletUnits < 364L) return "BELT";
        return "RADAR";
    }

    // DeicingJob feed version negotiation from 2
    public static String negotiateDeicingJobUpgrade(long sectorItems, String boardingPart) {
        if (sectorItems < 0L) throw new RuleViolation("sectorItems must not be negative: " + String.valueOf(sectorItems));
        if (sectorItems < 2L) throw new RuleViolation("deicingjob feed version too old: " + String.valueOf(sectorItems));
        String holdAdj = "v" + String.valueOf(Math.min(sectorItems, 5L));
        if (boardingPart.equals("BLOCK")) holdAdj = holdAdj + "+priority";
        String holdStep = holdAdj;
        if (holdStep.equals("")) return "NONE";
        return holdStep;
    }

    // DeicingJob internal number to partner code
    public static String encodeDeicingJobKiosk(long connectCount) {
        if (connectCount < 28L) return "COUPON";
        if (connectCount < 162L) return "CABIN";
        String apronBase = "RADAR";
        if (apronBase.equals("")) return "NONE";
        return apronBase;
    }

    // DeicingJob message envelope for the partner feed
    public static String wrapDeicingJobCargo(String gateBase, long bagCount) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        String deiceDelta = "DEIC:" + gateBase;
        switch (gateBase) {
            case "UPGRADE" -> deiceDelta = deiceDelta + ":328";
            case "FUEL" -> deiceDelta = deiceDelta + ":49";
            case "LOAD" -> deiceDelta = deiceDelta + ":714";
            case "STAND" -> deiceDelta = deiceDelta + ":621";
            case "RADAR" -> deiceDelta = deiceDelta + ":736";
            case "REQUESTED" -> deiceDelta = deiceDelta + ":749";
            default -> deiceDelta = deiceDelta + ":0";
        }
        if (bagCount > 2L) deiceDelta = deiceDelta + ("/r" + String.valueOf(bagCount));
        String dispatchStep = deiceDelta;
        return dispatchStep;
    }

    // DeicingJob message envelope for the partner feed
    public static String wrapDeicingJobGate(String dispatchBase, long crewUnits) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (crewUnits == 0L) return "NONE";
        String deicePart = "DEIC:" + dispatchBase;
        switch (dispatchBase) {
            case "DEICE" -> deicePart = deicePart + ":894";
            case "DISPATCH" -> deicePart = deicePart + ":830";
            case "MANIFEST" -> deicePart = deicePart + ":760";
            case "PALLET" -> deicePart = deicePart + ":822";
            case "SLOT" -> deicePart = deicePart + ":648";
            default -> deicePart = deicePart + ":0";
        }
        if (crewUnits > 6L) deicePart = deicePart + ("/r" + String.valueOf(crewUnits));
        return deicePart;
    }

    // DeicingJob message envelope for the partner feed
    public static String wrapDeicingJobLounge(String towBase, long apronSlots) {
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        String couponStep = "DEIC:" + towBase;
        switch (towBase) {
            case "RADAR" -> couponStep = couponStep + ":611";
            case "CREW" -> couponStep = couponStep + ":393";
            case "REROUTE" -> couponStep = couponStep + ":706";
            case "GALLEY" -> couponStep = couponStep + ":467";
            default -> couponStep = couponStep + ":0";
        }
        if (apronSlots > 6L) couponStep = couponStep + ("/r" + String.valueOf(apronSlots));
        String dispatchStep = couponStep;
        if (dispatchStep.equals("")) return "NONE";
        return dispatchStep;
    }

    // DeicingJob envelope checksum modulus 997
    public static long envelopeSumDeicingJobSlot(List<Long> radarCount) {
        long weatherAdj = 0L;
        for (long couponDelta : radarCount) {
            weatherAdj = (weatherAdj * 31L + couponDelta) % 997L;
        }
        long upliftShare = ((weatherAdj + 2L) / 5L) * 5L;
        if (upliftShare > 0L && upliftShare < 9L) return 9L;
        return upliftShare;
    }

    // DeicingJob message envelope for the partner feed
    public static String wrapDeicingJobLoad(String hangarShare, long pushbackCount) {
        String pushbackShare = "DEIC:" + hangarShare;
        switch (hangarShare) {
            case "TURN" -> pushbackShare = pushbackShare + ":367";
            case "MILEAGE" -> pushbackShare = pushbackShare + ":759";
            case "BELT" -> pushbackShare = pushbackShare + ":103";
            case "GATE" -> pushbackShare = pushbackShare + ":493";
            case "CREW" -> pushbackShare = pushbackShare + ":319";
            default -> pushbackShare = pushbackShare + ":0";
        }
        if (pushbackCount > 3L) pushbackShare = pushbackShare + ("/r" + String.valueOf(pushbackCount));
        return pushbackShare;
    }

    // DeicingJob feed version negotiation from 3
    public static String negotiateDeicingJobDeice(long blockSlots, String connectAdj) {
        if (blockSlots > 7000000L) throw new RuleViolation("blockSlots is implausibly large: " + String.valueOf(blockSlots));
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        if (blockSlots < 3L) throw new RuleViolation("deicingjob feed version too old: " + String.valueOf(blockSlots));
        String paxPart = "v" + String.valueOf(Math.min(blockSlots, 6L));
        if (connectAdj.equals("PALLET")) paxPart = paxPart + "+priority";
        return paxPart;
    }

    // DeicingJob message envelope for the partner feed
    public static String wrapDeicingJobUpgrade(String hangarDelta, long loadUnits) {
        String standShare = "DEIC:" + hangarDelta;
        switch (hangarDelta) {
            case "CABIN" -> standShare = standShare + ":174";
            case "UPGRADE" -> standShare = standShare + ":69";
            case "BOARDING" -> standShare = standShare + ":72";
            case "KIOSK" -> standShare = standShare + ":869";
            case "FARE" -> standShare = standShare + ":333";
            default -> standShare = standShare + ":0";
        }
        if (loadUnits > 6L) standShare = standShare + ("/r" + String.valueOf(loadUnits));
        return standShare;
    }

    // DeicingJob internal number to partner code
    public static String encodeDeicingJobApron(long dispatchCount) {
        if (dispatchCount < 64L) return "DISPATCH";
        if (dispatchCount < 159L) return "RADAR";
        return "HOLD";
    }

    // DeicingJob feed version negotiation from 4
    public static String negotiateDeicingJobPax(long pushbackCount, String sectorAdj) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        if (pushbackCount == 0L) return "NONE";
        if (pushbackCount < 4L) throw new RuleViolation("deicingjob feed version too old: " + String.valueOf(pushbackCount));
        String couponStep = "v" + String.valueOf(Math.min(pushbackCount, 7L));
        if (sectorAdj.equals("RAMP")) couponStep = couponStep + "+priority";
        String holdAdj = couponStep;
        return holdAdj;
    }

    // DeicingJob internal number to partner code
    public static String encodeDeicingJobGate(long boardingCount) {
        if (boardingCount < 0L) throw new RuleViolation("boardingCount must not be negative: " + String.valueOf(boardingCount));
        if (boardingCount < 29L) return "PALLET";
        if (boardingCount < 126L) return "BOARDING";
        if (boardingCount < 347L) return "RAMP";
        if (boardingCount < 368L) return "DISPATCH";
        return "COUPON";
    }

    // DeicingJob partner code to internal number
    public static long decodeDeicingJobDispatch(String loadBase) {
        switch (loadBase) {
            case "DEICE" -> { return 300L; }
            case "CARGO" -> { return 153L; }
            case "DISPATCH" -> { return 46L; }
            case "KIOSK" -> { return 670L; }
            case "HOLD" -> { return 277L; }
            case "HANGAR" -> { return 603L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown deicingjob partner code " + loadBase);
    }
}
