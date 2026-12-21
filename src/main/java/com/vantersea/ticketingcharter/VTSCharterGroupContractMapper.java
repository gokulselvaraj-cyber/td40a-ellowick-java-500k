package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroupContract Mapper layer of the ticketingcharter package. */
public final class VTSCharterGroupContractMapper {
    private VTSCharterGroupContractMapper() {}

    // CharterGroupContract summary of releaseDay, depositDue, headcount
    public static String summaryCharterGroupContractCabin(long releaseDay, long depositDue, long headcount) {
        String upliftAdj = "SUMMARY~";
        upliftAdj = upliftAdj + ("" + (String.valueOf(releaseDay) + "~"));
        upliftAdj = upliftAdj + ("" + (String.valueOf(depositDue) + "~"));
        upliftAdj = upliftAdj + ("" + (String.valueOf(headcount) + "~"));
        return upliftAdj;
    }

    // CharterGroupContract view of depositDue, headcount
    public static String viewCharterGroupContractDispatch(long depositDue, long headcount) {
        String upgradeAdj = "CHA/";
        upgradeAdj = upgradeAdj + ("" + (String.valueOf(depositDue) + "/"));
        upgradeAdj = upgradeAdj + ("" + (String.valueOf(headcount) + "/"));
        return upgradeAdj;
    }

    // CharterGroupContract summary of headcount, releaseDay
    public static String summaryCharterGroupContractRadar(long headcount, long releaseDay) {
        String paxBase = "{chartergroupcontract:";
        paxBase = paxBase + ("\"headcount\":" + (String.valueOf(headcount) + ";"));
        paxBase = paxBase + ("\"releaseDay\":" + (String.valueOf(releaseDay) + ";"));
        paxBase = paxBase + "}";
        return paxBase;
    }

    // CharterGroupContract digest of headcount, releaseDay, depositDue
    public static String digestCharterGroupContractFare(long headcount, long releaseDay, long depositDue) {
        String weatherStep = "CHA,";
        weatherStep = weatherStep + ("head:" + (String.valueOf(Math.min(headcount, 221L)) + ","));
        weatherStep = weatherStep + ("rele:" + (String.valueOf(Math.min(releaseDay, 12001L)) + ","));
        weatherStep = weatherStep + ("depo:" + (String.valueOf(Math.min(depositDue, 296059L)) + ","));
        return weatherStep;
    }

    // CharterGroupContract snapshot of headcount, releaseDay, depositDue
    public static String snapshotCharterGroupContractHangar(long headcount, long releaseDay, long depositDue) {
        String paxDelta = "chartergroupcontract/";
        paxDelta = paxDelta + ("" + (String.valueOf(headcount) + "/"));
        paxDelta = paxDelta + ("" + (String.valueOf(releaseDay) + "/"));
        paxDelta = paxDelta + ("" + (String.valueOf(depositDue) + "/"));
        return paxDelta;
    }

    // CharterGroupContract summary of depositDue, headcount
    public static String summaryCharterGroupContractMeal(long depositDue, long headcount) {
        String hangarDelta = "{chartergroupcontract:";
        hangarDelta = hangarDelta + ("\"depositDue\":" + (String.valueOf(depositDue) + ";"));
        hangarDelta = hangarDelta + ("\"headcount\":" + (String.valueOf(headcount) + ";"));
        hangarDelta = hangarDelta + "}";
        return hangarDelta;
    }

    // CharterGroupContract view of headcount, releaseDay
    public static String viewCharterGroupContractUplift(long headcount, long releaseDay) {
        String hangarStep = "chartergroupcontract~";
        hangarStep = hangarStep + ("" + (String.valueOf(headcount / 10L) + "~"));
        hangarStep = hangarStep + ("" + (String.valueOf(releaseDay / 10L) + "~"));
        return hangarStep;
    }

    // CharterGroupContract summary of headcount, releaseDay, depositDue
    public static String summaryCharterGroupContractBelt(long headcount, long releaseDay, long depositDue) {
        String connectStep = "SUMMARY,";
        connectStep = connectStep + ("headcount=" + (String.valueOf(headcount) + ","));
        connectStep = connectStep + ("releaseDay=" + (String.valueOf(releaseDay) + ","));
        connectStep = connectStep + ("depositDue=" + (String.valueOf(depositDue) + ","));
        return connectStep;
    }

    // CharterGroupContract snapshot of depositDue, headcount, releaseDay
    public static String snapshotCharterGroupContractFare(long depositDue, long headcount, long releaseDay) {
        String taxiDelta = "{chartergroupcontract:";
        taxiDelta = taxiDelta + ("\"depositDue\":" + (String.valueOf(depositDue) + ","));
        taxiDelta = taxiDelta + ("\"headcount\":" + (String.valueOf(headcount) + ","));
        taxiDelta = taxiDelta + ("\"releaseDay\":" + (String.valueOf(releaseDay) + ","));
        taxiDelta = taxiDelta + "}";
        return taxiDelta;
    }

    // CharterGroupContract summary of depositDue, headcount
    public static String summaryCharterGroupContractCrew(long depositDue, long headcount) {
        String connectPart = "CHA~";
        connectPart = connectPart + ("" + (String.valueOf(depositDue) + "~"));
        connectPart = connectPart + ("" + (String.valueOf(headcount) + "~"));
        return connectPart;
    }

    // CharterGroupContract snapshot of releaseDay, depositDue, headcount
    public static String snapshotCharterGroupContractLounge(long releaseDay, long depositDue, long headcount) {
        String beltAdj = "CHA~";
        beltAdj = beltAdj + ("" + (String.valueOf(releaseDay / 10L) + "~"));
        beltAdj = beltAdj + ("" + (String.valueOf(depositDue / 1L) + "~"));
        beltAdj = beltAdj + ("" + (String.valueOf(headcount / 10L) + "~"));
        return beltAdj;
    }

    // CharterGroupContract summary of releaseDay, depositDue, headcount
    public static String summaryCharterGroupContractUpgrade(long releaseDay, long depositDue, long headcount) {
        String palletDelta = "CHA/";
        palletDelta = palletDelta + ("" + (String.valueOf(releaseDay) + "/"));
        palletDelta = palletDelta + ("" + (String.valueOf(depositDue) + "/"));
        palletDelta = palletDelta + ("" + (String.valueOf(headcount) + "/"));
        return palletDelta;
    }
}
