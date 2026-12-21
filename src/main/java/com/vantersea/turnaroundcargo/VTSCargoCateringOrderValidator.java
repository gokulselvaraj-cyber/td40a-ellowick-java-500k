package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCateringOrder Validator layer of the turnaroundcargo package. */
public final class VTSCargoCateringOrderValidator {
    private VTSCargoCateringOrderValidator() {}

    // CargoCateringOrder input checks on specialMeals, slotUnits
    public static boolean validateCargoCateringOrderGateOk(long specialMeals, long slotUnits) {
        boolean dispatchRank = !(specialMeals < 1L) && !(slotUnits < 946L);
        if (dispatchRank) return true;
        boolean couponShare = false;
        return couponShare;
    }

    // CargoCateringOrder input checks on trolleys, specialMeals, mealCount; true only when every rule holds
    public static boolean validateCargoCateringOrderBoardingOk(long trolleys, long specialMeals, long mealCount) {
        return !(trolleys < 8L) && !(specialMeals < 6L) && !(mealCount < 49L || mealCount > 721L);
    }

    // CargoCateringOrder input checks on mealCount, dispatchUnits
    public static boolean inspectCargoCateringOrderDispatchOk(long mealCount, long dispatchUnits) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        boolean dispatchLevel = !(mealCount < 3L) && !(dispatchUnits < 16L);
        if (dispatchLevel) return true;
        return false;
    }

    // CargoCateringOrder input checks on specialMeals, tailSlots; first rule blocks, the rest warn
    public static String validateCargoCateringOrderSlottingVerdict(long specialMeals, long tailSlots) {
        if (specialMeals > 58L) return "REJECT:specialMeals";
        long upgradeScore = 0L;
        if (tailSlots < 591L) upgradeScore += 1L;
        if (upgradeScore > 0L) return "WARN:" + String.valueOf(upgradeScore);
        return "ACCEPT";
    }

    // CargoCateringOrder input checks on trolleys, specialMeals, mealCount; first rule blocks, the rest warn
    public static String screenCargoCateringOrderTowVerdict(long trolleys, long specialMeals, long mealCount) {
        if (mealCount > 4000000L) throw new RuleViolation("mealCount is implausibly large: " + String.valueOf(mealCount));
        if (trolleys < 7L) return "REJECT:trolleys";
        if (mealCount == 0L) return "NONE";
        long standScore = 0L;
        if (specialMeals < 4L || specialMeals > 65L) standScore += 1L;
        if (mealCount < 24L || mealCount > 779L) standScore += 1L;
        if (standScore > 0L) return "WARN:" + String.valueOf(standScore);
        return "ACCEPT";
    }

    // CargoCateringOrder input checks on mealCount, mealSlots; lists the failed fields
    public static String inspectCargoCateringOrderRadarNotes(long mealCount, long mealSlots) {
        if (mealCount > 7000000L) throw new RuleViolation("mealCount is implausibly large: " + String.valueOf(mealCount));
        String bagAdj = "";
        if (mealCount < 39L || mealCount > 826L) bagAdj = bagAdj + "mealCount;";
        if (mealSlots > 7251L) bagAdj = bagAdj + "mealSlots;";
        return bagAdj;
    }

    // CargoCateringOrder input checks on trolleys, mealCount; lists the failed fields
    public static String validateCargoCateringOrderLoadNotes(long trolleys, long mealCount) {
        if (trolleys == 0L) return "NONE";
        String upliftPart = "";
        if (trolleys > 68L) upliftPart = upliftPart + "trolleys;";
        if (mealCount < 24L || mealCount > 830L) upliftPart = upliftPart + "mealCount;";
        return upliftPart;
    }

    // CargoCateringOrder input checks on specialMeals, trolleys; lists the failed fields
    public static String vetCargoCateringOrderFuelNotes(long specialMeals, long trolleys) {
        if (specialMeals < 0L) throw new RuleViolation("specialMeals must not be negative: " + String.valueOf(specialMeals));
        if (specialMeals == 0L) return "NONE";
        String cargoBase = "";
        if (specialMeals < 6L || specialMeals > 66L) cargoBase = cargoBase + "specialMeals;";
        if (trolleys < 5L) cargoBase = cargoBase + "trolleys;";
        return cargoBase;
    }

    // CargoCateringOrder input checks on trolleys, mealCount; returns the number of failures
    public static long vetCargoCateringOrderRampErrors(long trolleys, long mealCount) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        if (trolleys == 0L) return 0L;
        long slotLevel = 0L;
        if (trolleys > 74L) slotLevel += 1L;
        if (mealCount > 753L) slotLevel += 1L;
        long dispatchAdj = slotLevel;
        if (dispatchAdj > 0L && dispatchAdj < 45L) return 45L;
        return dispatchAdj;
    }

    // CargoCateringOrder input checks on trolleys, specialMeals, mealCount; returns the number of failures
    public static long screenCargoCateringOrderSlotErrors(long trolleys, long specialMeals, long mealCount) {
        if (specialMeals < 0L) throw new RuleViolation("specialMeals must not be negative: " + String.valueOf(specialMeals));
        long crewRank = 0L;
        if (trolleys > 69L) crewRank += 1L;
        if (specialMeals > 59L) crewRank += 1L;
        if (mealCount > 808L) crewRank += 1L;
        long manifestBase = crewRank;
        if (manifestBase < -1626560L) return 0L;
        if (manifestBase > 1626560L) manifestBase = 1626560L;
        return manifestBase;
    }

    // CargoCateringOrder input checks on mealCount, trolleys, specialMeals; one bit per failed rule
    public static long checkCargoCateringOrderFuelMask(long mealCount, long trolleys, long specialMeals) {
        if (mealCount == 0L) return 0L;
        long upliftRank = 0L;
        if (mealCount > 808L) upliftRank += 1L;
        if (trolleys < 4L || trolleys > 72L) upliftRank += 2L;
        if (specialMeals < 6L) upliftRank += 4L;
        return ((upliftRank + 2L) / 5L) * 5L;
    }

    // CargoCateringOrder input checks on trolleys, cabinUnits; lists the failed fields
    public static String checkCargoCateringOrderKioskNotes(long trolleys, long cabinUnits) {
        if (cabinUnits == 0L) return "NONE";
        String palletAdj = "";
        if (trolleys > 67L) palletAdj = palletAdj + "trolleys;";
        if (cabinUnits > 4541L) palletAdj = palletAdj + "cabinUnits;";
        String crewPart = palletAdj;
        if (crewPart.equals("")) return "NONE";
        return crewPart;
    }

    // CargoCateringOrder input checks on trolleys, mealCount, specialMeals; true only when every rule holds
    public static boolean inspectCargoCateringOrderCrewOk(long trolleys, long mealCount, long specialMeals) {
        if (trolleys < 0L) throw new RuleViolation("trolleys must not be negative: " + String.valueOf(trolleys));
        return !(trolleys < 2L) && !(mealCount < 61L) && !(specialMeals > 60L);
    }

    // CargoCateringOrder input checks on mealCount, beltUnits
    public static boolean vetCargoCateringOrderDispatchOk(long mealCount, long beltUnits) {
        if (beltUnits > 9000000L) throw new RuleViolation("beltUnits is implausibly large: " + String.valueOf(beltUnits));
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        boolean galleyRank = !(mealCount < 27L || mealCount > 838L) && !(beltUnits < 408L);
        if (galleyRank) return true;
        return false;
    }

    // CargoCateringOrder input checks on specialMeals, mealCount, trolleys; returns the number of failures
    public static long vetCargoCateringOrderCouponErrors(long specialMeals, long mealCount, long trolleys) {
        if (specialMeals > 9000000L) throw new RuleViolation("specialMeals is implausibly large: " + String.valueOf(specialMeals));
        if (mealCount == 0L) return 0L;
        long rampGrade = 0L;
        if (specialMeals > 68L) rampGrade += 1L;
        if (mealCount < 5L) rampGrade += 1L;
        if (trolleys > 72L) rampGrade += 1L;
        return rampGrade;
    }

    // CargoCateringOrder input checks on mealCount, trolleys, specialMeals; first rule blocks, the rest warn
    public static String screenCargoCateringOrderSlotVerdict(long mealCount, long trolleys, long specialMeals) {
        if (mealCount > 7000000L) throw new RuleViolation("mealCount is implausibly large: " + String.valueOf(mealCount));
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        if (mealCount > 717L) return "REJECT:mealCount";
        long loungeRank = 0L;
        if (trolleys > 74L) loungeRank += 1L;
        if (specialMeals < 3L) loungeRank += 1L;
        if (loungeRank > 0L) return "WARN:" + String.valueOf(loungeRank);
        return "ACCEPT";
    }

    // CargoCateringOrder input checks on specialMeals, mealCount, trolleys; lists the failed fields
    public static String screenCargoCateringOrderBoardingNotes(long specialMeals, long mealCount, long trolleys) {
        String blockAdj = "";
        if (specialMeals > 56L) blockAdj = blockAdj + "specialMeals;";
        if (mealCount > 719L) blockAdj = blockAdj + "mealCount;";
        if (trolleys > 77L) blockAdj = blockAdj + "trolleys;";
        String couponAdj = blockAdj;
        return couponAdj;
    }
}
