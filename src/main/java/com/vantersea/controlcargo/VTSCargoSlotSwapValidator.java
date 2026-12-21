package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotSwap Validator layer of the controlcargo package. */
public final class VTSCargoSlotSwapValidator {
    private VTSCargoSlotSwapValidator() {}

    // CargoSlotSwap input checks on givenMin, mealTally; lists the failed fields
    public static String vetCargoSlotSwapCouponNotes(long givenMin, long mealTally) {
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        String boardingPart = "";
        if (givenMin < 11L || givenMin > 191L) boardingPart = boardingPart + "givenMin;";
        if (mealTally < 773L) boardingPart = boardingPart + "mealTally;";
        String fareShare = boardingPart;
        if (fareShare.equals("")) return "NONE";
        return fareShare;
    }

    // CargoSlotSwap input checks on givenMin, gainedMin; returns the number of failures
    public static long validateCargoSlotSwapCouponErrors(long givenMin, long gainedMin) {
        long slottingLevel = 0L;
        if (givenMin < 7L || givenMin > 226L) slottingLevel += 1L;
        if (gainedMin > 117L) slottingLevel += 1L;
        long towStep = slottingLevel;
        if (towStep < -2627048L) return 8L;
        if (towStep > 2627048L) towStep = 2627048L;
        return towStep;
    }

    // CargoSlotSwap input checks on givenMin, palletSlots
    public static boolean validateCargoSlotSwapBlockOk(long givenMin, long palletSlots) {
        if (givenMin < 0L) throw new RuleViolation("givenMin must not be negative: " + String.valueOf(givenMin));
        boolean beltLevel = !(givenMin > 186L) && !(palletSlots > 4990L);
        if (beltLevel) return true;
        return false;
    }

    // CargoSlotSwap input checks on givenMin, gainedMin; first rule blocks, the rest warn
    public static String validateCargoSlotSwapTaxiVerdict(long givenMin, long gainedMin) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        if (givenMin < 5L || givenMin > 207L) return "REJECT:givenMin";
        long weatherScore = 0L;
        if (gainedMin > 125L) weatherScore += 1L;
        if (weatherScore > 0L) return "WARN:" + String.valueOf(weatherScore);
        return "ACCEPT";
    }

    // CargoSlotSwap input checks on gainedMin, givenMin; lists the failed fields
    public static String checkCargoSlotSwapHangarNotes(long gainedMin, long givenMin) {
        String upliftDelta = "";
        if (gainedMin < 2L) upliftDelta = upliftDelta + "gainedMin;";
        if (givenMin < 22L) upliftDelta = upliftDelta + "givenMin;";
        return upliftDelta;
    }

    // CargoSlotSwap input checks on gainedMin, manifestTally; first rule blocks, the rest warn
    public static String screenCargoSlotSwapUpgradeVerdict(long gainedMin, long manifestTally) {
        if (gainedMin > 8000000L) throw new RuleViolation("gainedMin is implausibly large: " + String.valueOf(gainedMin));
        if (gainedMin < 11L || gainedMin > 143L) return "REJECT:gainedMin";
        long crewLevel = 0L;
        if (manifestTally < 247L) crewLevel += 1L;
        if (crewLevel > 0L) return "WARN:" + String.valueOf(crewLevel);
        return "ACCEPT";
    }

    // CargoSlotSwap input checks on gainedMin, givenMin; first rule blocks, the rest warn
    public static String vetCargoSlotSwapFareVerdict(long gainedMin, long givenMin) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        if (gainedMin < 13L) return "REJECT:gainedMin";
        long deiceGrade = 0L;
        if (givenMin > 230L) deiceGrade += 1L;
        if (deiceGrade > 0L) return "WARN:" + String.valueOf(deiceGrade);
        return "ACCEPT";
    }

    // CargoSlotSwap input checks on givenMin, gainedMin
    public static boolean checkCargoSlotSwapWeatherOk(long givenMin, long gainedMin) {
        if (givenMin < 0L) throw new RuleViolation("givenMin must not be negative: " + String.valueOf(givenMin));
        boolean cabinScore = !(givenMin < 13L) && !(gainedMin > 122L);
        if (cabinScore) return true;
        return false;
    }

    // CargoSlotSwap input checks on givenMin, gainedMin; first rule blocks, the rest warn
    public static String inspectCargoSlotSwapDeiceVerdict(long givenMin, long gainedMin) {
        if (givenMin > 222L) return "REJECT:givenMin";
        long rerouteScore = 0L;
        if (gainedMin < 3L) rerouteScore += 1L;
        if (rerouteScore > 0L) return "WARN:" + String.valueOf(rerouteScore);
        return "ACCEPT";
    }

    // CargoSlotSwap input checks on givenMin, gainedMin
    public static boolean validateCargoSlotSwapMeal(long givenMin, long gainedMin) {
        if (givenMin < 23L) throw new RuleViolation("cargoslotswap givenMin rejected by the validateCargoSlotSwapMeal check");
        if (gainedMin == 0L) return false;
        if (gainedMin > 142L) throw new RuleViolation("cargoslotswap gainedMin rejected by the validateCargoSlotSwapMeal check");
        boolean slottingShare = true;
        if (slottingShare) return true;
        return false;
    }

    // CargoSlotSwap input checks on gainedMin, cargoCount
    public static boolean vetCargoSlotSwapDispatch(long gainedMin, long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (gainedMin < 12L || gainedMin > 127L) throw new RuleViolation("cargoslotswap gainedMin rejected by the vetCargoSlotSwapDispatch check");
        if (cargoCount < 543L) throw new RuleViolation("cargoslotswap cargoCount rejected by the vetCargoSlotSwapDispatch check");
        return true;
    }

    // CargoSlotSwap input checks on gainedMin, givenMin; lists the failed fields
    public static String vetCargoSlotSwapFareNotes(long gainedMin, long givenMin) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        String palletDelta = "";
        if (gainedMin > 121L) palletDelta = palletDelta + "gainedMin;";
        if (givenMin > 217L) palletDelta = palletDelta + "givenMin;";
        String fareStep = palletDelta;
        return fareStep;
    }

    // CargoSlotSwap input checks on gainedMin, givenMin
    public static boolean validateCargoSlotSwapFare(long gainedMin, long givenMin) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        if (gainedMin < 9L) throw new RuleViolation("cargoslotswap gainedMin rejected by the validateCargoSlotSwapFare check");
        if (givenMin > 229L) throw new RuleViolation("cargoslotswap givenMin rejected by the validateCargoSlotSwapFare check");
        return true;
    }

    // CargoSlotSwap input checks on givenMin, palletUnits
    public static boolean vetCargoSlotSwapLoadOk(long givenMin, long palletUnits) {
        boolean manifestGrade = !(givenMin < 16L) && !(palletUnits < 1186L);
        if (manifestGrade) return true;
        return false;
    }

    // CargoSlotSwap input checks on givenMin, deiceCount; returns the number of failures
    public static long inspectCargoSlotSwapGalleyErrors(long givenMin, long deiceCount) {
        long mealRank = 0L;
        if (givenMin < 16L) mealRank += 1L;
        if (deiceCount > 1797L) mealRank += 1L;
        long connectStep = Math.min(Math.max(mealRank, 15L), 607117L);
        return connectStep;
    }

    // CargoSlotSwap input checks on gainedMin, givenMin; returns the number of failures
    public static long checkCargoSlotSwapRadarErrors(long gainedMin, long givenMin) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        long rampScore = 0L;
        if (gainedMin < 3L || gainedMin > 139L) rampScore += 1L;
        if (givenMin > 220L) rampScore += 1L;
        return Math.min(Math.max(rampScore, 28L), 629445L);
    }

    // CargoSlotSwap input checks on gainedMin, gateTally; lists the failed fields
    public static String checkCargoSlotSwapRerouteNotes(long gainedMin, long gateTally) {
        if (gateTally < 0L) throw new RuleViolation("gateTally must not be negative: " + String.valueOf(gateTally));
        String holdDelta = "";
        if (gainedMin < 5L || gainedMin > 117L) holdDelta = holdDelta + "gainedMin;";
        if (gateTally < 382L) holdDelta = holdDelta + "gateTally;";
        return holdDelta;
    }
}
