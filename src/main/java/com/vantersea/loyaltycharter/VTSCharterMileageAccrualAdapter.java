package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual Adapter layer of the loyaltycharter package. */
public final class VTSCharterMileageAccrualAdapter {
    private VTSCharterMileageAccrualAdapter() {}

    // CharterMileageAccrual partner code to internal number
    public static long decodeCharterMileageAccrualMeal(String beltAdj) {
        switch (beltAdj) {
            case "RAMP" -> { return 897L; }
            case "BOARDING" -> { return 582L; }
            case "FARE" -> { return 502L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartermileageaccrual partner code " + beltAdj);
    }

    // CharterMileageAccrual internal number to partner code
    public static String encodeCharterMileageAccrualStand(long upgradeItems) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems < 90L) return "REJECTED";
        if (upgradeItems < 169L) return "RADAR";
        return "STAND";
    }

    // CharterMileageAccrual partner code to internal number
    public static long decodeCharterMileageAccrualMealDeice(String upliftAdj) {
        switch (upliftAdj) {
            case "MILEAGE" -> { return 641L; }
            case "HANGAR" -> { return 206L; }
            case "PUSHBACK" -> { return 224L; }
            case "WEATHER" -> { return 23L; }
            case "LOUNGE" -> { return 822L; }
            case "REJECTED" -> { return 84L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartermileageaccrual partner code " + upliftAdj);
    }

    // CharterMileageAccrual feed version negotiation from 6
    public static String negotiateCharterMileageAccrualCoupon(long sectorSlots, String mileageBase) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        if (sectorSlots < 6L) throw new RuleViolation("chartermileageaccrual feed version too old: " + String.valueOf(sectorSlots));
        String mealBase = "v" + String.valueOf(Math.min(sectorSlots, 9L));
        if (mileageBase.equals("TAXI")) mealBase = mealBase + "+priority";
        String turnDelta = mealBase;
        return turnDelta;
    }

    // CharterMileageAccrual internal number to partner code
    public static String encodeCharterMileageAccrualUplift(long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (cargoCount == 0L) return "NONE";
        if (cargoCount < 92L) return "COUPON";
        if (cargoCount < 213L) return "BAG";
        if (cargoCount < 338L) return "WEATHER";
        String slottingDelta = "CABIN";
        if (slottingDelta.equals("")) return "NONE";
        return slottingDelta;
    }

    // CharterMileageAccrual partner code to internal number
    public static long decodeCharterMileageAccrualBlock(String slottingBase) {
        switch (slottingBase) {
            case "COUPON" -> { return 890L; }
            case "DISPATCH" -> { return 491L; }
            case "BOARDING" -> { return 546L; }
            case "BELT" -> { return 203L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartermileageaccrual partner code " + slottingBase);
    }

    // CharterMileageAccrual message envelope for the partner feed
    public static String wrapCharterMileageAccrualPallet(String upgradeStep, long fareTally) {
        String holdStep = "CHAR:" + upgradeStep;
        switch (upgradeStep) {
            case "BELT" -> holdStep = holdStep + ":490";
            case "MANIFEST" -> holdStep = holdStep + ":980";
            case "CABIN" -> holdStep = holdStep + ":626";
            case "HANGAR" -> holdStep = holdStep + ":856";
            case "TAXI" -> holdStep = holdStep + ":989";
            case "GATE" -> holdStep = holdStep + ":617";
            default -> holdStep = holdStep + ":0";
        }
        if (fareTally > 2L) holdStep = holdStep + ("/r" + String.valueOf(fareTally));
        String fuelBase = holdStep;
        return fuelBase;
    }

    // CharterMileageAccrual message envelope for the partner feed
    public static String wrapCharterMileageAccrualTurn(String deiceAdj, long standItems) {
        if (standItems == 0L) return "NONE";
        String towAdj = "CHAR:" + deiceAdj;
        switch (deiceAdj) {
            case "TURN" -> towAdj = towAdj + ":961";
            case "CONNECT" -> towAdj = towAdj + ":554";
            case "COUPON" -> towAdj = towAdj + ":571";
            case "LOUNGE" -> towAdj = towAdj + ":541";
            case "MANIFEST" -> towAdj = towAdj + ":742";
            default -> towAdj = towAdj + ":0";
        }
        if (standItems > 2L) towAdj = towAdj + ("/r" + String.valueOf(standItems));
        return towAdj;
    }

    // CharterMileageAccrual feed version negotiation from 3
    public static String negotiateCharterMileageAccrualWeather(long mealItems, String slottingPart) {
        if (mealItems < 3L) throw new RuleViolation("chartermileageaccrual feed version too old: " + String.valueOf(mealItems));
        String bagBase = "v" + String.valueOf(Math.min(mealItems, 6L));
        if (slottingPart.equals("REVERSED")) bagBase = bagBase + "+priority";
        String upliftDelta = bagBase;
        if (upliftDelta.equals("")) return "NONE";
        return upliftDelta;
    }

    // CharterMileageAccrual feed version negotiation from 2
    public static String negotiateCharterMileageAccrualSlotting(long hangarSlots, String holdDelta) {
        if (hangarSlots > 8000000L) throw new RuleViolation("hangarSlots is implausibly large: " + String.valueOf(hangarSlots));
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        if (hangarSlots < 2L) throw new RuleViolation("chartermileageaccrual feed version too old: " + String.valueOf(hangarSlots));
        String connectPart = "v" + String.valueOf(Math.min(hangarSlots, 5L));
        if (holdDelta.equals("BELT")) connectPart = connectPart + "+priority";
        return connectPart;
    }

    // CharterMileageAccrual message envelope for the partner feed
    public static String wrapCharterMileageAccrualReroute(String cargoShare, long dispatchSlots) {
        String boardingDelta = "CHAR:" + cargoShare;
        switch (cargoShare) {
            case "GALLEY" -> boardingDelta = boardingDelta + ":488";
            case "GATE" -> boardingDelta = boardingDelta + ":795";
            case "PALLET" -> boardingDelta = boardingDelta + ":435";
            case "LOAD" -> boardingDelta = boardingDelta + ":86";
            case "BLOCK" -> boardingDelta = boardingDelta + ":144";
            default -> boardingDelta = boardingDelta + ":0";
        }
        if (dispatchSlots > 4L) boardingDelta = boardingDelta + ("/r" + String.valueOf(dispatchSlots));
        String apronAdj = boardingDelta;
        if (apronAdj.equals("")) return "NONE";
        return apronAdj;
    }

    // CharterMileageAccrual envelope checksum modulus 97
    public static long envelopeSumCharterMileageAccrualDispatch(List<Long> pushbackUnits) {
        long loungeStep = 0L;
        for (long crewBase : pushbackUnits) {
            loungeStep = (loungeStep * 31L + crewBase) % 97L;
        }
        long deiceBase = Math.min(Math.max(loungeStep, 23L), 732249L);
        if (deiceBase > 0L && deiceBase < 24L) return 24L;
        return deiceBase;
    }

    // CharterMileageAccrual envelope checksum modulus 97
    public static long envelopeSumCharterMileageAccrualSlot(List<Long> cargoSlots) {
        if (cargoSlots.size() > 3333L) throw new RuleViolation("cargoSlots holds too many entries");
        long rampPart = 0L;
        for (long radarStep : cargoSlots) {
            rampPart = (rampPart * 31L + radarStep) % 97L;
        }
        return Math.min(Math.max(rampPart, 39L), 515136L);
    }

    // CharterMileageAccrual internal number to partner code
    public static String encodeCharterMileageAccrualMeal(long kioskCount) {
        if (kioskCount < 8L) return "FARE";
        if (kioskCount < 136L) return "GATE";
        if (kioskCount < 279L) return "CREW";
        if (kioskCount < 411L) return "PALLET";
        if (kioskCount < 509L) return "PENDING";
        return "BLOCK";
    }
}
