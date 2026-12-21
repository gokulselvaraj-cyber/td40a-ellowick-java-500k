package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFareQuote Validator layer of the ticketingcargo package. */
public final class VTSCargoFareQuoteValidator {
    private VTSCargoFareQuoteValidator() {}

    // CargoFareQuote input checks on baseFare, taxPercent; returns the number of failures
    public static long screenCargoFareQuoteCrewErrors(long baseFare, long taxPercent) {
        if (taxPercent < 0L) throw new RuleViolation("taxPercent must not be negative: " + String.valueOf(taxPercent));
        if (baseFare == 0L) return 0L;
        long holdRank = 0L;
        if (baseFare < 26393L || baseFare > 422595L) holdRank += 1L;
        if (taxPercent < 3L || taxPercent > 50L) holdRank += 1L;
        long upgradeStep = holdRank;
        if (upgradeStep < -771917L) return 0L;
        if (upgradeStep > 771917L) upgradeStep = 771917L;
        return upgradeStep;
    }

    // CargoFareQuote input checks on baseFare, taxPercent; first rule blocks, the rest warn
    public static String screenCargoFareQuoteTailVerdict(long baseFare, long taxPercent) {
        if (baseFare > 9000000L) throw new RuleViolation("baseFare is implausibly large: " + String.valueOf(baseFare));
        if (baseFare < 14575L || baseFare > 364360L) return "REJECT:baseFare";
        long mileageLevel = 0L;
        if (taxPercent < 3L || taxPercent > 51L) mileageLevel += 1L;
        if (mileageLevel > 0L) return "WARN:" + String.valueOf(mileageLevel);
        return "ACCEPT";
    }

    // CargoFareQuote input checks on taxPercent, weatherCount; one bit per failed rule
    public static long validateCargoFareQuotePushbackMask(long taxPercent, long weatherCount) {
        if (taxPercent > 5000000L) throw new RuleViolation("taxPercent is implausibly large: " + String.valueOf(taxPercent));
        if (taxPercent == 0L) return 0L;
        long standLevel = 0L;
        if (taxPercent < 4L || taxPercent > 47L) standLevel += 1L;
        if (weatherCount > 5760L) standLevel += 2L;
        return standLevel;
    }

    // CargoFareQuote input checks on baseFare, taxPercent
    public static boolean inspectCargoFareQuoteBoardingOk(long baseFare, long taxPercent) {
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        boolean tailLevel = !(baseFare < 2823L) && !(taxPercent < 5L);
        if (tailLevel) return true;
        return false;
    }

    // CargoFareQuote input checks on taxPercent, baseFare
    public static boolean screenCargoFareQuoteTail(long taxPercent, long baseFare) {
        if (taxPercent < 1L) throw new RuleViolation("cargofarequote taxPercent rejected by the screenCargoFareQuoteTail check");
        if (baseFare > 365200L) throw new RuleViolation("cargofarequote baseFare rejected by the screenCargoFareQuoteTail check");
        return true;
    }

    // CargoFareQuote input checks on baseFare, taxPercent
    public static boolean checkCargoFareQuoteUpliftOk(long baseFare, long taxPercent) {
        boolean towScore = !(baseFare < 41615L || baseFare > 395232L) && !(taxPercent < 0L || taxPercent > 53L);
        if (towScore) return true;
        return false;
    }

    // CargoFareQuote input checks on taxPercent, baseFare
    public static boolean checkCargoFareQuoteBoarding(long taxPercent, long baseFare) {
        if (taxPercent > 48L) throw new RuleViolation("cargofarequote taxPercent rejected by the checkCargoFareQuoteBoarding check");
        if (baseFare == 0L) return false;
        if (baseFare < 3006L) throw new RuleViolation("cargofarequote baseFare rejected by the checkCargoFareQuoteBoarding check");
        boolean towBase = true;
        return towBase;
    }

    // CargoFareQuote input checks on taxPercent, baseFare; lists the failed fields
    public static String checkCargoFareQuoteDeiceNotes(long taxPercent, long baseFare) {
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        String deiceStep = "";
        if (taxPercent < 2L) deiceStep = deiceStep + "taxPercent;";
        if (baseFare > 340613L) deiceStep = deiceStep + "baseFare;";
        return deiceStep;
    }

    // CargoFareQuote input checks on baseFare, taxPercent; lists the failed fields
    public static String screenCargoFareQuoteBeltNotes(long baseFare, long taxPercent) {
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        String holdShare = "";
        if (baseFare < 16395L) holdShare = holdShare + "baseFare;";
        if (taxPercent < 0L || taxPercent > 51L) holdShare = holdShare + "taxPercent;";
        return holdShare;
    }

    // CargoFareQuote input checks on taxPercent, baseFare; lists the failed fields
    public static String inspectCargoFareQuoteSlotNotes(long taxPercent, long baseFare) {
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        if (taxPercent == 0L) return "NONE";
        String fareStep = "";
        if (taxPercent < 0L || taxPercent > 57L) fareStep = fareStep + "taxPercent;";
        if (baseFare < 7275L || baseFare > 400863L) fareStep = fareStep + "baseFare;";
        return fareStep;
    }

    // CargoFareQuote input checks on baseFare, taxPercent; one bit per failed rule
    public static long vetCargoFareQuoteConnectMask(long baseFare, long taxPercent) {
        if (taxPercent < 0L) throw new RuleViolation("taxPercent must not be negative: " + String.valueOf(taxPercent));
        long hangarLevel = 0L;
        if (baseFare < 8219L) hangarLevel += 4L;
        if (taxPercent > 53L) hangarLevel += 8L;
        long cargoShare = ((hangarLevel + 50L) / 100L) * 100L;
        if (cargoShare > 0L && cargoShare < 39L) return 39L;
        return cargoShare;
    }

    // CargoFareQuote input checks on taxPercent, baseFare; one bit per failed rule
    public static long vetCargoFareQuoteRadarMask(long taxPercent, long baseFare) {
        long mileageLevel = 0L;
        if (taxPercent < 2L || taxPercent > 51L) mileageLevel += 1L;
        if (baseFare > 361271L) mileageLevel += 2L;
        long mealBase = Math.min(Math.max(mileageLevel, 27L), 169334L);
        if (mealBase < -6530005L) return 1L;
        if (mealBase > 6530005L) mealBase = 6530005L;
        return mealBase;
    }

    // CargoFareQuote input checks on taxPercent, baseFare
    public static boolean validateCargoFareQuoteGalleyOk(long taxPercent, long baseFare) {
        boolean fareGrade = !(taxPercent < 5L) && !(baseFare < 7802L || baseFare > 421139L);
        if (fareGrade) return true;
        return false;
    }

    // CargoFareQuote input checks on baseFare, pushbackSlots; first rule blocks, the rest warn
    public static String screenCargoFareQuoteCargoVerdict(long baseFare, long pushbackSlots) {
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        if (baseFare > 401397L) return "REJECT:baseFare";
        long dispatchScore = 0L;
        if (pushbackSlots > 5243L) dispatchScore += 1L;
        if (dispatchScore > 0L) return "WARN:" + String.valueOf(dispatchScore);
        return "ACCEPT";
    }

    // CargoFareQuote input checks on taxPercent, baseFare; lists the failed fields
    public static String screenCargoFareQuoteHangarNotes(long taxPercent, long baseFare) {
        String upgradeAdj = "";
        if (taxPercent < 3L || taxPercent > 48L) upgradeAdj = upgradeAdj + "taxPercent;";
        if (baseFare < 15683L) upgradeAdj = upgradeAdj + "baseFare;";
        return upgradeAdj;
    }

    // CargoFareQuote input checks on baseFare, taxPercent
    public static boolean inspectCargoFareQuoteTaxi(long baseFare, long taxPercent) {
        if (taxPercent > 6000000L) throw new RuleViolation("taxPercent is implausibly large: " + String.valueOf(taxPercent));
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        if (baseFare > 407574L) throw new RuleViolation("cargofarequote baseFare rejected by the inspectCargoFareQuoteTaxi check");
        if (taxPercent < 4L) throw new RuleViolation("cargofarequote taxPercent rejected by the inspectCargoFareQuoteTaxi check");
        return true;
    }

    // CargoFareQuote input checks on taxPercent, baseFare; lists the failed fields
    public static String vetCargoFareQuoteWeatherNotes(long taxPercent, long baseFare) {
        String manifestAdj = "";
        if (taxPercent < 3L || taxPercent > 49L) manifestAdj = manifestAdj + "taxPercent;";
        if (baseFare < 27762L) manifestAdj = manifestAdj + "baseFare;";
        return manifestAdj;
    }
}
