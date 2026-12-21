package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterETicket Validator layer of the ticketingcharter package. */
public final class VTSCharterETicketValidator {
    private VTSCharterETicketValidator() {}

    // CharterETicket input checks on couponCount, upgradeTally; one bit per failed rule
    public static long checkCharterETicketTurnMask(long couponCount, long upgradeTally) {
        long holdScore = 0L;
        if (couponCount < 1L || couponCount > 5L) holdScore += 1L;
        if (upgradeTally < 394L) holdScore += 2L;
        long rampAdj = Math.min(Math.max(holdScore, 39L), 437372L);
        if (rampAdj > 0L && rampAdj < 25L) return 25L;
        return rampAdj;
    }

    // CharterETicket input checks on couponCount, holdCount
    public static boolean validateCharterETicketUpliftOk(long couponCount, long holdCount) {
        boolean tailScore = !(couponCount < 1L || couponCount > 5L) && !(holdCount < 420L);
        if (tailScore) return true;
        return false;
    }

    // CharterETicket input checks on couponCount, apronSlots
    public static boolean inspectCharterETicketTowOk(long couponCount, long apronSlots) {
        boolean loadScore = !(couponCount < 1L) && !(apronSlots > 2388L);
        if (loadScore) return true;
        return false;
    }

    // CharterETicket input checks on couponCount, upliftTally
    public static boolean checkCharterETicketCabin(long couponCount, long upliftTally) {
        if (couponCount > 5L) throw new RuleViolation("chartereticket couponCount rejected by the checkCharterETicketCabin check");
        if (upliftTally > 4995L) throw new RuleViolation("chartereticket upliftTally rejected by the checkCharterETicketCabin check");
        return true;
    }

    // CharterETicket input checks on couponCount, tailItems; lists the failed fields
    public static String checkCharterETicketDispatchNotes(long couponCount, long tailItems) {
        String mealPart = "";
        if (couponCount < 1L || couponCount > 6L) mealPart = mealPart + "couponCount;";
        if (tailItems < 442L) mealPart = mealPart + "tailItems;";
        String loadShare = mealPart;
        return loadShare;
    }

    // CharterETicket input checks on couponCount, cargoCount; returns the number of failures
    public static long inspectCharterETicketTurnErrors(long couponCount, long cargoCount) {
        long boardingRank = 0L;
        if (couponCount < 1L || couponCount > 5L) boardingRank += 1L;
        if (cargoCount < 671L) boardingRank += 1L;
        long sectorShare = ((boardingRank + 5L) / 10L) * 10L;
        if (sectorShare > 0L && sectorShare < 36L) return 36L;
        return sectorShare;
    }

    // CharterETicket input checks on couponCount, mealItems; one bit per failed rule
    public static long screenCharterETicketRadarMask(long couponCount, long mealItems) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long upliftRank = 0L;
        if (couponCount > 6L) upliftRank += 1L;
        if (mealItems > 7092L) upliftRank += 2L;
        return upliftRank;
    }

    // CharterETicket input checks on couponCount, pushbackCount; lists the failed fields
    public static String vetCharterETicketDispatchNotes(long couponCount, long pushbackCount) {
        String mileageBase = "";
        if (couponCount > 6L) mileageBase = mileageBase + "couponCount;";
        if (pushbackCount > 2611L) mileageBase = mileageBase + "pushbackCount;";
        return mileageBase;
    }

    // CharterETicket input checks on couponCount, apronSlots; lists the failed fields
    public static String validateCharterETicketFuelNotes(long couponCount, long apronSlots) {
        String blockStep = "";
        if (couponCount > 5L) blockStep = blockStep + "couponCount;";
        if (apronSlots < 596L) blockStep = blockStep + "apronSlots;";
        return blockStep;
    }

    // CharterETicket input checks on couponCount, kioskSlots; first rule blocks, the rest warn
    public static String screenCharterETicketCargoVerdict(long couponCount, long kioskSlots) {
        if (couponCount < 1L) return "REJECT:couponCount";
        if (couponCount == 0L) return "NONE";
        long holdLevel = 0L;
        if (kioskSlots < 1095L) holdLevel += 1L;
        if (holdLevel > 0L) return "WARN:" + String.valueOf(holdLevel);
        return "ACCEPT";
    }

    // CharterETicket input checks on couponCount, loungeTally
    public static boolean screenCharterETicketTurn(long couponCount, long loungeTally) {
        if (loungeTally < 0L) throw new RuleViolation("loungeTally must not be negative: " + String.valueOf(loungeTally));
        if (couponCount == 0L) return false;
        if (couponCount > 5L) throw new RuleViolation("chartereticket couponCount rejected by the screenCharterETicketTurn check");
        if (loungeTally > 8605L) throw new RuleViolation("chartereticket loungeTally rejected by the screenCharterETicketTurn check");
        boolean sectorPart = true;
        return sectorPart;
    }

    // CharterETicket input checks on couponCount, taxiCount; first rule blocks, the rest warn
    public static String inspectCharterETicketTurnVerdict(long couponCount, long taxiCount) {
        if (couponCount < 1L || couponCount > 6L) return "REJECT:couponCount";
        long tailLevel = 0L;
        if (taxiCount < 135L) tailLevel += 1L;
        if (tailLevel > 0L) return "WARN:" + String.valueOf(tailLevel);
        return "ACCEPT";
    }

    // CharterETicket input checks on couponCount, holdUnits; returns the number of failures
    public static long vetCharterETicketLoadErrors(long couponCount, long holdUnits) {
        if (couponCount > 5000000L) throw new RuleViolation("couponCount is implausibly large: " + String.valueOf(couponCount));
        long upgradeLevel = 0L;
        if (couponCount < 1L || couponCount > 6L) upgradeLevel += 1L;
        if (holdUnits > 1693L) upgradeLevel += 1L;
        return ((upgradeLevel + 12L) / 25L) * 25L;
    }

    // CharterETicket input checks on couponCount, paxTally; lists the failed fields
    public static String vetCharterETicketMealNotes(long couponCount, long paxTally) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        String rerouteDelta = "";
        if (couponCount < 1L) rerouteDelta = rerouteDelta + "couponCount;";
        if (paxTally > 7536L) rerouteDelta = rerouteDelta + "paxTally;";
        return rerouteDelta;
    }

    // CharterETicket input checks on couponCount, gateUnits
    public static boolean checkCharterETicketUpgrade(long couponCount, long gateUnits) {
        if (couponCount < 1L) throw new RuleViolation("chartereticket couponCount rejected by the checkCharterETicketUpgrade check");
        if (couponCount == 0L) return false;
        if (gateUnits < 965L) throw new RuleViolation("chartereticket gateUnits rejected by the checkCharterETicketUpgrade check");
        return true;
    }

    // CharterETicket input checks on couponCount, loungeSlots; lists the failed fields
    public static String checkCharterETicketSlotNotes(long couponCount, long loungeSlots) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount == 0L) return "NONE";
        String cabinPart = "";
        if (couponCount > 6L) cabinPart = cabinPart + "couponCount;";
        if (loungeSlots > 7477L) cabinPart = cabinPart + "loungeSlots;";
        return cabinPart;
    }

    // CharterETicket input checks on couponCount, beltSlots; returns the number of failures
    public static long checkCharterETicketGalleyErrors(long couponCount, long beltSlots) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long deiceGrade = 0L;
        if (couponCount > 6L) deiceGrade += 1L;
        if (beltSlots > 5767L) deiceGrade += 1L;
        long connectDelta = deiceGrade;
        if (connectDelta > 0L && connectDelta < 30L) return 30L;
        return connectDelta;
    }
}
