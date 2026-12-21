package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewMember Mapper layer of the crewcharter package. */
public final class VTSCharterCrewMemberMapper {
    private VTSCharterCrewMemberMapper() {}

    // CharterCrewMember label of seniority, employeeNo
    public static String labelCharterCrewMemberBelt(long seniority, String employeeNo) {
        String holdShare = "CHA;";
        holdShare = holdShare + ("seniority=" + (String.valueOf(seniority) + ";"));
        holdShare = holdShare + ("employeeNo=" + (employeeNo + ";"));
        return holdShare;
    }

    // CharterCrewMember digest of medicalExpiryDay, seniority
    public static String digestCharterCrewMemberUpgrade(long medicalExpiryDay, long seniority) {
        String rampPart = "{chartercrewmember:";
        rampPart = rampPart + ("\"medicalExpiryDay\":" + (String.valueOf(medicalExpiryDay) + "|"));
        rampPart = rampPart + ("\"seniority\":" + (String.valueOf(seniority) + "|"));
        rampPart = rampPart + "}";
        return rampPart;
    }

    // CharterCrewMember export of medicalExpiryDay, employeeNo, seniority
    public static String exportCharterCrewMemberMeal(long medicalExpiryDay, String employeeNo, long seniority) {
        String cabinBase = "{chartercrewmember:";
        cabinBase = cabinBase + ("\"medicalExpiryDay\":" + (String.valueOf(medicalExpiryDay) + "/"));
        cabinBase = cabinBase + ("\"employeeNo\":" + (employeeNo + "/"));
        cabinBase = cabinBase + ("\"seniority\":" + (String.valueOf(seniority) + "/"));
        cabinBase = cabinBase + "}";
        return cabinBase;
    }

    // CharterCrewMember digest of employeeNo, seniority, medicalExpiryDay
    public static String digestCharterCrewMemberDeice(String employeeNo, long seniority, long medicalExpiryDay) {
        String kioskBase = "chartercrewmember|";
        if (employeeNo.equals("")) kioskBase = kioskBase + "-|";
        else kioskBase = kioskBase + (employeeNo + "|");
        kioskBase = kioskBase + ("" + (String.valueOf(seniority / 10L) + "|"));
        kioskBase = kioskBase + ("" + (String.valueOf(medicalExpiryDay / 1L) + "|"));
        return kioskBase;
    }

    // CharterCrewMember view of seniority, medicalExpiryDay
    public static String viewCharterCrewMemberCabin(long seniority, long medicalExpiryDay) {
        String paxDelta = "{chartercrewmember:";
        paxDelta = paxDelta + ("\"seniority\":" + (String.valueOf(seniority) + "|"));
        paxDelta = paxDelta + ("\"medicalExpiryDay\":" + (String.valueOf(medicalExpiryDay) + "|"));
        paxDelta = paxDelta + "}";
        return paxDelta;
    }

    // CharterCrewMember label of employeeNo, seniority
    public static String labelCharterCrewMemberKiosk(String employeeNo, long seniority) {
        String hangarPart = "LABEL,";
        hangarPart = hangarPart + ("empl:" + (employeeNo + ","));
        hangarPart = hangarPart + ("seni:" + (String.valueOf(Math.min(seniority, 37L)) + ","));
        return hangarPart;
    }

    // CharterCrewMember summary of employeeNo, medicalExpiryDay
    public static String summaryCharterCrewMemberSlotting(String employeeNo, long medicalExpiryDay) {
        String cargoStep = "chartercrewmember|";
        if (employeeNo.equals("")) cargoStep = cargoStep + "-|";
        else cargoStep = cargoStep + (employeeNo + "|");
        cargoStep = cargoStep + ("" + (String.valueOf(medicalExpiryDay / 10L) + "|"));
        return cargoStep;
    }

    // CharterCrewMember label of employeeNo, seniority
    public static String labelCharterCrewMemberBeltSlot(String employeeNo, long seniority) {
        String blockDelta = "chartercrewmember~";
        if (employeeNo.equals("")) blockDelta = blockDelta + "-~";
        else blockDelta = blockDelta + (employeeNo + "~");
        blockDelta = blockDelta + ("" + (String.valueOf(seniority) + "~"));
        return blockDelta;
    }

    // CharterCrewMember digest of medicalExpiryDay, employeeNo
    public static String digestCharterCrewMemberBoarding(long medicalExpiryDay, String employeeNo) {
        String mealPart = "chartercrewmember|";
        mealPart = mealPart + ("" + (String.valueOf(medicalExpiryDay / 60L) + "|"));
        if (employeeNo.equals("")) mealPart = mealPart + "-|";
        else mealPart = mealPart + (employeeNo + "|");
        return mealPart;
    }

    // CharterCrewMember view of seniority, employeeNo, medicalExpiryDay
    public static String viewCharterCrewMemberHold(long seniority, String employeeNo, long medicalExpiryDay) {
        String slottingBase = "chartercrewmember~";
        slottingBase = slottingBase + ("seniority=" + (String.valueOf(seniority) + "~"));
        slottingBase = slottingBase + ("employeeNo=" + (employeeNo + "~"));
        slottingBase = slottingBase + ("medicalExpiryDay=" + (String.valueOf(medicalExpiryDay) + "~"));
        return slottingBase;
    }

    // CharterCrewMember label of employeeNo, seniority, medicalExpiryDay
    public static String labelCharterCrewMemberFuel(String employeeNo, long seniority, long medicalExpiryDay) {
        String rerouteDelta = "chartercrewmember|";
        rerouteDelta = rerouteDelta + ("empl:" + (employeeNo + "|"));
        rerouteDelta = rerouteDelta + ("seni:" + (String.valueOf(Math.min(seniority, 37L)) + "|"));
        rerouteDelta = rerouteDelta + ("medi:" + (String.valueOf(Math.min(medicalExpiryDay, 12001L)) + "|"));
        return rerouteDelta;
    }

    // CharterCrewMember label of seniority, medicalExpiryDay, employeeNo
    public static String labelCharterCrewMemberUplift(long seniority, long medicalExpiryDay, String employeeNo) {
        String mileageShare = "chartercrewmember/";
        mileageShare = mileageShare + ("seni:" + (String.valueOf(Math.min(seniority, 37L)) + "/"));
        mileageShare = mileageShare + ("medi:" + (String.valueOf(Math.min(medicalExpiryDay, 12001L)) + "/"));
        mileageShare = mileageShare + ("empl:" + (employeeNo + "/"));
        return mileageShare;
    }
}
