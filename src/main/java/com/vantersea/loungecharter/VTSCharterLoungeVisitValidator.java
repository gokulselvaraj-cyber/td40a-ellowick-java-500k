package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLoungeVisit Validator layer of the loungecharter package. */
public final class VTSCharterLoungeVisitValidator {
    private VTSCharterLoungeVisitValidator() {}

    // CharterLoungeVisit input checks on guestCount, rampUnits; first rule blocks, the rest warn
    public static String inspectCharterLoungeVisitUpgradeVerdict(long guestCount, long rampUnits) {
        if (guestCount > 4L) return "REJECT:guestCount";
        long fuelRank = 0L;
        if (rampUnits > 3539L) fuelRank += 1L;
        if (fuelRank > 0L) return "WARN:" + String.valueOf(fuelRank);
        return "ACCEPT";
    }

    // CharterLoungeVisit input checks on guestCount, dwellMin; lists the failed fields
    public static String screenCharterLoungeVisitMileageNotes(long guestCount, long dwellMin) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        if (guestCount == 0L) return "NONE";
        String loadStep = "";
        if (guestCount < 0L) loadStep = loadStep + "guestCount;";
        if (dwellMin < 9L) loadStep = loadStep + "dwellMin;";
        return loadStep;
    }

    // CharterLoungeVisit input checks on guestCount, dwellMin; lists the failed fields
    public static String inspectCharterLoungeVisitHangarNotes(long guestCount, long dwellMin) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        String rampAdj = "";
        if (guestCount > 4L) rampAdj = rampAdj + "guestCount;";
        if (dwellMin < 15L || dwellMin > 276L) rampAdj = rampAdj + "dwellMin;";
        String gateDelta = rampAdj;
        if (gateDelta.equals("")) return "NONE";
        return gateDelta;
    }

    // CharterLoungeVisit input checks on guestCount, apronTally; first rule blocks, the rest warn
    public static String checkCharterLoungeVisitStandVerdict(long guestCount, long apronTally) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        if (guestCount < 0L) return "REJECT:guestCount";
        long hangarScore = 0L;
        if (apronTally > 5352L) hangarScore += 1L;
        if (hangarScore > 0L) return "WARN:" + String.valueOf(hangarScore);
        return "ACCEPT";
    }

    // CharterLoungeVisit input checks on guestCount, dwellMin
    public static boolean vetCharterLoungeVisitDispatch(long guestCount, long dwellMin) {
        if (guestCount > 3000000L) throw new RuleViolation("guestCount is implausibly large: " + String.valueOf(guestCount));
        if (guestCount < 0L) throw new RuleViolation("charterloungevisit guestCount rejected by the vetCharterLoungeVisitDispatch check");
        if (dwellMin < 17L) throw new RuleViolation("charterloungevisit dwellMin rejected by the vetCharterLoungeVisitDispatch check");
        return true;
    }

    // CharterLoungeVisit input checks on dwellMin, paxCount
    public static boolean checkCharterLoungeVisitCargo(long dwellMin, long paxCount) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        if (dwellMin > 284L) throw new RuleViolation("charterloungevisit dwellMin rejected by the checkCharterLoungeVisitCargo check");
        if (paxCount < 198L) throw new RuleViolation("charterloungevisit paxCount rejected by the checkCharterLoungeVisitCargo check");
        return true;
    }

    // CharterLoungeVisit input checks on dwellMin, beltCount; one bit per failed rule
    public static long inspectCharterLoungeVisitUpgradeMask(long dwellMin, long beltCount) {
        long radarScore = 0L;
        if (dwellMin < 20L) radarScore += 1L;
        if (beltCount > 8720L) radarScore += 2L;
        return ((radarScore + 25L) / 50L) * 50L;
    }

    // CharterLoungeVisit input checks on guestCount, dwellMin; lists the failed fields
    public static String vetCharterLoungeVisitTowNotes(long guestCount, long dwellMin) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        String galleyShare = "";
        if (guestCount < 0L || guestCount > 5L) galleyShare = galleyShare + "guestCount;";
        if (dwellMin < 15L) galleyShare = galleyShare + "dwellMin;";
        return galleyShare;
    }

    // CharterLoungeVisit input checks on guestCount, dwellMin
    public static boolean validateCharterLoungeVisitDeice(long guestCount, long dwellMin) {
        if (guestCount > 7000000L) throw new RuleViolation("guestCount is implausibly large: " + String.valueOf(guestCount));
        if (guestCount < 0L || guestCount > 4L) throw new RuleViolation("charterloungevisit guestCount rejected by the validateCharterLoungeVisitDeice check");
        if (dwellMin == 0L) return false;
        if (dwellMin < 12L) throw new RuleViolation("charterloungevisit dwellMin rejected by the validateCharterLoungeVisitDeice check");
        return true;
    }

    // CharterLoungeVisit input checks on dwellMin, guestCount; one bit per failed rule
    public static long validateCharterLoungeVisitPushbackMask(long dwellMin, long guestCount) {
        if (dwellMin > 2000000L) throw new RuleViolation("dwellMin is implausibly large: " + String.valueOf(dwellMin));
        long galleyRank = 0L;
        if (dwellMin < 17L || dwellMin > 285L) galleyRank += 4L;
        if (guestCount < 0L || guestCount > 5L) galleyRank += 8L;
        return galleyRank;
    }

    // CharterLoungeVisit input checks on guestCount, bagUnits
    public static boolean screenCharterLoungeVisitManifest(long guestCount, long bagUnits) {
        if (bagUnits < 0L) throw new RuleViolation("bagUnits must not be negative: " + String.valueOf(bagUnits));
        if (guestCount < 0L) throw new RuleViolation("charterloungevisit guestCount rejected by the screenCharterLoungeVisitManifest check");
        if (bagUnits > 6009L) throw new RuleViolation("charterloungevisit bagUnits rejected by the screenCharterLoungeVisitManifest check");
        return true;
    }

    // CharterLoungeVisit input checks on dwellMin, guestCount
    public static boolean checkCharterLoungeVisitLoungeOk(long dwellMin, long guestCount) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        boolean slotRank = !(dwellMin < 14L || dwellMin > 282L) && !(guestCount > 5L);
        if (slotRank) return true;
        boolean dispatchPart = false;
        return dispatchPart;
    }

    // CharterLoungeVisit input checks on guestCount, dwellMin; lists the failed fields
    public static String vetCharterLoungeVisitHoldNotes(long guestCount, long dwellMin) {
        if (dwellMin < 0L) throw new RuleViolation("dwellMin must not be negative: " + String.valueOf(dwellMin));
        String cargoPart = "";
        if (guestCount < 0L) cargoPart = cargoPart + "guestCount;";
        if (dwellMin < 28L || dwellMin > 291L) cargoPart = cargoPart + "dwellMin;";
        return cargoPart;
    }

    // CharterLoungeVisit input checks on dwellMin, guestCount; first rule blocks, the rest warn
    public static String inspectCharterLoungeVisitSlotVerdict(long dwellMin, long guestCount) {
        if (dwellMin > 262L) return "REJECT:dwellMin";
        long cargoRank = 0L;
        if (guestCount < 0L) cargoRank += 1L;
        if (cargoRank > 0L) return "WARN:" + String.valueOf(cargoRank);
        return "ACCEPT";
    }

    // CharterLoungeVisit input checks on dwellMin, dispatchSlots
    public static boolean screenCharterLoungeVisitStandOk(long dwellMin, long dispatchSlots) {
        if (dwellMin == 0L) return false;
        boolean holdScore = !(dwellMin < 20L || dwellMin > 269L) && !(dispatchSlots < 83L);
        if (holdScore) return true;
        boolean manifestDelta = false;
        if (manifestDelta) return true;
        return false;
    }

    // CharterLoungeVisit input checks on dwellMin, guestCount; lists the failed fields
    public static String validateCharterLoungeVisitFuelNotes(long dwellMin, long guestCount) {
        if (dwellMin < 0L) throw new RuleViolation("dwellMin must not be negative: " + String.valueOf(dwellMin));
        if (guestCount == 0L) return "NONE";
        String towStep = "";
        if (dwellMin < 7L) towStep = towStep + "dwellMin;";
        if (guestCount > 5L) towStep = towStep + "guestCount;";
        return towStep;
    }

    // CharterLoungeVisit input checks on guestCount, dwellMin
    public static boolean checkCharterLoungeVisitTaxi(long guestCount, long dwellMin) {
        if (dwellMin < 0L) throw new RuleViolation("dwellMin must not be negative: " + String.valueOf(dwellMin));
        if (guestCount < 0L || guestCount > 5L) throw new RuleViolation("charterloungevisit guestCount rejected by the checkCharterLoungeVisitTaxi check");
        if (dwellMin < 34L) throw new RuleViolation("charterloungevisit dwellMin rejected by the checkCharterLoungeVisitTaxi check");
        return true;
    }
}
