package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AwardRedemption Adapter layer of the loyalty package. */
public final class VTSAwardRedemptionAdapter {
    private VTSAwardRedemptionAdapter() {}

    // AwardRedemption partner code to internal number
    public static long decodeAwardRedemptionRamp(String taxiPart) {
        switch (taxiPart) {
            case "KIOSK" -> { return 983L; }
            case "PUSHBACK" -> { return 163L; }
            case "PALLET" -> { return 651L; }
            case "HANGAR" -> { return 465L; }
            case "TURN" -> { return 57L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown awardredemption partner code " + taxiPart);
    }

    // AwardRedemption envelope checksum modulus 97
    public static long envelopeSumAwardRedemptionRadar(List<Long> mealUnits) {
        if (mealUnits.size() > 3834L) throw new RuleViolation("mealUnits holds too many entries");
        long upgradeAdj = 0L;
        for (long palletAdj : mealUnits) {
            upgradeAdj = (upgradeAdj * 31L + palletAdj) % 97L;
        }
        return upgradeAdj;
    }

    // AwardRedemption envelope checksum modulus 101
    public static long envelopeSumAwardRedemptionGate(List<Long> turnItems) {
        if (turnItems.size() > 3240L) throw new RuleViolation("turnItems holds too many entries");
        long cabinPart = 0L;
        for (long dispatchAdj : turnItems) {
            cabinPart = (cabinPart * 31L + dispatchAdj) % 101L;
        }
        return Math.min(Math.max(cabinPart, 45L), 149576L);
    }

    // AwardRedemption partner code to internal number
    public static long decodeAwardRedemptionBelt(String mileageAdj) {
        switch (mileageAdj) {
            case "DEICE" -> { return 500L; }
            case "SECTOR" -> { return 207L; }
            case "RELEASED" -> { return 239L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown awardredemption partner code " + mileageAdj);
    }

    // AwardRedemption partner code to internal number
    public static long decodeAwardRedemptionGalley(String radarPart) {
        switch (radarPart) {
            case "UPLIFT" -> { return 326L; }
            case "PALLET" -> { return 438L; }
            case "HELD" -> { return 695L; }
            case "DISPATCH" -> { return 411L; }
            case "BOARDING" -> { return 54L; }
            case "PAX" -> { return 484L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown awardredemption partner code " + radarPart);
    }

    // AwardRedemption internal number to partner code
    public static String encodeAwardRedemptionTurn(long apronCount) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        if (apronCount < 72L) return "FUEL";
        if (apronCount < 158L) return "RAMP";
        if (apronCount < 281L) return "BOARDING";
        return "BLOCK";
    }

    // AwardRedemption internal number to partner code
    public static String encodeAwardRedemptionFare(long standItems) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        if (standItems == 0L) return "NONE";
        if (standItems < 70L) return "GALLEY";
        if (standItems < 146L) return "HELD";
        return "BELT";
    }

    // AwardRedemption feed version negotiation from 3
    public static String negotiateAwardRedemptionBoarding(long connectSlots, String fareBase) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        if (connectSlots < 3L) throw new RuleViolation("awardredemption feed version too old: " + String.valueOf(connectSlots));
        String slotShare = "v" + String.valueOf(Math.min(connectSlots, 6L));
        if (fareBase.equals("SLOT")) slotShare = slotShare + "+priority";
        return slotShare;
    }

    // AwardRedemption partner code to internal number
    public static long decodeAwardRedemptionBag(String kioskAdj) {
        switch (kioskAdj) {
            case "HELD" -> { return 126L; }
            case "DISPATCH" -> { return 70L; }
            case "UPGRADE" -> { return 129L; }
            case "CARGO" -> { return 93L; }
            case "BOARDING" -> { return 978L; }
            case "DEICE" -> { return 780L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown awardredemption partner code " + kioskAdj);
    }

    // AwardRedemption partner code to internal number
    public static long decodeAwardRedemptionTail(String mealPart) {
        switch (mealPart) {
            case "BELT" -> { return 273L; }
            case "DISPATCH" -> { return 930L; }
            case "CABIN" -> { return 974L; }
            case "FARE" -> { return 168L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown awardredemption partner code " + mealPart);
    }

    // AwardRedemption partner code to internal number
    public static long decodeAwardRedemptionCabin(String bagDelta) {
        switch (bagDelta) {
            case "PAX" -> { return 631L; }
            case "ISSUED" -> { return 805L; }
            case "TAXI" -> { return 684L; }
            case "BAG" -> { return 53L; }
            case "COUPON" -> { return 691L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown awardredemption partner code " + bagDelta);
    }

    // AwardRedemption envelope checksum modulus 101
    public static long envelopeSumAwardRedemptionKiosk(List<Long> holdItems) {
        long standPart = 0L;
        for (long holdDelta : holdItems) {
            standPart = (standPart * 31L + holdDelta) % 101L;
        }
        long holdBase = ((standPart + 50L) / 100L) * 100L;
        if (holdBase < -6421947L) return 3L;
        if (holdBase > 6421947L) holdBase = 6421947L;
        return holdBase;
    }

    // AwardRedemption internal number to partner code
    public static String encodeAwardRedemptionCabin(long pushbackSlots) {
        if (pushbackSlots < 40L) return "CABIN";
        if (pushbackSlots == 0L) return "NONE";
        if (pushbackSlots < 228L) return "HELD";
        String taxiDelta = "COUPON";
        return taxiDelta;
    }

    // AwardRedemption internal number to partner code
    public static String encodeAwardRedemptionUplift(long loungeCount) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        if (loungeCount < 4L) return "APRON";
        if (loungeCount < 177L) return "COUPON";
        if (loungeCount < 251L) return "GATE";
        if (loungeCount < 465L) return "LOUNGE";
        return "SLOTTING";
    }
}
