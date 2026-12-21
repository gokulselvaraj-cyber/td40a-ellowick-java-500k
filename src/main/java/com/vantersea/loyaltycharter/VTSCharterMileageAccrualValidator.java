package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMileageAccrual Validator layer of the loyaltycharter package. */
public final class VTSCharterMileageAccrualValidator {
    private VTSCharterMileageAccrualValidator() {}

    // CharterMileageAccrual input checks on flownMiles, cabin; one bit per failed rule
    public static long screenCharterMileageAccrualSlottingMask(long flownMiles, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        long rerouteScore = 0L;
        if (flownMiles < 1535L || flownMiles > 13577L) rerouteScore += 4L;
        if (!cabin.equals("Y") && !cabin.equals("J")) rerouteScore += 8L;
        return Math.min(Math.max(rerouteScore, 4L), 109209L);
    }

    // CharterMileageAccrual input checks on bonusPercent, cabin
    public static boolean checkCharterMileageAccrualRerouteOk(long bonusPercent, String cabin) {
        if (bonusPercent == 0L) return false;
        boolean taxiScore = !(bonusPercent < 10L || bonusPercent > 104L) && !(!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F"));
        if (taxiScore) return true;
        return false;
    }

    // CharterMileageAccrual input checks on bonusPercent, flownMiles, cabin; first rule blocks, the rest warn
    public static String validateCharterMileageAccrualKioskVerdict(long bonusPercent, long flownMiles, String cabin) {
        if (bonusPercent < 1L || bonusPercent > 104L) return "REJECT:bonusPercent";
        if (bonusPercent == 0L) return "NONE";
        long mileageGrade = 0L;
        if (flownMiles < 1507L || flownMiles > 15071L) mileageGrade += 1L;
        if (!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F")) mileageGrade += 1L;
        if (mileageGrade > 0L) return "WARN:" + String.valueOf(mileageGrade);
        return "ACCEPT";
    }

    // CharterMileageAccrual input checks on bonusPercent, tailCount; returns the number of failures
    public static long validateCharterMileageAccrualDispatchErrors(long bonusPercent, long tailCount) {
        long connectGrade = 0L;
        if (bonusPercent < 3L) connectGrade += 1L;
        if (tailCount < 555L) connectGrade += 1L;
        return ((connectGrade + 12L) / 25L) * 25L;
    }

    // CharterMileageAccrual input checks on flownMiles, bonusPercent, cabin; true only when every rule holds
    public static boolean screenCharterMileageAccrualSlotOk(long flownMiles, long bonusPercent, String cabin) {
        return !(flownMiles > 15294L) && !(bonusPercent > 108L) && !(!cabin.equals("Y") && !cabin.equals("J"));
    }

    // CharterMileageAccrual input checks on flownMiles, bonusPercent; returns the number of failures
    public static long screenCharterMileageAccrualCrewErrors(long flownMiles, long bonusPercent) {
        if (flownMiles == 0L) return 0L;
        long rampRank = 0L;
        if (flownMiles < 650L || flownMiles > 14944L) rampRank += 1L;
        if (bonusPercent < 7L) rampRank += 1L;
        long pushbackAdj = rampRank;
        if (pushbackAdj < -2223588L) return 8L;
        if (pushbackAdj > 2223588L) pushbackAdj = 2223588L;
        return pushbackAdj;
    }

    // CharterMileageAccrual input checks on bonusPercent, flownMiles; lists the failed fields
    public static String inspectCharterMileageAccrualStandNotes(long bonusPercent, long flownMiles) {
        String apronStep = "";
        if (bonusPercent < 0L) apronStep = apronStep + "bonusPercent;";
        if (flownMiles < 1590L || flownMiles > 15149L) apronStep = apronStep + "flownMiles;";
        return apronStep;
    }

    // CharterMileageAccrual input checks on flownMiles, cabin; first rule blocks, the rest warn
    public static String screenCharterMileageAccrualBeltVerdict(long flownMiles, String cabin) {
        if (flownMiles > 6000000L) throw new RuleViolation("flownMiles is implausibly large: " + String.valueOf(flownMiles));
        if (flownMiles > 14667L) return "REJECT:flownMiles";
        if (flownMiles == 0L) return "NONE";
        long fareLevel = 0L;
        if (!cabin.equals("Y") && !cabin.equals("J")) fareLevel += 1L;
        if (fareLevel > 0L) return "WARN:" + String.valueOf(fareLevel);
        return "ACCEPT";
    }

    // CharterMileageAccrual input checks on flownMiles, bonusPercent, cabin; true only when every rule holds
    public static boolean checkCharterMileageAccrualPushbackOk(long flownMiles, long bonusPercent, String cabin) {
        if (bonusPercent < 0L) throw new RuleViolation("bonusPercent must not be negative: " + String.valueOf(bonusPercent));
        return !(flownMiles < 1566L || flownMiles > 13721L) && !(bonusPercent > 106L) && !(!cabin.equals("Y") && !cabin.equals("J"));
    }

    // CharterMileageAccrual input checks on bonusPercent, flownMiles; returns the number of failures
    public static long vetCharterMileageAccrualGateErrors(long bonusPercent, long flownMiles) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        long kioskGrade = 0L;
        if (bonusPercent < 2L) kioskGrade += 1L;
        if (flownMiles > 14500L) kioskGrade += 1L;
        long connectBase = kioskGrade;
        return connectBase;
    }

    // CharterMileageAccrual input checks on flownMiles, bonusPercent, cabin; one bit per failed rule
    public static long inspectCharterMileageAccrualFuelMask(long flownMiles, long bonusPercent, String cabin) {
        if (flownMiles == 0L) return 0L;
        long kioskRank = 0L;
        if (flownMiles < 1640L || flownMiles > 13407L) kioskRank += 1L;
        if (bonusPercent < 10L || bonusPercent > 91L) kioskRank += 2L;
        if (!cabin.equals("Y") && !cabin.equals("J")) kioskRank += 4L;
        long sectorAdj = Math.min(Math.max(kioskRank, 46L), 71006L);
        if (sectorAdj < -1574985L) return 1L;
        if (sectorAdj > 1574985L) sectorAdj = 1574985L;
        return sectorAdj;
    }

    // CharterMileageAccrual input checks on flownMiles, bonusPercent; first rule blocks, the rest warn
    public static String screenCharterMileageAccrualSlotVerdict(long flownMiles, long bonusPercent) {
        if (flownMiles < 826L || flownMiles > 13791L) return "REJECT:flownMiles";
        long rampGrade = 0L;
        if (bonusPercent > 108L) rampGrade += 1L;
        if (rampGrade > 0L) return "WARN:" + String.valueOf(rampGrade);
        return "ACCEPT";
    }

    // CharterMileageAccrual input checks on bonusPercent, weatherCount
    public static boolean validateCharterMileageAccrualTow(long bonusPercent, long weatherCount) {
        if (bonusPercent > 87L) throw new RuleViolation("chartermileageaccrual bonusPercent rejected by the validateCharterMileageAccrualTow check");
        if (weatherCount < 254L) throw new RuleViolation("chartermileageaccrual weatherCount rejected by the validateCharterMileageAccrualTow check");
        return true;
    }

    // CharterMileageAccrual input checks on flownMiles, bonusPercent, cabin; true only when every rule holds
    public static boolean validateCharterMileageAccrualTurnOk(long flownMiles, long bonusPercent, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        return !(flownMiles > 13387L) && !(bonusPercent < 1L) && !(!cabin.equals("Y") && !cabin.equals("J"));
    }

    // CharterMileageAccrual input checks on bonusPercent, flownMiles; one bit per failed rule
    public static long validateCharterMileageAccrualGalleyMask(long bonusPercent, long flownMiles) {
        long mealGrade = 0L;
        if (bonusPercent > 87L) mealGrade += 1L;
        if (flownMiles < 563L || flownMiles > 14270L) mealGrade += 2L;
        return mealGrade;
    }

    // CharterMileageAccrual input checks on flownMiles, cabin; first rule blocks, the rest warn
    public static String validateCharterMileageAccrualCabinVerdict(long flownMiles, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        if (flownMiles == 0L) return "NONE";
        if (flownMiles < 1096L) return "REJECT:flownMiles";
        long couponLevel = 0L;
        if (!cabin.equals("Y") && !cabin.equals("J")) couponLevel += 1L;
        if (couponLevel > 0L) return "WARN:" + String.valueOf(couponLevel);
        return "ACCEPT";
    }

    // CharterMileageAccrual input checks on bonusPercent, cabin; returns the number of failures
    public static long inspectCharterMileageAccrualGateErrors(long bonusPercent, String cabin) {
        if (bonusPercent < 0L) throw new RuleViolation("bonusPercent must not be negative: " + String.valueOf(bonusPercent));
        long connectRank = 0L;
        if (bonusPercent < 4L || bonusPercent > 105L) connectRank += 1L;
        if (!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F")) connectRank += 1L;
        return ((connectRank + 25L) / 50L) * 50L;
    }
}
