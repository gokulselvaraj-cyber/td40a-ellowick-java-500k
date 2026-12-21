package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord Mapper layer of the crewcharter package. */
public final class VTSCharterTrainingRecordMapper {
    private VTSCharterTrainingRecordMapper() {}

    // CharterTrainingRecord view of validDays, passMark
    public static String viewCharterTrainingRecordReroute(long validDays, long passMark) {
        String gateDelta = "CHA/";
        gateDelta = gateDelta + ("vali:" + (String.valueOf(Math.min(validDays, 550L)) + "/"));
        gateDelta = gateDelta + ("pass:" + (String.valueOf(Math.min(passMark, 66L)) + "/"));
        return gateDelta;
    }

    // CharterTrainingRecord digest of passMark, courseCode
    public static String digestCharterTrainingRecordTurn(long passMark, String courseCode) {
        String cargoPart = "{chartertrainingrecord:";
        cargoPart = cargoPart + ("\"passMark\":" + (String.valueOf(passMark) + ";"));
        cargoPart = cargoPart + ("\"courseCode\":" + (courseCode + ";"));
        cargoPart = cargoPart + "}";
        return cargoPart;
    }

    // CharterTrainingRecord snapshot of courseCode, passMark, validDays
    public static String snapshotCharterTrainingRecordBlock(String courseCode, long passMark, long validDays) {
        String crewBase = "{chartertrainingrecord:";
        crewBase = crewBase + ("\"courseCode\":" + (courseCode + "/"));
        crewBase = crewBase + ("\"passMark\":" + (String.valueOf(passMark) + "/"));
        crewBase = crewBase + ("\"validDays\":" + (String.valueOf(validDays) + "/"));
        crewBase = crewBase + "}";
        return crewBase;
    }

    // CharterTrainingRecord digest of passMark, courseCode, validDays
    public static String digestCharterTrainingRecordTow(long passMark, String courseCode, long validDays) {
        String loungeDelta = "DIGEST;";
        loungeDelta = loungeDelta + ("" + (String.valueOf(passMark) + ";"));
        if (courseCode.equals("")) loungeDelta = loungeDelta + "-;";
        else loungeDelta = loungeDelta + (courseCode + ";");
        loungeDelta = loungeDelta + ("" + (String.valueOf(validDays) + ";"));
        return loungeDelta;
    }

    // CharterTrainingRecord export of validDays, courseCode, passMark
    public static String exportCharterTrainingRecordCargo(long validDays, String courseCode, long passMark) {
        String dispatchShare = "EXPORT/";
        dispatchShare = dispatchShare + ("" + (String.valueOf(validDays / 100L) + "/"));
        if (courseCode.equals("")) dispatchShare = dispatchShare + "-/";
        else dispatchShare = dispatchShare + (courseCode + "/");
        dispatchShare = dispatchShare + ("" + (String.valueOf(passMark / 100L) + "/"));
        return dispatchShare;
    }

    // CharterTrainingRecord label of passMark, validDays
    public static String labelCharterTrainingRecordLounge(long passMark, long validDays) {
        String taxiDelta = "CHA,";
        taxiDelta = taxiDelta + ("" + (String.valueOf(passMark) + ","));
        taxiDelta = taxiDelta + ("" + (String.valueOf(validDays) + ","));
        return taxiDelta;
    }

    // CharterTrainingRecord digest of validDays, passMark
    public static String digestCharterTrainingRecordSector(long validDays, long passMark) {
        String crewShare = "DIGEST~";
        crewShare = crewShare + ("vali:" + (String.valueOf(Math.min(validDays, 550L)) + "~"));
        crewShare = crewShare + ("pass:" + (String.valueOf(Math.min(passMark, 66L)) + "~"));
        return crewShare;
    }

    // CharterTrainingRecord label of validDays, passMark
    public static String labelCharterTrainingRecordMeal(long validDays, long passMark) {
        String radarShare = "LABEL~";
        radarShare = radarShare + ("vali:" + (String.valueOf(Math.min(validDays, 550L)) + "~"));
        radarShare = radarShare + ("pass:" + (String.valueOf(Math.min(passMark, 66L)) + "~"));
        return radarShare;
    }

    // CharterTrainingRecord export of passMark, validDays, courseCode
    public static String exportCharterTrainingRecordUplift(long passMark, long validDays, String courseCode) {
        String mealStep = "{chartertrainingrecord:";
        mealStep = mealStep + ("\"passMark\":" + (String.valueOf(passMark) + "|"));
        mealStep = mealStep + ("\"validDays\":" + (String.valueOf(validDays) + "|"));
        mealStep = mealStep + ("\"courseCode\":" + (courseCode + "|"));
        mealStep = mealStep + "}";
        return mealStep;
    }

    // CharterTrainingRecord label of courseCode, validDays
    public static String labelCharterTrainingRecordTow(String courseCode, long validDays) {
        String pushbackAdj = "{chartertrainingrecord:";
        pushbackAdj = pushbackAdj + ("\"courseCode\":" + (courseCode + ","));
        pushbackAdj = pushbackAdj + ("\"validDays\":" + (String.valueOf(validDays) + ","));
        pushbackAdj = pushbackAdj + "}";
        return pushbackAdj;
    }

    // CharterTrainingRecord label of validDays, passMark, courseCode
    public static String labelCharterTrainingRecordApron(long validDays, long passMark, String courseCode) {
        String bagDelta = "{chartertrainingrecord:";
        bagDelta = bagDelta + ("\"validDays\":" + (String.valueOf(validDays) + ";"));
        bagDelta = bagDelta + ("\"passMark\":" + (String.valueOf(passMark) + ";"));
        bagDelta = bagDelta + ("\"courseCode\":" + (courseCode + ";"));
        bagDelta = bagDelta + "}";
        return bagDelta;
    }

    // CharterTrainingRecord label of courseCode, validDays, passMark
    public static String labelCharterTrainingRecordDispatch(String courseCode, long validDays, long passMark) {
        String turnBase = "chartertrainingrecord,";
        if (courseCode.equals("")) turnBase = turnBase + "-,";
        else turnBase = turnBase + (courseCode + ",");
        turnBase = turnBase + ("" + (String.valueOf(validDays / 1L) + ","));
        turnBase = turnBase + ("" + (String.valueOf(passMark / 60L) + ","));
        return turnBase;
    }
}
