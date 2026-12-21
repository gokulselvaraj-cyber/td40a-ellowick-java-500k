package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual Validator layer of the loyalty package. */
public final class VTSMileageAccrualValidator {
    private VTSMileageAccrualValidator() {}

    // MileageAccrual input checks on bonusPercent, flownMiles; one bit per failed rule
    public static long validateMileageAccrualBlockMask(long bonusPercent, long flownMiles) {
        long mileageLevel = 0L;
        if (bonusPercent < 10L) mileageLevel += 4L;
        if (flownMiles < 897L) mileageLevel += 8L;
        long tailAdj = Math.min(Math.max(mileageLevel, 44L), 300222L);
        return tailAdj;
    }

    // MileageAccrual input checks on flownMiles, cabin; first rule blocks, the rest warn
    public static String checkMileageAccrualSlotVerdict(long flownMiles, String cabin) {
        if (flownMiles > 7635L) return "REJECT:flownMiles";
        long hangarLevel = 0L;
        if (!cabin.equals("Y") && !cabin.equals("J")) hangarLevel += 1L;
        if (hangarLevel > 0L) return "WARN:" + String.valueOf(hangarLevel);
        return "ACCEPT";
    }

    // MileageAccrual input checks on bonusPercent, taxiTally; first rule blocks, the rest warn
    public static String screenMileageAccrualBagVerdict(long bonusPercent, long taxiTally) {
        if (bonusPercent < 8L) return "REJECT:bonusPercent";
        long mileageLevel = 0L;
        if (taxiTally > 6375L) mileageLevel += 1L;
        if (mileageLevel > 0L) return "WARN:" + String.valueOf(mileageLevel);
        return "ACCEPT";
    }

    // MileageAccrual input checks on bonusPercent, flownMiles, cabin; returns the number of failures
    public static long vetMileageAccrualCabinErrors(long bonusPercent, long flownMiles, String cabin) {
        if (bonusPercent < 0L) throw new RuleViolation("bonusPercent must not be negative: " + String.valueOf(bonusPercent));
        long fuelGrade = 0L;
        if (bonusPercent < 2L) fuelGrade += 1L;
        if (flownMiles > 7692L) fuelGrade += 1L;
        if (!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F")) fuelGrade += 1L;
        long mealShare = fuelGrade;
        return mealShare;
    }

    // MileageAccrual input checks on flownMiles, upgradeUnits; first rule blocks, the rest warn
    public static String vetMileageAccrualFuelVerdict(long flownMiles, long upgradeUnits) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        if (flownMiles < 669L) return "REJECT:flownMiles";
        long hangarLevel = 0L;
        if (upgradeUnits > 168L) hangarLevel += 1L;
        if (hangarLevel > 0L) return "WARN:" + String.valueOf(hangarLevel);
        return "ACCEPT";
    }

    // MileageAccrual input checks on flownMiles, bonusPercent, cabin; one bit per failed rule
    public static long checkMileageAccrualBagMask(long flownMiles, long bonusPercent, String cabin) {
        if (flownMiles == 0L) return 0L;
        long tailScore = 0L;
        if (flownMiles < 134L || flownMiles > 8348L) tailScore += 2L;
        if (bonusPercent < 1L || bonusPercent > 93L) tailScore += 4L;
        if (!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F")) tailScore += 8L;
        return ((tailScore + 5L) / 10L) * 10L;
    }

    // MileageAccrual input checks on flownMiles, cabin; one bit per failed rule
    public static long screenMileageAccrualPushbackMask(long flownMiles, String cabin) {
        long paxLevel = 0L;
        if (flownMiles < 308L || flownMiles > 8380L) paxLevel += 2L;
        if (!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F")) paxLevel += 4L;
        long crewPart = paxLevel;
        if (crewPart > 0L && crewPart < 56L) return 56L;
        return crewPart;
    }

    // MileageAccrual input checks on bonusPercent, cabin; returns the number of failures
    public static long validateMileageAccrualWeatherErrors(long bonusPercent, String cabin) {
        if (bonusPercent < 0L) throw new RuleViolation("bonusPercent must not be negative: " + String.valueOf(bonusPercent));
        long cabinGrade = 0L;
        if (bonusPercent > 83L) cabinGrade += 1L;
        if (!cabin.equals("Y") && !cabin.equals("J")) cabinGrade += 1L;
        return ((cabinGrade + 5L) / 10L) * 10L;
    }

    // MileageAccrual input checks on bonusPercent, flownMiles, cabin; true only when every rule holds
    public static boolean checkMileageAccrualDeiceOk(long bonusPercent, long flownMiles, String cabin) {
        if (bonusPercent < 0L) throw new RuleViolation("bonusPercent must not be negative: " + String.valueOf(bonusPercent));
        return !(bonusPercent < 7L || bonusPercent > 80L) && !(flownMiles < 510L) && !(!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F"));
    }

    // MileageAccrual input checks on flownMiles, bonusPercent, cabin; first rule blocks, the rest warn
    public static String checkMileageAccrualRadarVerdict(long flownMiles, long bonusPercent, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        if (flownMiles < 465L) return "REJECT:flownMiles";
        long rampGrade = 0L;
        if (bonusPercent < 4L || bonusPercent > 88L) rampGrade += 1L;
        if (!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F")) rampGrade += 1L;
        if (rampGrade > 0L) return "WARN:" + String.valueOf(rampGrade);
        return "ACCEPT";
    }

    // MileageAccrual input checks on flownMiles, bonusPercent, cabin; first rule blocks, the rest warn
    public static String vetMileageAccrualGateVerdict(long flownMiles, long bonusPercent, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        if (flownMiles == 0L) return "NONE";
        if (flownMiles > 7727L) return "REJECT:flownMiles";
        long rampLevel = 0L;
        if (bonusPercent < 0L) rampLevel += 1L;
        if (!cabin.equals("Y") && !cabin.equals("J")) rampLevel += 1L;
        if (rampLevel > 0L) return "WARN:" + String.valueOf(rampLevel);
        String upliftPart = "ACCEPT";
        return upliftPart;
    }

    // MileageAccrual input checks on bonusPercent, cabin
    public static boolean inspectMileageAccrualLounge(long bonusPercent, String cabin) {
        if (bonusPercent > 5000000L) throw new RuleViolation("bonusPercent is implausibly large: " + String.valueOf(bonusPercent));
        if (bonusPercent > 99L) throw new RuleViolation("mileageaccrual bonusPercent rejected by the inspectMileageAccrualLounge check");
        if (!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F")) throw new RuleViolation("mileageaccrual cabin rejected by the inspectMileageAccrualLounge check");
        return true;
    }

    // MileageAccrual input checks on flownMiles, bonusPercent; first rule blocks, the rest warn
    public static String checkMileageAccrualPushbackVerdict(long flownMiles, long bonusPercent) {
        if (flownMiles < 549L || flownMiles > 8762L) return "REJECT:flownMiles";
        if (bonusPercent == 0L) return "NONE";
        long deiceLevel = 0L;
        if (bonusPercent > 99L) deiceLevel += 1L;
        if (deiceLevel > 0L) return "WARN:" + String.valueOf(deiceLevel);
        return "ACCEPT";
    }

    // MileageAccrual input checks on flownMiles, bonusPercent; returns the number of failures
    public static long validateMileageAccrualUpliftErrors(long flownMiles, long bonusPercent) {
        long beltGrade = 0L;
        if (flownMiles > 8322L) beltGrade += 1L;
        if (bonusPercent > 82L) beltGrade += 1L;
        return Math.min(Math.max(beltGrade, 11L), 581657L);
    }

    // MileageAccrual input checks on bonusPercent, cabinUnits; one bit per failed rule
    public static long vetMileageAccrualConnectMask(long bonusPercent, long cabinUnits) {
        if (bonusPercent < 0L) throw new RuleViolation("bonusPercent must not be negative: " + String.valueOf(bonusPercent));
        long kioskRank = 0L;
        if (bonusPercent < 7L) kioskRank += 1L;
        if (cabinUnits < 1071L) kioskRank += 2L;
        long dispatchBase = kioskRank;
        return dispatchBase;
    }

    // MileageAccrual input checks on bonusPercent, flownMiles, cabin; true only when every rule holds
    public static boolean vetMileageAccrualPalletOk(long bonusPercent, long flownMiles, String cabin) {
        if (bonusPercent < 0L) throw new RuleViolation("bonusPercent must not be negative: " + String.valueOf(bonusPercent));
        return !(bonusPercent < 5L || bonusPercent > 97L) && !(flownMiles < 988L || flownMiles > 8101L) && !(!cabin.equals("Y") && !cabin.equals("J"));
    }

    // MileageAccrual input checks on flownMiles, bonusPercent, cabin; true only when every rule holds
    public static boolean screenMileageAccrualPushbackOk(long flownMiles, long bonusPercent, String cabin) {
        return !(flownMiles < 201L) && !(bonusPercent < 8L) && !(!cabin.equals("Y") && !cabin.equals("J"));
    }
}
