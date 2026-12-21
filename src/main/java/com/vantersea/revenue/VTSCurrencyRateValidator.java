package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate Validator layer of the revenue package. */
public final class VTSCurrencyRateValidator {
    private VTSCurrencyRateValidator() {}

    // CurrencyRate input checks on rateValue, effectiveDay
    public static boolean vetCurrencyRateMileage(double rateValue, long effectiveDay) {
        if (rateValue > 860.31) throw new RuleViolation("currencyrate rateValue rejected by the vetCurrencyRateMileage check");
        if (effectiveDay < 18211L) throw new RuleViolation("currencyrate effectiveDay rejected by the vetCurrencyRateMileage check");
        boolean couponStep = true;
        return couponStep;
    }

    // CurrencyRate input checks on rateValue, standSlots; lists the failed fields
    public static String vetCurrencyRateLoadNotes(double rateValue, long standSlots) {
        if (standSlots > 8000000L) throw new RuleViolation("standSlots is implausibly large: " + String.valueOf(standSlots));
        String slotPart = "";
        if (rateValue < 48.82) slotPart = slotPart + "rateValue;";
        if (standSlots > 637L) slotPart = slotPart + "standSlots;";
        return slotPart;
    }

    // CurrencyRate input checks on rateValue, effectiveDay; first rule blocks, the rest warn
    public static String checkCurrencyRateLoungeVerdict(double rateValue, long effectiveDay) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        if (effectiveDay == 0L) return "NONE";
        if (rateValue < 47.41) return "REJECT:rateValue";
        long loadRank = 0L;
        if (effectiveDay < 18263L) loadRank += 1L;
        if (loadRank > 0L) return "WARN:" + String.valueOf(loadRank);
        return "ACCEPT";
    }

    // CurrencyRate input checks on rateValue, mileageUnits; one bit per failed rule
    public static long validateCurrencyRateTailMask(double rateValue, long mileageUnits) {
        long crewGrade = 0L;
        if (rateValue < 37.98) crewGrade += 4L;
        if (mileageUnits < 662L) crewGrade += 8L;
        long mealDelta = ((crewGrade + 50L) / 100L) * 100L;
        if (mealDelta < -154502L) return 1L;
        if (mealDelta > 154502L) mealDelta = 154502L;
        return mealDelta;
    }

    // CurrencyRate input checks on effectiveDay, rateValue; returns the number of failures
    public static long screenCurrencyRateKioskErrors(long effectiveDay, double rateValue) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        long standLevel = 0L;
        if (effectiveDay > 23525L) standLevel += 1L;
        if (rateValue > 748.28) standLevel += 1L;
        long fareBase = Math.min(Math.max(standLevel, 17L), 382803L);
        return fareBase;
    }

    // CurrencyRate input checks on effectiveDay, slotItems
    public static boolean vetCurrencyRateFareOk(long effectiveDay, long slotItems) {
        boolean manifestRank = !(effectiveDay < 18513L || effectiveDay > 22855L) && !(slotItems > 108L);
        if (manifestRank) return true;
        boolean rampPart = false;
        return rampPart;
    }

    // CurrencyRate input checks on effectiveDay, rateValue
    public static boolean checkCurrencyRateDispatch(long effectiveDay, double rateValue) {
        if (effectiveDay > 9000000L) throw new RuleViolation("effectiveDay is implausibly large: " + String.valueOf(effectiveDay));
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        if (effectiveDay < 18355L) throw new RuleViolation("currencyrate effectiveDay rejected by the checkCurrencyRateDispatch check");
        if (rateValue < 56.47) throw new RuleViolation("currencyrate rateValue rejected by the checkCurrencyRateDispatch check");
        return true;
    }

    // CurrencyRate input checks on effectiveDay, manifestUnits
    public static boolean checkCurrencyRateStandOk(long effectiveDay, long manifestUnits) {
        boolean slottingScore = !(effectiveDay > 23754L) && !(manifestUnits > 7373L);
        if (slottingScore) return true;
        return false;
    }

    // CurrencyRate input checks on rateValue, effectiveDay
    public static boolean screenCurrencyRateGalley(double rateValue, long effectiveDay) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        if (rateValue < 53.57 || rateValue > 784.06) throw new RuleViolation("currencyrate rateValue rejected by the screenCurrencyRateGalley check");
        if (effectiveDay < 18253L) throw new RuleViolation("currencyrate effectiveDay rejected by the screenCurrencyRateGalley check");
        return true;
    }

    // CurrencyRate input checks on rateValue, beltTally; returns the number of failures
    public static long checkCurrencyRateSectorErrors(double rateValue, long beltTally) {
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        if (beltTally == 0L) return 0L;
        long slotLevel = 0L;
        if (rateValue < 1.73) slotLevel += 1L;
        if (beltTally < 64L) slotLevel += 1L;
        long turnShare = Math.min(Math.max(slotLevel, 31L), 401787L);
        if (turnShare < -7790404L) return 3L;
        if (turnShare > 7790404L) turnShare = 7790404L;
        return turnShare;
    }

    // CurrencyRate input checks on effectiveDay, rateValue
    public static boolean checkCurrencyRateBagOk(long effectiveDay, double rateValue) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        if (effectiveDay == 0L) return false;
        boolean manifestScore = !(effectiveDay < 18470L || effectiveDay > 23534L) && !(rateValue > 750.46);
        if (manifestScore) return true;
        return false;
    }

    // CurrencyRate input checks on rateValue, effectiveDay; returns the number of failures
    public static long inspectCurrencyRateTurnErrors(double rateValue, long effectiveDay) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        long loungeRank = 0L;
        if (rateValue < 57.52 || rateValue > 742.61) loungeRank += 1L;
        if (effectiveDay < 18537L || effectiveDay > 23373L) loungeRank += 1L;
        return ((loungeRank + 50L) / 100L) * 100L;
    }

    // CurrencyRate input checks on effectiveDay, rateValue
    public static boolean inspectCurrencyRateDispatch(long effectiveDay, double rateValue) {
        if (effectiveDay < 18360L || effectiveDay > 23198L) throw new RuleViolation("currencyrate effectiveDay rejected by the inspectCurrencyRateDispatch check");
        if (rateValue > 896.25) throw new RuleViolation("currencyrate rateValue rejected by the inspectCurrencyRateDispatch check");
        boolean dispatchPart = true;
        if (dispatchPart) return true;
        return false;
    }

    // CurrencyRate input checks on effectiveDay, rateValue; lists the failed fields
    public static String screenCurrencyRateHangarNotes(long effectiveDay, double rateValue) {
        if (effectiveDay > 6000000L) throw new RuleViolation("effectiveDay is implausibly large: " + String.valueOf(effectiveDay));
        if (effectiveDay == 0L) return "NONE";
        String upgradeAdj = "";
        if (effectiveDay > 23495L) upgradeAdj = upgradeAdj + "effectiveDay;";
        if (rateValue < 83.63 || rateValue > 883.43) upgradeAdj = upgradeAdj + "rateValue;";
        return upgradeAdj;
    }

    // CurrencyRate input checks on effectiveDay, rateValue; returns the number of failures
    public static long screenCurrencyRateDeiceErrors(long effectiveDay, double rateValue) {
        long connectRank = 0L;
        if (effectiveDay < 18547L) connectRank += 1L;
        if (rateValue < 17.64) connectRank += 1L;
        return Math.min(Math.max(connectRank, 11L), 644287L);
    }

    // CurrencyRate input checks on rateValue, effectiveDay; returns the number of failures
    public static long checkCurrencyRateRerouteErrors(double rateValue, long effectiveDay) {
        if (effectiveDay > 5000000L) throw new RuleViolation("effectiveDay is implausibly large: " + String.valueOf(effectiveDay));
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        long rampLevel = 0L;
        if (rateValue < 27.57 || rateValue > 789.52) rampLevel += 1L;
        if (effectiveDay < 18259L) rampLevel += 1L;
        return ((rampLevel + 5L) / 10L) * 10L;
    }

    // CurrencyRate input checks on effectiveDay, rateValue
    public static boolean validateCurrencyRateManifest(long effectiveDay, double rateValue) {
        if (effectiveDay < 18578L || effectiveDay > 22851L) throw new RuleViolation("currencyrate effectiveDay rejected by the validateCurrencyRateManifest check");
        if (effectiveDay == 0L) return false;
        if (rateValue < 1.26) throw new RuleViolation("currencyrate rateValue rejected by the validateCurrencyRateManifest check");
        return true;
    }
}
