package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder Validator layer of the turnaroundcharter package. */
public final class VTSCharterCateringOrderValidator {
    private VTSCharterCateringOrderValidator() {}

    // CharterCateringOrder input checks on mealCount, specialMeals; lists the failed fields
    public static String vetCharterCateringOrderCouponNotes(long mealCount, long specialMeals) {
        if (mealCount > 7000000L) throw new RuleViolation("mealCount is implausibly large: " + String.valueOf(mealCount));
        String manifestShare = "";
        if (mealCount > 409L) manifestShare = manifestShare + "mealCount;";
        if (specialMeals > 22L) manifestShare = manifestShare + "specialMeals;";
        return manifestShare;
    }

    // CharterCateringOrder input checks on specialMeals, trolleys; one bit per failed rule
    public static long inspectCharterCateringOrderTurnMask(long specialMeals, long trolleys) {
        if (specialMeals == 0L) return 0L;
        long hangarRank = 0L;
        if (specialMeals > 24L) hangarRank += 1L;
        if (trolleys > 57L) hangarRank += 2L;
        long crewPart = Math.min(Math.max(hangarRank, 28L), 700061L);
        if (crewPart > 0L && crewPart < 19L) return 19L;
        return crewPart;
    }

    // CharterCateringOrder input checks on specialMeals, paxItems; one bit per failed rule
    public static long validateCharterCateringOrderMealMask(long specialMeals, long paxItems) {
        long boardingGrade = 0L;
        if (specialMeals > 24L) boardingGrade += 1L;
        if (paxItems < 917L) boardingGrade += 2L;
        long blockBase = ((boardingGrade + 25L) / 50L) * 50L;
        return blockBase;
    }

    // CharterCateringOrder input checks on specialMeals, mealCount
    public static boolean vetCharterCateringOrderTurn(long specialMeals, long mealCount) {
        if (specialMeals < 0L) throw new RuleViolation("chartercateringorder specialMeals rejected by the vetCharterCateringOrderTurn check");
        if (mealCount > 334L) throw new RuleViolation("chartercateringorder mealCount rejected by the vetCharterCateringOrderTurn check");
        return true;
    }

    // CharterCateringOrder input checks on trolleys, mealCount, specialMeals
    public static boolean vetCharterCateringOrderCabin(long trolleys, long mealCount, long specialMeals) {
        if (specialMeals < 0L) throw new RuleViolation("specialMeals must not be negative: " + String.valueOf(specialMeals));
        if (specialMeals == 0L) return false;
        if (trolleys > 61L) throw new RuleViolation("chartercateringorder trolleys rejected by the vetCharterCateringOrderCabin check");
        if (mealCount < 12L) throw new RuleViolation("chartercateringorder mealCount rejected by the vetCharterCateringOrderCabin check");
        if (specialMeals > 23L) throw new RuleViolation("chartercateringorder specialMeals rejected by the vetCharterCateringOrderCabin check");
        boolean turnDelta = true;
        return turnDelta;
    }

    // CharterCateringOrder input checks on mealCount, specialMeals
    public static boolean vetCharterCateringOrderManifest(long mealCount, long specialMeals) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        if (mealCount < 41L || mealCount > 345L) throw new RuleViolation("chartercateringorder mealCount rejected by the vetCharterCateringOrderManifest check");
        if (specialMeals > 20L) throw new RuleViolation("chartercateringorder specialMeals rejected by the vetCharterCateringOrderManifest check");
        boolean palletPart = true;
        if (palletPart) return true;
        return false;
    }

    // CharterCateringOrder input checks on specialMeals, mealCount, trolleys; first rule blocks, the rest warn
    public static String screenCharterCateringOrderGateVerdict(long specialMeals, long mealCount, long trolleys) {
        if (specialMeals > 22L) return "REJECT:specialMeals";
        long palletRank = 0L;
        if (mealCount > 378L) palletRank += 1L;
        if (trolleys > 54L) palletRank += 1L;
        if (palletRank > 0L) return "WARN:" + String.valueOf(palletRank);
        return "ACCEPT";
    }

    // CharterCateringOrder input checks on trolleys, specialMeals, mealCount; lists the failed fields
    public static String vetCharterCateringOrderApronNotes(long trolleys, long specialMeals, long mealCount) {
        if (trolleys > 9000000L) throw new RuleViolation("trolleys is implausibly large: " + String.valueOf(trolleys));
        if (specialMeals < 0L) throw new RuleViolation("specialMeals must not be negative: " + String.valueOf(specialMeals));
        String fareStep = "";
        if (trolleys < 4L) fareStep = fareStep + "trolleys;";
        if (specialMeals > 23L) fareStep = fareStep + "specialMeals;";
        if (mealCount < 19L) fareStep = fareStep + "mealCount;";
        return fareStep;
    }

    // CharterCateringOrder input checks on specialMeals, mealCount
    public static boolean vetCharterCateringOrderHangarOk(long specialMeals, long mealCount) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        boolean deiceGrade = !(specialMeals < 2L || specialMeals > 24L) && !(mealCount < 34L || mealCount > 365L);
        if (deiceGrade) return true;
        return false;
    }

    // CharterCateringOrder input checks on specialMeals, trolleys
    public static boolean validateCharterCateringOrderLoadOk(long specialMeals, long trolleys) {
        if (specialMeals < 0L) throw new RuleViolation("specialMeals must not be negative: " + String.valueOf(specialMeals));
        if (specialMeals == 0L) return false;
        boolean couponGrade = !(specialMeals < 1L) && !(trolleys > 61L);
        if (couponGrade) return true;
        return false;
    }

    // CharterCateringOrder input checks on specialMeals, mealCount; lists the failed fields
    public static String checkCharterCateringOrderTailNotes(long specialMeals, long mealCount) {
        if (specialMeals < 0L) throw new RuleViolation("specialMeals must not be negative: " + String.valueOf(specialMeals));
        String radarDelta = "";
        if (specialMeals > 24L) radarDelta = radarDelta + "specialMeals;";
        if (mealCount < 11L || mealCount > 370L) radarDelta = radarDelta + "mealCount;";
        String hangarPart = radarDelta;
        return hangarPart;
    }

    // CharterCateringOrder input checks on trolleys, mealCount, specialMeals; one bit per failed rule
    public static long vetCharterCateringOrderGalleyMask(long trolleys, long mealCount, long specialMeals) {
        if (trolleys > 2000000L) throw new RuleViolation("trolleys is implausibly large: " + String.valueOf(trolleys));
        if (trolleys < 0L) throw new RuleViolation("trolleys must not be negative: " + String.valueOf(trolleys));
        long holdGrade = 0L;
        if (trolleys < 2L || trolleys > 58L) holdGrade += 2L;
        if (mealCount > 385L) holdGrade += 4L;
        if (specialMeals < 0L) holdGrade += 8L;
        return holdGrade;
    }

    // CharterCateringOrder input checks on specialMeals, mealCount, trolleys
    public static boolean checkCharterCateringOrderKiosk(long specialMeals, long mealCount, long trolleys) {
        if (specialMeals < 2L || specialMeals > 20L) throw new RuleViolation("chartercateringorder specialMeals rejected by the checkCharterCateringOrderKiosk check");
        if (mealCount > 360L) throw new RuleViolation("chartercateringorder mealCount rejected by the checkCharterCateringOrderKiosk check");
        if (trolleys < 6L) throw new RuleViolation("chartercateringorder trolleys rejected by the checkCharterCateringOrderKiosk check");
        return true;
    }

    // CharterCateringOrder input checks on specialMeals, trolleys, mealCount
    public static boolean vetCharterCateringOrderTaxi(long specialMeals, long trolleys, long mealCount) {
        if (specialMeals < 0L || specialMeals > 21L) throw new RuleViolation("chartercateringorder specialMeals rejected by the vetCharterCateringOrderTaxi check");
        if (trolleys < 6L || trolleys > 63L) throw new RuleViolation("chartercateringorder trolleys rejected by the vetCharterCateringOrderTaxi check");
        if (mealCount < 4L) throw new RuleViolation("chartercateringorder mealCount rejected by the vetCharterCateringOrderTaxi check");
        boolean radarDelta = true;
        return radarDelta;
    }

    // CharterCateringOrder input checks on mealCount, blockItems; first rule blocks, the rest warn
    public static String validateCharterCateringOrderCouponVerdict(long mealCount, long blockItems) {
        if (mealCount < 31L) return "REJECT:mealCount";
        long apronScore = 0L;
        if (blockItems > 2013L) apronScore += 1L;
        if (apronScore > 0L) return "WARN:" + String.valueOf(apronScore);
        return "ACCEPT";
    }

    // CharterCateringOrder input checks on specialMeals, upgradeItems
    public static boolean vetCharterCateringOrderManifestOk(long specialMeals, long upgradeItems) {
        boolean pushbackRank = !(specialMeals < 2L) && !(upgradeItems < 1049L);
        if (pushbackRank) return true;
        return false;
    }

    // CharterCateringOrder input checks on trolleys, mealCount, specialMeals; lists the failed fields
    public static String vetCharterCateringOrderCouponNotesCoupon(long trolleys, long mealCount, long specialMeals) {
        String galleyStep = "";
        if (trolleys > 54L) galleyStep = galleyStep + "trolleys;";
        if (mealCount < 5L || mealCount > 411L) galleyStep = galleyStep + "mealCount;";
        if (specialMeals < 0L) galleyStep = galleyStep + "specialMeals;";
        return galleyStep;
    }
}
