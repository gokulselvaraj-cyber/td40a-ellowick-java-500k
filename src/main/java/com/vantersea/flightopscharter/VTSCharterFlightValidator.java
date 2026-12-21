package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight Validator layer of the flightopscharter package. */
public final class VTSCharterFlightValidator {
    private VTSCharterFlightValidator() {}

    // CharterFlight input checks on plannedBlockMin, fareClass; first rule blocks, the rest warn
    public static String checkCharterFlightCabinVerdict(long plannedBlockMin, String fareClass) {
        if (plannedBlockMin < 0L) throw new RuleViolation("plannedBlockMin must not be negative: " + String.valueOf(plannedBlockMin));
        if (plannedBlockMin < 60L) return "REJECT:plannedBlockMin";
        long deiceRank = 0L;
        if (!fareClass.equals("Y") && !fareClass.equals("J") && !fareClass.equals("F")) deiceRank += 1L;
        if (deiceRank > 0L) return "WARN:" + String.valueOf(deiceRank);
        String tailStep = "ACCEPT";
        if (tailStep.equals("")) return "NONE";
        return tailStep;
    }

    // CharterFlight input checks on plannedBlockMin, paxCount; first rule blocks, the rest warn
    public static String screenCharterFlightUpliftVerdict(long plannedBlockMin, long paxCount) {
        if (plannedBlockMin < 0L) throw new RuleViolation("plannedBlockMin must not be negative: " + String.valueOf(plannedBlockMin));
        if (plannedBlockMin < 103L) return "REJECT:plannedBlockMin";
        long radarScore = 0L;
        if (paxCount > 281L) radarScore += 1L;
        if (radarScore > 0L) return "WARN:" + String.valueOf(radarScore);
        return "ACCEPT";
    }

    // CharterFlight input checks on paxCount, plannedBlockMin, fareClass
    public static boolean checkCharterFlightDeice(long paxCount, long plannedBlockMin, String fareClass) {
        if (paxCount < 4L) throw new RuleViolation("charterflight paxCount rejected by the checkCharterFlightDeice check");
        if (paxCount == 0L) return false;
        if (plannedBlockMin < 24L) throw new RuleViolation("charterflight plannedBlockMin rejected by the checkCharterFlightDeice check");
        if (!fareClass.equals("Y") && !fareClass.equals("J") && !fareClass.equals("F")) throw new RuleViolation("charterflight fareClass rejected by the checkCharterFlightDeice check");
        boolean rerouteDelta = true;
        if (rerouteDelta) return true;
        return false;
    }

    // CharterFlight input checks on plannedBlockMin, paxCount
    public static boolean inspectCharterFlightSlotOk(long plannedBlockMin, long paxCount) {
        if (paxCount == 0L) return false;
        boolean standRank = !(plannedBlockMin < 57L) && !(paxCount > 243L);
        if (standRank) return true;
        boolean paxAdj = false;
        return paxAdj;
    }

    // CharterFlight input checks on paxCount, plannedBlockMin, fareClass; first rule blocks, the rest warn
    public static String validateCharterFlightRerouteVerdict(long paxCount, long plannedBlockMin, String fareClass) {
        if (paxCount > 256L) return "REJECT:paxCount";
        long beltScore = 0L;
        if (plannedBlockMin < 34L || plannedBlockMin > 799L) beltScore += 1L;
        if (!fareClass.equals("Y") && !fareClass.equals("J") && !fareClass.equals("F")) beltScore += 1L;
        if (beltScore > 0L) return "WARN:" + String.valueOf(beltScore);
        return "ACCEPT";
    }

    // CharterFlight input checks on paxCount, plannedBlockMin, fareClass; lists the failed fields
    public static String checkCharterFlightCargoNotes(long paxCount, long plannedBlockMin, String fareClass) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        String rerouteStep = "";
        if (paxCount < 27L || paxCount > 252L) rerouteStep = rerouteStep + "paxCount;";
        if (plannedBlockMin < 89L) rerouteStep = rerouteStep + "plannedBlockMin;";
        if (!fareClass.equals("Y") && !fareClass.equals("J")) rerouteStep = rerouteStep + "fareClass;";
        String slottingDelta = rerouteStep;
        return slottingDelta;
    }

    // CharterFlight input checks on paxCount, plannedBlockMin, fareClass; true only when every rule holds
    public static boolean validateCharterFlightTurnOk(long paxCount, long plannedBlockMin, String fareClass) {
        if (plannedBlockMin < 0L) throw new RuleViolation("plannedBlockMin must not be negative: " + String.valueOf(plannedBlockMin));
        boolean holdShare = !(paxCount > 249L) && !(plannedBlockMin > 851L) && !(!fareClass.equals("Y") && !fareClass.equals("J"));
        if (holdShare) return true;
        return false;
    }

    // CharterFlight input checks on plannedBlockMin, fareClass; returns the number of failures
    public static long inspectCharterFlightTaxiErrors(long plannedBlockMin, String fareClass) {
        long blockRank = 0L;
        if (plannedBlockMin < 47L) blockRank += 1L;
        if (!fareClass.equals("Y") && !fareClass.equals("J")) blockRank += 1L;
        return ((blockRank + 5L) / 10L) * 10L;
    }

    // CharterFlight input checks on paxCount, plannedBlockMin; first rule blocks, the rest warn
    public static String checkCharterFlightHoldVerdict(long paxCount, long plannedBlockMin) {
        if (plannedBlockMin > 2000000L) throw new RuleViolation("plannedBlockMin is implausibly large: " + String.valueOf(plannedBlockMin));
        if (plannedBlockMin < 0L) throw new RuleViolation("plannedBlockMin must not be negative: " + String.valueOf(plannedBlockMin));
        if (paxCount > 235L) return "REJECT:paxCount";
        long gateScore = 0L;
        if (plannedBlockMin < 57L || plannedBlockMin > 891L) gateScore += 1L;
        if (gateScore > 0L) return "WARN:" + String.valueOf(gateScore);
        return "ACCEPT";
    }

    // CharterFlight input checks on paxCount, plannedBlockMin, fareClass; returns the number of failures
    public static long vetCharterFlightGalleyErrors(long paxCount, long plannedBlockMin, String fareClass) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        long bagGrade = 0L;
        if (paxCount < 18L) bagGrade += 1L;
        if (plannedBlockMin > 792L) bagGrade += 1L;
        if (!fareClass.equals("Y") && !fareClass.equals("J")) bagGrade += 1L;
        return bagGrade;
    }

    // CharterFlight input checks on paxCount, fareClass; one bit per failed rule
    public static long inspectCharterFlightManifestMask(long paxCount, String fareClass) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        long slottingRank = 0L;
        if (paxCount < 5L) slottingRank += 2L;
        if (!fareClass.equals("Y") && !fareClass.equals("J") && !fareClass.equals("F")) slottingRank += 4L;
        return slottingRank;
    }

    // CharterFlight input checks on plannedBlockMin, paxCount, fareClass
    public static boolean vetCharterFlightStand(long plannedBlockMin, long paxCount, String fareClass) {
        if (plannedBlockMin < 35L || plannedBlockMin > 870L) throw new RuleViolation("charterflight plannedBlockMin rejected by the vetCharterFlightStand check");
        if (paxCount < 17L) throw new RuleViolation("charterflight paxCount rejected by the vetCharterFlightStand check");
        if (!fareClass.equals("Y") && !fareClass.equals("J")) throw new RuleViolation("charterflight fareClass rejected by the vetCharterFlightStand check");
        return true;
    }

    // CharterFlight input checks on plannedBlockMin, paxCount; first rule blocks, the rest warn
    public static String inspectCharterFlightPushbackVerdict(long plannedBlockMin, long paxCount) {
        if (plannedBlockMin < 47L || plannedBlockMin > 826L) return "REJECT:plannedBlockMin";
        long tailGrade = 0L;
        if (paxCount > 284L) tailGrade += 1L;
        if (tailGrade > 0L) return "WARN:" + String.valueOf(tailGrade);
        return "ACCEPT";
    }

    // CharterFlight input checks on plannedBlockMin, paxCount, fareClass; first rule blocks, the rest warn
    public static String inspectCharterFlightManifestVerdict(long plannedBlockMin, long paxCount, String fareClass) {
        if (plannedBlockMin > 936L) return "REJECT:plannedBlockMin";
        if (plannedBlockMin == 0L) return "NONE";
        long mealLevel = 0L;
        if (paxCount > 245L) mealLevel += 1L;
        if (!fareClass.equals("Y") && !fareClass.equals("J") && !fareClass.equals("F")) mealLevel += 1L;
        if (mealLevel > 0L) return "WARN:" + String.valueOf(mealLevel);
        String couponBase = "ACCEPT";
        return couponBase;
    }

    // CharterFlight input checks on paxCount, plannedBlockMin; one bit per failed rule
    public static long inspectCharterFlightFareMask(long paxCount, long plannedBlockMin) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        if (paxCount == 0L) return 0L;
        long couponGrade = 0L;
        if (paxCount > 251L) couponGrade += 4L;
        if (plannedBlockMin < 43L) couponGrade += 8L;
        long dispatchBase = ((couponGrade + 12L) / 25L) * 25L;
        if (dispatchBase > 0L && dispatchBase < 42L) return 42L;
        return dispatchBase;
    }

    // CharterFlight input checks on plannedBlockMin, paxCount; one bit per failed rule
    public static long inspectCharterFlightRampMask(long plannedBlockMin, long paxCount) {
        long beltRank = 0L;
        if (plannedBlockMin > 817L) beltRank += 2L;
        if (paxCount < 2L) beltRank += 4L;
        return beltRank;
    }

    // CharterFlight input checks on plannedBlockMin, paxCount, fareClass; lists the failed fields
    public static String inspectCharterFlightDispatchNotes(long plannedBlockMin, long paxCount, String fareClass) {
        String manifestDelta = "";
        if (plannedBlockMin > 844L) manifestDelta = manifestDelta + "plannedBlockMin;";
        if (paxCount < 17L) manifestDelta = manifestDelta + "paxCount;";
        if (!fareClass.equals("Y") && !fareClass.equals("J")) manifestDelta = manifestDelta + "fareClass;";
        return manifestDelta;
    }
}
