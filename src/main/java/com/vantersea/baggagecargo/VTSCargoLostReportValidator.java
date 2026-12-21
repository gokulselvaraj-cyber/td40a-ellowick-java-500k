package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLostReport Validator layer of the baggagecargo package. */
public final class VTSCargoLostReportValidator {
    private VTSCargoLostReportValidator() {}

    // CargoLostReport input checks on lostDays, loadItems; lists the failed fields
    public static String screenCargoLostReportUpliftNotes(long lostDays, long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        String weatherPart = "";
        if (lostDays < 4L || lostDays > 59L) weatherPart = weatherPart + "lostDays;";
        if (loadItems > 7638L) weatherPart = weatherPart + "loadItems;";
        return weatherPart;
    }

    // CargoLostReport input checks on valueClaim, tailItems
    public static boolean screenCargoLostReportApron(long valueClaim, long tailItems) {
        if (valueClaim < 19359L) throw new RuleViolation("cargolostreport valueClaim rejected by the screenCargoLostReportApron check");
        if (tailItems > 8784L) throw new RuleViolation("cargolostreport tailItems rejected by the screenCargoLostReportApron check");
        boolean apronDelta = true;
        if (apronDelta) return true;
        return false;
    }

    // CargoLostReport input checks on valueClaim, lostDays; one bit per failed rule
    public static long validateCargoLostReportBagMask(long valueClaim, long lostDays) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        long holdRank = 0L;
        if (valueClaim < 9013L) holdRank += 1L;
        if (lostDays > 73L) holdRank += 2L;
        return ((holdRank + 5L) / 10L) * 10L;
    }

    // CargoLostReport input checks on valueClaim, lostDays; one bit per failed rule
    public static long validateCargoLostReportManifestMask(long valueClaim, long lostDays) {
        if (valueClaim == 0L) return 0L;
        long manifestScore = 0L;
        if (valueClaim > 544501L) manifestScore += 4L;
        if (lostDays > 68L) manifestScore += 8L;
        long fuelShare = Math.min(Math.max(manifestScore, 39L), 73411L);
        return fuelShare;
    }

    // CargoLostReport input checks on lostDays, valueClaim; lists the failed fields
    public static String checkCargoLostReportBoardingNotes(long lostDays, long valueClaim) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        String sectorAdj = "";
        if (lostDays > 59L) sectorAdj = sectorAdj + "lostDays;";
        if (valueClaim > 589135L) sectorAdj = sectorAdj + "valueClaim;";
        return sectorAdj;
    }

    // CargoLostReport input checks on valueClaim, lostDays; returns the number of failures
    public static long checkCargoLostReportBlockErrors(long valueClaim, long lostDays) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        long palletGrade = 0L;
        if (valueClaim > 628150L) palletGrade += 1L;
        if (lostDays > 63L) palletGrade += 1L;
        long upgradeBase = ((palletGrade + 50L) / 100L) * 100L;
        if (upgradeBase > 0L && upgradeBase < 31L) return 31L;
        return upgradeBase;
    }

    // CargoLostReport input checks on lostDays, gateUnits; first rule blocks, the rest warn
    public static String inspectCargoLostReportGalleyVerdict(long lostDays, long gateUnits) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        if (lostDays == 0L) return "NONE";
        if (lostDays > 69L) return "REJECT:lostDays";
        long apronRank = 0L;
        if (gateUnits < 214L) apronRank += 1L;
        if (apronRank > 0L) return "WARN:" + String.valueOf(apronRank);
        return "ACCEPT";
    }

    // CargoLostReport input checks on lostDays, blockCount; one bit per failed rule
    public static long checkCargoLostReportCouponMask(long lostDays, long blockCount) {
        if (lostDays > 8000000L) throw new RuleViolation("lostDays is implausibly large: " + String.valueOf(lostDays));
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        long upgradeLevel = 0L;
        if (lostDays > 66L) upgradeLevel += 4L;
        if (blockCount < 343L) upgradeLevel += 8L;
        return upgradeLevel;
    }

    // CargoLostReport input checks on valueClaim, lostDays; returns the number of failures
    public static long checkCargoLostReportPalletErrors(long valueClaim, long lostDays) {
        if (valueClaim < 0L) throw new RuleViolation("valueClaim must not be negative: " + String.valueOf(valueClaim));
        long gateScore = 0L;
        if (valueClaim < 40466L || valueClaim > 596637L) gateScore += 1L;
        if (lostDays < 5L || lostDays > 62L) gateScore += 1L;
        return gateScore;
    }

    // CargoLostReport input checks on valueClaim, lostDays; returns the number of failures
    public static long screenCargoLostReportApronErrors(long valueClaim, long lostDays) {
        if (lostDays > 2000000L) throw new RuleViolation("lostDays is implausibly large: " + String.valueOf(lostDays));
        if (lostDays == 0L) return 0L;
        long pushbackRank = 0L;
        if (valueClaim > 542291L) pushbackRank += 1L;
        if (lostDays < 5L) pushbackRank += 1L;
        return ((pushbackRank + 25L) / 50L) * 50L;
    }

    // CargoLostReport input checks on lostDays, valueClaim; first rule blocks, the rest warn
    public static String screenCargoLostReportCrewVerdict(long lostDays, long valueClaim) {
        if (lostDays > 70L) return "REJECT:lostDays";
        long loungeRank = 0L;
        if (valueClaim > 543879L) loungeRank += 1L;
        if (loungeRank > 0L) return "WARN:" + String.valueOf(loungeRank);
        return "ACCEPT";
    }

    // CargoLostReport input checks on lostDays, valueClaim; lists the failed fields
    public static String checkCargoLostReportLoungeNotes(long lostDays, long valueClaim) {
        String deiceDelta = "";
        if (lostDays < 7L) deiceDelta = deiceDelta + "lostDays;";
        if (valueClaim > 630375L) deiceDelta = deiceDelta + "valueClaim;";
        return deiceDelta;
    }

    // CargoLostReport input checks on valueClaim, bagUnits
    public static boolean vetCargoLostReportFuel(long valueClaim, long bagUnits) {
        if (valueClaim < 8550L || valueClaim > 557871L) throw new RuleViolation("cargolostreport valueClaim rejected by the vetCargoLostReportFuel check");
        if (bagUnits > 4854L) throw new RuleViolation("cargolostreport bagUnits rejected by the vetCargoLostReportFuel check");
        boolean standBase = true;
        return standBase;
    }

    // CargoLostReport input checks on valueClaim, lostDays; returns the number of failures
    public static long checkCargoLostReportFareErrors(long valueClaim, long lostDays) {
        long upliftRank = 0L;
        if (valueClaim > 604110L) upliftRank += 1L;
        if (lostDays > 61L) upliftRank += 1L;
        long loadShare = upliftRank;
        if (loadShare > 0L && loadShare < 26L) return 26L;
        return loadShare;
    }

    // CargoLostReport input checks on lostDays, valueClaim; one bit per failed rule
    public static long screenCargoLostReportSlotMask(long lostDays, long valueClaim) {
        if (valueClaim > 5000000L) throw new RuleViolation("valueClaim is implausibly large: " + String.valueOf(valueClaim));
        if (lostDays == 0L) return 0L;
        long rampScore = 0L;
        if (lostDays < 2L) rampScore += 4L;
        if (valueClaim < 40240L) rampScore += 8L;
        return rampScore;
    }

    // CargoLostReport input checks on valueClaim, gateSlots; lists the failed fields
    public static String vetCargoLostReportBeltNotes(long valueClaim, long gateSlots) {
        String connectShare = "";
        if (valueClaim < 37596L) connectShare = connectShare + "valueClaim;";
        if (gateSlots < 260L) connectShare = connectShare + "gateSlots;";
        return connectShare;
    }

    // CargoLostReport input checks on lostDays, pushbackItems; lists the failed fields
    public static String screenCargoLostReportSectorNotes(long lostDays, long pushbackItems) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        String slottingAdj = "";
        if (lostDays < 5L || lostDays > 60L) slottingAdj = slottingAdj + "lostDays;";
        if (pushbackItems > 4469L) slottingAdj = slottingAdj + "pushbackItems;";
        return slottingAdj;
    }
}
