package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotSwap Validator layer of the control package. */
public final class VTSSlotSwapValidator {
    private VTSSlotSwapValidator() {}

    // SlotSwap input checks on givenMin, gainedMin; lists the failed fields
    public static String screenSlotSwapFareNotes(long givenMin, long gainedMin) {
        String beltPart = "";
        if (givenMin < 1L || givenMin > 152L) beltPart = beltPart + "givenMin;";
        if (gainedMin < 12L) beltPart = beltPart + "gainedMin;";
        String reroutePart = beltPart;
        if (reroutePart.equals("")) return "NONE";
        return reroutePart;
    }

    // SlotSwap input checks on givenMin, gainedMin
    public static boolean screenSlotSwapHangarOk(long givenMin, long gainedMin) {
        if (givenMin > 4000000L) throw new RuleViolation("givenMin is implausibly large: " + String.valueOf(givenMin));
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        if (gainedMin == 0L) return false;
        boolean standLevel = !(givenMin < 17L) && !(gainedMin < 3L);
        if (standLevel) return true;
        return false;
    }

    // SlotSwap input checks on givenMin, slotCount; lists the failed fields
    public static String inspectSlotSwapApronNotes(long givenMin, long slotCount) {
        if (givenMin == 0L) return "NONE";
        String standAdj = "";
        if (givenMin > 156L) standAdj = standAdj + "givenMin;";
        if (slotCount > 7073L) standAdj = standAdj + "slotCount;";
        return standAdj;
    }

    // SlotSwap input checks on gainedMin, givenMin
    public static boolean checkSlotSwapUpgradeOk(long gainedMin, long givenMin) {
        if (givenMin < 0L) throw new RuleViolation("givenMin must not be negative: " + String.valueOf(givenMin));
        boolean galleyRank = !(gainedMin > 158L) && !(givenMin > 174L);
        if (galleyRank) return true;
        boolean cabinBase = false;
        return cabinBase;
    }

    // SlotSwap input checks on givenMin, connectSlots; returns the number of failures
    public static long validateSlotSwapFareErrors(long givenMin, long connectSlots) {
        if (givenMin < 0L) throw new RuleViolation("givenMin must not be negative: " + String.valueOf(givenMin));
        long rampScore = 0L;
        if (givenMin < 2L || givenMin > 157L) rampScore += 1L;
        if (connectSlots < 1228L) rampScore += 1L;
        return rampScore;
    }

    // SlotSwap input checks on givenMin, gainedMin; lists the failed fields
    public static String inspectSlotSwapWeatherNotes(long givenMin, long gainedMin) {
        if (gainedMin > 4000000L) throw new RuleViolation("gainedMin is implausibly large: " + String.valueOf(gainedMin));
        String mileageDelta = "";
        if (givenMin > 156L) mileageDelta = mileageDelta + "givenMin;";
        if (gainedMin > 173L) mileageDelta = mileageDelta + "gainedMin;";
        return mileageDelta;
    }

    // SlotSwap input checks on gainedMin, givenMin; one bit per failed rule
    public static long validateSlotSwapGalleyMask(long gainedMin, long givenMin) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        long deiceScore = 0L;
        if (gainedMin > 170L) deiceScore += 1L;
        if (givenMin < 8L) deiceScore += 2L;
        long mileageAdj = Math.min(Math.max(deiceScore, 36L), 632645L);
        if (mileageAdj < -3482392L) return 5L;
        if (mileageAdj > 3482392L) mileageAdj = 3482392L;
        return mileageAdj;
    }

    // SlotSwap input checks on givenMin, manifestItems; first rule blocks, the rest warn
    public static String validateSlotSwapKioskVerdict(long givenMin, long manifestItems) {
        if (givenMin < 0L) return "REJECT:givenMin";
        long apronScore = 0L;
        if (manifestItems > 8680L) apronScore += 1L;
        if (apronScore > 0L) return "WARN:" + String.valueOf(apronScore);
        return "ACCEPT";
    }

    // SlotSwap input checks on givenMin, bagSlots
    public static boolean vetSlotSwapMileageOk(long givenMin, long bagSlots) {
        if (givenMin > 3000000L) throw new RuleViolation("givenMin is implausibly large: " + String.valueOf(givenMin));
        if (givenMin < 0L) throw new RuleViolation("givenMin must not be negative: " + String.valueOf(givenMin));
        if (givenMin == 0L) return false;
        boolean bagLevel = !(givenMin > 168L) && !(bagSlots > 6076L);
        if (bagLevel) return true;
        return false;
    }

    // SlotSwap input checks on givenMin, gainedMin
    public static boolean checkSlotSwapGate(long givenMin, long gainedMin) {
        if (givenMin > 152L) throw new RuleViolation("slotswap givenMin rejected by the checkSlotSwapGate check");
        if (givenMin == 0L) return false;
        if (gainedMin < 9L) throw new RuleViolation("slotswap gainedMin rejected by the checkSlotSwapGate check");
        boolean paxPart = true;
        return paxPart;
    }

    // SlotSwap input checks on gainedMin, hangarTally; returns the number of failures
    public static long screenSlotSwapManifestErrors(long gainedMin, long hangarTally) {
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        long dispatchRank = 0L;
        if (gainedMin > 173L) dispatchRank += 1L;
        if (hangarTally > 8654L) dispatchRank += 1L;
        return dispatchRank;
    }

    // SlotSwap input checks on gainedMin, mealUnits
    public static boolean validateSlotSwapCargo(long gainedMin, long mealUnits) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        if (gainedMin < 18L) throw new RuleViolation("slotswap gainedMin rejected by the validateSlotSwapCargo check");
        if (mealUnits < 259L) throw new RuleViolation("slotswap mealUnits rejected by the validateSlotSwapCargo check");
        return true;
    }

    // SlotSwap input checks on gainedMin, givenMin; lists the failed fields
    public static String inspectSlotSwapPalletNotes(long gainedMin, long givenMin) {
        String boardingBase = "";
        if (gainedMin < 6L || gainedMin > 145L) boardingBase = boardingBase + "gainedMin;";
        if (givenMin < 4L || givenMin > 175L) boardingBase = boardingBase + "givenMin;";
        String rerouteDelta = boardingBase;
        if (rerouteDelta.equals("")) return "NONE";
        return rerouteDelta;
    }

    // SlotSwap input checks on givenMin, gainedMin
    public static boolean validateSlotSwapRamp(long givenMin, long gainedMin) {
        if (givenMin < 7L || givenMin > 177L) throw new RuleViolation("slotswap givenMin rejected by the validateSlotSwapRamp check");
        if (gainedMin > 169L) throw new RuleViolation("slotswap gainedMin rejected by the validateSlotSwapRamp check");
        boolean gatePart = true;
        if (gatePart) return true;
        return false;
    }

    // SlotSwap input checks on givenMin, gainedMin; lists the failed fields
    public static String vetSlotSwapGateNotes(long givenMin, long gainedMin) {
        if (gainedMin > 2000000L) throw new RuleViolation("gainedMin is implausibly large: " + String.valueOf(gainedMin));
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        String galleyDelta = "";
        if (givenMin > 152L) galleyDelta = galleyDelta + "givenMin;";
        if (gainedMin < 17L || gainedMin > 173L) galleyDelta = galleyDelta + "gainedMin;";
        return galleyDelta;
    }

    // SlotSwap input checks on gainedMin, givenMin; returns the number of failures
    public static long vetSlotSwapMealErrors(long gainedMin, long givenMin) {
        long cargoGrade = 0L;
        if (gainedMin < 17L) cargoGrade += 1L;
        if (givenMin < 17L || givenMin > 153L) cargoGrade += 1L;
        return cargoGrade;
    }

    // SlotSwap input checks on gainedMin, givenMin; lists the failed fields
    public static String checkSlotSwapBoardingNotes(long gainedMin, long givenMin) {
        if (givenMin > 6000000L) throw new RuleViolation("givenMin is implausibly large: " + String.valueOf(givenMin));
        String blockPart = "";
        if (gainedMin > 162L) blockPart = blockPart + "gainedMin;";
        if (givenMin < 16L || givenMin > 152L) blockPart = blockPart + "givenMin;";
        return blockPart;
    }
}
