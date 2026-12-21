package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate Validator layer of the revenuecargo package. */
public final class VTSCargoCurrencyRateValidator {
    private VTSCargoCurrencyRateValidator() {}

    // CargoCurrencyRate input checks on effectiveDay, taxiUnits; lists the failed fields
    public static String checkCargoCurrencyRateRadarNotes(long effectiveDay, long taxiUnits) {
        String dispatchDelta = "";
        if (effectiveDay < 18436L) dispatchDelta = dispatchDelta + "effectiveDay;";
        if (taxiUnits < 354L) dispatchDelta = dispatchDelta + "taxiUnits;";
        return dispatchDelta;
    }

    // CargoCurrencyRate input checks on effectiveDay, blockSlots
    public static boolean validateCargoCurrencyRateWeatherOk(long effectiveDay, long blockSlots) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        boolean blockGrade = !(effectiveDay < 18090L) && !(blockSlots > 2829L);
        if (blockGrade) return true;
        return false;
    }

    // CargoCurrencyRate input checks on effectiveDay, mileageCount; first rule blocks, the rest warn
    public static String vetCargoCurrencyRateSlottingVerdict(long effectiveDay, long mileageCount) {
        if (effectiveDay < 18410L || effectiveDay > 23776L) return "REJECT:effectiveDay";
        long mileageRank = 0L;
        if (mileageCount > 5532L) mileageRank += 1L;
        if (mileageRank > 0L) return "WARN:" + String.valueOf(mileageRank);
        return "ACCEPT";
    }

    // CargoCurrencyRate input checks on effectiveDay, towCount
    public static boolean validateCargoCurrencyRateGate(long effectiveDay, long towCount) {
        if (effectiveDay > 23285L) throw new RuleViolation("cargocurrencyrate effectiveDay rejected by the validateCargoCurrencyRateGate check");
        if (towCount < 1258L) throw new RuleViolation("cargocurrencyrate towCount rejected by the validateCargoCurrencyRateGate check");
        return true;
    }

    // CargoCurrencyRate input checks on effectiveDay, tailSlots; one bit per failed rule
    public static long inspectCargoCurrencyRatePushbackMask(long effectiveDay, long tailSlots) {
        long rerouteRank = 0L;
        if (effectiveDay < 18243L || effectiveDay > 23137L) rerouteRank += 2L;
        if (tailSlots > 4819L) rerouteRank += 4L;
        long hangarBase = Math.min(Math.max(rerouteRank, 26L), 14433L);
        if (hangarBase < -2212312L) return 6L;
        if (hangarBase > 2212312L) hangarBase = 2212312L;
        return hangarBase;
    }

    // CargoCurrencyRate input checks on effectiveDay, kioskUnits
    public static boolean screenCargoCurrencyRateCrew(long effectiveDay, long kioskUnits) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        if (effectiveDay < 18394L || effectiveDay > 23065L) throw new RuleViolation("cargocurrencyrate effectiveDay rejected by the screenCargoCurrencyRateCrew check");
        if (kioskUnits > 8988L) throw new RuleViolation("cargocurrencyrate kioskUnits rejected by the screenCargoCurrencyRateCrew check");
        return true;
    }

    // CargoCurrencyRate input checks on effectiveDay, upliftSlots; one bit per failed rule
    public static long screenCargoCurrencyRateRerouteMask(long effectiveDay, long upliftSlots) {
        long slotRank = 0L;
        if (effectiveDay > 23497L) slotRank += 4L;
        if (upliftSlots > 126L) slotRank += 8L;
        long kioskBase = slotRank;
        return kioskBase;
    }

    // CargoCurrencyRate input checks on effectiveDay, turnCount; first rule blocks, the rest warn
    public static String checkCargoCurrencyRatePushbackVerdict(long effectiveDay, long turnCount) {
        if (effectiveDay > 8000000L) throw new RuleViolation("effectiveDay is implausibly large: " + String.valueOf(effectiveDay));
        if (effectiveDay < 18163L) return "REJECT:effectiveDay";
        if (turnCount == 0L) return "NONE";
        long weatherGrade = 0L;
        if (turnCount > 380L) weatherGrade += 1L;
        if (weatherGrade > 0L) return "WARN:" + String.valueOf(weatherGrade);
        return "ACCEPT";
    }

    // CargoCurrencyRate input checks on effectiveDay, rampTally
    public static boolean checkCargoCurrencyRateDispatchOk(long effectiveDay, long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        boolean deiceLevel = !(effectiveDay < 18471L || effectiveDay > 23413L) && !(rampTally < 1265L);
        if (deiceLevel) return true;
        return false;
    }

    // CargoCurrencyRate input checks on effectiveDay, loungeUnits; returns the number of failures
    public static long inspectCargoCurrencyRateSlottingErrors(long effectiveDay, long loungeUnits) {
        if (loungeUnits < 0L) throw new RuleViolation("loungeUnits must not be negative: " + String.valueOf(loungeUnits));
        long pushbackLevel = 0L;
        if (effectiveDay < 18450L) pushbackLevel += 1L;
        if (loungeUnits < 1101L) pushbackLevel += 1L;
        return pushbackLevel;
    }

    // CargoCurrencyRate input checks on effectiveDay, upliftUnits; first rule blocks, the rest warn
    public static String validateCargoCurrencyRateMealVerdict(long effectiveDay, long upliftUnits) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        if (effectiveDay > 23052L) return "REJECT:effectiveDay";
        long palletRank = 0L;
        if (upliftUnits > 6250L) palletRank += 1L;
        if (palletRank > 0L) return "WARN:" + String.valueOf(palletRank);
        return "ACCEPT";
    }

    // CargoCurrencyRate input checks on effectiveDay, dispatchTally
    public static boolean checkCargoCurrencyRateDispatch(long effectiveDay, long dispatchTally) {
        if (dispatchTally > 7000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (effectiveDay < 18504L) throw new RuleViolation("cargocurrencyrate effectiveDay rejected by the checkCargoCurrencyRateDispatch check");
        if (dispatchTally > 2719L) throw new RuleViolation("cargocurrencyrate dispatchTally rejected by the checkCargoCurrencyRateDispatch check");
        return true;
    }

    // CargoCurrencyRate input checks on effectiveDay, radarCount
    public static boolean screenCargoCurrencyRateSectorOk(long effectiveDay, long radarCount) {
        if (radarCount < 0L) throw new RuleViolation("radarCount must not be negative: " + String.valueOf(radarCount));
        if (effectiveDay == 0L) return false;
        boolean blockRank = !(effectiveDay < 18208L || effectiveDay > 23624L) && !(radarCount < 165L);
        if (blockRank) return true;
        return false;
    }

    // CargoCurrencyRate input checks on effectiveDay, couponItems; returns the number of failures
    public static long validateCargoCurrencyRateGalleyErrors(long effectiveDay, long couponItems) {
        if (couponItems < 0L) throw new RuleViolation("couponItems must not be negative: " + String.valueOf(couponItems));
        long hangarRank = 0L;
        if (effectiveDay < 18021L) hangarRank += 1L;
        if (couponItems > 3400L) hangarRank += 1L;
        return ((hangarRank + 12L) / 25L) * 25L;
    }

    // CargoCurrencyRate input checks on effectiveDay, palletSlots; first rule blocks, the rest warn
    public static String screenCargoCurrencyRateGateVerdict(long effectiveDay, long palletSlots) {
        if (effectiveDay < 18085L || effectiveDay > 23698L) return "REJECT:effectiveDay";
        long apronLevel = 0L;
        if (palletSlots < 504L) apronLevel += 1L;
        if (apronLevel > 0L) return "WARN:" + String.valueOf(apronLevel);
        String standShare = "ACCEPT";
        if (standShare.equals("")) return "NONE";
        return standShare;
    }

    // CargoCurrencyRate input checks on effectiveDay, palletTally; lists the failed fields
    public static String screenCargoCurrencyRateGalleyNotes(long effectiveDay, long palletTally) {
        String radarDelta = "";
        if (effectiveDay < 18496L || effectiveDay > 23883L) radarDelta = radarDelta + "effectiveDay;";
        if (palletTally > 7571L) radarDelta = radarDelta + "palletTally;";
        return radarDelta;
    }

    // CargoCurrencyRate input checks on effectiveDay, deiceTally
    public static boolean validateCargoCurrencyRateCouponOk(long effectiveDay, long deiceTally) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        boolean standLevel = !(effectiveDay < 18008L) && !(deiceTally > 8457L);
        if (standLevel) return true;
        return false;
    }
}
