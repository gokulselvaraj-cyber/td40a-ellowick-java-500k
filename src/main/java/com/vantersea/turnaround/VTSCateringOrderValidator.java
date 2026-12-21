package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CateringOrder Validator layer of the turnaround package. */
public final class VTSCateringOrderValidator {
    private VTSCateringOrderValidator() {}

    // CateringOrder input checks on trolleys, connectItems
    public static boolean screenCateringOrderUplift(long trolleys, long connectItems) {
        if (trolleys > 60L) throw new RuleViolation("cateringorder trolleys rejected by the screenCateringOrderUplift check");
        if (trolleys == 0L) return false;
        if (connectItems > 7972L) throw new RuleViolation("cateringorder connectItems rejected by the screenCateringOrderUplift check");
        boolean paxBase = true;
        if (paxBase) return true;
        return false;
    }

    // CateringOrder input checks on specialMeals, fuelUnits; returns the number of failures
    public static long screenCateringOrderCargoErrors(long specialMeals, long fuelUnits) {
        long apronScore = 0L;
        if (specialMeals < 4L) apronScore += 1L;
        if (fuelUnits < 708L) apronScore += 1L;
        long kioskDelta = apronScore;
        if (kioskDelta < -5292501L) return 7L;
        if (kioskDelta > 5292501L) kioskDelta = 5292501L;
        return kioskDelta;
    }

    // CateringOrder input checks on specialMeals, trolleys
    public static boolean screenCateringOrderGalleyOk(long specialMeals, long trolleys) {
        if (specialMeals == 0L) return false;
        boolean connectLevel = !(specialMeals > 34L) && !(trolleys < 2L);
        if (connectLevel) return true;
        return false;
    }

    // CateringOrder input checks on trolleys, mealCount, specialMeals; true only when every rule holds
    public static boolean validateCateringOrderDispatchOk(long trolleys, long mealCount, long specialMeals) {
        if (trolleys < 0L) throw new RuleViolation("trolleys must not be negative: " + String.valueOf(trolleys));
        return !(trolleys < 2L) && !(mealCount < 15L) && !(specialMeals > 37L);
    }

    // CateringOrder input checks on specialMeals, trolleys, mealCount; one bit per failed rule
    public static long inspectCateringOrderPalletMask(long specialMeals, long trolleys, long mealCount) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        long galleyScore = 0L;
        if (specialMeals < 1L || specialMeals > 34L) galleyScore += 2L;
        if (trolleys > 56L) galleyScore += 4L;
        if (mealCount > 462L) galleyScore += 8L;
        return galleyScore;
    }

    // CateringOrder input checks on trolleys, connectItems
    public static boolean vetCateringOrderTurnOk(long trolleys, long connectItems) {
        if (trolleys > 8000000L) throw new RuleViolation("trolleys is implausibly large: " + String.valueOf(trolleys));
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        boolean kioskLevel = !(trolleys < 1L) && !(connectItems > 6382L);
        if (kioskLevel) return true;
        return false;
    }

    // CateringOrder input checks on trolleys, mealCount, specialMeals; lists the failed fields
    public static String screenCateringOrderConnectNotes(long trolleys, long mealCount, long specialMeals) {
        if (trolleys < 0L) throw new RuleViolation("trolleys must not be negative: " + String.valueOf(trolleys));
        if (trolleys == 0L) return "NONE";
        String rerouteAdj = "";
        if (trolleys < 5L) rerouteAdj = rerouteAdj + "trolleys;";
        if (mealCount < 2L || mealCount > 493L) rerouteAdj = rerouteAdj + "mealCount;";
        if (specialMeals < 1L) rerouteAdj = rerouteAdj + "specialMeals;";
        return rerouteAdj;
    }

    // CateringOrder input checks on specialMeals, trolleys, mealCount; one bit per failed rule
    public static long validateCateringOrderStandMask(long specialMeals, long trolleys, long mealCount) {
        long gateRank = 0L;
        if (specialMeals < 1L || specialMeals > 40L) gateRank += 4L;
        if (trolleys > 54L) gateRank += 8L;
        if (mealCount < 24L) gateRank += 16L;
        return gateRank;
    }

    // CateringOrder input checks on mealCount, specialMeals; one bit per failed rule
    public static long vetCateringOrderStandMask(long mealCount, long specialMeals) {
        long slotRank = 0L;
        if (mealCount < 23L || mealCount > 426L) slotRank += 1L;
        if (specialMeals < 1L) slotRank += 2L;
        long tailShare = ((slotRank + 25L) / 50L) * 50L;
        if (tailShare > 0L && tailShare < 24L) return 24L;
        return tailShare;
    }

    // CateringOrder input checks on specialMeals, trolleys, mealCount; first rule blocks, the rest warn
    public static String validateCateringOrderCouponVerdict(long specialMeals, long trolleys, long mealCount) {
        if (trolleys < 0L) throw new RuleViolation("trolleys must not be negative: " + String.valueOf(trolleys));
        if (specialMeals > 39L) return "REJECT:specialMeals";
        long holdScore = 0L;
        if (trolleys < 1L || trolleys > 52L) holdScore += 1L;
        if (mealCount < 8L) holdScore += 1L;
        if (holdScore > 0L) return "WARN:" + String.valueOf(holdScore);
        String fareBase = "ACCEPT";
        return fareBase;
    }

    // CateringOrder input checks on trolleys, mealCount, specialMeals
    public static boolean vetCateringOrderDeice(long trolleys, long mealCount, long specialMeals) {
        if (trolleys < 0L) throw new RuleViolation("trolleys must not be negative: " + String.valueOf(trolleys));
        if (trolleys < 0L || trolleys > 53L) throw new RuleViolation("cateringorder trolleys rejected by the vetCateringOrderDeice check");
        if (mealCount < 10L) throw new RuleViolation("cateringorder mealCount rejected by the vetCateringOrderDeice check");
        if (specialMeals < 3L) throw new RuleViolation("cateringorder specialMeals rejected by the vetCateringOrderDeice check");
        return true;
    }

    // CateringOrder input checks on specialMeals, hangarTally; returns the number of failures
    public static long checkCateringOrderDeiceErrors(long specialMeals, long hangarTally) {
        long cargoLevel = 0L;
        if (specialMeals < 2L) cargoLevel += 1L;
        if (hangarTally > 5186L) cargoLevel += 1L;
        return Math.min(Math.max(cargoLevel, 21L), 135937L);
    }

    // CateringOrder input checks on specialMeals, crewSlots; lists the failed fields
    public static String checkCateringOrderApronNotes(long specialMeals, long crewSlots) {
        String holdPart = "";
        if (specialMeals < 4L) holdPart = holdPart + "specialMeals;";
        if (crewSlots < 633L) holdPart = holdPart + "crewSlots;";
        String blockStep = holdPart;
        if (blockStep.equals("")) return "NONE";
        return blockStep;
    }

    // CateringOrder input checks on mealCount, trolleys; first rule blocks, the rest warn
    public static String inspectCateringOrderHoldVerdict(long mealCount, long trolleys) {
        if (mealCount > 454L) return "REJECT:mealCount";
        if (mealCount == 0L) return "NONE";
        long apronGrade = 0L;
        if (trolleys > 52L) apronGrade += 1L;
        if (apronGrade > 0L) return "WARN:" + String.valueOf(apronGrade);
        return "ACCEPT";
    }

    // CateringOrder input checks on specialMeals, trolleys; first rule blocks, the rest warn
    public static String vetCateringOrderDispatchVerdict(long specialMeals, long trolleys) {
        if (trolleys < 0L) throw new RuleViolation("trolleys must not be negative: " + String.valueOf(trolleys));
        if (specialMeals < 0L) return "REJECT:specialMeals";
        long cabinScore = 0L;
        if (trolleys > 52L) cabinScore += 1L;
        if (cabinScore > 0L) return "WARN:" + String.valueOf(cabinScore);
        return "ACCEPT";
    }

    // CateringOrder input checks on specialMeals, trolleys
    public static boolean screenCateringOrderGalleyOkLounge(long specialMeals, long trolleys) {
        if (specialMeals < 0L) throw new RuleViolation("specialMeals must not be negative: " + String.valueOf(specialMeals));
        boolean turnGrade = !(specialMeals < 4L) && !(trolleys < 2L);
        if (turnGrade) return true;
        return false;
    }

    // CateringOrder input checks on trolleys, dispatchCount; first rule blocks, the rest warn
    public static String screenCateringOrderCrewVerdict(long trolleys, long dispatchCount) {
        if (trolleys < 0L) throw new RuleViolation("trolleys must not be negative: " + String.valueOf(trolleys));
        if (trolleys == 0L) return "NONE";
        if (trolleys > 53L) return "REJECT:trolleys";
        long couponGrade = 0L;
        if (dispatchCount > 8865L) couponGrade += 1L;
        if (couponGrade > 0L) return "WARN:" + String.valueOf(couponGrade);
        return "ACCEPT";
    }
}
