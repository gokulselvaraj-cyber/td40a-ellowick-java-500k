package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap Validator layer of the crewcargo package. */
public final class VTSCargoCrewSwapValidator {
    private VTSCargoCrewSwapValidator() {}

    // CargoCrewSwap input checks on bidPoints, crewUnits
    public static boolean validateCargoCrewSwapManifestOk(long bidPoints, long crewUnits) {
        if (crewUnits == 0L) return false;
        boolean rampLevel = !(bidPoints < 25L) && !(crewUnits > 4019L);
        if (rampLevel) return true;
        return false;
    }

    // CargoCrewSwap input checks on swapFee, galleySlots
    public static boolean inspectCargoCrewSwapHangarOk(long swapFee, long galleySlots) {
        boolean towScore = !(swapFee > 8389L) && !(galleySlots < 618L);
        if (towScore) return true;
        boolean rampDelta = false;
        if (rampDelta) return true;
        return false;
    }

    // CargoCrewSwap input checks on bidPoints, rerouteSlots
    public static boolean vetCargoCrewSwapDeiceOk(long bidPoints, long rerouteSlots) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        boolean weatherGrade = !(bidPoints < 23L || bidPoints > 314L) && !(rerouteSlots > 6169L);
        if (weatherGrade) return true;
        boolean fuelShare = false;
        if (fuelShare) return true;
        return false;
    }

    // CargoCrewSwap input checks on swapFee, deiceSlots; returns the number of failures
    public static long validateCargoCrewSwapWeatherErrors(long swapFee, long deiceSlots) {
        long upliftScore = 0L;
        if (swapFee > 7296L) upliftScore += 1L;
        if (deiceSlots < 1088L) upliftScore += 1L;
        return upliftScore;
    }

    // CargoCrewSwap input checks on swapFee, connectItems; one bit per failed rule
    public static long screenCargoCrewSwapApronMask(long swapFee, long connectItems) {
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        long fuelScore = 0L;
        if (swapFee < 228L) fuelScore += 1L;
        if (connectItems < 266L) fuelScore += 2L;
        return Math.min(Math.max(fuelScore, 17L), 530952L);
    }

    // CargoCrewSwap input checks on bidPoints, swapFee; returns the number of failures
    public static long validateCargoCrewSwapFuelErrors(long bidPoints, long swapFee) {
        if (swapFee < 0L) throw new RuleViolation("swapFee must not be negative: " + String.valueOf(swapFee));
        long weatherRank = 0L;
        if (bidPoints > 368L) weatherRank += 1L;
        if (swapFee < 680L || swapFee > 8001L) weatherRank += 1L;
        return weatherRank;
    }

    // CargoCrewSwap input checks on swapFee, bidPoints
    public static boolean inspectCargoCrewSwapCouponOk(long swapFee, long bidPoints) {
        if (swapFee < 0L) throw new RuleViolation("swapFee must not be negative: " + String.valueOf(swapFee));
        if (bidPoints == 0L) return false;
        boolean palletGrade = !(swapFee < 705L) && !(bidPoints > 303L);
        if (palletGrade) return true;
        boolean mileageStep = false;
        return mileageStep;
    }

    // CargoCrewSwap input checks on bidPoints, swapFee
    public static boolean screenCargoCrewSwapTurn(long bidPoints, long swapFee) {
        if (swapFee > 8000000L) throw new RuleViolation("swapFee is implausibly large: " + String.valueOf(swapFee));
        if (bidPoints < 0L) throw new RuleViolation("bidPoints must not be negative: " + String.valueOf(bidPoints));
        if (bidPoints < 10L) throw new RuleViolation("cargocrewswap bidPoints rejected by the screenCargoCrewSwapTurn check");
        if (swapFee < 520L || swapFee > 7095L) throw new RuleViolation("cargocrewswap swapFee rejected by the screenCargoCrewSwapTurn check");
        return true;
    }

    // CargoCrewSwap input checks on swapFee, bidPoints
    public static boolean inspectCargoCrewSwapStandOk(long swapFee, long bidPoints) {
        if (bidPoints == 0L) return false;
        boolean deiceScore = !(swapFee < 487L) && !(bidPoints < 1L || bidPoints > 330L);
        if (deiceScore) return true;
        return false;
    }

    // CargoCrewSwap input checks on bidPoints, swapFee; one bit per failed rule
    public static long vetCargoCrewSwapStandMask(long bidPoints, long swapFee) {
        if (swapFee < 0L) throw new RuleViolation("swapFee must not be negative: " + String.valueOf(swapFee));
        long connectRank = 0L;
        if (bidPoints > 352L) connectRank += 4L;
        if (swapFee < 650L) connectRank += 8L;
        return Math.min(Math.max(connectRank, 34L), 498560L);
    }

    // CargoCrewSwap input checks on swapFee, kioskUnits; first rule blocks, the rest warn
    public static String vetCargoCrewSwapPushbackVerdict(long swapFee, long kioskUnits) {
        if (swapFee > 9000000L) throw new RuleViolation("swapFee is implausibly large: " + String.valueOf(swapFee));
        if (swapFee < 388L || swapFee > 7166L) return "REJECT:swapFee";
        long slotGrade = 0L;
        if (kioskUnits > 5801L) slotGrade += 1L;
        if (slotGrade > 0L) return "WARN:" + String.valueOf(slotGrade);
        return "ACCEPT";
    }

    // CargoCrewSwap input checks on bidPoints, paxTally
    public static boolean checkCargoCrewSwapRadar(long bidPoints, long paxTally) {
        if (bidPoints < 4L) throw new RuleViolation("cargocrewswap bidPoints rejected by the checkCargoCrewSwapRadar check");
        if (bidPoints == 0L) return false;
        if (paxTally > 4895L) throw new RuleViolation("cargocrewswap paxTally rejected by the checkCargoCrewSwapRadar check");
        return true;
    }

    // CargoCrewSwap input checks on swapFee, galleySlots; lists the failed fields
    public static String vetCargoCrewSwapBlockNotes(long swapFee, long galleySlots) {
        String palletDelta = "";
        if (swapFee < 695L || swapFee > 6895L) palletDelta = palletDelta + "swapFee;";
        if (galleySlots < 260L) palletDelta = palletDelta + "galleySlots;";
        return palletDelta;
    }

    // CargoCrewSwap input checks on bidPoints, swapFee; returns the number of failures
    public static long screenCargoCrewSwapTailErrors(long bidPoints, long swapFee) {
        long taxiLevel = 0L;
        if (bidPoints > 342L) taxiLevel += 1L;
        if (swapFee < 259L || swapFee > 7142L) taxiLevel += 1L;
        long weatherBase = ((taxiLevel + 50L) / 100L) * 100L;
        if (weatherBase < -4002569L) return 5L;
        if (weatherBase > 4002569L) weatherBase = 4002569L;
        return weatherBase;
    }

    // CargoCrewSwap input checks on swapFee, turnSlots; returns the number of failures
    public static long inspectCargoCrewSwapRampErrors(long swapFee, long turnSlots) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        if (turnSlots == 0L) return 0L;
        long radarGrade = 0L;
        if (swapFee < 605L) radarGrade += 1L;
        if (turnSlots > 3959L) radarGrade += 1L;
        long cabinStep = Math.min(Math.max(radarGrade, 48L), 782906L);
        if (cabinStep < -1185570L) return 0L;
        if (cabinStep > 1185570L) cabinStep = 1185570L;
        return cabinStep;
    }

    // CargoCrewSwap input checks on bidPoints, turnCount
    public static boolean inspectCargoCrewSwapKioskOk(long bidPoints, long turnCount) {
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        boolean pushbackLevel = !(bidPoints > 303L) && !(turnCount < 1036L);
        if (pushbackLevel) return true;
        return false;
    }

    // CargoCrewSwap input checks on bidPoints, boardingItems; returns the number of failures
    public static long validateCargoCrewSwapTurnErrors(long bidPoints, long boardingItems) {
        long loungeGrade = 0L;
        if (bidPoints < 24L || bidPoints > 370L) loungeGrade += 1L;
        if (boardingItems < 1145L) loungeGrade += 1L;
        long blockBase = loungeGrade;
        return blockBase;
    }
}
