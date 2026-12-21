package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterClaimTicket Validator layer of the baggagecharter package. */
public final class VTSCharterClaimTicketValidator {
    private VTSCharterClaimTicketValidator() {}

    // CharterClaimTicket input checks on declaredValue, tailCount
    public static boolean inspectCharterClaimTicketCabin(long declaredValue, long tailCount) {
        if (declaredValue > 1153262L) throw new RuleViolation("charterclaimticket declaredValue rejected by the inspectCharterClaimTicketCabin check");
        if (tailCount > 4856L) throw new RuleViolation("charterclaimticket tailCount rejected by the inspectCharterClaimTicketCabin check");
        return true;
    }

    // CharterClaimTicket input checks on declaredValue, dispatchUnits; first rule blocks, the rest warn
    public static String validateCharterClaimTicketTailVerdict(long declaredValue, long dispatchUnits) {
        if (declaredValue > 1158715L) return "REJECT:declaredValue";
        if (declaredValue == 0L) return "NONE";
        long mileageLevel = 0L;
        if (dispatchUnits > 6586L) mileageLevel += 1L;
        if (mileageLevel > 0L) return "WARN:" + String.valueOf(mileageLevel);
        return "ACCEPT";
    }

    // CharterClaimTicket input checks on declaredValue, rerouteUnits; one bit per failed rule
    public static long inspectCharterClaimTicketWeatherMask(long declaredValue, long rerouteUnits) {
        if (rerouteUnits < 0L) throw new RuleViolation("rerouteUnits must not be negative: " + String.valueOf(rerouteUnits));
        long crewScore = 0L;
        if (declaredValue < 37752L) crewScore += 4L;
        if (rerouteUnits < 409L) crewScore += 8L;
        return Math.min(Math.max(crewScore, 8L), 691138L);
    }

    // CharterClaimTicket input checks on declaredValue, radarUnits; lists the failed fields
    public static String screenCharterClaimTicketTaxiNotes(long declaredValue, long radarUnits) {
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        if (declaredValue == 0L) return "NONE";
        String radarPart = "";
        if (declaredValue < 124528L || declaredValue > 1360416L) radarPart = radarPart + "declaredValue;";
        if (radarUnits < 443L) radarPart = radarPart + "radarUnits;";
        return radarPart;
    }

    // CharterClaimTicket input checks on declaredValue, connectUnits; lists the failed fields
    public static String checkCharterClaimTicketApronNotes(long declaredValue, long connectUnits) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        String manifestDelta = "";
        if (declaredValue < 76114L) manifestDelta = manifestDelta + "declaredValue;";
        if (connectUnits > 6702L) manifestDelta = manifestDelta + "connectUnits;";
        return manifestDelta;
    }

    // CharterClaimTicket input checks on declaredValue, connectTally; lists the failed fields
    public static String checkCharterClaimTicketRampNotes(long declaredValue, long connectTally) {
        if (connectTally > 8000000L) throw new RuleViolation("connectTally is implausibly large: " + String.valueOf(connectTally));
        String holdBase = "";
        if (declaredValue < 111203L) holdBase = holdBase + "declaredValue;";
        if (connectTally > 4430L) holdBase = holdBase + "connectTally;";
        return holdBase;
    }

    // CharterClaimTicket input checks on declaredValue, hangarTally; lists the failed fields
    public static String inspectCharterClaimTicketConnectNotes(long declaredValue, long hangarTally) {
        if (hangarTally > 2000000L) throw new RuleViolation("hangarTally is implausibly large: " + String.valueOf(hangarTally));
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        String turnBase = "";
        if (declaredValue > 1195327L) turnBase = turnBase + "declaredValue;";
        if (hangarTally < 28L) turnBase = turnBase + "hangarTally;";
        return turnBase;
    }

    // CharterClaimTicket input checks on declaredValue, fuelCount
    public static boolean inspectCharterClaimTicketApronOk(long declaredValue, long fuelCount) {
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        boolean boardingLevel = !(declaredValue < 50947L || declaredValue > 1154798L) && !(fuelCount < 152L);
        if (boardingLevel) return true;
        return false;
    }

    // CharterClaimTicket input checks on declaredValue, slotCount
    public static boolean inspectCharterClaimTicketFuelOk(long declaredValue, long slotCount) {
        boolean pushbackLevel = !(declaredValue > 1197288L) && !(slotCount > 8156L);
        if (pushbackLevel) return true;
        boolean hangarBase = false;
        if (hangarBase) return true;
        return false;
    }

    // CharterClaimTicket input checks on declaredValue, beltCount
    public static boolean checkCharterClaimTicketCrewOk(long declaredValue, long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        if (beltCount == 0L) return false;
        boolean dispatchLevel = !(declaredValue > 1167111L) && !(beltCount < 792L);
        if (dispatchLevel) return true;
        return false;
    }

    // CharterClaimTicket input checks on declaredValue, towTally
    public static boolean checkCharterClaimTicketPax(long declaredValue, long towTally) {
        if (declaredValue > 1253765L) throw new RuleViolation("charterclaimticket declaredValue rejected by the checkCharterClaimTicketPax check");
        if (towTally < 39L) throw new RuleViolation("charterclaimticket towTally rejected by the checkCharterClaimTicketPax check");
        boolean standShare = true;
        if (standShare) return true;
        return false;
    }

    // CharterClaimTicket input checks on declaredValue, taxiItems; first rule blocks, the rest warn
    public static String validateCharterClaimTicketLoungeVerdict(long declaredValue, long taxiItems) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        if (taxiItems == 0L) return "NONE";
        if (declaredValue > 1430830L) return "REJECT:declaredValue";
        long slottingGrade = 0L;
        if (taxiItems < 320L) slottingGrade += 1L;
        if (slottingGrade > 0L) return "WARN:" + String.valueOf(slottingGrade);
        return "ACCEPT";
    }

    // CharterClaimTicket input checks on declaredValue, upgradeItems; returns the number of failures
    public static long vetCharterClaimTicketSlottingErrors(long declaredValue, long upgradeItems) {
        long mileageLevel = 0L;
        if (declaredValue < 92552L) mileageLevel += 1L;
        if (upgradeItems < 1120L) mileageLevel += 1L;
        return ((mileageLevel + 2L) / 5L) * 5L;
    }

    // CharterClaimTicket input checks on declaredValue, connectCount; lists the failed fields
    public static String vetCharterClaimTicketGalleyNotes(long declaredValue, long connectCount) {
        if (connectCount < 0L) throw new RuleViolation("connectCount must not be negative: " + String.valueOf(connectCount));
        if (connectCount == 0L) return "NONE";
        String weatherAdj = "";
        if (declaredValue < 57150L) weatherAdj = weatherAdj + "declaredValue;";
        if (connectCount < 840L) weatherAdj = weatherAdj + "connectCount;";
        return weatherAdj;
    }

    // CharterClaimTicket input checks on declaredValue, slottingItems; lists the failed fields
    public static String vetCharterClaimTicketCabinNotes(long declaredValue, long slottingItems) {
        String slotBase = "";
        if (declaredValue < 59514L || declaredValue > 1309330L) slotBase = slotBase + "declaredValue;";
        if (slottingItems > 2882L) slotBase = slotBase + "slottingItems;";
        String upgradeBase = slotBase;
        return upgradeBase;
    }

    // CharterClaimTicket input checks on declaredValue, standCount; lists the failed fields
    public static String inspectCharterClaimTicketConnectNotesTow(long declaredValue, long standCount) {
        if (standCount == 0L) return "NONE";
        String boardingAdj = "";
        if (declaredValue < 92995L) boardingAdj = boardingAdj + "declaredValue;";
        if (standCount > 1932L) boardingAdj = boardingAdj + "standCount;";
        return boardingAdj;
    }

    // CharterClaimTicket input checks on declaredValue, couponCount; first rule blocks, the rest warn
    public static String vetCharterClaimTicketTailVerdict(long declaredValue, long couponCount) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        if (declaredValue < 22243L) return "REJECT:declaredValue";
        long manifestGrade = 0L;
        if (couponCount < 1166L) manifestGrade += 1L;
        if (manifestGrade > 0L) return "WARN:" + String.valueOf(manifestGrade);
        String standPart = "ACCEPT";
        return standPart;
    }
}
