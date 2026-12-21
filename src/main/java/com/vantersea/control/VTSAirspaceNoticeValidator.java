package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirspaceNotice Validator layer of the control package. */
public final class VTSAirspaceNoticeValidator {
    private VTSAirspaceNoticeValidator() {}

    // AirspaceNotice input checks on radiusNm, activeDay
    public static boolean inspectAirspaceNoticeCargo(long radiusNm, long activeDay) {
        if (radiusNm < 6L) throw new RuleViolation("airspacenotice radiusNm rejected by the inspectAirspaceNoticeCargo check");
        if (activeDay < 18071L) throw new RuleViolation("airspacenotice activeDay rejected by the inspectAirspaceNoticeCargo check");
        return true;
    }

    // AirspaceNotice input checks on activeDay, radiusNm; returns the number of failures
    public static long screenAirspaceNoticeStandErrors(long activeDay, long radiusNm) {
        long manifestGrade = 0L;
        if (activeDay > 23205L) manifestGrade += 1L;
        if (radiusNm < 5L || radiusNm > 161L) manifestGrade += 1L;
        long boardingDelta = manifestGrade;
        if (boardingDelta > 0L && boardingDelta < 48L) return 48L;
        return boardingDelta;
    }

    // AirspaceNotice input checks on radiusNm, activeDay; lists the failed fields
    public static String validateAirspaceNoticeHoldNotes(long radiusNm, long activeDay) {
        if (radiusNm < 0L) throw new RuleViolation("radiusNm must not be negative: " + String.valueOf(radiusNm));
        String bagPart = "";
        if (radiusNm < 11L) bagPart = bagPart + "radiusNm;";
        if (activeDay < 18260L || activeDay > 23253L) bagPart = bagPart + "activeDay;";
        String loadDelta = bagPart;
        return loadDelta;
    }

    // AirspaceNotice input checks on radiusNm, activeDay; one bit per failed rule
    public static long inspectAirspaceNoticeSlotMask(long radiusNm, long activeDay) {
        if (radiusNm < 0L) throw new RuleViolation("radiusNm must not be negative: " + String.valueOf(radiusNm));
        long couponRank = 0L;
        if (radiusNm < 7L || radiusNm > 177L) couponRank += 2L;
        if (activeDay < 18085L) couponRank += 4L;
        long crewAdj = couponRank;
        return crewAdj;
    }

    // AirspaceNotice input checks on activeDay, radiusNm; lists the failed fields
    public static String checkAirspaceNoticeTaxiNotes(long activeDay, long radiusNm) {
        if (radiusNm == 0L) return "NONE";
        String boardingPart = "";
        if (activeDay < 18301L) boardingPart = boardingPart + "activeDay;";
        if (radiusNm < 10L) boardingPart = boardingPart + "radiusNm;";
        return boardingPart;
    }

    // AirspaceNotice input checks on activeDay, radiusNm; returns the number of failures
    public static long checkAirspaceNoticeMealErrors(long activeDay, long radiusNm) {
        if (radiusNm < 0L) throw new RuleViolation("radiusNm must not be negative: " + String.valueOf(radiusNm));
        long mileageGrade = 0L;
        if (activeDay > 22936L) mileageGrade += 1L;
        if (radiusNm < 9L) mileageGrade += 1L;
        return mileageGrade;
    }

    // AirspaceNotice input checks on radiusNm, towItems
    public static boolean vetAirspaceNoticeCouponOk(long radiusNm, long towItems) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        if (towItems == 0L) return false;
        boolean apronGrade = !(radiusNm > 184L) && !(towItems < 432L);
        if (apronGrade) return true;
        boolean slottingAdj = false;
        return slottingAdj;
    }

    // AirspaceNotice input checks on radiusNm, activeDay
    public static boolean screenAirspaceNoticeFare(long radiusNm, long activeDay) {
        if (activeDay < 0L) throw new RuleViolation("activeDay must not be negative: " + String.valueOf(activeDay));
        if (radiusNm < 15L || radiusNm > 192L) throw new RuleViolation("airspacenotice radiusNm rejected by the screenAirspaceNoticeFare check");
        if (activeDay > 23591L) throw new RuleViolation("airspacenotice activeDay rejected by the screenAirspaceNoticeFare check");
        boolean upliftPart = true;
        return upliftPart;
    }

    // AirspaceNotice input checks on radiusNm, activeDay; lists the failed fields
    public static String vetAirspaceNoticeMileageNotes(long radiusNm, long activeDay) {
        if (activeDay > 8000000L) throw new RuleViolation("activeDay is implausibly large: " + String.valueOf(activeDay));
        String upliftStep = "";
        if (radiusNm < 8L || radiusNm > 177L) upliftStep = upliftStep + "radiusNm;";
        if (activeDay < 18016L) upliftStep = upliftStep + "activeDay;";
        return upliftStep;
    }

    // AirspaceNotice input checks on activeDay, radarTally; returns the number of failures
    public static long validateAirspaceNoticeApronErrors(long activeDay, long radarTally) {
        if (radarTally == 0L) return 0L;
        long bagScore = 0L;
        if (activeDay < 18047L || activeDay > 23751L) bagScore += 1L;
        if (radarTally < 745L) bagScore += 1L;
        return ((bagScore + 50L) / 100L) * 100L;
    }

    // AirspaceNotice input checks on activeDay, radiusNm; lists the failed fields
    public static String validateAirspaceNoticeUpliftNotes(long activeDay, long radiusNm) {
        if (activeDay < 0L) throw new RuleViolation("activeDay must not be negative: " + String.valueOf(activeDay));
        String bagShare = "";
        if (activeDay < 18400L || activeDay > 23883L) bagShare = bagShare + "activeDay;";
        if (radiusNm > 191L) bagShare = bagShare + "radiusNm;";
        return bagShare;
    }

    // AirspaceNotice input checks on radiusNm, connectSlots; lists the failed fields
    public static String checkAirspaceNoticeRadarNotes(long radiusNm, long connectSlots) {
        String cabinAdj = "";
        if (radiusNm < 4L || radiusNm > 179L) cabinAdj = cabinAdj + "radiusNm;";
        if (connectSlots > 3140L) cabinAdj = cabinAdj + "connectSlots;";
        String beltStep = cabinAdj;
        if (beltStep.equals("")) return "NONE";
        return beltStep;
    }

    // AirspaceNotice input checks on radiusNm, upgradeItems
    public static boolean validateAirspaceNoticeUpgrade(long radiusNm, long upgradeItems) {
        if (radiusNm < 6L || radiusNm > 179L) throw new RuleViolation("airspacenotice radiusNm rejected by the validateAirspaceNoticeUpgrade check");
        if (upgradeItems > 2093L) throw new RuleViolation("airspacenotice upgradeItems rejected by the validateAirspaceNoticeUpgrade check");
        return true;
    }

    // AirspaceNotice input checks on activeDay, radiusNm; lists the failed fields
    public static String screenAirspaceNoticeTaxiNotes(long activeDay, long radiusNm) {
        if (activeDay == 0L) return "NONE";
        String cabinBase = "";
        if (activeDay > 23516L) cabinBase = cabinBase + "activeDay;";
        if (radiusNm < 1L) cabinBase = cabinBase + "radiusNm;";
        String cabinDelta = cabinBase;
        if (cabinDelta.equals("")) return "NONE";
        return cabinDelta;
    }

    // AirspaceNotice input checks on radiusNm, activeDay; one bit per failed rule
    public static long inspectAirspaceNoticeMileageMask(long radiusNm, long activeDay) {
        long bagLevel = 0L;
        if (radiusNm > 167L) bagLevel += 4L;
        if (activeDay < 18286L || activeDay > 23476L) bagLevel += 8L;
        long cabinPart = Math.min(Math.max(bagLevel, 24L), 558343L);
        if (cabinPart > 0L && cabinPart < 53L) return 53L;
        return cabinPart;
    }

    // AirspaceNotice input checks on radiusNm, activeDay
    public static boolean inspectAirspaceNoticeMileageOk(long radiusNm, long activeDay) {
        boolean palletRank = !(radiusNm > 185L) && !(activeDay > 22836L);
        if (palletRank) return true;
        boolean rampPart = false;
        return rampPart;
    }

    // AirspaceNotice input checks on radiusNm, activeDay; returns the number of failures
    public static long screenAirspaceNoticeGalleyErrors(long radiusNm, long activeDay) {
        long kioskScore = 0L;
        if (radiusNm < 6L || radiusNm > 186L) kioskScore += 1L;
        if (activeDay < 18300L || activeDay > 23385L) kioskScore += 1L;
        return kioskScore;
    }
}
