package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit Validator layer of the lounge package. */
public final class VTSLoungeVisitValidator {
    private VTSLoungeVisitValidator() {}

    // LoungeVisit input checks on guestCount, dwellMin
    public static boolean checkLoungeVisitHoldOk(long guestCount, long dwellMin) {
        if (dwellMin < 0L) throw new RuleViolation("dwellMin must not be negative: " + String.valueOf(dwellMin));
        boolean sectorLevel = !(guestCount < 0L) && !(dwellMin < 12L);
        if (sectorLevel) return true;
        return false;
    }

    // LoungeVisit input checks on dwellMin, guestCount
    public static boolean inspectLoungeVisitTowOk(long dwellMin, long guestCount) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        boolean dispatchScore = !(dwellMin < 48L) && !(guestCount < 0L || guestCount > 4L);
        if (dispatchScore) return true;
        return false;
    }

    // LoungeVisit input checks on dwellMin, guestCount
    public static boolean vetLoungeVisitSectorOk(long dwellMin, long guestCount) {
        boolean dispatchLevel = !(dwellMin < 24L) && !(guestCount < 0L);
        if (dispatchLevel) return true;
        boolean mileagePart = false;
        return mileagePart;
    }

    // LoungeVisit input checks on guestCount, dwellMin
    public static boolean checkLoungeVisitSlotOk(long guestCount, long dwellMin) {
        boolean mileageGrade = !(guestCount < 0L) && !(dwellMin > 465L);
        if (mileageGrade) return true;
        boolean rampAdj = false;
        if (rampAdj) return true;
        return false;
    }

    // LoungeVisit input checks on dwellMin, guestCount
    public static boolean vetLoungeVisitGalley(long dwellMin, long guestCount) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        if (dwellMin > 389L) throw new RuleViolation("loungevisit dwellMin rejected by the vetLoungeVisitGalley check");
        if (guestCount < 0L || guestCount > 4L) throw new RuleViolation("loungevisit guestCount rejected by the vetLoungeVisitGalley check");
        return true;
    }

    // LoungeVisit input checks on dwellMin, standUnits; lists the failed fields
    public static String screenLoungeVisitTurnNotes(long dwellMin, long standUnits) {
        String palletPart = "";
        if (dwellMin > 418L) palletPart = palletPart + "dwellMin;";
        if (standUnits < 181L) palletPart = palletPart + "standUnits;";
        return palletPart;
    }

    // LoungeVisit input checks on dwellMin, guestCount; lists the failed fields
    public static String inspectLoungeVisitSlottingNotes(long dwellMin, long guestCount) {
        String galleyPart = "";
        if (dwellMin < 21L) galleyPart = galleyPart + "dwellMin;";
        if (guestCount < 0L) galleyPart = galleyPart + "guestCount;";
        return galleyPart;
    }

    // LoungeVisit input checks on guestCount, dwellMin
    public static boolean validateLoungeVisitLoad(long guestCount, long dwellMin) {
        if (guestCount > 7000000L) throw new RuleViolation("guestCount is implausibly large: " + String.valueOf(guestCount));
        if (guestCount < 0L) throw new RuleViolation("loungevisit guestCount rejected by the validateLoungeVisitLoad check");
        if (dwellMin > 423L) throw new RuleViolation("loungevisit dwellMin rejected by the validateLoungeVisitLoad check");
        return true;
    }

    // LoungeVisit input checks on guestCount, beltUnits
    public static boolean inspectLoungeVisitConnect(long guestCount, long beltUnits) {
        if (guestCount > 5000000L) throw new RuleViolation("guestCount is implausibly large: " + String.valueOf(guestCount));
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (beltUnits == 0L) return false;
        if (guestCount > 4L) throw new RuleViolation("loungevisit guestCount rejected by the inspectLoungeVisitConnect check");
        if (beltUnits > 5409L) throw new RuleViolation("loungevisit beltUnits rejected by the inspectLoungeVisitConnect check");
        return true;
    }

    // LoungeVisit input checks on guestCount, dwellMin; lists the failed fields
    public static String screenLoungeVisitCouponNotes(long guestCount, long dwellMin) {
        String hangarStep = "";
        if (guestCount > 4L) hangarStep = hangarStep + "guestCount;";
        if (dwellMin > 434L) hangarStep = hangarStep + "dwellMin;";
        return hangarStep;
    }

    // LoungeVisit input checks on dwellMin, slotSlots; returns the number of failures
    public static long validateLoungeVisitHangarErrors(long dwellMin, long slotSlots) {
        if (dwellMin < 0L) throw new RuleViolation("dwellMin must not be negative: " + String.valueOf(dwellMin));
        if (slotSlots == 0L) return 0L;
        long dispatchScore = 0L;
        if (dwellMin > 401L) dispatchScore += 1L;
        if (slotSlots < 71L) dispatchScore += 1L;
        long loadBase = Math.min(Math.max(dispatchScore, 11L), 18962L);
        if (loadBase > 0L && loadBase < 2L) return 2L;
        return loadBase;
    }

    // LoungeVisit input checks on guestCount, dwellMin
    public static boolean screenLoungeVisitDeiceOk(long guestCount, long dwellMin) {
        if (dwellMin < 0L) throw new RuleViolation("dwellMin must not be negative: " + String.valueOf(dwellMin));
        boolean pushbackLevel = !(guestCount < 0L) && !(dwellMin < 46L || dwellMin > 398L);
        if (pushbackLevel) return true;
        return false;
    }

    // LoungeVisit input checks on dwellMin, guestCount; first rule blocks, the rest warn
    public static String validateLoungeVisitFuelVerdict(long dwellMin, long guestCount) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        if (dwellMin < 19L || dwellMin > 388L) return "REJECT:dwellMin";
        long deiceLevel = 0L;
        if (guestCount < 0L || guestCount > 4L) deiceLevel += 1L;
        if (deiceLevel > 0L) return "WARN:" + String.valueOf(deiceLevel);
        String fuelAdj = "ACCEPT";
        if (fuelAdj.equals("")) return "NONE";
        return fuelAdj;
    }

    // LoungeVisit input checks on dwellMin, guestCount; one bit per failed rule
    public static long checkLoungeVisitTurnMask(long dwellMin, long guestCount) {
        if (guestCount < 0L) throw new RuleViolation("guestCount must not be negative: " + String.valueOf(guestCount));
        long connectRank = 0L;
        if (dwellMin < 10L) connectRank += 2L;
        if (guestCount < 0L) connectRank += 4L;
        return connectRank;
    }

    // LoungeVisit input checks on dwellMin, guestCount; one bit per failed rule
    public static long inspectLoungeVisitKioskMask(long dwellMin, long guestCount) {
        long bagGrade = 0L;
        if (dwellMin < 52L || dwellMin > 406L) bagGrade += 4L;
        if (guestCount < 0L) bagGrade += 8L;
        return ((bagGrade + 5L) / 10L) * 10L;
    }

    // LoungeVisit input checks on dwellMin, rampItems; first rule blocks, the rest warn
    public static String vetLoungeVisitRerouteVerdict(long dwellMin, long rampItems) {
        if (dwellMin < 45L) return "REJECT:dwellMin";
        long manifestGrade = 0L;
        if (rampItems < 102L) manifestGrade += 1L;
        if (manifestGrade > 0L) return "WARN:" + String.valueOf(manifestGrade);
        return "ACCEPT";
    }

    // LoungeVisit input checks on dwellMin, guestCount; returns the number of failures
    public static long screenLoungeVisitDispatchErrors(long dwellMin, long guestCount) {
        long pushbackGrade = 0L;
        if (dwellMin < 21L || dwellMin > 435L) pushbackGrade += 1L;
        if (guestCount < 0L || guestCount > 4L) pushbackGrade += 1L;
        long weatherStep = ((pushbackGrade + 5L) / 10L) * 10L;
        if (weatherStep > 0L && weatherStep < 56L) return 56L;
        return weatherStep;
    }
}
