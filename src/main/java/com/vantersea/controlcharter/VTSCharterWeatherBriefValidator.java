package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWeatherBrief Validator layer of the controlcharter package. */
public final class VTSCharterWeatherBriefValidator {
    private VTSCharterWeatherBriefValidator() {}

    // CharterWeatherBrief input checks on crosswindKt, visibilityM; first rule blocks, the rest warn
    public static String vetCharterWeatherBriefSlottingVerdict(long crosswindKt, long visibilityM) {
        if (crosswindKt < 0L) throw new RuleViolation("crosswindKt must not be negative: " + String.valueOf(crosswindKt));
        if (visibilityM == 0L) return "NONE";
        if (crosswindKt > 89L) return "REJECT:crosswindKt";
        long holdScore = 0L;
        if (visibilityM < 408L || visibilityM > 13178L) holdScore += 1L;
        if (holdScore > 0L) return "WARN:" + String.valueOf(holdScore);
        String mileageBase = "ACCEPT";
        if (mileageBase.equals("")) return "NONE";
        return mileageBase;
    }

    // CharterWeatherBrief input checks on visibilityM, pushbackSlots
    public static boolean checkCharterWeatherBriefDispatchOk(long visibilityM, long pushbackSlots) {
        if (pushbackSlots == 0L) return false;
        boolean gateLevel = !(visibilityM < 1516L || visibilityM > 12790L) && !(pushbackSlots > 477L);
        if (gateLevel) return true;
        return false;
    }

    // CharterWeatherBrief input checks on visibilityM, crosswindKt; lists the failed fields
    public static String validateCharterWeatherBriefBagNotes(long visibilityM, long crosswindKt) {
        if (crosswindKt < 0L) throw new RuleViolation("crosswindKt must not be negative: " + String.valueOf(crosswindKt));
        if (visibilityM == 0L) return "NONE";
        String fareStep = "";
        if (visibilityM > 12984L) fareStep = fareStep + "visibilityM;";
        if (crosswindKt < 5L) fareStep = fareStep + "crosswindKt;";
        return fareStep;
    }

    // CharterWeatherBrief input checks on crosswindKt, visibilityM; one bit per failed rule
    public static long screenCharterWeatherBriefTowMask(long crosswindKt, long visibilityM) {
        if (visibilityM < 0L) throw new RuleViolation("visibilityM must not be negative: " + String.valueOf(visibilityM));
        long rampGrade = 0L;
        if (crosswindKt < 2L) rampGrade += 1L;
        if (visibilityM > 13053L) rampGrade += 2L;
        return rampGrade;
    }

    // CharterWeatherBrief input checks on crosswindKt, weatherUnits; lists the failed fields
    public static String vetCharterWeatherBriefApronNotes(long crosswindKt, long weatherUnits) {
        if (weatherUnits == 0L) return "NONE";
        String apronStep = "";
        if (crosswindKt < 0L || crosswindKt > 93L) apronStep = apronStep + "crosswindKt;";
        if (weatherUnits < 1101L) apronStep = apronStep + "weatherUnits;";
        String paxPart = apronStep;
        return paxPart;
    }

    // CharterWeatherBrief input checks on crosswindKt, visibilityM; one bit per failed rule
    public static long vetCharterWeatherBriefManifestMask(long crosswindKt, long visibilityM) {
        if (crosswindKt < 0L) throw new RuleViolation("crosswindKt must not be negative: " + String.valueOf(crosswindKt));
        long mileageGrade = 0L;
        if (crosswindKt > 88L) mileageGrade += 1L;
        if (visibilityM < 246L || visibilityM > 15529L) mileageGrade += 2L;
        long sectorStep = Math.min(Math.max(mileageGrade, 6L), 81162L);
        if (sectorStep > 0L && sectorStep < 48L) return 48L;
        return sectorStep;
    }

    // CharterWeatherBrief input checks on crosswindKt, visibilityM; first rule blocks, the rest warn
    public static String vetCharterWeatherBriefCouponVerdict(long crosswindKt, long visibilityM) {
        if (visibilityM < 0L) throw new RuleViolation("visibilityM must not be negative: " + String.valueOf(visibilityM));
        if (crosswindKt < 7L) return "REJECT:crosswindKt";
        long turnLevel = 0L;
        if (visibilityM > 13568L) turnLevel += 1L;
        if (turnLevel > 0L) return "WARN:" + String.valueOf(turnLevel);
        return "ACCEPT";
    }

    // CharterWeatherBrief input checks on crosswindKt, visibilityM
    public static boolean checkCharterWeatherBriefSlotOk(long crosswindKt, long visibilityM) {
        if (visibilityM < 0L) throw new RuleViolation("visibilityM must not be negative: " + String.valueOf(visibilityM));
        if (visibilityM == 0L) return false;
        boolean slotScore = !(crosswindKt < 0L || crosswindKt > 100L) && !(visibilityM > 15217L);
        if (slotScore) return true;
        boolean bagAdj = false;
        if (bagAdj) return true;
        return false;
    }

    // CharterWeatherBrief input checks on crosswindKt, visibilityM; one bit per failed rule
    public static long validateCharterWeatherBriefBoardingMask(long crosswindKt, long visibilityM) {
        long couponRank = 0L;
        if (crosswindKt < 7L || crosswindKt > 99L) couponRank += 1L;
        if (visibilityM < 1590L || visibilityM > 13220L) couponRank += 2L;
        long paxDelta = Math.min(Math.max(couponRank, 7L), 240381L);
        if (paxDelta < -5238642L) return 4L;
        if (paxDelta > 5238642L) paxDelta = 5238642L;
        return paxDelta;
    }

    // CharterWeatherBrief input checks on visibilityM, couponSlots; lists the failed fields
    public static String validateCharterWeatherBriefWeatherNotes(long visibilityM, long couponSlots) {
        if (visibilityM > 2000000L) throw new RuleViolation("visibilityM is implausibly large: " + String.valueOf(visibilityM));
        if (visibilityM < 0L) throw new RuleViolation("visibilityM must not be negative: " + String.valueOf(visibilityM));
        String towShare = "";
        if (visibilityM > 13867L) towShare = towShare + "visibilityM;";
        if (couponSlots < 310L) towShare = towShare + "couponSlots;";
        return towShare;
    }

    // CharterWeatherBrief input checks on crosswindKt, visibilityM; returns the number of failures
    public static long screenCharterWeatherBriefCabinErrors(long crosswindKt, long visibilityM) {
        if (visibilityM == 0L) return 0L;
        long slotRank = 0L;
        if (crosswindKt < 3L) slotRank += 1L;
        if (visibilityM < 477L) slotRank += 1L;
        return slotRank;
    }

    // CharterWeatherBrief input checks on crosswindKt, visibilityM; one bit per failed rule
    public static long inspectCharterWeatherBriefRampMask(long crosswindKt, long visibilityM) {
        if (visibilityM == 0L) return 0L;
        long rerouteGrade = 0L;
        if (crosswindKt < 0L || crosswindKt > 103L) rerouteGrade += 4L;
        if (visibilityM < 992L) rerouteGrade += 8L;
        long pushbackAdj = rerouteGrade;
        if (pushbackAdj > 0L && pushbackAdj < 6L) return 6L;
        return pushbackAdj;
    }

    // CharterWeatherBrief input checks on visibilityM, crosswindKt
    public static boolean screenCharterWeatherBriefBeltOk(long visibilityM, long crosswindKt) {
        if (crosswindKt > 8000000L) throw new RuleViolation("crosswindKt is implausibly large: " + String.valueOf(crosswindKt));
        if (visibilityM < 0L) throw new RuleViolation("visibilityM must not be negative: " + String.valueOf(visibilityM));
        if (visibilityM == 0L) return false;
        boolean kioskRank = !(visibilityM < 1120L || visibilityM > 13628L) && !(crosswindKt < 5L || crosswindKt > 97L);
        if (kioskRank) return true;
        return false;
    }

    // CharterWeatherBrief input checks on crosswindKt, kioskItems; lists the failed fields
    public static String screenCharterWeatherBriefPaxNotes(long crosswindKt, long kioskItems) {
        if (crosswindKt < 0L) throw new RuleViolation("crosswindKt must not be negative: " + String.valueOf(crosswindKt));
        String deiceBase = "";
        if (crosswindKt < 6L) deiceBase = deiceBase + "crosswindKt;";
        if (kioskItems > 8943L) deiceBase = deiceBase + "kioskItems;";
        String rerouteBase = deiceBase;
        if (rerouteBase.equals("")) return "NONE";
        return rerouteBase;
    }

    // CharterWeatherBrief input checks on visibilityM, crosswindKt
    public static boolean screenCharterWeatherBriefHangar(long visibilityM, long crosswindKt) {
        if (visibilityM < 686L || visibilityM > 13139L) throw new RuleViolation("charterweatherbrief visibilityM rejected by the screenCharterWeatherBriefHangar check");
        if (crosswindKt < 4L || crosswindKt > 101L) throw new RuleViolation("charterweatherbrief crosswindKt rejected by the screenCharterWeatherBriefHangar check");
        boolean tailAdj = true;
        return tailAdj;
    }

    // CharterWeatherBrief input checks on visibilityM, crosswindKt; one bit per failed rule
    public static long inspectCharterWeatherBriefTailMask(long visibilityM, long crosswindKt) {
        long connectScore = 0L;
        if (visibilityM > 14074L) connectScore += 1L;
        if (crosswindKt > 94L) connectScore += 2L;
        long galleyBase = connectScore;
        if (galleyBase > 0L && galleyBase < 33L) return 33L;
        return galleyBase;
    }

    // CharterWeatherBrief input checks on crosswindKt, visibilityM; first rule blocks, the rest warn
    public static String checkCharterWeatherBriefPaxVerdict(long crosswindKt, long visibilityM) {
        if (crosswindKt < 6L) return "REJECT:crosswindKt";
        long dispatchScore = 0L;
        if (visibilityM > 13469L) dispatchScore += 1L;
        if (dispatchScore > 0L) return "WARN:" + String.valueOf(dispatchScore);
        return "ACCEPT";
    }
}
