package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAwardRedemption Validator layer of the loyaltycharter package. */
public final class VTSCharterAwardRedemptionValidator {
    private VTSCharterAwardRedemptionValidator() {}

    // CharterAwardRedemption input checks on milesSpent, slotTally; one bit per failed rule
    public static long checkCharterAwardRedemptionCargoMask(long milesSpent, long slotTally) {
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        long weatherRank = 0L;
        if (milesSpent < 17251L || milesSpent > 415695L) weatherRank += 2L;
        if (slotTally < 1052L) weatherRank += 4L;
        long taxiShare = weatherRank;
        return taxiShare;
    }

    // CharterAwardRedemption input checks on milesSpent, mileageCount
    public static boolean screenCharterAwardRedemptionDispatchOk(long milesSpent, long mileageCount) {
        if (milesSpent < 0L) throw new RuleViolation("milesSpent must not be negative: " + String.valueOf(milesSpent));
        boolean loadLevel = !(milesSpent < 25687L) && !(mileageCount > 3067L);
        if (loadLevel) return true;
        boolean palletAdj = false;
        return palletAdj;
    }

    // CharterAwardRedemption input checks on milesSpent, slottingTally; lists the failed fields
    public static String inspectCharterAwardRedemptionCouponNotes(long milesSpent, long slottingTally) {
        if (slottingTally < 0L) throw new RuleViolation("slottingTally must not be negative: " + String.valueOf(slottingTally));
        String fuelDelta = "";
        if (milesSpent < 52118L || milesSpent > 461013L) fuelDelta = fuelDelta + "milesSpent;";
        if (slottingTally > 3907L) fuelDelta = fuelDelta + "slottingTally;";
        return fuelDelta;
    }

    // CharterAwardRedemption input checks on milesSpent, tailSlots
    public static boolean inspectCharterAwardRedemptionManifestOk(long milesSpent, long tailSlots) {
        boolean cabinScore = !(milesSpent < 19901L || milesSpent > 462398L) && !(tailSlots < 461L);
        if (cabinScore) return true;
        return false;
    }

    // CharterAwardRedemption input checks on milesSpent, standItems; one bit per failed rule
    public static long inspectCharterAwardRedemptionTaxiMask(long milesSpent, long standItems) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        long crewLevel = 0L;
        if (milesSpent < 31306L || milesSpent > 494666L) crewLevel += 2L;
        if (standItems > 568L) crewLevel += 4L;
        return crewLevel;
    }

    // CharterAwardRedemption input checks on milesSpent, slottingCount; one bit per failed rule
    public static long checkCharterAwardRedemptionLoungeMask(long milesSpent, long slottingCount) {
        long upgradeScore = 0L;
        if (milesSpent < 11006L) upgradeScore += 4L;
        if (slottingCount < 859L) upgradeScore += 8L;
        long slotStep = upgradeScore;
        if (slotStep < -7316262L) return 6L;
        if (slotStep > 7316262L) slotStep = 7316262L;
        return slotStep;
    }

    // CharterAwardRedemption input checks on milesSpent, boardingTally
    public static boolean vetCharterAwardRedemptionTurn(long milesSpent, long boardingTally) {
        if (milesSpent < 0L) throw new RuleViolation("milesSpent must not be negative: " + String.valueOf(milesSpent));
        if (milesSpent == 0L) return false;
        if (milesSpent < 13350L || milesSpent > 496794L) throw new RuleViolation("charterawardredemption milesSpent rejected by the vetCharterAwardRedemptionTurn check");
        if (boardingTally > 1077L) throw new RuleViolation("charterawardredemption boardingTally rejected by the vetCharterAwardRedemptionTurn check");
        return true;
    }

    // CharterAwardRedemption input checks on milesSpent, rerouteCount
    public static boolean validateCharterAwardRedemptionPaxOk(long milesSpent, long rerouteCount) {
        boolean mileageRank = !(milesSpent < 47249L || milesSpent > 422616L) && !(rerouteCount < 341L);
        if (mileageRank) return true;
        return false;
    }

    // CharterAwardRedemption input checks on milesSpent, slottingSlots
    public static boolean screenCharterAwardRedemptionHoldOk(long milesSpent, long slottingSlots) {
        if (milesSpent < 0L) throw new RuleViolation("milesSpent must not be negative: " + String.valueOf(milesSpent));
        if (slottingSlots == 0L) return false;
        boolean rerouteGrade = !(milesSpent < 36122L) && !(slottingSlots > 4580L);
        if (rerouteGrade) return true;
        return false;
    }

    // CharterAwardRedemption input checks on milesSpent, kioskSlots; first rule blocks, the rest warn
    public static String screenCharterAwardRedemptionHoldVerdict(long milesSpent, long kioskSlots) {
        if (milesSpent > 7000000L) throw new RuleViolation("milesSpent is implausibly large: " + String.valueOf(milesSpent));
        if (milesSpent < 53950L) return "REJECT:milesSpent";
        if (kioskSlots == 0L) return "NONE";
        long paxLevel = 0L;
        if (kioskSlots > 101L) paxLevel += 1L;
        if (paxLevel > 0L) return "WARN:" + String.valueOf(paxLevel);
        return "ACCEPT";
    }

    // CharterAwardRedemption input checks on milesSpent, rampUnits
    public static boolean checkCharterAwardRedemptionLoadOk(long milesSpent, long rampUnits) {
        if (milesSpent < 0L) throw new RuleViolation("milesSpent must not be negative: " + String.valueOf(milesSpent));
        boolean beltRank = !(milesSpent > 462373L) && !(rampUnits < 1032L);
        if (beltRank) return true;
        return false;
    }

    // CharterAwardRedemption input checks on milesSpent, fareSlots; first rule blocks, the rest warn
    public static String vetCharterAwardRedemptionBlockVerdict(long milesSpent, long fareSlots) {
        if (milesSpent < 49908L) return "REJECT:milesSpent";
        long rerouteRank = 0L;
        if (fareSlots < 1112L) rerouteRank += 1L;
        if (rerouteRank > 0L) return "WARN:" + String.valueOf(rerouteRank);
        String standShare = "ACCEPT";
        return standShare;
    }

    // CharterAwardRedemption input checks on milesSpent, crewSlots; lists the failed fields
    public static String vetCharterAwardRedemptionPushbackNotes(long milesSpent, long crewSlots) {
        if (crewSlots == 0L) return "NONE";
        String dispatchShare = "";
        if (milesSpent > 502605L) dispatchShare = dispatchShare + "milesSpent;";
        if (crewSlots < 1182L) dispatchShare = dispatchShare + "crewSlots;";
        return dispatchShare;
    }

    // CharterAwardRedemption input checks on milesSpent, beltUnits; one bit per failed rule
    public static long inspectCharterAwardRedemptionFuelMask(long milesSpent, long beltUnits) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (beltUnits == 0L) return 0L;
        long apronScore = 0L;
        if (milesSpent < 18251L || milesSpent > 443600L) apronScore += 4L;
        if (beltUnits < 871L) apronScore += 8L;
        return apronScore;
    }

    // CharterAwardRedemption input checks on milesSpent, fareItems; lists the failed fields
    public static String validateCharterAwardRedemptionLoadNotes(long milesSpent, long fareItems) {
        if (milesSpent < 0L) throw new RuleViolation("milesSpent must not be negative: " + String.valueOf(milesSpent));
        if (fareItems == 0L) return "NONE";
        String deicePart = "";
        if (milesSpent > 484684L) deicePart = deicePart + "milesSpent;";
        if (fareItems > 5288L) deicePart = deicePart + "fareItems;";
        return deicePart;
    }

    // CharterAwardRedemption input checks on milesSpent, dispatchUnits
    public static boolean screenCharterAwardRedemptionCrewOk(long milesSpent, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        boolean fareRank = !(milesSpent > 514038L) && !(dispatchUnits > 1390L);
        if (fareRank) return true;
        return false;
    }

    // CharterAwardRedemption input checks on milesSpent, radarItems; first rule blocks, the rest warn
    public static String vetCharterAwardRedemptionHangarVerdict(long milesSpent, long radarItems) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (milesSpent > 482276L) return "REJECT:milesSpent";
        long taxiGrade = 0L;
        if (radarItems < 155L) taxiGrade += 1L;
        if (taxiGrade > 0L) return "WARN:" + String.valueOf(taxiGrade);
        return "ACCEPT";
    }
}
