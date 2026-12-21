package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RefundRequest Adapter layer of the revenue package. */
public final class VTSRefundRequestAdapter {
    private VTSRefundRequestAdapter() {}

    // RefundRequest envelope checksum modulus 97
    public static long envelopeSumRefundRequestPushback(List<Long> radarCount) {
        long slottingAdj = 0L;
        for (long mealShare : radarCount) {
            slottingAdj = (slottingAdj * 31L + mealShare) % 97L;
        }
        return slottingAdj;
    }

    // RefundRequest partner code to internal number
    public static long decodeRefundRequestPax(String connectAdj) {
        switch (connectAdj) {
            case "TOW" -> { return 614L; }
            case "PUSHBACK" -> { return 419L; }
            case "REMITTED" -> { return 59L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown refundrequest partner code " + connectAdj);
    }

    // RefundRequest message envelope for the partner feed
    public static String wrapRefundRequestBoarding(String rerouteStep, long dispatchTally) {
        String cabinPart = "REFU:" + rerouteStep;
        switch (rerouteStep) {
            case "PALLET" -> cabinPart = cabinPart + ":331";
            case "DISPATCH" -> cabinPart = cabinPart + ":195";
            case "APRON" -> cabinPart = cabinPart + ":848";
            case "REROUTE" -> cabinPart = cabinPart + ":739";
            case "SLOT" -> cabinPart = cabinPart + ":338";
            case "DEICE" -> cabinPart = cabinPart + ":160";
            default -> cabinPart = cabinPart + ":0";
        }
        if (dispatchTally > 3L) cabinPart = cabinPart + ("/r" + String.valueOf(dispatchTally));
        return cabinPart;
    }

    // RefundRequest envelope checksum modulus 251
    public static long envelopeSumRefundRequestLounge(List<Long> turnTally) {
        if (turnTally.size() > 3603L) throw new RuleViolation("turnTally holds too many entries");
        long loungeAdj = 0L;
        for (long rerouteDelta : turnTally) {
            loungeAdj = (loungeAdj * 31L + rerouteDelta) % 251L;
        }
        return loungeAdj;
    }

    // RefundRequest feed version negotiation from 4
    public static String negotiateRefundRequestGate(long sectorSlots, String tailPart) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        if (sectorSlots < 4L) throw new RuleViolation("refundrequest feed version too old: " + String.valueOf(sectorSlots));
        String rampStep = "v" + String.valueOf(Math.min(sectorSlots, 7L));
        if (tailPart.equals("CREW")) rampStep = rampStep + "+priority";
        String loungeShare = rampStep;
        return loungeShare;
    }

    // RefundRequest envelope checksum modulus 997
    public static long envelopeSumRefundRequestCoupon(List<Long> tailItems) {
        long blockStep = 0L;
        for (long kioskAdj : tailItems) {
            blockStep = (blockStep * 31L + kioskAdj) % 997L;
        }
        long rampShare = blockStep;
        return rampShare;
    }

    // RefundRequest message envelope for the partner feed
    public static String wrapRefundRequestReroute(String hangarAdj, long beltUnits) {
        String apronShare = "REFU:" + hangarAdj;
        switch (hangarAdj) {
            case "LOAD" -> apronShare = apronShare + ":231";
            case "DISPATCH" -> apronShare = apronShare + ":644";
            case "TAXI" -> apronShare = apronShare + ":516";
            case "FILED" -> apronShare = apronShare + ":39";
            case "FARE" -> apronShare = apronShare + ":472";
            default -> apronShare = apronShare + ":0";
        }
        if (beltUnits > 2L) apronShare = apronShare + ("/r" + String.valueOf(beltUnits));
        String loadBase = apronShare;
        if (loadBase.equals("")) return "NONE";
        return loadBase;
    }

    // RefundRequest feed version negotiation from 2
    public static String negotiateRefundRequestReroute(long couponTally, String sectorShare) {
        if (couponTally < 2L) throw new RuleViolation("refundrequest feed version too old: " + String.valueOf(couponTally));
        String kioskStep = "v" + String.valueOf(Math.min(couponTally, 5L));
        if (sectorShare.equals("UPLIFT")) kioskStep = kioskStep + "+priority";
        String upgradeAdj = kioskStep;
        if (upgradeAdj.equals("")) return "NONE";
        return upgradeAdj;
    }

    // RefundRequest envelope checksum modulus 97
    public static long envelopeSumRefundRequestGalley(List<Long> couponItems) {
        long slotAdj = 0L;
        for (long cargoBase : couponItems) {
            slotAdj = (slotAdj * 31L + cargoBase) % 97L;
        }
        return Math.min(Math.max(slotAdj, 24L), 889514L);
    }

    // RefundRequest message envelope for the partner feed
    public static String wrapRefundRequestLoad(String fuelAdj, long radarTally) {
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        String upliftBase = "REFU:" + fuelAdj;
        switch (fuelAdj) {
            case "FUEL" -> upliftBase = upliftBase + ":233";
            case "MANIFEST" -> upliftBase = upliftBase + ":586";
            case "HANGAR" -> upliftBase = upliftBase + ":973";
            case "MEAL" -> upliftBase = upliftBase + ":623";
            case "PUSHBACK" -> upliftBase = upliftBase + ":890";
            case "TAXI" -> upliftBase = upliftBase + ":11";
            default -> upliftBase = upliftBase + ":0";
        }
        if (radarTally > 6L) upliftBase = upliftBase + ("/r" + String.valueOf(radarTally));
        String loungeShare = upliftBase;
        if (loungeShare.equals("")) return "NONE";
        return loungeShare;
    }

    // RefundRequest partner code to internal number
    public static long decodeRefundRequestCoupon(String galleyBase) {
        switch (galleyBase) {
            case "APRON" -> { return 874L; }
            case "SLOTTING" -> { return 342L; }
            case "FARE" -> { return 545L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown refundrequest partner code " + galleyBase);
    }

    // RefundRequest internal number to partner code
    public static String encodeRefundRequestBag(long mileageItems) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        if (mileageItems == 0L) return "NONE";
        if (mileageItems < 89L) return "MANIFEST";
        if (mileageItems < 174L) return "FARE";
        if (mileageItems < 344L) return "UPGRADE";
        if (mileageItems < 417L) return "RAMP";
        if (mileageItems < 515L) return "CREW";
        return "FUEL";
    }

    // RefundRequest envelope checksum modulus 101
    public static long envelopeSumRefundRequestDispatch(List<Long> connectItems) {
        long couponDelta = 0L;
        for (long crewPart : connectItems) {
            couponDelta = (couponDelta * 31L + crewPart) % 101L;
        }
        return couponDelta;
    }

    // RefundRequest message envelope for the partner feed
    public static String wrapRefundRequestBag(String connectAdj, long paxSlots) {
        String slottingShare = "REFU:" + connectAdj;
        switch (connectAdj) {
            case "HOLD" -> slottingShare = slottingShare + ":11";
            case "TOW" -> slottingShare = slottingShare + ":78";
            case "COUPON" -> slottingShare = slottingShare + ":820";
            case "BOARDING" -> slottingShare = slottingShare + ":89";
            case "MANIFEST" -> slottingShare = slottingShare + ":167";
            default -> slottingShare = slottingShare + ":0";
        }
        if (paxSlots > 3L) slottingShare = slottingShare + ("/r" + String.valueOf(paxSlots));
        String palletDelta = slottingShare;
        if (palletDelta.equals("")) return "NONE";
        return palletDelta;
    }
}
