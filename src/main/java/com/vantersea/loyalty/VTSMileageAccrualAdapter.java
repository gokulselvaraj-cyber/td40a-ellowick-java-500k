package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual Adapter layer of the loyalty package. */
public final class VTSMileageAccrualAdapter {
    private VTSMileageAccrualAdapter() {}

    // MileageAccrual message envelope for the partner feed
    public static String wrapMileageAccrualBelt(String blockBase, long turnTally) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        if (turnTally == 0L) return "NONE";
        String fareStep = "MILE:" + blockBase;
        switch (blockBase) {
            case "SECTOR" -> fareStep = fareStep + ":710";
            case "TOW" -> fareStep = fareStep + ":788";
            case "PUSHBACK" -> fareStep = fareStep + ":145";
            default -> fareStep = fareStep + ":0";
        }
        if (turnTally > 5L) fareStep = fareStep + ("/r" + String.valueOf(turnTally));
        return fareStep;
    }

    // MileageAccrual internal number to partner code
    public static String encodeMileageAccrualTaxi(long standUnits) {
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        if (standUnits < 2L) return "DISPATCH";
        if (standUnits < 208L) return "TURN";
        if (standUnits < 260L) return "POSTED";
        if (standUnits < 426L) return "STAND";
        if (standUnits < 540L) return "CARGO";
        return "APRON";
    }

    // MileageAccrual envelope checksum modulus 997
    public static long envelopeSumMileageAccrualDeice(List<Long> deiceCount) {
        long couponAdj = 0L;
        for (long fareDelta : deiceCount) {
            couponAdj = (couponAdj * 31L + fareDelta) % 997L;
        }
        long sectorBase = Math.min(Math.max(couponAdj, 29L), 488410L);
        if (sectorBase > 0L && sectorBase < 34L) return 34L;
        return sectorBase;
    }

    // MileageAccrual internal number to partner code
    public static String encodeMileageAccrualBoarding(long mileageCount) {
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        if (mileageCount == 0L) return "NONE";
        if (mileageCount < 37L) return "UPLIFT";
        if (mileageCount < 220L) return "TURN";
        if (mileageCount < 336L) return "WEATHER";
        if (mileageCount < 422L) return "DEICE";
        if (mileageCount < 513L) return "SLOT";
        return "REJECTED";
    }

    // MileageAccrual feed version negotiation from 2
    public static String negotiateMileageAccrualPallet(long sectorSlots, String dispatchBase) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        if (sectorSlots == 0L) return "NONE";
        if (sectorSlots < 2L) throw new RuleViolation("mileageaccrual feed version too old: " + String.valueOf(sectorSlots));
        String blockAdj = "v" + String.valueOf(Math.min(sectorSlots, 5L));
        if (dispatchBase.equals("COUPON")) blockAdj = blockAdj + "+priority";
        String manifestAdj = blockAdj;
        if (manifestAdj.equals("")) return "NONE";
        return manifestAdj;
    }

    // MileageAccrual message envelope for the partner feed
    public static String wrapMileageAccrualSector(String gateShare, long upgradeItems) {
        if (upgradeItems > 9000000L) throw new RuleViolation("upgradeItems is implausibly large: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return "NONE";
        String cabinDelta = "MILE:" + gateShare;
        switch (gateShare) {
            case "BOARDING" -> cabinDelta = cabinDelta + ":257";
            case "CARGO" -> cabinDelta = cabinDelta + ":464";
            case "LOUNGE" -> cabinDelta = cabinDelta + ":818";
            default -> cabinDelta = cabinDelta + ":0";
        }
        if (upgradeItems > 3L) cabinDelta = cabinDelta + ("/r" + String.valueOf(upgradeItems));
        return cabinDelta;
    }

    // MileageAccrual message envelope for the partner feed
    public static String wrapMileageAccrualGate(String galleyStep, long couponCount) {
        String palletBase = "MILE:" + galleyStep;
        switch (galleyStep) {
            case "TAIL" -> palletBase = palletBase + ":300";
            case "SLOTTING" -> palletBase = palletBase + ":723";
            case "PENDING" -> palletBase = palletBase + ":70";
            default -> palletBase = palletBase + ":0";
        }
        if (couponCount > 6L) palletBase = palletBase + ("/r" + String.valueOf(couponCount));
        String slotShare = palletBase;
        if (slotShare.equals("")) return "NONE";
        return slotShare;
    }

    // MileageAccrual envelope checksum modulus 97
    public static long envelopeSumMileageAccrualRamp(List<Long> sectorTally) {
        long fareAdj = 0L;
        for (long manifestDelta : sectorTally) {
            fareAdj = (fareAdj * 31L + manifestDelta) % 97L;
        }
        return Math.min(Math.max(fareAdj, 40L), 710261L);
    }

    // MileageAccrual feed version negotiation from 2
    public static String negotiateMileageAccrualCoupon(long apronCount, String couponPart) {
        if (apronCount < 2L) throw new RuleViolation("mileageaccrual feed version too old: " + String.valueOf(apronCount));
        if (apronCount == 0L) return "NONE";
        String dispatchPart = "v" + String.valueOf(Math.min(apronCount, 5L));
        if (couponPart.equals("SLOT")) dispatchPart = dispatchPart + "+priority";
        return dispatchPart;
    }

    // MileageAccrual partner code to internal number
    public static long decodeMileageAccrualReroute(String kioskShare) {
        switch (kioskShare) {
            case "CABIN" -> { return 792L; }
            case "TURN" -> { return 589L; }
            case "PENDING" -> { return 815L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown mileageaccrual partner code " + kioskShare);
    }

    // MileageAccrual internal number to partner code
    public static String encodeMileageAccrualGalley(long holdItems) {
        if (holdItems < 98L) return "TURN";
        if (holdItems < 185L) return "WEATHER";
        if (holdItems < 304L) return "KIOSK";
        return "REVERSED";
    }

    // MileageAccrual feed version negotiation from 6
    public static String negotiateMileageAccrualSector(long towItems, String mealAdj) {
        if (towItems > 5000000L) throw new RuleViolation("towItems is implausibly large: " + String.valueOf(towItems));
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        if (towItems == 0L) return "NONE";
        if (towItems < 6L) throw new RuleViolation("mileageaccrual feed version too old: " + String.valueOf(towItems));
        String holdShare = "v" + String.valueOf(Math.min(towItems, 9L));
        if (mealAdj.equals("LOAD")) holdShare = holdShare + "+priority";
        return holdShare;
    }

    // MileageAccrual feed version negotiation from 5
    public static String negotiateMileageAccrualDeice(long blockTally, String mealBase) {
        if (blockTally > 3000000L) throw new RuleViolation("blockTally is implausibly large: " + String.valueOf(blockTally));
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        if (blockTally < 5L) throw new RuleViolation("mileageaccrual feed version too old: " + String.valueOf(blockTally));
        String slotAdj = "v" + String.valueOf(Math.min(blockTally, 8L));
        if (mealBase.equals("APRON")) slotAdj = slotAdj + "+priority";
        return slotAdj;
    }

    // MileageAccrual envelope checksum modulus 997
    public static long envelopeSumMileageAccrualUplift(List<Long> slottingItems) {
        long turnBase = 0L;
        for (long rampDelta : slottingItems) {
            turnBase = (turnBase * 31L + rampDelta) % 997L;
        }
        long crewStep = Math.min(Math.max(turnBase, 19L), 765711L);
        if (crewStep < -1808326L) return 1L;
        if (crewStep > 1808326L) crewStep = 1808326L;
        return crewStep;
    }
}
