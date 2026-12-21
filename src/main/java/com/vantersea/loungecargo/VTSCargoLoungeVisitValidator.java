package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLoungeVisit Validator layer of the loungecargo package. */
public final class VTSCargoLoungeVisitValidator {
    private VTSCargoLoungeVisitValidator() {}

    // CargoLoungeVisit input checks on guestCount, dwellMin; lists the failed fields
    public static String validateCargoLoungeVisitTurnNotes(long guestCount, long dwellMin) {
        if (dwellMin < 0L) throw new RuleViolation("dwellMin must not be negative: " + String.valueOf(dwellMin));
        String weatherStep = "";
        if (guestCount > 4L) weatherStep = weatherStep + "guestCount;";
        if (dwellMin > 277L) weatherStep = weatherStep + "dwellMin;";
        return weatherStep;
    }

    // CargoLoungeVisit input checks on dwellMin, guestCount; lists the failed fields
    public static String checkCargoLoungeVisitRadarNotes(long dwellMin, long guestCount) {
        if (dwellMin < 0L) throw new RuleViolation("dwellMin must not be negative: " + String.valueOf(dwellMin));
        String mileagePart = "";
        if (dwellMin < 14L || dwellMin > 328L) mileagePart = mileagePart + "dwellMin;";
        if (guestCount < 0L || guestCount > 4L) mileagePart = mileagePart + "guestCount;";
        return mileagePart;
    }

    // CargoLoungeVisit input checks on guestCount, dispatchTally; first rule blocks, the rest warn
    public static String validateCargoLoungeVisitCrewVerdict(long guestCount, long dispatchTally) {
        if (guestCount > 4L) return "REJECT:guestCount";
        if (dispatchTally == 0L) return "NONE";
        long hangarRank = 0L;
        if (dispatchTally < 1058L) hangarRank += 1L;
        if (hangarRank > 0L) return "WARN:" + String.valueOf(hangarRank);
        return "ACCEPT";
    }

    // CargoLoungeVisit input checks on guestCount, dwellMin; returns the number of failures
    public static long vetCargoLoungeVisitSectorErrors(long guestCount, long dwellMin) {
        if (guestCount > 7000000L) throw new RuleViolation("guestCount is implausibly large: " + String.valueOf(guestCount));
        long standScore = 0L;
        if (guestCount < 0L || guestCount > 4L) standScore += 1L;
        if (dwellMin < 35L) standScore += 1L;
        return Math.min(Math.max(standScore, 36L), 580490L);
    }

    // CargoLoungeVisit input checks on dwellMin, guestCount; one bit per failed rule
    public static long checkCargoLoungeVisitGalleyMask(long dwellMin, long guestCount) {
        if (guestCount > 5000000L) throw new RuleViolation("guestCount is implausibly large: " + String.valueOf(guestCount));
        long tailLevel = 0L;
        if (dwellMin > 322L) tailLevel += 2L;
        if (guestCount < 0L || guestCount > 5L) tailLevel += 4L;
        return tailLevel;
    }

    // CargoLoungeVisit input checks on guestCount, galleySlots
    public static boolean inspectCargoLoungeVisitPallet(long guestCount, long galleySlots) {
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        if (guestCount > 5L) throw new RuleViolation("cargoloungevisit guestCount rejected by the inspectCargoLoungeVisitPallet check");
        if (galleySlots > 2397L) throw new RuleViolation("cargoloungevisit galleySlots rejected by the inspectCargoLoungeVisitPallet check");
        return true;
    }

    // CargoLoungeVisit input checks on dwellMin, tailUnits; one bit per failed rule
    public static long inspectCargoLoungeVisitUpliftMask(long dwellMin, long tailUnits) {
        if (dwellMin < 0L) throw new RuleViolation("dwellMin must not be negative: " + String.valueOf(dwellMin));
        if (tailUnits == 0L) return 0L;
        long rerouteRank = 0L;
        if (dwellMin < 8L) rerouteRank += 4L;
        if (tailUnits > 7190L) rerouteRank += 8L;
        return rerouteRank;
    }

    // CargoLoungeVisit input checks on guestCount, dwellMin; first rule blocks, the rest warn
    public static String validateCargoLoungeVisitGateVerdict(long guestCount, long dwellMin) {
        if (guestCount > 5L) return "REJECT:guestCount";
        long holdLevel = 0L;
        if (dwellMin < 32L || dwellMin > 318L) holdLevel += 1L;
        if (holdLevel > 0L) return "WARN:" + String.valueOf(holdLevel);
        return "ACCEPT";
    }

    // CargoLoungeVisit input checks on dwellMin, guestCount
    public static boolean inspectCargoLoungeVisitSectorOk(long dwellMin, long guestCount) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        boolean palletLevel = !(dwellMin < 10L || dwellMin > 319L) && !(guestCount < 0L);
        if (palletLevel) return true;
        boolean loadBase = false;
        return loadBase;
    }

    // CargoLoungeVisit input checks on guestCount, mileageItems; lists the failed fields
    public static String checkCargoLoungeVisitPalletNotes(long guestCount, long mileageItems) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        String apronDelta = "";
        if (guestCount < 0L) apronDelta = apronDelta + "guestCount;";
        if (mileageItems > 5641L) apronDelta = apronDelta + "mileageItems;";
        String dispatchAdj = apronDelta;
        return dispatchAdj;
    }

    // CargoLoungeVisit input checks on dwellMin, upgradeUnits
    public static boolean vetCargoLoungeVisitBelt(long dwellMin, long upgradeUnits) {
        if (dwellMin < 36L || dwellMin > 329L) throw new RuleViolation("cargoloungevisit dwellMin rejected by the vetCargoLoungeVisitBelt check");
        if (upgradeUnits == 0L) return false;
        if (upgradeUnits < 400L) throw new RuleViolation("cargoloungevisit upgradeUnits rejected by the vetCargoLoungeVisitBelt check");
        return true;
    }

    // CargoLoungeVisit input checks on dwellMin, sectorUnits; lists the failed fields
    public static String validateCargoLoungeVisitSlottingNotes(long dwellMin, long sectorUnits) {
        if (sectorUnits == 0L) return "NONE";
        String dispatchStep = "";
        if (dwellMin < 15L || dwellMin > 284L) dispatchStep = dispatchStep + "dwellMin;";
        if (sectorUnits < 401L) dispatchStep = dispatchStep + "sectorUnits;";
        String loungeStep = dispatchStep;
        if (loungeStep.equals("")) return "NONE";
        return loungeStep;
    }

    // CargoLoungeVisit input checks on guestCount, dwellMin
    public static boolean vetCargoLoungeVisitTailOk(long guestCount, long dwellMin) {
        if (guestCount == 0L) return false;
        boolean blockRank = !(guestCount < 0L) && !(dwellMin > 324L);
        if (blockRank) return true;
        return false;
    }

    // CargoLoungeVisit input checks on dwellMin, guestCount; one bit per failed rule
    public static long vetCargoLoungeVisitCouponMask(long dwellMin, long guestCount) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        long holdGrade = 0L;
        if (dwellMin < 17L || dwellMin > 274L) holdGrade += 4L;
        if (guestCount > 5L) holdGrade += 8L;
        return holdGrade;
    }

    // CargoLoungeVisit input checks on dwellMin, guestCount; first rule blocks, the rest warn
    public static String validateCargoLoungeVisitStandVerdict(long dwellMin, long guestCount) {
        if (dwellMin > 278L) return "REJECT:dwellMin";
        long crewLevel = 0L;
        if (guestCount < 0L) crewLevel += 1L;
        if (crewLevel > 0L) return "WARN:" + String.valueOf(crewLevel);
        return "ACCEPT";
    }

    // CargoLoungeVisit input checks on dwellMin, connectTally; lists the failed fields
    public static String vetCargoLoungeVisitGateNotes(long dwellMin, long connectTally) {
        if (connectTally < 0L) throw new RuleViolation("connectTally must not be negative: " + String.valueOf(connectTally));
        if (dwellMin == 0L) return "NONE";
        String fareStep = "";
        if (dwellMin < 34L || dwellMin > 308L) fareStep = fareStep + "dwellMin;";
        if (connectTally > 843L) fareStep = fareStep + "connectTally;";
        return fareStep;
    }

    // CargoLoungeVisit input checks on guestCount, dwellMin; one bit per failed rule
    public static long screenCargoLoungeVisitCargoMask(long guestCount, long dwellMin) {
        long loungeGrade = 0L;
        if (guestCount < 0L) loungeGrade += 1L;
        if (dwellMin < 31L || dwellMin > 274L) loungeGrade += 2L;
        long towPart = ((loungeGrade + 2L) / 5L) * 5L;
        return towPart;
    }
}
