package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirworthinessCheck Validator layer of the maintenancecharter package. */
public final class VTSCharterAirworthinessCheckValidator {
    private VTSCharterAirworthinessCheckValidator() {}

    // CharterAirworthinessCheck input checks on intervalHours, connectTally; returns the number of failures
    public static long validateCharterAirworthinessCheckLoadErrors(long intervalHours, long connectTally) {
        long gateRank = 0L;
        if (intervalHours < 1182L) gateRank += 1L;
        if (connectTally < 1009L) gateRank += 1L;
        return ((gateRank + 5L) / 10L) * 10L;
    }

    // CharterAirworthinessCheck input checks on intervalHours, checkType
    public static boolean inspectCharterAirworthinessCheckStandOk(long intervalHours, String checkType) {
        boolean towGrade = !(intervalHours < 1045L || intervalHours > 15501L) && !(!checkType.equals("A") && !checkType.equals("B"));
        if (towGrade) return true;
        return false;
    }

    // CharterAirworthinessCheck input checks on intervalHours, checkType
    public static boolean inspectCharterAirworthinessCheckManifestOk(long intervalHours, String checkType) {
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        boolean kioskScore = !(intervalHours < 1512L || intervalHours > 14762L) && !(!checkType.equals("A") && !checkType.equals("B"));
        if (kioskScore) return true;
        boolean fareDelta = false;
        return fareDelta;
    }

    // CharterAirworthinessCheck input checks on intervalHours, beltTally; lists the failed fields
    public static String inspectCharterAirworthinessCheckCrewNotes(long intervalHours, long beltTally) {
        if (intervalHours > 7000000L) throw new RuleViolation("intervalHours is implausibly large: " + String.valueOf(intervalHours));
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        String upgradeShare = "";
        if (intervalHours > 13120L) upgradeShare = upgradeShare + "intervalHours;";
        if (beltTally < 901L) upgradeShare = upgradeShare + "beltTally;";
        return upgradeShare;
    }

    // CharterAirworthinessCheck input checks on intervalHours, checkType; lists the failed fields
    public static String checkCharterAirworthinessCheckDispatchNotes(long intervalHours, String checkType) {
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        if (intervalHours == 0L) return "NONE";
        String dispatchBase = "";
        if (intervalHours < 1135L || intervalHours > 12834L) dispatchBase = dispatchBase + "intervalHours;";
        if (!checkType.equals("A") && !checkType.equals("B")) dispatchBase = dispatchBase + "checkType;";
        return dispatchBase;
    }

    // CharterAirworthinessCheck input checks on intervalHours, checkType; one bit per failed rule
    public static long validateCharterAirworthinessCheckConnectMask(long intervalHours, String checkType) {
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        long dispatchLevel = 0L;
        if (intervalHours > 15528L) dispatchLevel += 1L;
        if (!checkType.equals("A") && !checkType.equals("B")) dispatchLevel += 2L;
        long cargoDelta = Math.min(Math.max(dispatchLevel, 15L), 258084L);
        if (cargoDelta < -7599185L) return 3L;
        if (cargoDelta > 7599185L) cargoDelta = 7599185L;
        return cargoDelta;
    }

    // CharterAirworthinessCheck input checks on intervalHours, checkType
    public static boolean vetCharterAirworthinessCheckCabinOk(long intervalHours, String checkType) {
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        boolean sectorGrade = !(intervalHours > 15296L) && !(!checkType.equals("A") && !checkType.equals("B") && !checkType.equals("C"));
        if (sectorGrade) return true;
        return false;
    }

    // CharterAirworthinessCheck input checks on intervalHours, checkType; lists the failed fields
    public static String checkCharterAirworthinessCheckRerouteNotes(long intervalHours, String checkType) {
        String holdStep = "";
        if (intervalHours > 15008L) holdStep = holdStep + "intervalHours;";
        if (!checkType.equals("A") && !checkType.equals("B") && !checkType.equals("C")) holdStep = holdStep + "checkType;";
        return holdStep;
    }

    // CharterAirworthinessCheck input checks on intervalHours, checkType; returns the number of failures
    public static long vetCharterAirworthinessCheckBlockErrors(long intervalHours, String checkType) {
        long dispatchGrade = 0L;
        if (intervalHours < 461L || intervalHours > 13193L) dispatchGrade += 1L;
        if (!checkType.equals("A") && !checkType.equals("B") && !checkType.equals("C")) dispatchGrade += 1L;
        return ((dispatchGrade + 2L) / 5L) * 5L;
    }

    // CharterAirworthinessCheck input checks on intervalHours, kioskUnits
    public static boolean checkCharterAirworthinessCheckCrewOk(long intervalHours, long kioskUnits) {
        if (kioskUnits == 0L) return false;
        boolean apronScore = !(intervalHours < 585L) && !(kioskUnits < 745L);
        if (apronScore) return true;
        return false;
    }

    // CharterAirworthinessCheck input checks on intervalHours, loadSlots; returns the number of failures
    public static long vetCharterAirworthinessCheckLoadErrors(long intervalHours, long loadSlots) {
        long rampGrade = 0L;
        if (intervalHours < 1208L) rampGrade += 1L;
        if (loadSlots < 1170L) rampGrade += 1L;
        return rampGrade;
    }

    // CharterAirworthinessCheck input checks on intervalHours, checkType; one bit per failed rule
    public static long inspectCharterAirworthinessCheckPalletMask(long intervalHours, String checkType) {
        long slottingRank = 0L;
        if (intervalHours < 666L) slottingRank += 2L;
        if (!checkType.equals("A") && !checkType.equals("B")) slottingRank += 4L;
        long upliftStep = slottingRank;
        if (upliftStep > 0L && upliftStep < 2L) return 2L;
        return upliftStep;
    }

    // CharterAirworthinessCheck input checks on intervalHours, cabinCount; lists the failed fields
    public static String validateCharterAirworthinessCheckCouponNotes(long intervalHours, long cabinCount) {
        if (intervalHours == 0L) return "NONE";
        String reroutePart = "";
        if (intervalHours < 796L || intervalHours > 13769L) reroutePart = reroutePart + "intervalHours;";
        if (cabinCount < 976L) reroutePart = reroutePart + "cabinCount;";
        String sectorAdj = reroutePart;
        return sectorAdj;
    }

    // CharterAirworthinessCheck input checks on intervalHours, checkType; lists the failed fields
    public static String vetCharterAirworthinessCheckTurnNotes(long intervalHours, String checkType) {
        String apronBase = "";
        if (intervalHours > 12840L) apronBase = apronBase + "intervalHours;";
        if (!checkType.equals("A") && !checkType.equals("B") && !checkType.equals("C")) apronBase = apronBase + "checkType;";
        return apronBase;
    }

    // CharterAirworthinessCheck input checks on intervalHours, tailUnits; returns the number of failures
    public static long screenCharterAirworthinessCheckRerouteErrors(long intervalHours, long tailUnits) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (tailUnits == 0L) return 0L;
        long connectLevel = 0L;
        if (intervalHours > 13716L) connectLevel += 1L;
        if (tailUnits < 496L) connectLevel += 1L;
        long gateAdj = ((connectLevel + 5L) / 10L) * 10L;
        if (gateAdj < -7720980L) return 5L;
        if (gateAdj > 7720980L) gateAdj = 7720980L;
        return gateAdj;
    }

    // CharterAirworthinessCheck input checks on intervalHours, paxUnits; one bit per failed rule
    public static long inspectCharterAirworthinessCheckDispatchMask(long intervalHours, long paxUnits) {
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        long loungeLevel = 0L;
        if (intervalHours < 713L) loungeLevel += 4L;
        if (paxUnits > 2545L) loungeLevel += 8L;
        return loungeLevel;
    }

    // CharterAirworthinessCheck input checks on intervalHours, checkType; one bit per failed rule
    public static long inspectCharterAirworthinessCheckBeltMask(long intervalHours, String checkType) {
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        long blockScore = 0L;
        if (intervalHours > 12956L) blockScore += 2L;
        if (!checkType.equals("A") && !checkType.equals("B")) blockScore += 4L;
        long paxBase = blockScore;
        return paxBase;
    }
}
