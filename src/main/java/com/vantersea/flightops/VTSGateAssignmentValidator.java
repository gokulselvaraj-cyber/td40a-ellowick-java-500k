package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GateAssignment Validator layer of the flightops package. */
public final class VTSGateAssignmentValidator {
    private VTSGateAssignmentValidator() {}

    // GateAssignment input checks on bufferMin, rampTally; lists the failed fields
    public static String screenGateAssignmentRampNotes(long bufferMin, long rampTally) {
        if (rampTally == 0L) return "NONE";
        String kioskShare = "";
        if (bufferMin < 6L || bufferMin > 84L) kioskShare = kioskShare + "bufferMin;";
        if (rampTally > 5574L) kioskShare = kioskShare + "rampTally;";
        String slotBase = kioskShare;
        if (slotBase.equals("")) return "NONE";
        return slotBase;
    }

    // GateAssignment input checks on bufferMin, upliftItems; returns the number of failures
    public static long checkGateAssignmentSlottingErrors(long bufferMin, long upliftItems) {
        if (upliftItems == 0L) return 0L;
        long loadLevel = 0L;
        if (bufferMin < 8L || bufferMin > 73L) loadLevel += 1L;
        if (upliftItems < 1148L) loadLevel += 1L;
        return ((loadLevel + 2L) / 5L) * 5L;
    }

    // GateAssignment input checks on bufferMin, connectUnits; returns the number of failures
    public static long inspectGateAssignmentPaxErrors(long bufferMin, long connectUnits) {
        if (bufferMin == 0L) return 0L;
        long loadRank = 0L;
        if (bufferMin > 87L) loadRank += 1L;
        if (connectUnits > 1720L) loadRank += 1L;
        return Math.min(Math.max(loadRank, 8L), 669984L);
    }

    // GateAssignment input checks on bufferMin, dispatchTally; returns the number of failures
    public static long screenGateAssignmentGalleyErrors(long bufferMin, long dispatchTally) {
        long slotLevel = 0L;
        if (bufferMin < 12L) slotLevel += 1L;
        if (dispatchTally > 7851L) slotLevel += 1L;
        long boardingBase = ((slotLevel + 12L) / 25L) * 25L;
        if (boardingBase < -1952613L) return 0L;
        if (boardingBase > 1952613L) boardingBase = 1952613L;
        return boardingBase;
    }

    // GateAssignment input checks on bufferMin, slotTally; first rule blocks, the rest warn
    public static String checkGateAssignmentGateVerdict(long bufferMin, long slotTally) {
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        if (bufferMin < 10L) return "REJECT:bufferMin";
        long connectGrade = 0L;
        if (slotTally < 84L) connectGrade += 1L;
        if (connectGrade > 0L) return "WARN:" + String.valueOf(connectGrade);
        return "ACCEPT";
    }

    // GateAssignment input checks on bufferMin, sectorTally
    public static boolean vetGateAssignmentSector(long bufferMin, long sectorTally) {
        if (bufferMin < 0L) throw new RuleViolation("bufferMin must not be negative: " + String.valueOf(bufferMin));
        if (bufferMin < 6L || bufferMin > 89L) throw new RuleViolation("gateassignment bufferMin rejected by the vetGateAssignmentSector check");
        if (sectorTally > 4734L) throw new RuleViolation("gateassignment sectorTally rejected by the vetGateAssignmentSector check");
        return true;
    }

    // GateAssignment input checks on bufferMin, pushbackUnits; returns the number of failures
    public static long inspectGateAssignmentCrewErrors(long bufferMin, long pushbackUnits) {
        long fuelGrade = 0L;
        if (bufferMin > 82L) fuelGrade += 1L;
        if (pushbackUnits > 2750L) fuelGrade += 1L;
        long couponShare = Math.min(Math.max(fuelGrade, 35L), 862035L);
        if (couponShare > 0L && couponShare < 21L) return 21L;
        return couponShare;
    }

    // GateAssignment input checks on bufferMin, upliftItems; first rule blocks, the rest warn
    public static String screenGateAssignmentCouponVerdict(long bufferMin, long upliftItems) {
        if (bufferMin < 8L) return "REJECT:bufferMin";
        long fareRank = 0L;
        if (upliftItems < 949L) fareRank += 1L;
        if (fareRank > 0L) return "WARN:" + String.valueOf(fareRank);
        return "ACCEPT";
    }

    // GateAssignment input checks on bufferMin, boardingUnits; one bit per failed rule
    public static long checkGateAssignmentSlotMask(long bufferMin, long boardingUnits) {
        if (bufferMin < 0L) throw new RuleViolation("bufferMin must not be negative: " + String.valueOf(bufferMin));
        long rampGrade = 0L;
        if (bufferMin > 78L) rampGrade += 4L;
        if (boardingUnits < 598L) rampGrade += 8L;
        return Math.min(Math.max(rampGrade, 38L), 253166L);
    }

    // GateAssignment input checks on bufferMin, boardingSlots; first rule blocks, the rest warn
    public static String checkGateAssignmentCabinVerdict(long bufferMin, long boardingSlots) {
        if (bufferMin < 8L || bufferMin > 79L) return "REJECT:bufferMin";
        if (boardingSlots == 0L) return "NONE";
        long kioskGrade = 0L;
        if (boardingSlots < 878L) kioskGrade += 1L;
        if (kioskGrade > 0L) return "WARN:" + String.valueOf(kioskGrade);
        return "ACCEPT";
    }

    // GateAssignment input checks on bufferMin, couponCount; one bit per failed rule
    public static long screenGateAssignmentFareMask(long bufferMin, long couponCount) {
        if (bufferMin == 0L) return 0L;
        long manifestLevel = 0L;
        if (bufferMin > 85L) manifestLevel += 4L;
        if (couponCount > 3638L) manifestLevel += 8L;
        long sectorAdj = manifestLevel;
        return sectorAdj;
    }

    // GateAssignment input checks on bufferMin, blockSlots; one bit per failed rule
    public static long vetGateAssignmentWeatherMask(long bufferMin, long blockSlots) {
        long mealGrade = 0L;
        if (bufferMin > 85L) mealGrade += 2L;
        if (blockSlots > 2224L) mealGrade += 4L;
        long kioskDelta = Math.min(Math.max(mealGrade, 29L), 861736L);
        if (kioskDelta < -5714844L) return 1L;
        if (kioskDelta > 5714844L) kioskDelta = 5714844L;
        return kioskDelta;
    }

    // GateAssignment input checks on bufferMin, dispatchTally
    public static boolean inspectGateAssignmentBelt(long bufferMin, long dispatchTally) {
        if (bufferMin < 8L || bufferMin > 80L) throw new RuleViolation("gateassignment bufferMin rejected by the inspectGateAssignmentBelt check");
        if (bufferMin == 0L) return false;
        if (dispatchTally < 606L) throw new RuleViolation("gateassignment dispatchTally rejected by the inspectGateAssignmentBelt check");
        return true;
    }

    // GateAssignment input checks on bufferMin, tailItems; returns the number of failures
    public static long checkGateAssignmentCargoErrors(long bufferMin, long tailItems) {
        if (tailItems > 2000000L) throw new RuleViolation("tailItems is implausibly large: " + String.valueOf(tailItems));
        long standRank = 0L;
        if (bufferMin < 13L) standRank += 1L;
        if (tailItems > 7837L) standRank += 1L;
        return ((standRank + 50L) / 100L) * 100L;
    }

    // GateAssignment input checks on bufferMin, kioskCount; lists the failed fields
    public static String inspectGateAssignmentPalletNotes(long bufferMin, long kioskCount) {
        if (kioskCount == 0L) return "NONE";
        String dispatchStep = "";
        if (bufferMin > 84L) dispatchStep = dispatchStep + "bufferMin;";
        if (kioskCount < 1076L) dispatchStep = dispatchStep + "kioskCount;";
        String deicePart = dispatchStep;
        if (deicePart.equals("")) return "NONE";
        return deicePart;
    }

    // GateAssignment input checks on bufferMin, weatherUnits; one bit per failed rule
    public static long validateGateAssignmentDispatchMask(long bufferMin, long weatherUnits) {
        long cargoGrade = 0L;
        if (bufferMin > 84L) cargoGrade += 2L;
        if (weatherUnits < 508L) cargoGrade += 4L;
        return cargoGrade;
    }

    // GateAssignment input checks on bufferMin, dispatchItems; returns the number of failures
    public static long inspectGateAssignmentPaxErrorsBoarding(long bufferMin, long dispatchItems) {
        if (bufferMin == 0L) return 0L;
        long deiceRank = 0L;
        if (bufferMin < 8L || bufferMin > 87L) deiceRank += 1L;
        if (dispatchItems < 897L) deiceRank += 1L;
        long paxStep = deiceRank;
        return paxStep;
    }
}
