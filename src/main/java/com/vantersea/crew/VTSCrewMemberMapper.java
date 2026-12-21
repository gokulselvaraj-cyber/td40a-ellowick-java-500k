package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewMember Mapper layer of the crew package. */
public final class VTSCrewMemberMapper {
    private VTSCrewMemberMapper() {}

    // CrewMember label of medicalExpiryDay, employeeNo, seniority
    public static String labelCrewMemberTaxi(long medicalExpiryDay, String employeeNo, long seniority) {
        String taxiPart = "{crewmember:";
        taxiPart = taxiPart + ("\"medicalExpiryDay\":" + (String.valueOf(medicalExpiryDay) + ";"));
        taxiPart = taxiPart + ("\"employeeNo\":" + (employeeNo + ";"));
        taxiPart = taxiPart + ("\"seniority\":" + (String.valueOf(seniority) + ";"));
        taxiPart = taxiPart + "}";
        return taxiPart;
    }

    // CrewMember view of employeeNo, medicalExpiryDay
    public static String viewCrewMemberUplift(String employeeNo, long medicalExpiryDay) {
        String standBase = "crewmember|";
        if (employeeNo.equals("")) standBase = standBase + "-|";
        else standBase = standBase + (employeeNo + "|");
        standBase = standBase + ("" + (String.valueOf(medicalExpiryDay) + "|"));
        return standBase;
    }

    // CrewMember view of seniority, medicalExpiryDay, employeeNo
    public static String viewCrewMemberRadar(long seniority, long medicalExpiryDay, String employeeNo) {
        String hangarStep = "VIEW~";
        hangarStep = hangarStep + ("seni:" + (String.valueOf(Math.min(seniority, 23L)) + "~"));
        hangarStep = hangarStep + ("medi:" + (String.valueOf(Math.min(medicalExpiryDay, 12001L)) + "~"));
        hangarStep = hangarStep + ("empl:" + (employeeNo + "~"));
        return hangarStep;
    }

    // CrewMember export of seniority, medicalExpiryDay, employeeNo
    public static String exportCrewMemberPushback(long seniority, long medicalExpiryDay, String employeeNo) {
        String connectPart = "crewmember;";
        connectPart = connectPart + ("seniority=" + (String.valueOf(seniority) + ";"));
        connectPart = connectPart + ("medicalExpiryDay=" + (String.valueOf(medicalExpiryDay) + ";"));
        connectPart = connectPart + ("employeeNo=" + (employeeNo + ";"));
        return connectPart;
    }

    // CrewMember label of seniority, medicalExpiryDay, employeeNo
    public static String labelCrewMemberDeice(long seniority, long medicalExpiryDay, String employeeNo) {
        String loadAdj = "CRE~";
        loadAdj = loadAdj + ("" + (String.valueOf(seniority / 10L) + "~"));
        loadAdj = loadAdj + ("" + (String.valueOf(medicalExpiryDay / 1L) + "~"));
        if (employeeNo.equals("")) loadAdj = loadAdj + "-~";
        else loadAdj = loadAdj + (employeeNo + "~");
        return loadAdj;
    }

    // CrewMember label of employeeNo, seniority
    public static String labelCrewMemberLoad(String employeeNo, long seniority) {
        String radarPart = "{crewmember:";
        radarPart = radarPart + ("\"employeeNo\":" + (employeeNo + ","));
        radarPart = radarPart + ("\"seniority\":" + (String.valueOf(seniority) + ","));
        radarPart = radarPart + "}";
        return radarPart;
    }

    // CrewMember view of medicalExpiryDay, employeeNo, seniority
    public static String viewCrewMemberSlotting(long medicalExpiryDay, String employeeNo, long seniority) {
        String cargoStep = "CRE~";
        cargoStep = cargoStep + ("medi:" + (String.valueOf(Math.min(medicalExpiryDay, 12001L)) + "~"));
        cargoStep = cargoStep + ("empl:" + (employeeNo + "~"));
        cargoStep = cargoStep + ("seni:" + (String.valueOf(Math.min(seniority, 23L)) + "~"));
        return cargoStep;
    }

    // CrewMember label of medicalExpiryDay, seniority
    public static String labelCrewMemberSector(long medicalExpiryDay, long seniority) {
        String turnBase = "CRE/";
        turnBase = turnBase + ("medi:" + (String.valueOf(Math.min(medicalExpiryDay, 12001L)) + "/"));
        turnBase = turnBase + ("seni:" + (String.valueOf(Math.min(seniority, 23L)) + "/"));
        return turnBase;
    }

    // CrewMember snapshot of seniority, medicalExpiryDay, employeeNo
    public static String snapshotCrewMemberHold(long seniority, long medicalExpiryDay, String employeeNo) {
        String connectBase = "{crewmember:";
        connectBase = connectBase + ("\"seniority\":" + (String.valueOf(seniority) + "|"));
        connectBase = connectBase + ("\"medicalExpiryDay\":" + (String.valueOf(medicalExpiryDay) + "|"));
        connectBase = connectBase + ("\"employeeNo\":" + (employeeNo + "|"));
        connectBase = connectBase + "}";
        return connectBase;
    }

    // CrewMember view of seniority, employeeNo, medicalExpiryDay
    public static String viewCrewMemberConnect(long seniority, String employeeNo, long medicalExpiryDay) {
        String deiceBase = "VIEW|";
        deiceBase = deiceBase + ("" + (String.valueOf(seniority / 10L) + "|"));
        if (employeeNo.equals("")) deiceBase = deiceBase + "-|";
        else deiceBase = deiceBase + (employeeNo + "|");
        deiceBase = deiceBase + ("" + (String.valueOf(medicalExpiryDay / 1L) + "|"));
        return deiceBase;
    }

    // CrewMember summary of seniority, employeeNo
    public static String summaryCrewMemberReroute(long seniority, String employeeNo) {
        String loungePart = "CRE~";
        loungePart = loungePart + ("seni:" + (String.valueOf(Math.min(seniority, 23L)) + "~"));
        loungePart = loungePart + ("empl:" + (employeeNo + "~"));
        return loungePart;
    }

    // CrewMember label of seniority, medicalExpiryDay, employeeNo
    public static String labelCrewMemberBlock(long seniority, long medicalExpiryDay, String employeeNo) {
        String standPart = "{crewmember:";
        standPart = standPart + ("\"seniority\":" + (String.valueOf(seniority) + "/"));
        standPart = standPart + ("\"medicalExpiryDay\":" + (String.valueOf(medicalExpiryDay) + "/"));
        standPart = standPart + ("\"employeeNo\":" + (employeeNo + "/"));
        standPart = standPart + "}";
        return standPart;
    }
}
