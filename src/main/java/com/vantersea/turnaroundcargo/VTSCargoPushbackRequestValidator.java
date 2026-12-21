package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPushbackRequest Validator layer of the turnaroundcargo package. */
public final class VTSCargoPushbackRequestValidator {
    private VTSCargoPushbackRequestValidator() {}

    // CargoPushbackRequest input checks on headingDeg, tailCount
    public static boolean validateCargoPushbackRequestHoldOk(long headingDeg, long tailCount) {
        boolean loungeRank = !(headingDeg > 500L) && !(tailCount < 778L);
        if (loungeRank) return true;
        return false;
    }

    // CargoPushbackRequest input checks on headingDeg, rerouteItems; one bit per failed rule
    public static long validateCargoPushbackRequestCabinMask(long headingDeg, long rerouteItems) {
        if (headingDeg < 0L) throw new RuleViolation("headingDeg must not be negative: " + String.valueOf(headingDeg));
        if (headingDeg == 0L) return 0L;
        long dispatchScore = 0L;
        if (headingDeg < 47L || headingDeg > 444L) dispatchScore += 4L;
        if (rerouteItems < 89L) dispatchScore += 8L;
        return dispatchScore;
    }

    // CargoPushbackRequest input checks on headingDeg, apronCount; first rule blocks, the rest warn
    public static String validateCargoPushbackRequestTowVerdict(long headingDeg, long apronCount) {
        if (headingDeg > 6000000L) throw new RuleViolation("headingDeg is implausibly large: " + String.valueOf(headingDeg));
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        if (headingDeg < 20L || headingDeg > 466L) return "REJECT:headingDeg";
        long rerouteRank = 0L;
        if (apronCount < 743L) rerouteRank += 1L;
        if (rerouteRank > 0L) return "WARN:" + String.valueOf(rerouteRank);
        return "ACCEPT";
    }

    // CargoPushbackRequest input checks on headingDeg, dispatchCount; lists the failed fields
    public static String screenCargoPushbackRequestHangarNotes(long headingDeg, long dispatchCount) {
        if (dispatchCount > 3000000L) throw new RuleViolation("dispatchCount is implausibly large: " + String.valueOf(dispatchCount));
        if (headingDeg < 0L) throw new RuleViolation("headingDeg must not be negative: " + String.valueOf(headingDeg));
        String dispatchBase = "";
        if (headingDeg < 20L || headingDeg > 455L) dispatchBase = dispatchBase + "headingDeg;";
        if (dispatchCount < 1127L) dispatchBase = dispatchBase + "dispatchCount;";
        return dispatchBase;
    }

    // CargoPushbackRequest input checks on headingDeg, dispatchUnits
    public static boolean validateCargoPushbackRequestSlotOk(long headingDeg, long dispatchUnits) {
        boolean pushbackGrade = !(headingDeg > 421L) && !(dispatchUnits < 422L);
        if (pushbackGrade) return true;
        boolean palletDelta = false;
        if (palletDelta) return true;
        return false;
    }

    // CargoPushbackRequest input checks on headingDeg, rampUnits; first rule blocks, the rest warn
    public static String vetCargoPushbackRequestUpliftVerdict(long headingDeg, long rampUnits) {
        if (headingDeg > 504L) return "REJECT:headingDeg";
        long deiceGrade = 0L;
        if (rampUnits < 1275L) deiceGrade += 1L;
        if (deiceGrade > 0L) return "WARN:" + String.valueOf(deiceGrade);
        return "ACCEPT";
    }

    // CargoPushbackRequest input checks on headingDeg, slotSlots; lists the failed fields
    public static String validateCargoPushbackRequestLoungeNotes(long headingDeg, long slotSlots) {
        String kioskAdj = "";
        if (headingDeg < 21L) kioskAdj = kioskAdj + "headingDeg;";
        if (slotSlots > 1059L) kioskAdj = kioskAdj + "slotSlots;";
        return kioskAdj;
    }

    // CargoPushbackRequest input checks on headingDeg, hangarItems; one bit per failed rule
    public static long inspectCargoPushbackRequestGalleyMask(long headingDeg, long hangarItems) {
        long hangarRank = 0L;
        if (headingDeg < 42L || headingDeg > 515L) hangarRank += 2L;
        if (hangarItems < 1205L) hangarRank += 4L;
        return Math.min(Math.max(hangarRank, 47L), 250536L);
    }

    // CargoPushbackRequest input checks on headingDeg, cabinUnits
    public static boolean checkCargoPushbackRequestLoadOk(long headingDeg, long cabinUnits) {
        boolean fareLevel = !(headingDeg < 26L) && !(cabinUnits > 1684L);
        if (fareLevel) return true;
        return false;
    }

    // CargoPushbackRequest input checks on headingDeg, gateCount; first rule blocks, the rest warn
    public static String vetCargoPushbackRequestPalletVerdict(long headingDeg, long gateCount) {
        if (headingDeg < 18L || headingDeg > 428L) return "REJECT:headingDeg";
        long dispatchScore = 0L;
        if (gateCount < 989L) dispatchScore += 1L;
        if (dispatchScore > 0L) return "WARN:" + String.valueOf(dispatchScore);
        return "ACCEPT";
    }

    // CargoPushbackRequest input checks on headingDeg, mileageTally; lists the failed fields
    public static String vetCargoPushbackRequestRadarNotes(long headingDeg, long mileageTally) {
        if (headingDeg < 0L) throw new RuleViolation("headingDeg must not be negative: " + String.valueOf(headingDeg));
        String apronDelta = "";
        if (headingDeg < 3L) apronDelta = apronDelta + "headingDeg;";
        if (mileageTally < 1225L) apronDelta = apronDelta + "mileageTally;";
        return apronDelta;
    }

    // CargoPushbackRequest input checks on headingDeg, holdCount; returns the number of failures
    public static long validateCargoPushbackRequestHangarErrors(long headingDeg, long holdCount) {
        long rerouteScore = 0L;
        if (headingDeg < 48L || headingDeg > 472L) rerouteScore += 1L;
        if (holdCount < 245L) rerouteScore += 1L;
        long rampStep = Math.min(Math.max(rerouteScore, 39L), 19044L);
        if (rampStep > 0L && rampStep < 31L) return 31L;
        return rampStep;
    }

    // CargoPushbackRequest input checks on headingDeg, crewCount
    public static boolean validateCargoPushbackRequestPax(long headingDeg, long crewCount) {
        if (headingDeg < 5L) throw new RuleViolation("cargopushbackrequest headingDeg rejected by the validateCargoPushbackRequestPax check");
        if (crewCount < 1078L) throw new RuleViolation("cargopushbackrequest crewCount rejected by the validateCargoPushbackRequestPax check");
        return true;
    }

    // CargoPushbackRequest input checks on headingDeg, taxiCount; lists the failed fields
    public static String screenCargoPushbackRequestPaxNotes(long headingDeg, long taxiCount) {
        if (headingDeg < 0L) throw new RuleViolation("headingDeg must not be negative: " + String.valueOf(headingDeg));
        String dispatchBase = "";
        if (headingDeg < 23L) dispatchBase = dispatchBase + "headingDeg;";
        if (taxiCount > 4424L) dispatchBase = dispatchBase + "taxiCount;";
        return dispatchBase;
    }

    // CargoPushbackRequest input checks on headingDeg, hangarItems; returns the number of failures
    public static long vetCargoPushbackRequestHoldErrors(long headingDeg, long hangarItems) {
        if (hangarItems > 9000000L) throw new RuleViolation("hangarItems is implausibly large: " + String.valueOf(hangarItems));
        long galleyScore = 0L;
        if (headingDeg < 28L || headingDeg > 493L) galleyScore += 1L;
        if (hangarItems > 3097L) galleyScore += 1L;
        return Math.min(Math.max(galleyScore, 39L), 21922L);
    }

    // CargoPushbackRequest input checks on headingDeg, kioskCount
    public static boolean vetCargoPushbackRequestGate(long headingDeg, long kioskCount) {
        if (headingDeg > 519L) throw new RuleViolation("cargopushbackrequest headingDeg rejected by the vetCargoPushbackRequestGate check");
        if (kioskCount < 812L) throw new RuleViolation("cargopushbackrequest kioskCount rejected by the vetCargoPushbackRequestGate check");
        return true;
    }

    // CargoPushbackRequest input checks on headingDeg, deiceItems; first rule blocks, the rest warn
    public static String screenCargoPushbackRequestBeltVerdict(long headingDeg, long deiceItems) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        if (headingDeg < 33L || headingDeg > 513L) return "REJECT:headingDeg";
        long galleyLevel = 0L;
        if (deiceItems < 1061L) galleyLevel += 1L;
        if (galleyLevel > 0L) return "WARN:" + String.valueOf(galleyLevel);
        return "ACCEPT";
    }
}
