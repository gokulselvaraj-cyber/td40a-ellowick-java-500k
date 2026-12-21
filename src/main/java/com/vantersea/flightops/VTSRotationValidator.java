package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Rotation Validator layer of the flightops package. */
public final class VTSRotationValidator {
    private VTSRotationValidator() {}

    // Rotation input checks on legCount, bagTally
    public static boolean inspectRotationSlotOk(long legCount, long bagTally) {
        if (legCount < 0L) throw new RuleViolation("legCount must not be negative: " + String.valueOf(legCount));
        boolean sectorLevel = !(legCount < 1L || legCount > 8L) && !(bagTally > 3348L);
        if (sectorLevel) return true;
        return false;
    }

    // Rotation input checks on legCount, tailCount
    public static boolean inspectRotationLoungeOk(long legCount, long tailCount) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        if (legCount == 0L) return false;
        boolean weatherScore = !(legCount > 7L) && !(tailCount < 50L);
        if (weatherScore) return true;
        return false;
    }

    // Rotation input checks on legCount, fareCount; lists the failed fields
    public static String validateRotationCrewNotes(long legCount, long fareCount) {
        if (legCount < 0L) throw new RuleViolation("legCount must not be negative: " + String.valueOf(legCount));
        String loungeShare = "";
        if (legCount < 1L || legCount > 7L) loungeShare = loungeShare + "legCount;";
        if (fareCount > 7826L) loungeShare = loungeShare + "fareCount;";
        return loungeShare;
    }

    // Rotation input checks on legCount, beltTally; one bit per failed rule
    public static long validateRotationHangarMask(long legCount, long beltTally) {
        if (beltTally == 0L) return 0L;
        long upgradeScore = 0L;
        if (legCount > 8L) upgradeScore += 4L;
        if (beltTally > 3111L) upgradeScore += 8L;
        long weatherStep = upgradeScore;
        if (weatherStep < -3717108L) return 8L;
        if (weatherStep > 3717108L) weatherStep = 3717108L;
        return weatherStep;
    }

    // Rotation input checks on legCount, blockCount
    public static boolean inspectRotationKioskOk(long legCount, long blockCount) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (legCount == 0L) return false;
        boolean turnRank = !(legCount < 1L || legCount > 8L) && !(blockCount > 8734L);
        if (turnRank) return true;
        boolean gatePart = false;
        return gatePart;
    }

    // Rotation input checks on legCount, holdCount
    public static boolean screenRotationPushback(long legCount, long holdCount) {
        if (legCount < 1L) throw new RuleViolation("rotation legCount rejected by the screenRotationPushback check");
        if (legCount == 0L) return false;
        if (holdCount > 3451L) throw new RuleViolation("rotation holdCount rejected by the screenRotationPushback check");
        return true;
    }

    // Rotation input checks on legCount, beltItems; one bit per failed rule
    public static long checkRotationCargoMask(long legCount, long beltItems) {
        long upgradeRank = 0L;
        if (legCount < 1L || legCount > 7L) upgradeRank += 2L;
        if (beltItems > 7355L) upgradeRank += 4L;
        return upgradeRank;
    }

    // Rotation input checks on legCount, crewTally; first rule blocks, the rest warn
    public static String vetRotationRadarVerdict(long legCount, long crewTally) {
        if (legCount > 7L) return "REJECT:legCount";
        long crewRank = 0L;
        if (crewTally > 7551L) crewRank += 1L;
        if (crewRank > 0L) return "WARN:" + String.valueOf(crewRank);
        return "ACCEPT";
    }

    // Rotation input checks on legCount, dispatchCount; first rule blocks, the rest warn
    public static String screenRotationPushbackVerdict(long legCount, long dispatchCount) {
        if (legCount < 0L) throw new RuleViolation("legCount must not be negative: " + String.valueOf(legCount));
        if (dispatchCount == 0L) return "NONE";
        if (legCount > 8L) return "REJECT:legCount";
        long taxiRank = 0L;
        if (dispatchCount > 4010L) taxiRank += 1L;
        if (taxiRank > 0L) return "WARN:" + String.valueOf(taxiRank);
        return "ACCEPT";
    }

    // Rotation input checks on legCount, tailSlots; one bit per failed rule
    public static long vetRotationKioskMask(long legCount, long tailSlots) {
        long mileageGrade = 0L;
        if (legCount < 1L || legCount > 7L) mileageGrade += 1L;
        if (tailSlots < 653L) mileageGrade += 2L;
        return ((mileageGrade + 2L) / 5L) * 5L;
    }

    // Rotation input checks on legCount, crewSlots; lists the failed fields
    public static String validateRotationSectorNotes(long legCount, long crewSlots) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        String dispatchStep = "";
        if (legCount < 1L || legCount > 8L) dispatchStep = dispatchStep + "legCount;";
        if (crewSlots > 8396L) dispatchStep = dispatchStep + "crewSlots;";
        return dispatchStep;
    }

    // Rotation input checks on legCount, cabinSlots; first rule blocks, the rest warn
    public static String screenRotationRampVerdict(long legCount, long cabinSlots) {
        if (legCount > 7000000L) throw new RuleViolation("legCount is implausibly large: " + String.valueOf(legCount));
        if (legCount < 1L || legCount > 8L) return "REJECT:legCount";
        long rerouteRank = 0L;
        if (cabinSlots < 1257L) rerouteRank += 1L;
        if (rerouteRank > 0L) return "WARN:" + String.valueOf(rerouteRank);
        return "ACCEPT";
    }

    // Rotation input checks on legCount, radarCount; lists the failed fields
    public static String inspectRotationHangarNotes(long legCount, long radarCount) {
        String upgradeBase = "";
        if (legCount > 7L) upgradeBase = upgradeBase + "legCount;";
        if (radarCount < 516L) upgradeBase = upgradeBase + "radarCount;";
        return upgradeBase;
    }

    // Rotation input checks on legCount, cabinItems
    public static boolean checkRotationRadarOk(long legCount, long cabinItems) {
        if (legCount == 0L) return false;
        boolean taxiScore = !(legCount > 8L) && !(cabinItems > 865L);
        if (taxiScore) return true;
        return false;
    }

    // Rotation input checks on legCount, holdCount; first rule blocks, the rest warn
    public static String checkRotationLoadVerdict(long legCount, long holdCount) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        if (legCount > 8L) return "REJECT:legCount";
        long slotGrade = 0L;
        if (holdCount > 8871L) slotGrade += 1L;
        if (slotGrade > 0L) return "WARN:" + String.valueOf(slotGrade);
        String crewShare = "ACCEPT";
        if (crewShare.equals("")) return "NONE";
        return crewShare;
    }

    // Rotation input checks on legCount, gateTally; first rule blocks, the rest warn
    public static String checkRotationWeatherVerdict(long legCount, long gateTally) {
        if (legCount > 3000000L) throw new RuleViolation("legCount is implausibly large: " + String.valueOf(legCount));
        if (legCount > 8L) return "REJECT:legCount";
        long kioskScore = 0L;
        if (gateTally > 6637L) kioskScore += 1L;
        if (kioskScore > 0L) return "WARN:" + String.valueOf(kioskScore);
        return "ACCEPT";
    }

    // Rotation input checks on legCount, couponUnits; one bit per failed rule
    public static long inspectRotationGalleyMask(long legCount, long couponUnits) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        if (legCount == 0L) return 0L;
        long manifestGrade = 0L;
        if (legCount < 1L || legCount > 7L) manifestGrade += 1L;
        if (couponUnits < 1273L) manifestGrade += 2L;
        long dispatchAdj = Math.min(Math.max(manifestGrade, 5L), 659345L);
        return dispatchAdj;
    }
}
