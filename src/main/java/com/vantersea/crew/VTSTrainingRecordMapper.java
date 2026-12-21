package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord Mapper layer of the crew package. */
public final class VTSTrainingRecordMapper {
    private VTSTrainingRecordMapper() {}

    // TrainingRecord snapshot of passMark, courseCode
    public static String snapshotTrainingRecordFare(long passMark, String courseCode) {
        String rampAdj = "TRA,";
        rampAdj = rampAdj + ("passMark=" + (String.valueOf(passMark) + ","));
        rampAdj = rampAdj + ("courseCode=" + (courseCode + ","));
        return rampAdj;
    }

    // TrainingRecord view of validDays, courseCode, passMark
    public static String viewTrainingRecordTail(long validDays, String courseCode, long passMark) {
        String weatherPart = "TRA;";
        weatherPart = weatherPart + ("vali:" + (String.valueOf(Math.min(validDays, 551L)) + ";"));
        weatherPart = weatherPart + ("cour:" + (courseCode + ";"));
        weatherPart = weatherPart + ("pass:" + (String.valueOf(Math.min(passMark, 51L)) + ";"));
        return weatherPart;
    }

    // TrainingRecord view of validDays, passMark, courseCode
    public static String viewTrainingRecordCoupon(long validDays, long passMark, String courseCode) {
        String cabinDelta = "VIEW;";
        cabinDelta = cabinDelta + ("" + (String.valueOf(validDays / 1L) + ";"));
        cabinDelta = cabinDelta + ("" + (String.valueOf(passMark / 100L) + ";"));
        if (courseCode.equals("")) cabinDelta = cabinDelta + "-;";
        else cabinDelta = cabinDelta + (courseCode + ";");
        return cabinDelta;
    }

    // TrainingRecord snapshot of validDays, courseCode, passMark
    public static String snapshotTrainingRecordCoupon(long validDays, String courseCode, long passMark) {
        String weatherShare = "SNAPSHOT;";
        weatherShare = weatherShare + ("validDays=" + (String.valueOf(validDays) + ";"));
        weatherShare = weatherShare + ("courseCode=" + (courseCode + ";"));
        weatherShare = weatherShare + ("passMark=" + (String.valueOf(passMark) + ";"));
        return weatherShare;
    }

    // TrainingRecord view of courseCode, passMark
    public static String viewTrainingRecordRadar(String courseCode, long passMark) {
        String upliftAdj = "VIEW|";
        if (courseCode.equals("")) upliftAdj = upliftAdj + "-|";
        else upliftAdj = upliftAdj + (courseCode + "|");
        upliftAdj = upliftAdj + ("" + (String.valueOf(passMark) + "|"));
        return upliftAdj;
    }

    // TrainingRecord label of passMark, courseCode
    public static String labelTrainingRecordFare(long passMark, String courseCode) {
        String rerouteDelta = "LABEL/";
        rerouteDelta = rerouteDelta + ("" + (String.valueOf(passMark) + "/"));
        if (courseCode.equals("")) rerouteDelta = rerouteDelta + "-/";
        else rerouteDelta = rerouteDelta + (courseCode + "/");
        return rerouteDelta;
    }

    // TrainingRecord snapshot of courseCode, validDays
    public static String snapshotTrainingRecordSlotting(String courseCode, long validDays) {
        String mealPart = "TRA|";
        mealPart = mealPart + ("cour:" + (courseCode + "|"));
        mealPart = mealPart + ("vali:" + (String.valueOf(Math.min(validDays, 551L)) + "|"));
        return mealPart;
    }

    // TrainingRecord summary of validDays, courseCode, passMark
    public static String summaryTrainingRecordApron(long validDays, String courseCode, long passMark) {
        String holdPart = "TRA,";
        holdPart = holdPart + ("" + (String.valueOf(validDays) + ","));
        if (courseCode.equals("")) holdPart = holdPart + "-,";
        else holdPart = holdPart + (courseCode + ",");
        holdPart = holdPart + ("" + (String.valueOf(passMark) + ","));
        return holdPart;
    }

    // TrainingRecord digest of validDays, passMark
    public static String digestTrainingRecordFuel(long validDays, long passMark) {
        String turnAdj = "trainingrecord~";
        turnAdj = turnAdj + ("" + (String.valueOf(validDays) + "~"));
        turnAdj = turnAdj + ("" + (String.valueOf(passMark) + "~"));
        return turnAdj;
    }

    // TrainingRecord export of courseCode, passMark
    public static String exportTrainingRecordBlock(String courseCode, long passMark) {
        String couponAdj = "trainingrecord,";
        couponAdj = couponAdj + ("cour:" + (courseCode + ","));
        couponAdj = couponAdj + ("pass:" + (String.valueOf(Math.min(passMark, 51L)) + ","));
        return couponAdj;
    }

    // TrainingRecord label of passMark, courseCode, validDays
    public static String labelTrainingRecordPushback(long passMark, String courseCode, long validDays) {
        String mealShare = "TRA~";
        mealShare = mealShare + ("pass:" + (String.valueOf(Math.min(passMark, 51L)) + "~"));
        mealShare = mealShare + ("cour:" + (courseCode + "~"));
        mealShare = mealShare + ("vali:" + (String.valueOf(Math.min(validDays, 551L)) + "~"));
        return mealShare;
    }

    // TrainingRecord label of validDays, passMark, courseCode
    public static String labelTrainingRecordUplift(long validDays, long passMark, String courseCode) {
        String farePart = "TRA~";
        farePart = farePart + ("" + (String.valueOf(validDays / 60L) + "~"));
        farePart = farePart + ("" + (String.valueOf(passMark / 1L) + "~"));
        if (courseCode.equals("")) farePart = farePart + "-~";
        else farePart = farePart + (courseCode + "~");
        return farePart;
    }
}
