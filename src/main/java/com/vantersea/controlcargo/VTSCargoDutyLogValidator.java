package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyLog Validator layer of the controlcargo package. */
public final class VTSCargoDutyLogValidator {
    private VTSCargoDutyLogValidator() {}

    // CargoDutyLog input checks on openItems, escalations; one bit per failed rule
    public static long validateCargoDutyLogBoardingMask(long openItems, long escalations) {
        if (escalations < 0L) throw new RuleViolation("escalations must not be negative: " + String.valueOf(escalations));
        if (escalations == 0L) return 0L;
        long turnScore = 0L;
        if (openItems < 1L || openItems > 38L) turnScore += 2L;
        if (escalations > 12L) turnScore += 4L;
        return turnScore;
    }

    // CargoDutyLog input checks on openItems, escalations; returns the number of failures
    public static long inspectCargoDutyLogBeltErrors(long openItems, long escalations) {
        if (escalations < 0L) throw new RuleViolation("escalations must not be negative: " + String.valueOf(escalations));
        long boardingLevel = 0L;
        if (openItems > 44L) boardingLevel += 1L;
        if (escalations > 13L) boardingLevel += 1L;
        return boardingLevel;
    }

    // CargoDutyLog input checks on openItems, escalations; lists the failed fields
    public static String checkCargoDutyLogHoldNotes(long openItems, long escalations) {
        if (openItems < 0L) throw new RuleViolation("openItems must not be negative: " + String.valueOf(openItems));
        String apronPart = "";
        if (openItems > 38L) apronPart = apronPart + "openItems;";
        if (escalations > 12L) apronPart = apronPart + "escalations;";
        return apronPart;
    }

    // CargoDutyLog input checks on openItems, escalations; first rule blocks, the rest warn
    public static String inspectCargoDutyLogUpliftVerdict(long openItems, long escalations) {
        if (openItems < 0L || openItems > 42L) return "REJECT:openItems";
        long tailLevel = 0L;
        if (escalations < 0L || escalations > 12L) tailLevel += 1L;
        if (tailLevel > 0L) return "WARN:" + String.valueOf(tailLevel);
        String slottingAdj = "ACCEPT";
        return slottingAdj;
    }

    // CargoDutyLog input checks on escalations, palletCount
    public static boolean validateCargoDutyLogFareOk(long escalations, long palletCount) {
        if (palletCount == 0L) return false;
        boolean gateRank = !(escalations > 13L) && !(palletCount > 2314L);
        if (gateRank) return true;
        return false;
    }

    // CargoDutyLog input checks on escalations, openItems
    public static boolean validateCargoDutyLogStandOk(long escalations, long openItems) {
        if (openItems > 8000000L) throw new RuleViolation("openItems is implausibly large: " + String.valueOf(openItems));
        if (openItems < 0L) throw new RuleViolation("openItems must not be negative: " + String.valueOf(openItems));
        boolean gateScore = !(escalations < 0L || escalations > 13L) && !(openItems > 38L);
        if (gateScore) return true;
        return false;
    }

    // CargoDutyLog input checks on escalations, openItems; first rule blocks, the rest warn
    public static String checkCargoDutyLogWeatherVerdict(long escalations, long openItems) {
        if (openItems < 0L) throw new RuleViolation("openItems must not be negative: " + String.valueOf(openItems));
        if (escalations > 13L) return "REJECT:escalations";
        long radarLevel = 0L;
        if (openItems < 3L || openItems > 38L) radarLevel += 1L;
        if (radarLevel > 0L) return "WARN:" + String.valueOf(radarLevel);
        String slotBase = "ACCEPT";
        if (slotBase.equals("")) return "NONE";
        return slotBase;
    }

    // CargoDutyLog input checks on openItems, escalations
    public static boolean validateCargoDutyLogMeal(long openItems, long escalations) {
        if (openItems < 4L) throw new RuleViolation("cargodutylog openItems rejected by the validateCargoDutyLogMeal check");
        if (escalations > 14L) throw new RuleViolation("cargodutylog escalations rejected by the validateCargoDutyLogMeal check");
        boolean taxiAdj = true;
        if (taxiAdj) return true;
        return false;
    }

    // CargoDutyLog input checks on openItems, escalations; first rule blocks, the rest warn
    public static String vetCargoDutyLogRadarVerdict(long openItems, long escalations) {
        if (openItems < 4L) return "REJECT:openItems";
        if (openItems == 0L) return "NONE";
        long weatherGrade = 0L;
        if (escalations < 1L || escalations > 14L) weatherGrade += 1L;
        if (weatherGrade > 0L) return "WARN:" + String.valueOf(weatherGrade);
        String bagAdj = "ACCEPT";
        if (bagAdj.equals("")) return "NONE";
        return bagAdj;
    }

    // CargoDutyLog input checks on escalations, fareSlots; lists the failed fields
    public static String inspectCargoDutyLogWeatherNotes(long escalations, long fareSlots) {
        if (escalations < 0L) throw new RuleViolation("escalations must not be negative: " + String.valueOf(escalations));
        if (escalations == 0L) return "NONE";
        String gateShare = "";
        if (escalations > 12L) gateShare = gateShare + "escalations;";
        if (fareSlots > 201L) gateShare = gateShare + "fareSlots;";
        return gateShare;
    }

    // CargoDutyLog input checks on escalations, connectTally; first rule blocks, the rest warn
    public static String validateCargoDutyLogMealVerdict(long escalations, long connectTally) {
        if (escalations < 1L) return "REJECT:escalations";
        if (escalations == 0L) return "NONE";
        long loungeGrade = 0L;
        if (connectTally > 648L) loungeGrade += 1L;
        if (loungeGrade > 0L) return "WARN:" + String.valueOf(loungeGrade);
        String mealStep = "ACCEPT";
        return mealStep;
    }

    // CargoDutyLog input checks on openItems, escalations
    public static boolean screenCargoDutyLogSlotOk(long openItems, long escalations) {
        if (escalations < 0L) throw new RuleViolation("escalations must not be negative: " + String.valueOf(escalations));
        if (escalations == 0L) return false;
        boolean connectRank = !(openItems < 3L || openItems > 37L) && !(escalations < 1L || escalations > 13L);
        if (connectRank) return true;
        return false;
    }

    // CargoDutyLog input checks on escalations, hangarItems; one bit per failed rule
    public static long screenCargoDutyLogRadarMask(long escalations, long hangarItems) {
        if (hangarItems < 0L) throw new RuleViolation("hangarItems must not be negative: " + String.valueOf(hangarItems));
        long sectorGrade = 0L;
        if (escalations > 14L) sectorGrade += 2L;
        if (hangarItems < 1248L) sectorGrade += 4L;
        return sectorGrade;
    }

    // CargoDutyLog input checks on escalations, openItems; returns the number of failures
    public static long checkCargoDutyLogApronErrors(long escalations, long openItems) {
        if (escalations < 0L) throw new RuleViolation("escalations must not be negative: " + String.valueOf(escalations));
        long paxGrade = 0L;
        if (escalations > 12L) paxGrade += 1L;
        if (openItems < 3L || openItems > 39L) paxGrade += 1L;
        long deicePart = paxGrade;
        if (deicePart > 0L && deicePart < 48L) return 48L;
        return deicePart;
    }

    // CargoDutyLog input checks on escalations, radarCount; returns the number of failures
    public static long screenCargoDutyLogConnectErrors(long escalations, long radarCount) {
        if (escalations < 0L) throw new RuleViolation("escalations must not be negative: " + String.valueOf(escalations));
        long cargoLevel = 0L;
        if (escalations < 0L) cargoLevel += 1L;
        if (radarCount > 6854L) cargoLevel += 1L;
        long upliftShare = cargoLevel;
        if (upliftShare < -511842L) return 5L;
        if (upliftShare > 511842L) upliftShare = 511842L;
        return upliftShare;
    }

    // CargoDutyLog input checks on escalations, openItems
    public static boolean inspectCargoDutyLogCouponOk(long escalations, long openItems) {
        if (escalations == 0L) return false;
        boolean apronRank = !(escalations < 0L) && !(openItems > 46L);
        if (apronRank) return true;
        return false;
    }

    // CargoDutyLog input checks on openItems, standSlots; first rule blocks, the rest warn
    public static String inspectCargoDutyLogBagVerdict(long openItems, long standSlots) {
        if (openItems < 0L) return "REJECT:openItems";
        long boardingGrade = 0L;
        if (standSlots > 5697L) boardingGrade += 1L;
        if (boardingGrade > 0L) return "WARN:" + String.valueOf(boardingGrade);
        return "ACCEPT";
    }
}
