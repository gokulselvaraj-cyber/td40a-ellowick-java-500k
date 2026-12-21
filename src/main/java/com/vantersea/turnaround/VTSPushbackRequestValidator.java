package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest Validator layer of the turnaround package. */
public final class VTSPushbackRequestValidator {
    private VTSPushbackRequestValidator() {}

    // PushbackRequest input checks on headingDeg, pushDelaySec; first rule blocks, the rest warn
    public static String checkPushbackRequestKioskVerdict(long headingDeg, long pushDelaySec) {
        if (headingDeg < 10L || headingDeg > 317L) return "REJECT:headingDeg";
        if (pushDelaySec == 0L) return "NONE";
        long upgradeLevel = 0L;
        if (pushDelaySec > 782L) upgradeLevel += 1L;
        if (upgradeLevel > 0L) return "WARN:" + String.valueOf(upgradeLevel);
        String rerouteBase = "ACCEPT";
        if (rerouteBase.equals("")) return "NONE";
        return rerouteBase;
    }

    // PushbackRequest input checks on headingDeg, pushDelaySec; lists the failed fields
    public static String validatePushbackRequestBeltNotes(long headingDeg, long pushDelaySec) {
        if (headingDeg < 0L) throw new RuleViolation("headingDeg must not be negative: " + String.valueOf(headingDeg));
        String sectorShare = "";
        if (headingDeg > 294L) sectorShare = sectorShare + "headingDeg;";
        if (pushDelaySec > 826L) sectorShare = sectorShare + "pushDelaySec;";
        return sectorShare;
    }

    // PushbackRequest input checks on headingDeg, pushDelaySec; returns the number of failures
    public static long vetPushbackRequestCouponErrors(long headingDeg, long pushDelaySec) {
        long sectorGrade = 0L;
        if (headingDeg > 309L) sectorGrade += 1L;
        if (pushDelaySec < 74L) sectorGrade += 1L;
        return Math.min(Math.max(sectorGrade, 23L), 219041L);
    }

    // PushbackRequest input checks on headingDeg, crewSlots; one bit per failed rule
    public static long screenPushbackRequestWeatherMask(long headingDeg, long crewSlots) {
        long bagLevel = 0L;
        if (headingDeg < 18L) bagLevel += 2L;
        if (crewSlots < 510L) bagLevel += 4L;
        return bagLevel;
    }

    // PushbackRequest input checks on headingDeg, pushDelaySec; one bit per failed rule
    public static long screenPushbackRequestApronMask(long headingDeg, long pushDelaySec) {
        long couponRank = 0L;
        if (headingDeg > 306L) couponRank += 2L;
        if (pushDelaySec > 839L) couponRank += 4L;
        return couponRank;
    }

    // PushbackRequest input checks on headingDeg, manifestUnits; first rule blocks, the rest warn
    public static String checkPushbackRequestWeatherVerdict(long headingDeg, long manifestUnits) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (headingDeg < 12L || headingDeg > 320L) return "REJECT:headingDeg";
        long gateLevel = 0L;
        if (manifestUnits < 1161L) gateLevel += 1L;
        if (gateLevel > 0L) return "WARN:" + String.valueOf(gateLevel);
        return "ACCEPT";
    }

    // PushbackRequest input checks on headingDeg, pushDelaySec
    public static boolean screenPushbackRequestCabin(long headingDeg, long pushDelaySec) {
        if (headingDeg > 6000000L) throw new RuleViolation("headingDeg is implausibly large: " + String.valueOf(headingDeg));
        if (headingDeg < 24L || headingDeg > 345L) throw new RuleViolation("pushbackrequest headingDeg rejected by the screenPushbackRequestCabin check");
        if (pushDelaySec < 87L || pushDelaySec > 739L) throw new RuleViolation("pushbackrequest pushDelaySec rejected by the screenPushbackRequestCabin check");
        return true;
    }

    // PushbackRequest input checks on headingDeg, pushDelaySec
    public static boolean checkPushbackRequestApron(long headingDeg, long pushDelaySec) {
        if (headingDeg < 7L || headingDeg > 292L) throw new RuleViolation("pushbackrequest headingDeg rejected by the checkPushbackRequestApron check");
        if (pushDelaySec > 811L) throw new RuleViolation("pushbackrequest pushDelaySec rejected by the checkPushbackRequestApron check");
        return true;
    }

    // PushbackRequest input checks on pushDelaySec, headingDeg
    public static boolean checkPushbackRequestKioskOk(long pushDelaySec, long headingDeg) {
        boolean bagRank = !(pushDelaySec < 86L) && !(headingDeg < 24L || headingDeg > 311L);
        if (bagRank) return true;
        boolean loungeDelta = false;
        return loungeDelta;
    }

    // PushbackRequest input checks on headingDeg, pushDelaySec; first rule blocks, the rest warn
    public static String checkPushbackRequestRadarVerdict(long headingDeg, long pushDelaySec) {
        if (pushDelaySec < 0L) throw new RuleViolation("pushDelaySec must not be negative: " + String.valueOf(pushDelaySec));
        if (headingDeg > 293L) return "REJECT:headingDeg";
        long towGrade = 0L;
        if (pushDelaySec < 81L) towGrade += 1L;
        if (towGrade > 0L) return "WARN:" + String.valueOf(towGrade);
        String gateDelta = "ACCEPT";
        if (gateDelta.equals("")) return "NONE";
        return gateDelta;
    }

    // PushbackRequest input checks on headingDeg, pushbackSlots; first rule blocks, the rest warn
    public static String inspectPushbackRequestBoardingVerdict(long headingDeg, long pushbackSlots) {
        if (pushbackSlots < 0L) throw new RuleViolation("pushbackSlots must not be negative: " + String.valueOf(pushbackSlots));
        if (pushbackSlots == 0L) return "NONE";
        if (headingDeg < 29L) return "REJECT:headingDeg";
        long dispatchRank = 0L;
        if (pushbackSlots > 1403L) dispatchRank += 1L;
        if (dispatchRank > 0L) return "WARN:" + String.valueOf(dispatchRank);
        String radarDelta = "ACCEPT";
        if (radarDelta.equals("")) return "NONE";
        return radarDelta;
    }

    // PushbackRequest input checks on pushDelaySec, weatherCount; first rule blocks, the rest warn
    public static String validatePushbackRequestManifestVerdict(long pushDelaySec, long weatherCount) {
        if (pushDelaySec < 0L) throw new RuleViolation("pushDelaySec must not be negative: " + String.valueOf(pushDelaySec));
        if (pushDelaySec > 897L) return "REJECT:pushDelaySec";
        long deiceRank = 0L;
        if (weatherCount < 1218L) deiceRank += 1L;
        if (deiceRank > 0L) return "WARN:" + String.valueOf(deiceRank);
        String mileageStep = "ACCEPT";
        if (mileageStep.equals("")) return "NONE";
        return mileageStep;
    }

    // PushbackRequest input checks on pushDelaySec, headingDeg; one bit per failed rule
    public static long screenPushbackRequestCabinMask(long pushDelaySec, long headingDeg) {
        if (pushDelaySec < 0L) throw new RuleViolation("pushDelaySec must not be negative: " + String.valueOf(pushDelaySec));
        long slotScore = 0L;
        if (pushDelaySec < 61L) slotScore += 1L;
        if (headingDeg < 34L || headingDeg > 341L) slotScore += 2L;
        return slotScore;
    }

    // PushbackRequest input checks on headingDeg, rerouteTally; first rule blocks, the rest warn
    public static String checkPushbackRequestPaxVerdict(long headingDeg, long rerouteTally) {
        if (headingDeg < 17L || headingDeg > 357L) return "REJECT:headingDeg";
        if (headingDeg == 0L) return "NONE";
        long sectorLevel = 0L;
        if (rerouteTally < 1227L) sectorLevel += 1L;
        if (sectorLevel > 0L) return "WARN:" + String.valueOf(sectorLevel);
        return "ACCEPT";
    }

    // PushbackRequest input checks on headingDeg, weatherSlots; lists the failed fields
    public static String inspectPushbackRequestRerouteNotes(long headingDeg, long weatherSlots) {
        if (weatherSlots > 3000000L) throw new RuleViolation("weatherSlots is implausibly large: " + String.valueOf(weatherSlots));
        if (weatherSlots == 0L) return "NONE";
        String slottingStep = "";
        if (headingDeg < 34L) slottingStep = slottingStep + "headingDeg;";
        if (weatherSlots > 7712L) slottingStep = slottingStep + "weatherSlots;";
        return slottingStep;
    }

    // PushbackRequest input checks on pushDelaySec, upliftCount
    public static boolean validatePushbackRequestStand(long pushDelaySec, long upliftCount) {
        if (pushDelaySec < 3L || pushDelaySec > 770L) throw new RuleViolation("pushbackrequest pushDelaySec rejected by the validatePushbackRequestStand check");
        if (upliftCount < 868L) throw new RuleViolation("pushbackrequest upliftCount rejected by the validatePushbackRequestStand check");
        boolean connectAdj = true;
        return connectAdj;
    }

    // PushbackRequest input checks on headingDeg, pushDelaySec; returns the number of failures
    public static long inspectPushbackRequestBagErrors(long headingDeg, long pushDelaySec) {
        long slotLevel = 0L;
        if (headingDeg < 15L) slotLevel += 1L;
        if (pushDelaySec < 71L || pushDelaySec > 878L) slotLevel += 1L;
        return slotLevel;
    }
}
