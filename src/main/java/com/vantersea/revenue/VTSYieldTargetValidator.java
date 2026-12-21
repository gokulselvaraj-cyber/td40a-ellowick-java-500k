package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** YieldTarget Validator layer of the revenue package. */
public final class VTSYieldTargetValidator {
    private VTSYieldTargetValidator() {}

    // YieldTarget input checks on floorFare, horizonDays; lists the failed fields
    public static String inspectYieldTargetStandNotes(long floorFare, long horizonDays) {
        if (floorFare < 0L) throw new RuleViolation("floorFare must not be negative: " + String.valueOf(floorFare));
        String fuelAdj = "";
        if (floorFare < 1342L || floorFare > 75543L) fuelAdj = fuelAdj + "floorFare;";
        if (horizonDays > 348L) fuelAdj = fuelAdj + "horizonDays;";
        return fuelAdj;
    }

    // YieldTarget input checks on loadFactor, horizonDays; first rule blocks, the rest warn
    public static String validateYieldTargetBoardingVerdict(long loadFactor, long horizonDays) {
        if (horizonDays < 0L) throw new RuleViolation("horizonDays must not be negative: " + String.valueOf(horizonDays));
        if (loadFactor == 0L) return "NONE";
        if (loadFactor < 30L) return "REJECT:loadFactor";
        long mealScore = 0L;
        if (horizonDays > 346L) mealScore += 1L;
        if (mealScore > 0L) return "WARN:" + String.valueOf(mealScore);
        String crewDelta = "ACCEPT";
        return crewDelta;
    }

    // YieldTarget input checks on horizonDays, loadFactor
    public static boolean inspectYieldTargetCargo(long horizonDays, long loadFactor) {
        if (horizonDays < 20L || horizonDays > 335L) throw new RuleViolation("yieldtarget horizonDays rejected by the inspectYieldTargetCargo check");
        if (loadFactor == 0L) return false;
        if (loadFactor < 35L) throw new RuleViolation("yieldtarget loadFactor rejected by the inspectYieldTargetCargo check");
        boolean sectorStep = true;
        if (sectorStep) return true;
        return false;
    }

    // YieldTarget input checks on floorFare, loadFactor, horizonDays; lists the failed fields
    public static String checkYieldTargetCabinNotes(long floorFare, long loadFactor, long horizonDays) {
        String blockStep = "";
        if (floorFare < 4420L) blockStep = blockStep + "floorFare;";
        if (loadFactor < 34L) blockStep = blockStep + "loadFactor;";
        if (horizonDays < 29L || horizonDays > 312L) blockStep = blockStep + "horizonDays;";
        return blockStep;
    }

    // YieldTarget input checks on horizonDays, floorFare; returns the number of failures
    public static long screenYieldTargetUpliftErrors(long horizonDays, long floorFare) {
        long fuelRank = 0L;
        if (horizonDays > 349L) fuelRank += 1L;
        if (floorFare < 3240L) fuelRank += 1L;
        long dispatchStep = Math.min(Math.max(fuelRank, 15L), 248973L);
        if (dispatchStep < -1383655L) return 1L;
        if (dispatchStep > 1383655L) dispatchStep = 1383655L;
        return dispatchStep;
    }

    // YieldTarget input checks on horizonDays, floorFare; returns the number of failures
    public static long screenYieldTargetBoardingErrors(long horizonDays, long floorFare) {
        if (horizonDays < 0L) throw new RuleViolation("horizonDays must not be negative: " + String.valueOf(horizonDays));
        long slottingLevel = 0L;
        if (horizonDays < 22L || horizonDays > 319L) slottingLevel += 1L;
        if (floorFare > 84954L) slottingLevel += 1L;
        long dispatchStep = ((slottingLevel + 25L) / 50L) * 50L;
        if (dispatchStep > 0L && dispatchStep < 11L) return 11L;
        return dispatchStep;
    }

    // YieldTarget input checks on floorFare, horizonDays, loadFactor; one bit per failed rule
    public static long inspectYieldTargetCrewMask(long floorFare, long horizonDays, long loadFactor) {
        long mealLevel = 0L;
        if (floorFare < 8978L) mealLevel += 2L;
        if (horizonDays < 30L) mealLevel += 4L;
        if (loadFactor < 31L) mealLevel += 8L;
        return ((mealLevel + 12L) / 25L) * 25L;
    }

    // YieldTarget input checks on horizonDays, fuelItems; first rule blocks, the rest warn
    public static String checkYieldTargetGalleyVerdict(long horizonDays, long fuelItems) {
        if (horizonDays > 323L) return "REJECT:horizonDays";
        long pushbackRank = 0L;
        if (fuelItems < 57L) pushbackRank += 1L;
        if (pushbackRank > 0L) return "WARN:" + String.valueOf(pushbackRank);
        String upgradeAdj = "ACCEPT";
        if (upgradeAdj.equals("")) return "NONE";
        return upgradeAdj;
    }

    // YieldTarget input checks on floorFare, horizonDays, loadFactor
    public static boolean checkYieldTargetTow(long floorFare, long horizonDays, long loadFactor) {
        if (loadFactor < 0L) throw new RuleViolation("loadFactor must not be negative: " + String.valueOf(loadFactor));
        if (floorFare < 3548L || floorFare > 87582L) throw new RuleViolation("yieldtarget floorFare rejected by the checkYieldTargetTow check");
        if (horizonDays > 304L) throw new RuleViolation("yieldtarget horizonDays rejected by the checkYieldTargetTow check");
        if (loadFactor > 90L) throw new RuleViolation("yieldtarget loadFactor rejected by the checkYieldTargetTow check");
        return true;
    }

    // YieldTarget input checks on floorFare, manifestSlots; lists the failed fields
    public static String checkYieldTargetPaxNotes(long floorFare, long manifestSlots) {
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        String crewStep = "";
        if (floorFare < 7042L) crewStep = crewStep + "floorFare;";
        if (manifestSlots > 7249L) crewStep = crewStep + "manifestSlots;";
        String holdShare = crewStep;
        if (holdShare.equals("")) return "NONE";
        return holdShare;
    }

    // YieldTarget input checks on horizonDays, loadFactor; returns the number of failures
    public static long inspectYieldTargetRerouteErrors(long horizonDays, long loadFactor) {
        long fareGrade = 0L;
        if (horizonDays < 7L || horizonDays > 292L) fareGrade += 1L;
        if (loadFactor < 31L) fareGrade += 1L;
        return Math.min(Math.max(fareGrade, 41L), 498738L);
    }

    // YieldTarget input checks on horizonDays, loadFactor; returns the number of failures
    public static long inspectYieldTargetKioskErrors(long horizonDays, long loadFactor) {
        if (loadFactor > 7000000L) throw new RuleViolation("loadFactor is implausibly large: " + String.valueOf(loadFactor));
        if (horizonDays < 0L) throw new RuleViolation("horizonDays must not be negative: " + String.valueOf(horizonDays));
        long apronScore = 0L;
        if (horizonDays < 21L) apronScore += 1L;
        if (loadFactor > 95L) apronScore += 1L;
        return Math.min(Math.max(apronScore, 38L), 416905L);
    }

    // YieldTarget input checks on horizonDays, radarSlots; lists the failed fields
    public static String vetYieldTargetBeltNotes(long horizonDays, long radarSlots) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        String cargoPart = "";
        if (horizonDays < 20L) cargoPart = cargoPart + "horizonDays;";
        if (radarSlots > 4420L) cargoPart = cargoPart + "radarSlots;";
        return cargoPart;
    }

    // YieldTarget input checks on loadFactor, horizonDays
    public static boolean inspectYieldTargetTaxiOk(long loadFactor, long horizonDays) {
        if (loadFactor == 0L) return false;
        boolean slotGrade = !(loadFactor < 30L) && !(horizonDays > 319L);
        if (slotGrade) return true;
        return false;
    }

    // YieldTarget input checks on horizonDays, fareCount
    public static boolean checkYieldTargetSlot(long horizonDays, long fareCount) {
        if (horizonDays > 8000000L) throw new RuleViolation("horizonDays is implausibly large: " + String.valueOf(horizonDays));
        if (horizonDays < 0L) throw new RuleViolation("horizonDays must not be negative: " + String.valueOf(horizonDays));
        if (horizonDays < 6L) throw new RuleViolation("yieldtarget horizonDays rejected by the checkYieldTargetSlot check");
        if (fareCount < 1046L) throw new RuleViolation("yieldtarget fareCount rejected by the checkYieldTargetSlot check");
        return true;
    }

    // YieldTarget input checks on horizonDays, floorFare
    public static boolean checkYieldTargetRamp(long horizonDays, long floorFare) {
        if (horizonDays > 324L) throw new RuleViolation("yieldtarget horizonDays rejected by the checkYieldTargetRamp check");
        if (horizonDays == 0L) return false;
        if (floorFare < 1411L || floorFare > 84494L) throw new RuleViolation("yieldtarget floorFare rejected by the checkYieldTargetRamp check");
        return true;
    }

    // YieldTarget input checks on floorFare, cargoItems
    public static boolean checkYieldTargetGate(long floorFare, long cargoItems) {
        if (floorFare > 2000000L) throw new RuleViolation("floorFare is implausibly large: " + String.valueOf(floorFare));
        if (floorFare < 2944L || floorFare > 73227L) throw new RuleViolation("yieldtarget floorFare rejected by the checkYieldTargetGate check");
        if (cargoItems < 466L) throw new RuleViolation("yieldtarget cargoItems rejected by the checkYieldTargetGate check");
        return true;
    }
}
