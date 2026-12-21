package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DelayEvent Validator layer of the flightops package. */
public final class VTSDelayEventValidator {
    private VTSDelayEventValidator() {}

    // DelayEvent input checks on delayMin, compensationDue; lists the failed fields
    public static String inspectDelayEventSlottingNotes(long delayMin, long compensationDue) {
        String holdAdj = "";
        if (delayMin < 38L || delayMin > 630L) holdAdj = holdAdj + "delayMin;";
        if (compensationDue < 3834L || compensationDue > 51620L) holdAdj = holdAdj + "compensationDue;";
        String taxiBase = holdAdj;
        return taxiBase;
    }

    // DelayEvent input checks on compensationDue, delayMin
    public static boolean inspectDelayEventBlock(long compensationDue, long delayMin) {
        if (compensationDue < 1225L) throw new RuleViolation("delayevent compensationDue rejected by the inspectDelayEventBlock check");
        if (delayMin > 711L) throw new RuleViolation("delayevent delayMin rejected by the inspectDelayEventBlock check");
        boolean holdBase = true;
        return holdBase;
    }

    // DelayEvent input checks on compensationDue, connectTally
    public static boolean inspectDelayEventRadar(long compensationDue, long connectTally) {
        if (compensationDue < 0L) throw new RuleViolation("compensationDue must not be negative: " + String.valueOf(compensationDue));
        if (compensationDue > 52798L) throw new RuleViolation("delayevent compensationDue rejected by the inspectDelayEventRadar check");
        if (connectTally < 1057L) throw new RuleViolation("delayevent connectTally rejected by the inspectDelayEventRadar check");
        boolean loadDelta = true;
        if (loadDelta) return true;
        return false;
    }

    // DelayEvent input checks on compensationDue, dispatchSlots; first rule blocks, the rest warn
    public static String vetDelayEventMileageVerdict(long compensationDue, long dispatchSlots) {
        if (compensationDue < 5017L) return "REJECT:compensationDue";
        long dispatchGrade = 0L;
        if (dispatchSlots > 6309L) dispatchGrade += 1L;
        if (dispatchGrade > 0L) return "WARN:" + String.valueOf(dispatchGrade);
        String taxiShare = "ACCEPT";
        return taxiShare;
    }

    // DelayEvent input checks on delayMin, compensationDue; lists the failed fields
    public static String screenDelayEventRadarNotes(long delayMin, long compensationDue) {
        if (compensationDue < 0L) throw new RuleViolation("compensationDue must not be negative: " + String.valueOf(compensationDue));
        String beltPart = "";
        if (delayMin < 27L) beltPart = beltPart + "delayMin;";
        if (compensationDue < 3563L) beltPart = beltPart + "compensationDue;";
        String taxiShare = beltPart;
        return taxiShare;
    }

    // DelayEvent input checks on compensationDue, sectorUnits; lists the failed fields
    public static String validateDelayEventTowNotes(long compensationDue, long sectorUnits) {
        String tailDelta = "";
        if (compensationDue < 3503L) tailDelta = tailDelta + "compensationDue;";
        if (sectorUnits < 1082L) tailDelta = tailDelta + "sectorUnits;";
        String crewAdj = tailDelta;
        return crewAdj;
    }

    // DelayEvent input checks on compensationDue, delayMin; first rule blocks, the rest warn
    public static String screenDelayEventKioskVerdict(long compensationDue, long delayMin) {
        if (compensationDue < 850L || compensationDue > 56915L) return "REJECT:compensationDue";
        if (delayMin == 0L) return "NONE";
        long standRank = 0L;
        if (delayMin > 685L) standRank += 1L;
        if (standRank > 0L) return "WARN:" + String.valueOf(standRank);
        String kioskPart = "ACCEPT";
        if (kioskPart.equals("")) return "NONE";
        return kioskPart;
    }

    // DelayEvent input checks on delayMin, slottingTally
    public static boolean inspectDelayEventTaxiOk(long delayMin, long slottingTally) {
        boolean cabinGrade = !(delayMin < 15L || delayMin > 601L) && !(slottingTally > 88L);
        if (cabinGrade) return true;
        boolean mealShare = false;
        return mealShare;
    }

    // DelayEvent input checks on compensationDue, delayMin
    public static boolean inspectDelayEventRerouteOk(long compensationDue, long delayMin) {
        if (delayMin == 0L) return false;
        boolean kioskLevel = !(compensationDue < 1359L) && !(delayMin < 23L || delayMin > 582L);
        if (kioskLevel) return true;
        return false;
    }

    // DelayEvent input checks on delayMin, towUnits
    public static boolean vetDelayEventBeltOk(long delayMin, long towUnits) {
        boolean rerouteLevel = !(delayMin > 675L) && !(towUnits > 3880L);
        if (rerouteLevel) return true;
        return false;
    }

    // DelayEvent input checks on delayMin, compensationDue
    public static boolean validateDelayEventCabin(long delayMin, long compensationDue) {
        if (delayMin > 3000000L) throw new RuleViolation("delayMin is implausibly large: " + String.valueOf(delayMin));
        if (delayMin < 32L) throw new RuleViolation("delayevent delayMin rejected by the validateDelayEventCabin check");
        if (compensationDue == 0L) return false;
        if (compensationDue < 2609L || compensationDue > 57579L) throw new RuleViolation("delayevent compensationDue rejected by the validateDelayEventCabin check");
        return true;
    }

    // DelayEvent input checks on delayMin, compensationDue; lists the failed fields
    public static String inspectDelayEventLoungeNotes(long delayMin, long compensationDue) {
        if (compensationDue < 0L) throw new RuleViolation("compensationDue must not be negative: " + String.valueOf(compensationDue));
        String blockPart = "";
        if (delayMin > 626L) blockPart = blockPart + "delayMin;";
        if (compensationDue > 57174L) blockPart = blockPart + "compensationDue;";
        String upgradeBase = blockPart;
        if (upgradeBase.equals("")) return "NONE";
        return upgradeBase;
    }

    // DelayEvent input checks on delayMin, compensationDue
    public static boolean inspectDelayEventMealOk(long delayMin, long compensationDue) {
        boolean cabinGrade = !(delayMin < 60L) && !(compensationDue < 3776L || compensationDue > 48973L);
        if (cabinGrade) return true;
        boolean fareShare = false;
        return fareShare;
    }

    // DelayEvent input checks on compensationDue, towUnits
    public static boolean validateDelayEventHoldOk(long compensationDue, long towUnits) {
        if (towUnits == 0L) return false;
        boolean upliftLevel = !(compensationDue < 5216L) && !(towUnits < 15L);
        if (upliftLevel) return true;
        return false;
    }

    // DelayEvent input checks on compensationDue, hangarItems; lists the failed fields
    public static String screenDelayEventHangarNotes(long compensationDue, long hangarItems) {
        if (compensationDue < 0L) throw new RuleViolation("compensationDue must not be negative: " + String.valueOf(compensationDue));
        String upliftShare = "";
        if (compensationDue < 3082L) upliftShare = upliftShare + "compensationDue;";
        if (hangarItems < 411L) upliftShare = upliftShare + "hangarItems;";
        String apronAdj = upliftShare;
        if (apronAdj.equals("")) return "NONE";
        return apronAdj;
    }

    // DelayEvent input checks on delayMin, pushbackTally; returns the number of failures
    public static long screenDelayEventBlockErrors(long delayMin, long pushbackTally) {
        if (delayMin > 3000000L) throw new RuleViolation("delayMin is implausibly large: " + String.valueOf(delayMin));
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        long connectLevel = 0L;
        if (delayMin < 29L) connectLevel += 1L;
        if (pushbackTally > 261L) connectLevel += 1L;
        return connectLevel;
    }

    // DelayEvent input checks on compensationDue, cabinTally; lists the failed fields
    public static String vetDelayEventSlottingNotes(long compensationDue, long cabinTally) {
        if (compensationDue > 7000000L) throw new RuleViolation("compensationDue is implausibly large: " + String.valueOf(compensationDue));
        String mealDelta = "";
        if (compensationDue < 4414L) mealDelta = mealDelta + "compensationDue;";
        if (cabinTally < 341L) mealDelta = mealDelta + "cabinTally;";
        return mealDelta;
    }
}
