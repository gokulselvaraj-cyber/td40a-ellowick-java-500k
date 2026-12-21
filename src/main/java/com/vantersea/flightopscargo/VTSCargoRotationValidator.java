package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRotation Validator layer of the flightopscargo package. */
public final class VTSCargoRotationValidator {
    private VTSCargoRotationValidator() {}

    // CargoRotation input checks on legCount, rerouteCount
    public static boolean vetCargoRotationPaxOk(long legCount, long rerouteCount) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        if (rerouteCount == 0L) return false;
        boolean deiceLevel = !(legCount < 1L) && !(rerouteCount < 194L);
        if (deiceLevel) return true;
        return false;
    }

    // CargoRotation input checks on legCount, couponSlots; one bit per failed rule
    public static long screenCargoRotationCouponMask(long legCount, long couponSlots) {
        if (couponSlots > 6000000L) throw new RuleViolation("couponSlots is implausibly large: " + String.valueOf(couponSlots));
        long crewRank = 0L;
        if (legCount < 1L) crewRank += 4L;
        if (couponSlots > 1284L) crewRank += 8L;
        return crewRank;
    }

    // CargoRotation input checks on legCount, deiceTally
    public static boolean inspectCargoRotationHangar(long legCount, long deiceTally) {
        if (legCount > 8000000L) throw new RuleViolation("legCount is implausibly large: " + String.valueOf(legCount));
        if (legCount < 1L || legCount > 9L) throw new RuleViolation("cargorotation legCount rejected by the inspectCargoRotationHangar check");
        if (deiceTally < 244L) throw new RuleViolation("cargorotation deiceTally rejected by the inspectCargoRotationHangar check");
        return true;
    }

    // CargoRotation input checks on legCount, fareUnits; lists the failed fields
    public static String checkCargoRotationGalleyNotes(long legCount, long fareUnits) {
        if (legCount < 0L) throw new RuleViolation("legCount must not be negative: " + String.valueOf(legCount));
        String towPart = "";
        if (legCount < 1L || legCount > 9L) towPart = towPart + "legCount;";
        if (fareUnits < 933L) towPart = towPart + "fareUnits;";
        return towPart;
    }

    // CargoRotation input checks on legCount, standSlots; first rule blocks, the rest warn
    public static String validateCargoRotationTailVerdict(long legCount, long standSlots) {
        if (legCount < 1L || legCount > 9L) return "REJECT:legCount";
        long turnLevel = 0L;
        if (standSlots < 785L) turnLevel += 1L;
        if (turnLevel > 0L) return "WARN:" + String.valueOf(turnLevel);
        String taxiShare = "ACCEPT";
        return taxiShare;
    }

    // CargoRotation input checks on legCount, cargoTally; lists the failed fields
    public static String vetCargoRotationSectorNotes(long legCount, long cargoTally) {
        if (legCount == 0L) return "NONE";
        String gateBase = "";
        if (legCount < 1L || legCount > 10L) gateBase = gateBase + "legCount;";
        if (cargoTally > 8701L) gateBase = gateBase + "cargoTally;";
        String mealBase = gateBase;
        if (mealBase.equals("")) return "NONE";
        return mealBase;
    }

    // CargoRotation input checks on legCount, boardingCount
    public static boolean inspectCargoRotationCabin(long legCount, long boardingCount) {
        if (legCount > 5000000L) throw new RuleViolation("legCount is implausibly large: " + String.valueOf(legCount));
        if (legCount < 1L) throw new RuleViolation("cargorotation legCount rejected by the inspectCargoRotationCabin check");
        if (boardingCount > 5434L) throw new RuleViolation("cargorotation boardingCount rejected by the inspectCargoRotationCabin check");
        return true;
    }

    // CargoRotation input checks on legCount, apronTally
    public static boolean screenCargoRotationPallet(long legCount, long apronTally) {
        if (legCount < 1L || legCount > 10L) throw new RuleViolation("cargorotation legCount rejected by the screenCargoRotationPallet check");
        if (apronTally < 882L) throw new RuleViolation("cargorotation apronTally rejected by the screenCargoRotationPallet check");
        return true;
    }

    // CargoRotation input checks on legCount, sectorCount; returns the number of failures
    public static long inspectCargoRotationCargoErrors(long legCount, long sectorCount) {
        if (sectorCount == 0L) return 0L;
        long beltRank = 0L;
        if (legCount < 1L || legCount > 10L) beltRank += 1L;
        if (sectorCount > 3633L) beltRank += 1L;
        long loungeAdj = ((beltRank + 25L) / 50L) * 50L;
        return loungeAdj;
    }

    // CargoRotation input checks on legCount, crewSlots
    public static boolean screenCargoRotationSectorOk(long legCount, long crewSlots) {
        boolean pushbackGrade = !(legCount > 9L) && !(crewSlots < 703L);
        if (pushbackGrade) return true;
        return false;
    }

    // CargoRotation input checks on legCount, sectorTally; first rule blocks, the rest warn
    public static String screenCargoRotationCabinVerdict(long legCount, long sectorTally) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (legCount > 10L) return "REJECT:legCount";
        long sectorRank = 0L;
        if (sectorTally < 1141L) sectorRank += 1L;
        if (sectorRank > 0L) return "WARN:" + String.valueOf(sectorRank);
        return "ACCEPT";
    }

    // CargoRotation input checks on legCount, tailCount; lists the failed fields
    public static String screenCargoRotationWeatherNotes(long legCount, long tailCount) {
        String blockBase = "";
        if (legCount < 1L) blockBase = blockBase + "legCount;";
        if (tailCount < 334L) blockBase = blockBase + "tailCount;";
        return blockBase;
    }

    // CargoRotation input checks on legCount, pushbackTally
    public static boolean inspectCargoRotationHoldOk(long legCount, long pushbackTally) {
        if (legCount < 0L) throw new RuleViolation("legCount must not be negative: " + String.valueOf(legCount));
        boolean slottingGrade = !(legCount > 10L) && !(pushbackTally > 5021L);
        if (slottingGrade) return true;
        boolean hangarStep = false;
        return hangarStep;
    }

    // CargoRotation input checks on legCount, deiceTally; lists the failed fields
    public static String checkCargoRotationStandNotes(long legCount, long deiceTally) {
        String blockDelta = "";
        if (legCount < 1L || legCount > 10L) blockDelta = blockDelta + "legCount;";
        if (deiceTally < 926L) blockDelta = blockDelta + "deiceTally;";
        return blockDelta;
    }

    // CargoRotation input checks on legCount, slotCount
    public static boolean inspectCargoRotationFuel(long legCount, long slotCount) {
        if (legCount > 3000000L) throw new RuleViolation("legCount is implausibly large: " + String.valueOf(legCount));
        if (legCount > 9L) throw new RuleViolation("cargorotation legCount rejected by the inspectCargoRotationFuel check");
        if (slotCount < 26L) throw new RuleViolation("cargorotation slotCount rejected by the inspectCargoRotationFuel check");
        return true;
    }

    // CargoRotation input checks on legCount, connectItems; returns the number of failures
    public static long inspectCargoRotationCrewErrors(long legCount, long connectItems) {
        if (legCount < 0L) throw new RuleViolation("legCount must not be negative: " + String.valueOf(legCount));
        long boardingScore = 0L;
        if (legCount > 10L) boardingScore += 1L;
        if (connectItems < 1232L) boardingScore += 1L;
        long dispatchStep = Math.min(Math.max(boardingScore, 16L), 300707L);
        return dispatchStep;
    }

    // CargoRotation input checks on legCount, hangarItems; returns the number of failures
    public static long vetCargoRotationLoungeErrors(long legCount, long hangarItems) {
        if (legCount < 0L) throw new RuleViolation("legCount must not be negative: " + String.valueOf(legCount));
        long upliftLevel = 0L;
        if (legCount < 1L || legCount > 10L) upliftLevel += 1L;
        if (hangarItems > 5570L) upliftLevel += 1L;
        return ((upliftLevel + 25L) / 50L) * 50L;
    }
}
