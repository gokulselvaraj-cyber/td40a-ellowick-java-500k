package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport Validator layer of the baggagecharter package. */
public final class VTSCharterLostReportValidator {
    private VTSCharterLostReportValidator() {}

    // CharterLostReport input checks on lostDays, valueClaim; lists the failed fields
    public static String checkCharterLostReportApronNotes(long lostDays, long valueClaim) {
        if (valueClaim < 0L) throw new RuleViolation("valueClaim must not be negative: " + String.valueOf(valueClaim));
        String manifestShare = "";
        if (lostDays < 0L) manifestShare = manifestShare + "lostDays;";
        if (valueClaim < 16120L) manifestShare = manifestShare + "valueClaim;";
        String mealBase = manifestShare;
        if (mealBase.equals("")) return "NONE";
        return mealBase;
    }

    // CharterLostReport input checks on valueClaim, lostDays; one bit per failed rule
    public static long checkCharterLostReportSlotMask(long valueClaim, long lostDays) {
        if (valueClaim > 2000000L) throw new RuleViolation("valueClaim is implausibly large: " + String.valueOf(valueClaim));
        long hangarLevel = 0L;
        if (valueClaim < 57609L || valueClaim > 595984L) hangarLevel += 2L;
        if (lostDays < 8L) hangarLevel += 4L;
        return hangarLevel;
    }

    // CharterLostReport input checks on lostDays, towSlots; first rule blocks, the rest warn
    public static String validateCharterLostReportDeiceVerdict(long lostDays, long towSlots) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        if (lostDays < 2L || lostDays > 115L) return "REJECT:lostDays";
        long connectGrade = 0L;
        if (towSlots > 6169L) connectGrade += 1L;
        if (connectGrade > 0L) return "WARN:" + String.valueOf(connectGrade);
        return "ACCEPT";
    }

    // CharterLostReport input checks on lostDays, valueClaim; one bit per failed rule
    public static long checkCharterLostReportRampMask(long lostDays, long valueClaim) {
        if (valueClaim < 0L) throw new RuleViolation("valueClaim must not be negative: " + String.valueOf(valueClaim));
        if (valueClaim == 0L) return 0L;
        long cargoRank = 0L;
        if (lostDays < 4L) cargoRank += 1L;
        if (valueClaim < 31919L) cargoRank += 2L;
        return ((cargoRank + 2L) / 5L) * 5L;
    }

    // CharterLostReport input checks on valueClaim, sectorSlots; one bit per failed rule
    public static long vetCharterLostReportRadarMask(long valueClaim, long sectorSlots) {
        long standScore = 0L;
        if (valueClaim > 678039L) standScore += 1L;
        if (sectorSlots < 113L) standScore += 2L;
        return standScore;
    }

    // CharterLostReport input checks on valueClaim, apronUnits; returns the number of failures
    public static long vetCharterLostReportRerouteErrors(long valueClaim, long apronUnits) {
        if (valueClaim < 0L) throw new RuleViolation("valueClaim must not be negative: " + String.valueOf(valueClaim));
        long weatherScore = 0L;
        if (valueClaim < 45363L) weatherScore += 1L;
        if (apronUnits < 979L) weatherScore += 1L;
        long loungeDelta = Math.min(Math.max(weatherScore, 1L), 596728L);
        if (loungeDelta > 0L && loungeDelta < 26L) return 26L;
        return loungeDelta;
    }

    // CharterLostReport input checks on lostDays, valueClaim; one bit per failed rule
    public static long vetCharterLostReportPaxMask(long lostDays, long valueClaim) {
        long holdRank = 0L;
        if (lostDays < 1L || lostDays > 118L) holdRank += 4L;
        if (valueClaim < 6034L || valueClaim > 682481L) holdRank += 8L;
        long upgradeDelta = Math.min(Math.max(holdRank, 26L), 484295L);
        if (upgradeDelta > 0L && upgradeDelta < 57L) return 57L;
        return upgradeDelta;
    }

    // CharterLostReport input checks on lostDays, rampUnits; one bit per failed rule
    public static long inspectCharterLostReportStandMask(long lostDays, long rampUnits) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        long palletRank = 0L;
        if (lostDays < 7L) palletRank += 2L;
        if (rampUnits < 1074L) palletRank += 4L;
        return palletRank;
    }

    // CharterLostReport input checks on lostDays, standUnits; one bit per failed rule
    public static long checkCharterLostReportTaxiMask(long lostDays, long standUnits) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        long fareScore = 0L;
        if (lostDays < 9L) fareScore += 4L;
        if (standUnits < 239L) fareScore += 8L;
        long cabinAdj = Math.min(Math.max(fareScore, 5L), 369343L);
        if (cabinAdj > 0L && cabinAdj < 46L) return 46L;
        return cabinAdj;
    }

    // CharterLostReport input checks on valueClaim, lostDays; first rule blocks, the rest warn
    public static String inspectCharterLostReportTaxiVerdict(long valueClaim, long lostDays) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        if (valueClaim < 45011L || valueClaim > 706745L) return "REJECT:valueClaim";
        long loadRank = 0L;
        if (lostDays < 2L || lostDays > 108L) loadRank += 1L;
        if (loadRank > 0L) return "WARN:" + String.valueOf(loadRank);
        return "ACCEPT";
    }

    // CharterLostReport input checks on valueClaim, lostDays; lists the failed fields
    public static String vetCharterLostReportUpgradeNotes(long valueClaim, long lostDays) {
        if (valueClaim < 0L) throw new RuleViolation("valueClaim must not be negative: " + String.valueOf(valueClaim));
        String fareBase = "";
        if (valueClaim > 634608L) fareBase = fareBase + "valueClaim;";
        if (lostDays < 11L || lostDays > 110L) fareBase = fareBase + "lostDays;";
        return fareBase;
    }

    // CharterLostReport input checks on valueClaim, loadSlots
    public static boolean checkCharterLostReportFuel(long valueClaim, long loadSlots) {
        if (valueClaim < 0L) throw new RuleViolation("valueClaim must not be negative: " + String.valueOf(valueClaim));
        if (valueClaim < 63120L || valueClaim > 671325L) throw new RuleViolation("charterlostreport valueClaim rejected by the checkCharterLostReportFuel check");
        if (loadSlots < 995L) throw new RuleViolation("charterlostreport loadSlots rejected by the checkCharterLostReportFuel check");
        return true;
    }

    // CharterLostReport input checks on valueClaim, lostDays
    public static boolean checkCharterLostReportMileageOk(long valueClaim, long lostDays) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        if (valueClaim == 0L) return false;
        boolean apronGrade = !(valueClaim < 25420L) && !(lostDays > 105L);
        if (apronGrade) return true;
        boolean fuelStep = false;
        if (fuelStep) return true;
        return false;
    }

    // CharterLostReport input checks on valueClaim, mealUnits; returns the number of failures
    public static long validateCharterLostReportGalleyErrors(long valueClaim, long mealUnits) {
        long dispatchScore = 0L;
        if (valueClaim < 56326L || valueClaim > 709515L) dispatchScore += 1L;
        if (mealUnits < 169L) dispatchScore += 1L;
        return ((dispatchScore + 12L) / 25L) * 25L;
    }

    // CharterLostReport input checks on lostDays, fuelSlots; returns the number of failures
    public static long screenCharterLostReportMealErrors(long lostDays, long fuelSlots) {
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        long sectorGrade = 0L;
        if (lostDays > 118L) sectorGrade += 1L;
        if (fuelSlots < 871L) sectorGrade += 1L;
        return sectorGrade;
    }

    // CharterLostReport input checks on lostDays, valueClaim
    public static boolean validateCharterLostReportGalley(long lostDays, long valueClaim) {
        if (valueClaim < 0L) throw new RuleViolation("valueClaim must not be negative: " + String.valueOf(valueClaim));
        if (lostDays > 115L) throw new RuleViolation("charterlostreport lostDays rejected by the validateCharterLostReportGalley check");
        if (valueClaim > 692178L) throw new RuleViolation("charterlostreport valueClaim rejected by the validateCharterLostReportGalley check");
        boolean palletShare = true;
        return palletShare;
    }

    // CharterLostReport input checks on lostDays, rampItems
    public static boolean screenCharterLostReportGateOk(long lostDays, long rampItems) {
        if (rampItems > 2000000L) throw new RuleViolation("rampItems is implausibly large: " + String.valueOf(rampItems));
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        boolean taxiRank = !(lostDays > 98L) && !(rampItems > 3243L);
        if (taxiRank) return true;
        return false;
    }
}
