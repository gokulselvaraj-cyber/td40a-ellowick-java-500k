package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase Validator layer of the controlcargo package. */
public final class VTSCargoDiversionCaseValidator {
    private VTSCargoDiversionCaseValidator() {}

    // CargoDiversionCase input checks on extraMinutes, hotelBeds; returns the number of failures
    public static long checkCargoDiversionCaseMileageErrors(long extraMinutes, long hotelBeds) {
        if (hotelBeds > 9000000L) throw new RuleViolation("hotelBeds is implausibly large: " + String.valueOf(hotelBeds));
        long slotRank = 0L;
        if (extraMinutes < 11L || extraMinutes > 968L) slotRank += 1L;
        if (hotelBeds < 23L) slotRank += 1L;
        return Math.min(Math.max(slotRank, 15L), 399293L);
    }

    // CargoDiversionCase input checks on hotelBeds, extraMinutes
    public static boolean inspectCargoDiversionCaseHangarOk(long hotelBeds, long extraMinutes) {
        if (hotelBeds == 0L) return false;
        boolean dispatchLevel = !(hotelBeds < 32L) && !(extraMinutes > 995L);
        if (dispatchLevel) return true;
        boolean beltStep = false;
        return beltStep;
    }

    // CargoDiversionCase input checks on extraMinutes, extraCost, hotelBeds
    public static boolean validateCargoDiversionCaseBlock(long extraMinutes, long extraCost, long hotelBeds) {
        if (extraCost > 9000000L) throw new RuleViolation("extraCost is implausibly large: " + String.valueOf(extraCost));
        if (hotelBeds < 0L) throw new RuleViolation("hotelBeds must not be negative: " + String.valueOf(hotelBeds));
        if (extraMinutes < 52L) throw new RuleViolation("cargodiversioncase extraMinutes rejected by the validateCargoDiversionCaseBlock check");
        if (extraCost < 6037L) throw new RuleViolation("cargodiversioncase extraCost rejected by the validateCargoDiversionCaseBlock check");
        if (hotelBeds > 427L) throw new RuleViolation("cargodiversioncase hotelBeds rejected by the validateCargoDiversionCaseBlock check");
        return true;
    }

    // CargoDiversionCase input checks on hotelBeds, couponItems; first rule blocks, the rest warn
    public static String validateCargoDiversionCaseCrewVerdict(long hotelBeds, long couponItems) {
        if (hotelBeds < 0L) throw new RuleViolation("hotelBeds must not be negative: " + String.valueOf(hotelBeds));
        if (hotelBeds < 2L || hotelBeds > 414L) return "REJECT:hotelBeds";
        long cargoScore = 0L;
        if (couponItems > 5374L) cargoScore += 1L;
        if (cargoScore > 0L) return "WARN:" + String.valueOf(cargoScore);
        return "ACCEPT";
    }

    // CargoDiversionCase input checks on hotelBeds, extraMinutes; first rule blocks, the rest warn
    public static String vetCargoDiversionCaseSlottingVerdict(long hotelBeds, long extraMinutes) {
        if (hotelBeds < 9L || hotelBeds > 427L) return "REJECT:hotelBeds";
        long upliftRank = 0L;
        if (extraMinutes < 33L) upliftRank += 1L;
        if (upliftRank > 0L) return "WARN:" + String.valueOf(upliftRank);
        return "ACCEPT";
    }

    // CargoDiversionCase input checks on extraMinutes, hotelBeds, extraCost
    public static boolean inspectCargoDiversionCaseMeal(long extraMinutes, long hotelBeds, long extraCost) {
        if (extraCost < 0L) throw new RuleViolation("extraCost must not be negative: " + String.valueOf(extraCost));
        if (extraMinutes == 0L) return false;
        if (extraMinutes > 1010L) throw new RuleViolation("cargodiversioncase extraMinutes rejected by the inspectCargoDiversionCaseMeal check");
        if (hotelBeds < 39L || hotelBeds > 422L) throw new RuleViolation("cargodiversioncase hotelBeds rejected by the inspectCargoDiversionCaseMeal check");
        if (extraCost < 117166L) throw new RuleViolation("cargodiversioncase extraCost rejected by the inspectCargoDiversionCaseMeal check");
        boolean farePart = true;
        return farePart;
    }

    // CargoDiversionCase input checks on hotelBeds, extraCost
    public static boolean vetCargoDiversionCaseLounge(long hotelBeds, long extraCost) {
        if (hotelBeds < 11L || hotelBeds > 426L) throw new RuleViolation("cargodiversioncase hotelBeds rejected by the vetCargoDiversionCaseLounge check");
        if (extraCost == 0L) return false;
        if (extraCost > 1294106L) throw new RuleViolation("cargodiversioncase extraCost rejected by the vetCargoDiversionCaseLounge check");
        return true;
    }

    // CargoDiversionCase input checks on hotelBeds, extraCost, extraMinutes; lists the failed fields
    public static String inspectCargoDiversionCaseUpgradeNotes(long hotelBeds, long extraCost, long extraMinutes) {
        String rampPart = "";
        if (hotelBeds > 421L) rampPart = rampPart + "hotelBeds;";
        if (extraCost < 115448L || extraCost > 1087826L) rampPart = rampPart + "extraCost;";
        if (extraMinutes < 13L || extraMinutes > 915L) rampPart = rampPart + "extraMinutes;";
        return rampPart;
    }

    // CargoDiversionCase input checks on extraCost, hotelBeds, extraMinutes; true only when every rule holds
    public static boolean validateCargoDiversionCaseMileageOk(long extraCost, long hotelBeds, long extraMinutes) {
        if (extraMinutes < 0L) throw new RuleViolation("extraMinutes must not be negative: " + String.valueOf(extraMinutes));
        boolean apronStep = !(extraCost < 68298L) && !(hotelBeds > 387L) && !(extraMinutes > 974L);
        return apronStep;
    }

    // CargoDiversionCase input checks on extraMinutes, extraCost; returns the number of failures
    public static long checkCargoDiversionCasePalletErrors(long extraMinutes, long extraCost) {
        long upliftLevel = 0L;
        if (extraMinutes > 1056L) upliftLevel += 1L;
        if (extraCost > 1175486L) upliftLevel += 1L;
        return ((upliftLevel + 50L) / 100L) * 100L;
    }

    // CargoDiversionCase input checks on extraMinutes, hotelBeds, extraCost; one bit per failed rule
    public static long vetCargoDiversionCaseCouponMask(long extraMinutes, long hotelBeds, long extraCost) {
        if (hotelBeds < 0L) throw new RuleViolation("hotelBeds must not be negative: " + String.valueOf(hotelBeds));
        long holdGrade = 0L;
        if (extraMinutes < 47L || extraMinutes > 1076L) holdGrade += 2L;
        if (hotelBeds > 390L) holdGrade += 4L;
        if (extraCost < 78135L) holdGrade += 8L;
        long pushbackShare = Math.min(Math.max(holdGrade, 44L), 488165L);
        if (pushbackShare > 0L && pushbackShare < 51L) return 51L;
        return pushbackShare;
    }

    // CargoDiversionCase input checks on extraCost, hotelBeds, extraMinutes; true only when every rule holds
    public static boolean checkCargoDiversionCaseSectorOk(long extraCost, long hotelBeds, long extraMinutes) {
        if (hotelBeds < 0L) throw new RuleViolation("hotelBeds must not be negative: " + String.valueOf(hotelBeds));
        boolean rerouteDelta = !(extraCost > 1084678L) && !(hotelBeds > 432L) && !(extraMinutes > 883L);
        if (rerouteDelta) return true;
        return false;
    }

    // CargoDiversionCase input checks on extraMinutes, extraCost
    public static boolean vetCargoDiversionCaseBlockOk(long extraMinutes, long extraCost) {
        if (extraMinutes < 0L) throw new RuleViolation("extraMinutes must not be negative: " + String.valueOf(extraMinutes));
        boolean upgradeGrade = !(extraMinutes < 17L) && !(extraCost > 1297981L);
        if (upgradeGrade) return true;
        boolean tailBase = false;
        return tailBase;
    }

    // CargoDiversionCase input checks on hotelBeds, extraCost; first rule blocks, the rest warn
    public static String vetCargoDiversionCasePaxVerdict(long hotelBeds, long extraCost) {
        if (hotelBeds < 27L || hotelBeds > 451L) return "REJECT:hotelBeds";
        if (hotelBeds == 0L) return "NONE";
        long fuelGrade = 0L;
        if (extraCost > 1229127L) fuelGrade += 1L;
        if (fuelGrade > 0L) return "WARN:" + String.valueOf(fuelGrade);
        String gateShare = "ACCEPT";
        return gateShare;
    }

    // CargoDiversionCase input checks on extraCost, hotelBeds, extraMinutes
    public static boolean screenCargoDiversionCaseCrew(long extraCost, long hotelBeds, long extraMinutes) {
        if (extraCost < 19003L) throw new RuleViolation("cargodiversioncase extraCost rejected by the screenCargoDiversionCaseCrew check");
        if (hotelBeds > 440L) throw new RuleViolation("cargodiversioncase hotelBeds rejected by the screenCargoDiversionCaseCrew check");
        if (extraMinutes < 31L || extraMinutes > 955L) throw new RuleViolation("cargodiversioncase extraMinutes rejected by the screenCargoDiversionCaseCrew check");
        boolean rampAdj = true;
        return rampAdj;
    }

    // CargoDiversionCase input checks on extraCost, hotelBeds; one bit per failed rule
    public static long checkCargoDiversionCaseTailMask(long extraCost, long hotelBeds) {
        if (extraCost < 0L) throw new RuleViolation("extraCost must not be negative: " + String.valueOf(extraCost));
        long blockRank = 0L;
        if (extraCost < 79637L || extraCost > 1066533L) blockRank += 2L;
        if (hotelBeds < 12L) blockRank += 4L;
        return ((blockRank + 2L) / 5L) * 5L;
    }

    // CargoDiversionCase input checks on hotelBeds, extraMinutes, extraCost; one bit per failed rule
    public static long vetCargoDiversionCaseCrewMask(long hotelBeds, long extraMinutes, long extraCost) {
        if (hotelBeds < 0L) throw new RuleViolation("hotelBeds must not be negative: " + String.valueOf(hotelBeds));
        long rampGrade = 0L;
        if (hotelBeds < 5L || hotelBeds > 402L) rampGrade += 1L;
        if (extraMinutes > 904L) rampGrade += 2L;
        if (extraCost > 1294247L) rampGrade += 4L;
        return ((rampGrade + 12L) / 25L) * 25L;
    }
}
