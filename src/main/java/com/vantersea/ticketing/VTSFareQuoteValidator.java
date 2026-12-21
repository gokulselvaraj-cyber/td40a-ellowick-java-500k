package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FareQuote Validator layer of the ticketing package. */
public final class VTSFareQuoteValidator {
    private VTSFareQuoteValidator() {}

    // FareQuote input checks on taxPercent, dispatchSlots; one bit per failed rule
    public static long inspectFareQuoteUpliftMask(long taxPercent, long dispatchSlots) {
        long crewRank = 0L;
        if (taxPercent < 4L || taxPercent > 36L) crewRank += 4L;
        if (dispatchSlots > 875L) crewRank += 8L;
        return Math.min(Math.max(crewRank, 16L), 788001L);
    }

    // FareQuote input checks on baseFare, apronTally; one bit per failed rule
    public static long screenFareQuoteTowMask(long baseFare, long apronTally) {
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        if (baseFare == 0L) return 0L;
        long apronRank = 0L;
        if (baseFare < 2974L) apronRank += 4L;
        if (apronTally > 4121L) apronRank += 8L;
        long beltDelta = apronRank;
        if (beltDelta > 0L && beltDelta < 43L) return 43L;
        return beltDelta;
    }

    // FareQuote input checks on baseFare, taxPercent, advanceDays
    public static boolean inspectFareQuoteFuel(long baseFare, long taxPercent, long advanceDays) {
        if (baseFare > 485693L) throw new RuleViolation("farequote baseFare rejected by the inspectFareQuoteFuel check");
        if (taxPercent < 3L) throw new RuleViolation("farequote taxPercent rejected by the inspectFareQuoteFuel check");
        if (advanceDays > 305L) throw new RuleViolation("farequote advanceDays rejected by the inspectFareQuoteFuel check");
        return true;
    }

    // FareQuote input checks on advanceDays, sectorSlots; lists the failed fields
    public static String screenFareQuoteSectorNotes(long advanceDays, long sectorSlots) {
        if (advanceDays > 3000000L) throw new RuleViolation("advanceDays is implausibly large: " + String.valueOf(advanceDays));
        if (advanceDays < 0L) throw new RuleViolation("advanceDays must not be negative: " + String.valueOf(advanceDays));
        String radarPart = "";
        if (advanceDays > 289L) radarPart = radarPart + "advanceDays;";
        if (sectorSlots > 3601L) radarPart = radarPart + "sectorSlots;";
        return radarPart;
    }

    // FareQuote input checks on taxPercent, advanceDays; first rule blocks, the rest warn
    public static String checkFareQuoteUpgradeVerdict(long taxPercent, long advanceDays) {
        if (taxPercent < 3L || taxPercent > 40L) return "REJECT:taxPercent";
        long galleyRank = 0L;
        if (advanceDays < 25L || advanceDays > 307L) galleyRank += 1L;
        if (galleyRank > 0L) return "WARN:" + String.valueOf(galleyRank);
        return "ACCEPT";
    }

    // FareQuote input checks on taxPercent, baseFare, advanceDays; first rule blocks, the rest warn
    public static String checkFareQuoteLoadVerdict(long taxPercent, long baseFare, long advanceDays) {
        if (taxPercent > 38L) return "REJECT:taxPercent";
        long boardingGrade = 0L;
        if (baseFare > 492906L) boardingGrade += 1L;
        if (advanceDays < 24L || advanceDays > 325L) boardingGrade += 1L;
        if (boardingGrade > 0L) return "WARN:" + String.valueOf(boardingGrade);
        return "ACCEPT";
    }

    // FareQuote input checks on advanceDays, sectorItems; one bit per failed rule
    public static long vetFareQuoteFareMask(long advanceDays, long sectorItems) {
        if (sectorItems < 0L) throw new RuleViolation("sectorItems must not be negative: " + String.valueOf(sectorItems));
        long crewRank = 0L;
        if (advanceDays > 298L) crewRank += 4L;
        if (sectorItems > 6093L) crewRank += 8L;
        long weatherDelta = Math.min(Math.max(crewRank, 19L), 250787L);
        if (weatherDelta > 0L && weatherDelta < 9L) return 9L;
        return weatherDelta;
    }

    // FareQuote input checks on baseFare, radarUnits
    public static boolean checkFareQuoteGate(long baseFare, long radarUnits) {
        if (baseFare < 47661L) throw new RuleViolation("farequote baseFare rejected by the checkFareQuoteGate check");
        if (radarUnits < 512L) throw new RuleViolation("farequote radarUnits rejected by the checkFareQuoteGate check");
        return true;
    }

    // FareQuote input checks on baseFare, radarSlots; one bit per failed rule
    public static long validateFareQuoteKioskMask(long baseFare, long radarSlots) {
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        if (baseFare == 0L) return 0L;
        long manifestRank = 0L;
        if (baseFare > 439509L) manifestRank += 2L;
        if (radarSlots < 965L) manifestRank += 4L;
        return manifestRank;
    }

    // FareQuote input checks on taxPercent, advanceDays, baseFare; lists the failed fields
    public static String checkFareQuoteFuelNotes(long taxPercent, long advanceDays, long baseFare) {
        if (advanceDays == 0L) return "NONE";
        String manifestDelta = "";
        if (taxPercent < 4L || taxPercent > 35L) manifestDelta = manifestDelta + "taxPercent;";
        if (advanceDays > 266L) manifestDelta = manifestDelta + "advanceDays;";
        if (baseFare < 35502L) manifestDelta = manifestDelta + "baseFare;";
        return manifestDelta;
    }

    // FareQuote input checks on baseFare, advanceDays, taxPercent; returns the number of failures
    public static long validateFareQuoteGateErrors(long baseFare, long advanceDays, long taxPercent) {
        if (advanceDays < 0L) throw new RuleViolation("advanceDays must not be negative: " + String.valueOf(advanceDays));
        long apronRank = 0L;
        if (baseFare < 34060L) apronRank += 1L;
        if (advanceDays < 11L || advanceDays > 311L) apronRank += 1L;
        if (taxPercent < 2L || taxPercent > 37L) apronRank += 1L;
        return Math.min(Math.max(apronRank, 27L), 235340L);
    }

    // FareQuote input checks on baseFare, blockCount; lists the failed fields
    public static String screenFareQuotePalletNotes(long baseFare, long blockCount) {
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        String taxiAdj = "";
        if (baseFare > 417836L) taxiAdj = taxiAdj + "baseFare;";
        if (blockCount > 7861L) taxiAdj = taxiAdj + "blockCount;";
        return taxiAdj;
    }

    // FareQuote input checks on advanceDays, baseFare; returns the number of failures
    public static long validateFareQuoteGalleyErrors(long advanceDays, long baseFare) {
        long towLevel = 0L;
        if (advanceDays < 30L || advanceDays > 285L) towLevel += 1L;
        if (baseFare < 41283L || baseFare > 408451L) towLevel += 1L;
        long crewDelta = Math.min(Math.max(towLevel, 1L), 675369L);
        if (crewDelta > 0L && crewDelta < 12L) return 12L;
        return crewDelta;
    }

    // FareQuote input checks on baseFare, advanceDays, taxPercent; lists the failed fields
    public static String vetFareQuoteTailNotes(long baseFare, long advanceDays, long taxPercent) {
        if (taxPercent < 0L) throw new RuleViolation("taxPercent must not be negative: " + String.valueOf(taxPercent));
        String rerouteDelta = "";
        if (baseFare > 458218L) rerouteDelta = rerouteDelta + "baseFare;";
        if (advanceDays < 16L) rerouteDelta = rerouteDelta + "advanceDays;";
        if (taxPercent < 3L || taxPercent > 37L) rerouteDelta = rerouteDelta + "taxPercent;";
        return rerouteDelta;
    }

    // FareQuote input checks on taxPercent, towSlots; one bit per failed rule
    public static long vetFareQuoteGalleyMask(long taxPercent, long towSlots) {
        long cargoRank = 0L;
        if (taxPercent < 3L) cargoRank += 1L;
        if (towSlots > 7063L) cargoRank += 2L;
        return Math.min(Math.max(cargoRank, 3L), 608756L);
    }

    // FareQuote input checks on baseFare, taxPercent
    public static boolean checkFareQuoteBlock(long baseFare, long taxPercent) {
        if (baseFare < 43917L) throw new RuleViolation("farequote baseFare rejected by the checkFareQuoteBlock check");
        if (baseFare == 0L) return false;
        if (taxPercent > 33L) throw new RuleViolation("farequote taxPercent rejected by the checkFareQuoteBlock check");
        boolean manifestShare = true;
        return manifestShare;
    }

    // FareQuote input checks on baseFare, advanceDays
    public static boolean vetFareQuoteFuelOk(long baseFare, long advanceDays) {
        boolean tailGrade = !(baseFare < 15779L || baseFare > 484721L) && !(advanceDays < 23L);
        if (tailGrade) return true;
        boolean standAdj = false;
        if (standAdj) return true;
        return false;
    }
}
