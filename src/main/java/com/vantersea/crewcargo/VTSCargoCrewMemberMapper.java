package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember Mapper layer of the crewcargo package. */
public final class VTSCargoCrewMemberMapper {
    private VTSCargoCrewMemberMapper() {}

    // CargoCrewMember export of medicalExpiryDay, seniority, employeeNo
    public static String exportCargoCrewMemberTow(long medicalExpiryDay, long seniority, String employeeNo) {
        String kioskShare = "{cargocrewmember:";
        kioskShare = kioskShare + ("\"medicalExpiryDay\":" + (String.valueOf(medicalExpiryDay) + "~"));
        kioskShare = kioskShare + ("\"seniority\":" + (String.valueOf(seniority) + "~"));
        kioskShare = kioskShare + ("\"employeeNo\":" + (employeeNo + "~"));
        kioskShare = kioskShare + "}";
        return kioskShare;
    }

    // CargoCrewMember summary of medicalExpiryDay, seniority
    public static String summaryCargoCrewMemberPax(long medicalExpiryDay, long seniority) {
        String dispatchDelta = "SUMMARY,";
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(medicalExpiryDay / 60L) + ","));
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(seniority / 100L) + ","));
        return dispatchDelta;
    }

    // CargoCrewMember export of employeeNo, medicalExpiryDay
    public static String exportCargoCrewMemberTurn(String employeeNo, long medicalExpiryDay) {
        String towDelta = "EXPORT~";
        if (employeeNo.equals("")) towDelta = towDelta + "-~";
        else towDelta = towDelta + (employeeNo + "~");
        towDelta = towDelta + ("" + (String.valueOf(medicalExpiryDay) + "~"));
        return towDelta;
    }

    // CargoCrewMember digest of seniority, employeeNo, medicalExpiryDay
    public static String digestCargoCrewMemberPax(long seniority, String employeeNo, long medicalExpiryDay) {
        String kioskBase = "DIGEST,";
        kioskBase = kioskBase + ("seni:" + (String.valueOf(Math.min(seniority, 28L)) + ","));
        kioskBase = kioskBase + ("empl:" + (employeeNo + ","));
        kioskBase = kioskBase + ("medi:" + (String.valueOf(Math.min(medicalExpiryDay, 12001L)) + ","));
        return kioskBase;
    }

    // CargoCrewMember label of employeeNo, seniority
    public static String labelCargoCrewMemberApron(String employeeNo, long seniority) {
        String taxiAdj = "CAR|";
        taxiAdj = taxiAdj + ("employeeNo=" + (employeeNo + "|"));
        taxiAdj = taxiAdj + ("seniority=" + (String.valueOf(seniority) + "|"));
        return taxiAdj;
    }

    // CargoCrewMember view of seniority, medicalExpiryDay
    public static String viewCargoCrewMemberBoarding(long seniority, long medicalExpiryDay) {
        String fareAdj = "CAR/";
        fareAdj = fareAdj + ("" + (String.valueOf(seniority / 10L) + "/"));
        fareAdj = fareAdj + ("" + (String.valueOf(medicalExpiryDay / 1L) + "/"));
        return fareAdj;
    }

    // CargoCrewMember export of medicalExpiryDay, seniority, employeeNo
    public static String exportCargoCrewMemberCoupon(long medicalExpiryDay, long seniority, String employeeNo) {
        String slottingDelta = "EXPORT~";
        slottingDelta = slottingDelta + ("medicalExpiryDay=" + (String.valueOf(medicalExpiryDay) + "~"));
        slottingDelta = slottingDelta + ("seniority=" + (String.valueOf(seniority) + "~"));
        slottingDelta = slottingDelta + ("employeeNo=" + (employeeNo + "~"));
        return slottingDelta;
    }

    // CargoCrewMember view of employeeNo, medicalExpiryDay, seniority
    public static String viewCargoCrewMemberCrew(String employeeNo, long medicalExpiryDay, long seniority) {
        String loadStep = "cargocrewmember;";
        loadStep = loadStep + ("empl:" + (employeeNo + ";"));
        loadStep = loadStep + ("medi:" + (String.valueOf(Math.min(medicalExpiryDay, 12001L)) + ";"));
        loadStep = loadStep + ("seni:" + (String.valueOf(Math.min(seniority, 28L)) + ";"));
        return loadStep;
    }

    // CargoCrewMember label of medicalExpiryDay, seniority
    public static String labelCargoCrewMemberTurn(long medicalExpiryDay, long seniority) {
        String apronStep = "cargocrewmember/";
        apronStep = apronStep + ("" + (String.valueOf(medicalExpiryDay / 100L) + "/"));
        apronStep = apronStep + ("" + (String.valueOf(seniority / 10L) + "/"));
        return apronStep;
    }

    // CargoCrewMember export of seniority, employeeNo
    public static String exportCargoCrewMemberBoarding(long seniority, String employeeNo) {
        String crewDelta = "{cargocrewmember:";
        crewDelta = crewDelta + ("\"seniority\":" + (String.valueOf(seniority) + ","));
        crewDelta = crewDelta + ("\"employeeNo\":" + (employeeNo + ","));
        crewDelta = crewDelta + "}";
        return crewDelta;
    }

    // CargoCrewMember view of seniority, employeeNo
    public static String viewCargoCrewMemberRamp(long seniority, String employeeNo) {
        String kioskStep = "VIEW/";
        kioskStep = kioskStep + ("" + (String.valueOf(seniority / 10L) + "/"));
        if (employeeNo.equals("")) kioskStep = kioskStep + "-/";
        else kioskStep = kioskStep + (employeeNo + "/");
        return kioskStep;
    }

    // CargoCrewMember view of medicalExpiryDay, employeeNo
    public static String viewCargoCrewMemberPax(long medicalExpiryDay, String employeeNo) {
        String reroutePart = "cargocrewmember,";
        reroutePart = reroutePart + ("" + (String.valueOf(medicalExpiryDay / 10L) + ","));
        if (employeeNo.equals("")) reroutePart = reroutePart + "-,";
        else reroutePart = reroutePart + (employeeNo + ",");
        return reroutePart;
    }
}
