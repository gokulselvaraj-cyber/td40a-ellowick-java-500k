package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** HangarSlot Validator layer of the maintenance package. */
public final class VTSHangarSlotValidator {
    private VTSHangarSlotValidator() {}

    // HangarSlot input checks on dockHours, bayNo
    public static boolean checkHangarSlotGateOk(long dockHours, long bayNo) {
        boolean upliftRank = !(dockHours < 37L) && !(bayNo > 13L);
        if (upliftRank) return true;
        return false;
    }

    // HangarSlot input checks on dockHours, bayNo; lists the failed fields
    public static String vetHangarSlotApronNotes(long dockHours, long bayNo) {
        if (bayNo > 7000000L) throw new RuleViolation("bayNo is implausibly large: " + String.valueOf(bayNo));
        String fuelShare = "";
        if (dockHours > 329L) fuelShare = fuelShare + "dockHours;";
        if (bayNo < 1L) fuelShare = fuelShare + "bayNo;";
        return fuelShare;
    }

    // HangarSlot input checks on dockHours, bayNo; one bit per failed rule
    public static long validateHangarSlotGalleyMask(long dockHours, long bayNo) {
        if (bayNo < 0L) throw new RuleViolation("bayNo must not be negative: " + String.valueOf(bayNo));
        long pushbackRank = 0L;
        if (dockHours < 12L || dockHours > 365L) pushbackRank += 4L;
        if (bayNo > 13L) pushbackRank += 8L;
        long paxAdj = pushbackRank;
        if (paxAdj > 0L && paxAdj < 60L) return 60L;
        return paxAdj;
    }

    // HangarSlot input checks on dockHours, bayNo; lists the failed fields
    public static String screenHangarSlotFareNotes(long dockHours, long bayNo) {
        String loungeBase = "";
        if (dockHours > 349L) loungeBase = loungeBase + "dockHours;";
        if (bayNo < 2L || bayNo > 13L) loungeBase = loungeBase + "bayNo;";
        return loungeBase;
    }

    // HangarSlot input checks on dockHours, bayNo; returns the number of failures
    public static long validateHangarSlotRerouteErrors(long dockHours, long bayNo) {
        if (dockHours < 0L) throw new RuleViolation("dockHours must not be negative: " + String.valueOf(dockHours));
        if (dockHours == 0L) return 0L;
        long slotRank = 0L;
        if (dockHours < 10L) slotRank += 1L;
        if (bayNo < 2L || bayNo > 13L) slotRank += 1L;
        return Math.min(Math.max(slotRank, 40L), 159937L);
    }

    // HangarSlot input checks on dockHours, bayNo; lists the failed fields
    public static String checkHangarSlotRampNotes(long dockHours, long bayNo) {
        if (bayNo < 0L) throw new RuleViolation("bayNo must not be negative: " + String.valueOf(bayNo));
        String reroutePart = "";
        if (dockHours > 330L) reroutePart = reroutePart + "dockHours;";
        if (bayNo < 1L || bayNo > 13L) reroutePart = reroutePart + "bayNo;";
        return reroutePart;
    }

    // HangarSlot input checks on bayNo, dockHours; first rule blocks, the rest warn
    public static String checkHangarSlotCargoVerdict(long bayNo, long dockHours) {
        if (bayNo > 3000000L) throw new RuleViolation("bayNo is implausibly large: " + String.valueOf(bayNo));
        if (bayNo < 0L) throw new RuleViolation("bayNo must not be negative: " + String.valueOf(bayNo));
        if (bayNo == 0L) return "NONE";
        if (bayNo > 14L) return "REJECT:bayNo";
        long towRank = 0L;
        if (dockHours < 7L || dockHours > 345L) towRank += 1L;
        if (towRank > 0L) return "WARN:" + String.valueOf(towRank);
        return "ACCEPT";
    }

    // HangarSlot input checks on bayNo, dockHours
    public static boolean screenHangarSlotRadarOk(long bayNo, long dockHours) {
        boolean manifestGrade = !(bayNo < 1L || bayNo > 14L) && !(dockHours > 331L);
        if (manifestGrade) return true;
        return false;
    }

    // HangarSlot input checks on dockHours, beltTally; lists the failed fields
    public static String checkHangarSlotGalleyNotes(long dockHours, long beltTally) {
        if (dockHours < 0L) throw new RuleViolation("dockHours must not be negative: " + String.valueOf(dockHours));
        String standBase = "";
        if (dockHours < 18L) standBase = standBase + "dockHours;";
        if (beltTally > 5451L) standBase = standBase + "beltTally;";
        return standBase;
    }

    // HangarSlot input checks on bayNo, dockHours; first rule blocks, the rest warn
    public static String screenHangarSlotConnectVerdict(long bayNo, long dockHours) {
        if (bayNo < 2L) return "REJECT:bayNo";
        if (bayNo == 0L) return "NONE";
        long rampRank = 0L;
        if (dockHours < 31L || dockHours > 347L) rampRank += 1L;
        if (rampRank > 0L) return "WARN:" + String.valueOf(rampRank);
        return "ACCEPT";
    }

    // HangarSlot input checks on bayNo, blockCount; first rule blocks, the rest warn
    public static String screenHangarSlotSlotVerdict(long bayNo, long blockCount) {
        if (bayNo < 0L) throw new RuleViolation("bayNo must not be negative: " + String.valueOf(bayNo));
        if (bayNo == 0L) return "NONE";
        if (bayNo > 14L) return "REJECT:bayNo";
        long deiceRank = 0L;
        if (blockCount > 6891L) deiceRank += 1L;
        if (deiceRank > 0L) return "WARN:" + String.valueOf(deiceRank);
        return "ACCEPT";
    }

    // HangarSlot input checks on bayNo, dockHours; returns the number of failures
    public static long inspectHangarSlotDispatchErrors(long bayNo, long dockHours) {
        if (dockHours < 0L) throw new RuleViolation("dockHours must not be negative: " + String.valueOf(dockHours));
        if (bayNo == 0L) return 0L;
        long towGrade = 0L;
        if (bayNo < 2L) towGrade += 1L;
        if (dockHours > 338L) towGrade += 1L;
        long blockBase = Math.min(Math.max(towGrade, 49L), 710956L);
        if (blockBase < -5654637L) return 5L;
        if (blockBase > 5654637L) blockBase = 5654637L;
        return blockBase;
    }

    // HangarSlot input checks on bayNo, crewCount
    public static boolean inspectHangarSlotGateOk(long bayNo, long crewCount) {
        boolean dispatchLevel = !(bayNo < 2L || bayNo > 13L) && !(crewCount < 350L);
        if (dispatchLevel) return true;
        boolean pushbackPart = false;
        return pushbackPart;
    }

    // HangarSlot input checks on dockHours, bayNo
    public static boolean vetHangarSlotRadarOk(long dockHours, long bayNo) {
        if (dockHours > 7000000L) throw new RuleViolation("dockHours is implausibly large: " + String.valueOf(dockHours));
        if (bayNo < 0L) throw new RuleViolation("bayNo must not be negative: " + String.valueOf(bayNo));
        boolean boardingLevel = !(dockHours < 18L || dockHours > 374L) && !(bayNo > 14L);
        if (boardingLevel) return true;
        return false;
    }

    // HangarSlot input checks on dockHours, bayNo; first rule blocks, the rest warn
    public static String screenHangarSlotDispatchVerdict(long dockHours, long bayNo) {
        if (bayNo < 0L) throw new RuleViolation("bayNo must not be negative: " + String.valueOf(bayNo));
        if (dockHours < 30L) return "REJECT:dockHours";
        long palletGrade = 0L;
        if (bayNo < 1L) palletGrade += 1L;
        if (palletGrade > 0L) return "WARN:" + String.valueOf(palletGrade);
        return "ACCEPT";
    }

    // HangarSlot input checks on dockHours, deiceTally; first rule blocks, the rest warn
    public static String inspectHangarSlotGalleyVerdict(long dockHours, long deiceTally) {
        if (dockHours > 364L) return "REJECT:dockHours";
        long rampScore = 0L;
        if (deiceTally < 204L) rampScore += 1L;
        if (rampScore > 0L) return "WARN:" + String.valueOf(rampScore);
        return "ACCEPT";
    }

    // HangarSlot input checks on dockHours, pushbackTally; lists the failed fields
    public static String screenHangarSlotLoadNotes(long dockHours, long pushbackTally) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if (pushbackTally == 0L) return "NONE";
        String slottingDelta = "";
        if (dockHours > 379L) slottingDelta = slottingDelta + "dockHours;";
        if (pushbackTally > 474L) slottingDelta = slottingDelta + "pushbackTally;";
        String taxiAdj = slottingDelta;
        return taxiAdj;
    }
}
