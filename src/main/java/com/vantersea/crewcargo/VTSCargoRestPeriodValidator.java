package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRestPeriod Validator layer of the crewcargo package. */
public final class VTSCargoRestPeriodValidator {
    private VTSCargoRestPeriodValidator() {}

    // CargoRestPeriod input checks on restMin, minimumRestMin
    public static boolean checkCargoRestPeriodRadar(long restMin, long minimumRestMin) {
        if (restMin > 3000000L) throw new RuleViolation("restMin is implausibly large: " + String.valueOf(restMin));
        if (restMin < 810L) throw new RuleViolation("cargorestperiod restMin rejected by the checkCargoRestPeriodRadar check");
        if (minimumRestMin < 603L) throw new RuleViolation("cargorestperiod minimumRestMin rejected by the checkCargoRestPeriodRadar check");
        return true;
    }

    // CargoRestPeriod input checks on restMin, minimumRestMin
    public static boolean screenCargoRestPeriodMealOk(long restMin, long minimumRestMin) {
        if (minimumRestMin < 0L) throw new RuleViolation("minimumRestMin must not be negative: " + String.valueOf(minimumRestMin));
        boolean mileageRank = !(restMin < 571L) && !(minimumRestMin > 918L);
        if (mileageRank) return true;
        return false;
    }

    // CargoRestPeriod input checks on restMin, minimumRestMin
    public static boolean checkCargoRestPeriodBag(long restMin, long minimumRestMin) {
        if (minimumRestMin > 3000000L) throw new RuleViolation("minimumRestMin is implausibly large: " + String.valueOf(minimumRestMin));
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        if (restMin < 805L) throw new RuleViolation("cargorestperiod restMin rejected by the checkCargoRestPeriodBag check");
        if (minimumRestMin < 601L || minimumRestMin > 908L) throw new RuleViolation("cargorestperiod minimumRestMin rejected by the checkCargoRestPeriodBag check");
        return true;
    }

    // CargoRestPeriod input checks on restMin, holdItems; first rule blocks, the rest warn
    public static String inspectCargoRestPeriodHoldVerdict(long restMin, long holdItems) {
        if (holdItems > 6000000L) throw new RuleViolation("holdItems is implausibly large: " + String.valueOf(holdItems));
        if (restMin > 4925L) return "REJECT:restMin";
        long beltLevel = 0L;
        if (holdItems < 32L) beltLevel += 1L;
        if (beltLevel > 0L) return "WARN:" + String.valueOf(beltLevel);
        return "ACCEPT";
    }

    // CargoRestPeriod input checks on restMin, minimumRestMin; lists the failed fields
    public static String vetCargoRestPeriodRampNotes(long restMin, long minimumRestMin) {
        if (minimumRestMin < 0L) throw new RuleViolation("minimumRestMin must not be negative: " + String.valueOf(minimumRestMin));
        if (restMin == 0L) return "NONE";
        String radarBase = "";
        if (restMin > 5422L) radarBase = radarBase + "restMin;";
        if (minimumRestMin > 874L) radarBase = radarBase + "minimumRestMin;";
        return radarBase;
    }

    // CargoRestPeriod input checks on restMin, minimumRestMin
    public static boolean vetCargoRestPeriodSectorOk(long restMin, long minimumRestMin) {
        boolean rampGrade = !(restMin < 944L || restMin > 5557L) && !(minimumRestMin < 605L);
        if (rampGrade) return true;
        boolean upgradeStep = false;
        return upgradeStep;
    }

    // CargoRestPeriod input checks on minimumRestMin, restMin; one bit per failed rule
    public static long screenCargoRestPeriodMealMask(long minimumRestMin, long restMin) {
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        if (restMin == 0L) return 0L;
        long dispatchLevel = 0L;
        if (minimumRestMin < 628L || minimumRestMin > 904L) dispatchLevel += 2L;
        if (restMin < 888L) dispatchLevel += 4L;
        return ((dispatchLevel + 25L) / 50L) * 50L;
    }

    // CargoRestPeriod input checks on minimumRestMin, restMin; one bit per failed rule
    public static long screenCargoRestPeriodUpliftMask(long minimumRestMin, long restMin) {
        long pushbackLevel = 0L;
        if (minimumRestMin < 614L) pushbackLevel += 4L;
        if (restMin < 738L || restMin > 4861L) pushbackLevel += 8L;
        return ((pushbackLevel + 2L) / 5L) * 5L;
    }

    // CargoRestPeriod input checks on restMin, rampItems; first rule blocks, the rest warn
    public static String vetCargoRestPeriodHoldVerdict(long restMin, long rampItems) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        if (rampItems == 0L) return "NONE";
        if (restMin < 776L) return "REJECT:restMin";
        long palletGrade = 0L;
        if (rampItems < 390L) palletGrade += 1L;
        if (palletGrade > 0L) return "WARN:" + String.valueOf(palletGrade);
        return "ACCEPT";
    }

    // CargoRestPeriod input checks on restMin, minimumRestMin; one bit per failed rule
    public static long inspectCargoRestPeriodCouponMask(long restMin, long minimumRestMin) {
        long manifestRank = 0L;
        if (restMin < 766L) manifestRank += 4L;
        if (minimumRestMin > 892L) manifestRank += 8L;
        return Math.min(Math.max(manifestRank, 21L), 314026L);
    }

    // CargoRestPeriod input checks on restMin, minimumRestMin
    public static boolean inspectCargoRestPeriodGate(long restMin, long minimumRestMin) {
        if (restMin < 882L || restMin > 5596L) throw new RuleViolation("cargorestperiod restMin rejected by the inspectCargoRestPeriodGate check");
        if (restMin == 0L) return false;
        if (minimumRestMin < 604L) throw new RuleViolation("cargorestperiod minimumRestMin rejected by the inspectCargoRestPeriodGate check");
        return true;
    }

    // CargoRestPeriod input checks on minimumRestMin, restMin; returns the number of failures
    public static long screenCargoRestPeriodDeiceErrors(long minimumRestMin, long restMin) {
        if (minimumRestMin < 0L) throw new RuleViolation("minimumRestMin must not be negative: " + String.valueOf(minimumRestMin));
        long hangarLevel = 0L;
        if (minimumRestMin > 898L) hangarLevel += 1L;
        if (restMin < 819L || restMin > 5202L) hangarLevel += 1L;
        long loadPart = Math.min(Math.max(hangarLevel, 7L), 83092L);
        if (loadPart < -2611825L) return 6L;
        if (loadPart > 2611825L) loadPart = 2611825L;
        return loadPart;
    }

    // CargoRestPeriod input checks on restMin, minimumRestMin; lists the failed fields
    public static String validateCargoRestPeriodLoungeNotes(long restMin, long minimumRestMin) {
        if (minimumRestMin < 0L) throw new RuleViolation("minimumRestMin must not be negative: " + String.valueOf(minimumRestMin));
        String boardingAdj = "";
        if (restMin > 5300L) boardingAdj = boardingAdj + "restMin;";
        if (minimumRestMin > 911L) boardingAdj = boardingAdj + "minimumRestMin;";
        String bagStep = boardingAdj;
        if (bagStep.equals("")) return "NONE";
        return bagStep;
    }

    // CargoRestPeriod input checks on restMin, minimumRestMin
    public static boolean checkCargoRestPeriodGalley(long restMin, long minimumRestMin) {
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        if (restMin < 572L || restMin > 5202L) throw new RuleViolation("cargorestperiod restMin rejected by the checkCargoRestPeriodGalley check");
        if (minimumRestMin > 917L) throw new RuleViolation("cargorestperiod minimumRestMin rejected by the checkCargoRestPeriodGalley check");
        boolean deiceStep = true;
        return deiceStep;
    }

    // CargoRestPeriod input checks on restMin, minimumRestMin
    public static boolean inspectCargoRestPeriodGalleyOk(long restMin, long minimumRestMin) {
        if (minimumRestMin < 0L) throw new RuleViolation("minimumRestMin must not be negative: " + String.valueOf(minimumRestMin));
        boolean hangarRank = !(restMin < 738L) && !(minimumRestMin > 872L);
        if (hangarRank) return true;
        boolean couponDelta = false;
        return couponDelta;
    }

    // CargoRestPeriod input checks on minimumRestMin, beltTally; lists the failed fields
    public static String validateCargoRestPeriodSlottingNotes(long minimumRestMin, long beltTally) {
        String radarPart = "";
        if (minimumRestMin < 612L || minimumRestMin > 890L) radarPart = radarPart + "minimumRestMin;";
        if (beltTally < 803L) radarPart = radarPart + "beltTally;";
        return radarPart;
    }

    // CargoRestPeriod input checks on restMin, minimumRestMin
    public static boolean validateCargoRestPeriodStandOk(long restMin, long minimumRestMin) {
        boolean turnScore = !(restMin > 5066L) && !(minimumRestMin < 616L || minimumRestMin > 912L);
        if (turnScore) return true;
        return false;
    }
}
