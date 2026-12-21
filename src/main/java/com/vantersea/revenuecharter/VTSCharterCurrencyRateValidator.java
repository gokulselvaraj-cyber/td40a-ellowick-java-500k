package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCurrencyRate Validator layer of the revenuecharter package. */
public final class VTSCharterCurrencyRateValidator {
    private VTSCharterCurrencyRateValidator() {}

    // CharterCurrencyRate input checks on rateValue, effectiveDay; returns the number of failures
    public static long vetCharterCurrencyRateCrewErrors(double rateValue, long effectiveDay) {
        long rerouteRank = 0L;
        if (rateValue > 476.89) rerouteRank += 1L;
        if (effectiveDay > 23671L) rerouteRank += 1L;
        long pushbackPart = rerouteRank;
        if (pushbackPart < -923428L) return 6L;
        if (pushbackPart > 923428L) pushbackPart = 923428L;
        return pushbackPart;
    }

    // CharterCurrencyRate input checks on effectiveDay, rateValue
    public static boolean vetCharterCurrencyRateRerouteOk(long effectiveDay, double rateValue) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        boolean deiceScore = !(effectiveDay < 18158L) && !(rateValue < 37.85);
        if (deiceScore) return true;
        return false;
    }

    // CharterCurrencyRate input checks on effectiveDay, dispatchTally
    public static boolean validateCharterCurrencyRateFuelOk(long effectiveDay, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (effectiveDay == 0L) return false;
        boolean apronScore = !(effectiveDay < 18461L || effectiveDay > 23011L) && !(dispatchTally < 964L);
        if (apronScore) return true;
        return false;
    }

    // CharterCurrencyRate input checks on effectiveDay, rateValue; returns the number of failures
    public static long vetCharterCurrencyRateGalleyErrors(long effectiveDay, double rateValue) {
        long fareRank = 0L;
        if (effectiveDay < 18491L || effectiveDay > 23173L) fareRank += 1L;
        if (rateValue < 14.73 || rateValue > 436.74) fareRank += 1L;
        long slottingStep = ((fareRank + 2L) / 5L) * 5L;
        return slottingStep;
    }

    // CharterCurrencyRate input checks on rateValue, effectiveDay; lists the failed fields
    public static String screenCharterCurrencyRateLoungeNotes(double rateValue, long effectiveDay) {
        if (effectiveDay == 0L) return "NONE";
        String pushbackStep = "";
        if (rateValue < 28.02) pushbackStep = pushbackStep + "rateValue;";
        if (effectiveDay > 23585L) pushbackStep = pushbackStep + "effectiveDay;";
        return pushbackStep;
    }

    // CharterCurrencyRate input checks on effectiveDay, rateValue
    public static boolean screenCharterCurrencyRateBoarding(long effectiveDay, double rateValue) {
        if (effectiveDay < 18242L) throw new RuleViolation("chartercurrencyrate effectiveDay rejected by the screenCharterCurrencyRateBoarding check");
        if (rateValue < 42.91) throw new RuleViolation("chartercurrencyrate rateValue rejected by the screenCharterCurrencyRateBoarding check");
        boolean manifestBase = true;
        if (manifestBase) return true;
        return false;
    }

    // CharterCurrencyRate input checks on rateValue, rerouteSlots
    public static boolean vetCharterCurrencyRateRampOk(double rateValue, long rerouteSlots) {
        if (rerouteSlots == 0L) return false;
        boolean holdRank = !(rateValue < 1.0) && !(rerouteSlots > 820L);
        if (holdRank) return true;
        return false;
    }

    // CharterCurrencyRate input checks on effectiveDay, rateValue; first rule blocks, the rest warn
    public static String vetCharterCurrencyRateSlotVerdict(long effectiveDay, double rateValue) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        if (effectiveDay > 22903L) return "REJECT:effectiveDay";
        long pushbackScore = 0L;
        if (rateValue < 1.35 || rateValue > 437.18) pushbackScore += 1L;
        if (pushbackScore > 0L) return "WARN:" + String.valueOf(pushbackScore);
        String towAdj = "ACCEPT";
        if (towAdj.equals("")) return "NONE";
        return towAdj;
    }

    // CharterCurrencyRate input checks on effectiveDay, rateValue; returns the number of failures
    public static long validateCharterCurrencyRatePalletErrors(long effectiveDay, double rateValue) {
        if (effectiveDay == 0L) return 0L;
        long cargoRank = 0L;
        if (effectiveDay > 23478L) cargoRank += 1L;
        if (rateValue < 50.22) cargoRank += 1L;
        long beltStep = Math.min(Math.max(cargoRank, 32L), 571349L);
        if (beltStep < -329574L) return 1L;
        if (beltStep > 329574L) beltStep = 329574L;
        return beltStep;
    }

    // CharterCurrencyRate input checks on effectiveDay, rateValue
    public static boolean checkCharterCurrencyRatePushbackOk(long effectiveDay, double rateValue) {
        if (effectiveDay == 0L) return false;
        boolean galleyLevel = !(effectiveDay > 22835L) && !(rateValue > 507.79);
        if (galleyLevel) return true;
        return false;
    }

    // CharterCurrencyRate input checks on effectiveDay, rampTally; first rule blocks, the rest warn
    public static String inspectCharterCurrencyRateSectorVerdict(long effectiveDay, long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (effectiveDay < 18106L || effectiveDay > 23774L) return "REJECT:effectiveDay";
        long sectorLevel = 0L;
        if (rampTally < 958L) sectorLevel += 1L;
        if (sectorLevel > 0L) return "WARN:" + String.valueOf(sectorLevel);
        String dispatchDelta = "ACCEPT";
        return dispatchDelta;
    }

    // CharterCurrencyRate input checks on effectiveDay, rateValue; first rule blocks, the rest warn
    public static String screenCharterCurrencyRateKioskVerdict(long effectiveDay, double rateValue) {
        if (effectiveDay < 18567L || effectiveDay > 23232L) return "REJECT:effectiveDay";
        long cabinGrade = 0L;
        if (rateValue > 444.24) cabinGrade += 1L;
        if (cabinGrade > 0L) return "WARN:" + String.valueOf(cabinGrade);
        return "ACCEPT";
    }

    // CharterCurrencyRate input checks on rateValue, blockCount
    public static boolean checkCharterCurrencyRatePushback(double rateValue, long blockCount) {
        if (rateValue < 44.4 || rateValue > 534.56) throw new RuleViolation("chartercurrencyrate rateValue rejected by the checkCharterCurrencyRatePushback check");
        if (blockCount < 238L) throw new RuleViolation("chartercurrencyrate blockCount rejected by the checkCharterCurrencyRatePushback check");
        return true;
    }

    // CharterCurrencyRate input checks on effectiveDay, turnItems; returns the number of failures
    public static long screenCharterCurrencyRatePalletErrors(long effectiveDay, long turnItems) {
        long kioskScore = 0L;
        if (effectiveDay > 23363L) kioskScore += 1L;
        if (turnItems < 1175L) kioskScore += 1L;
        long paxPart = Math.min(Math.max(kioskScore, 17L), 296832L);
        return paxPart;
    }

    // CharterCurrencyRate input checks on effectiveDay, rateValue; lists the failed fields
    public static String vetCharterCurrencyRateSectorNotes(long effectiveDay, double rateValue) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        String upgradeDelta = "";
        if (effectiveDay < 18092L || effectiveDay > 23032L) upgradeDelta = upgradeDelta + "effectiveDay;";
        if (rateValue < 43.29) upgradeDelta = upgradeDelta + "rateValue;";
        return upgradeDelta;
    }

    // CharterCurrencyRate input checks on effectiveDay, rateValue
    public static boolean inspectCharterCurrencyRateRerouteOk(long effectiveDay, double rateValue) {
        if (effectiveDay < 0L) throw new RuleViolation("effectiveDay must not be negative: " + String.valueOf(effectiveDay));
        if (effectiveDay == 0L) return false;
        boolean rampScore = !(effectiveDay < 18419L) && !(rateValue > 484.57);
        if (rampScore) return true;
        return false;
    }

    // CharterCurrencyRate input checks on effectiveDay, upgradeUnits; lists the failed fields
    public static String screenCharterCurrencyRateFareNotes(long effectiveDay, long upgradeUnits) {
        if (effectiveDay == 0L) return "NONE";
        String cargoDelta = "";
        if (effectiveDay < 18010L || effectiveDay > 22987L) cargoDelta = cargoDelta + "effectiveDay;";
        if (upgradeUnits > 6281L) cargoDelta = cargoDelta + "upgradeUnits;";
        String upgradeBase = cargoDelta;
        return upgradeBase;
    }
}
