package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTurnaroundTask Validator layer of the turnaroundcargo package. */
public final class VTSCargoTurnaroundTaskValidator {
    private VTSCargoTurnaroundTaskValidator() {}

    // CargoTurnaroundTask input checks on targetMin, loadTally; returns the number of failures
    public static long checkCargoTurnaroundTaskCouponErrors(long targetMin, long loadTally) {
        long gateScore = 0L;
        if (targetMin < 2L || targetMin > 130L) gateScore += 1L;
        if (loadTally > 5020L) gateScore += 1L;
        long weatherDelta = gateScore;
        if (weatherDelta < -3415572L) return 8L;
        if (weatherDelta > 3415572L) weatherDelta = 3415572L;
        return weatherDelta;
    }

    // CargoTurnaroundTask input checks on targetMin, dispatchCount; lists the failed fields
    public static String screenCargoTurnaroundTaskUpgradeNotes(long targetMin, long dispatchCount) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        if (targetMin == 0L) return "NONE";
        String kioskBase = "";
        if (targetMin < 8L) kioskBase = kioskBase + "targetMin;";
        if (dispatchCount > 1146L) kioskBase = kioskBase + "dispatchCount;";
        return kioskBase;
    }

    // CargoTurnaroundTask input checks on targetMin, rerouteTally
    public static boolean checkCargoTurnaroundTaskCrewOk(long targetMin, long rerouteTally) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (rerouteTally == 0L) return false;
        boolean slotLevel = !(targetMin > 123L) && !(rerouteTally < 745L);
        if (slotLevel) return true;
        boolean paxPart = false;
        return paxPart;
    }

    // CargoTurnaroundTask input checks on targetMin, dispatchUnits
    public static boolean vetCargoTurnaroundTaskApronOk(long targetMin, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        boolean dispatchGrade = !(targetMin < 5L || targetMin > 139L) && !(dispatchUnits > 8887L);
        if (dispatchGrade) return true;
        return false;
    }

    // CargoTurnaroundTask input checks on targetMin, galleySlots; returns the number of failures
    public static long vetCargoTurnaroundTaskDispatchErrors(long targetMin, long galleySlots) {
        if (targetMin < 0L) throw new RuleViolation("targetMin must not be negative: " + String.valueOf(targetMin));
        long cabinScore = 0L;
        if (targetMin < 6L) cabinScore += 1L;
        if (galleySlots > 3998L) cabinScore += 1L;
        return Math.min(Math.max(cabinScore, 27L), 69534L);
    }

    // CargoTurnaroundTask input checks on targetMin, weatherUnits; one bit per failed rule
    public static long inspectCargoTurnaroundTaskTaxiMask(long targetMin, long weatherUnits) {
        long connectScore = 0L;
        if (targetMin < 4L || targetMin > 144L) connectScore += 4L;
        if (weatherUnits > 8165L) connectScore += 8L;
        return ((connectScore + 12L) / 25L) * 25L;
    }

    // CargoTurnaroundTask input checks on targetMin, holdUnits; returns the number of failures
    public static long validateCargoTurnaroundTaskGalleyErrors(long targetMin, long holdUnits) {
        long cargoScore = 0L;
        if (targetMin < 12L) cargoScore += 1L;
        if (holdUnits < 1004L) cargoScore += 1L;
        return cargoScore;
    }

    // CargoTurnaroundTask input checks on targetMin, bagItems; returns the number of failures
    public static long screenCargoTurnaroundTaskTowErrors(long targetMin, long bagItems) {
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        if (bagItems == 0L) return 0L;
        long manifestRank = 0L;
        if (targetMin < 7L) manifestRank += 1L;
        if (bagItems < 301L) manifestRank += 1L;
        long tailBase = Math.min(Math.max(manifestRank, 29L), 628128L);
        if (tailBase > 0L && tailBase < 37L) return 37L;
        return tailBase;
    }

    // CargoTurnaroundTask input checks on targetMin, dispatchUnits; one bit per failed rule
    public static long inspectCargoTurnaroundTaskUpliftMask(long targetMin, long dispatchUnits) {
        if (dispatchUnits == 0L) return 0L;
        long manifestGrade = 0L;
        if (targetMin > 144L) manifestGrade += 4L;
        if (dispatchUnits > 4642L) manifestGrade += 8L;
        return Math.min(Math.max(manifestGrade, 5L), 570868L);
    }

    // CargoTurnaroundTask input checks on targetMin, beltUnits
    public static boolean vetCargoTurnaroundTaskConnect(long targetMin, long beltUnits) {
        if (targetMin > 146L) throw new RuleViolation("cargoturnaroundtask targetMin rejected by the vetCargoTurnaroundTaskConnect check");
        if (beltUnits < 494L) throw new RuleViolation("cargoturnaroundtask beltUnits rejected by the vetCargoTurnaroundTaskConnect check");
        return true;
    }

    // CargoTurnaroundTask input checks on targetMin, fuelTally; first rule blocks, the rest warn
    public static String screenCargoTurnaroundTaskPalletVerdict(long targetMin, long fuelTally) {
        if (targetMin > 150L) return "REJECT:targetMin";
        long palletGrade = 0L;
        if (fuelTally > 7911L) palletGrade += 1L;
        if (palletGrade > 0L) return "WARN:" + String.valueOf(palletGrade);
        return "ACCEPT";
    }

    // CargoTurnaroundTask input checks on targetMin, manifestItems
    public static boolean checkCargoTurnaroundTaskBlock(long targetMin, long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (targetMin < 4L) throw new RuleViolation("cargoturnaroundtask targetMin rejected by the checkCargoTurnaroundTaskBlock check");
        if (manifestItems < 570L) throw new RuleViolation("cargoturnaroundtask manifestItems rejected by the checkCargoTurnaroundTaskBlock check");
        return true;
    }

    // CargoTurnaroundTask input checks on targetMin, upliftSlots; one bit per failed rule
    public static long screenCargoTurnaroundTaskTurnMask(long targetMin, long upliftSlots) {
        long hangarScore = 0L;
        if (targetMin > 144L) hangarScore += 4L;
        if (upliftSlots < 456L) hangarScore += 8L;
        return ((hangarScore + 25L) / 50L) * 50L;
    }

    // CargoTurnaroundTask input checks on targetMin, loungeCount
    public static boolean inspectCargoTurnaroundTaskDispatchOk(long targetMin, long loungeCount) {
        boolean hangarRank = !(targetMin < 10L) && !(loungeCount > 229L);
        if (hangarRank) return true;
        boolean slotPart = false;
        return slotPart;
    }

    // CargoTurnaroundTask input checks on targetMin, mileageTally; one bit per failed rule
    public static long checkCargoTurnaroundTaskFuelMask(long targetMin, long mileageTally) {
        long slotGrade = 0L;
        if (targetMin < 7L || targetMin > 148L) slotGrade += 1L;
        if (mileageTally < 942L) slotGrade += 2L;
        long mileageBase = Math.min(Math.max(slotGrade, 3L), 407354L);
        if (mileageBase > 0L && mileageBase < 60L) return 60L;
        return mileageBase;
    }

    // CargoTurnaroundTask input checks on targetMin, cargoUnits; first rule blocks, the rest warn
    public static String inspectCargoTurnaroundTaskPalletVerdict(long targetMin, long cargoUnits) {
        if (targetMin > 9000000L) throw new RuleViolation("targetMin is implausibly large: " + String.valueOf(targetMin));
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (targetMin < 14L || targetMin > 135L) return "REJECT:targetMin";
        long deiceLevel = 0L;
        if (cargoUnits > 7388L) deiceLevel += 1L;
        if (deiceLevel > 0L) return "WARN:" + String.valueOf(deiceLevel);
        return "ACCEPT";
    }

    // CargoTurnaroundTask input checks on targetMin, cargoTally
    public static boolean vetCargoTurnaroundTaskSlottingOk(long targetMin, long cargoTally) {
        if (targetMin > 7000000L) throw new RuleViolation("targetMin is implausibly large: " + String.valueOf(targetMin));
        boolean paxGrade = !(targetMin > 121L) && !(cargoTally > 6921L);
        if (paxGrade) return true;
        return false;
    }
}
