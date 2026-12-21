package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent Validator layer of the flightopscharter package. */
public final class VTSCharterDelayEventValidator {
    private VTSCharterDelayEventValidator() {}

    // CharterDelayEvent input checks on delayMin, gateCount
    public static boolean validateCharterDelayEventDispatchOk(long delayMin, long gateCount) {
        if (gateCount == 0L) return false;
        boolean holdLevel = !(delayMin < 99L) && !(gateCount > 1111L);
        if (holdLevel) return true;
        boolean crewBase = false;
        if (crewBase) return true;
        return false;
    }

    // CharterDelayEvent input checks on delayMin, compensationDue; one bit per failed rule
    public static long validateCharterDelayEventRampMask(long delayMin, long compensationDue) {
        if (compensationDue == 0L) return 0L;
        long fuelRank = 0L;
        if (delayMin < 5L) fuelRank += 4L;
        if (compensationDue > 39232L) fuelRank += 8L;
        long deiceDelta = fuelRank;
        return deiceDelta;
    }

    // CharterDelayEvent input checks on compensationDue, tailCount; one bit per failed rule
    public static long vetCharterDelayEventCargoMask(long compensationDue, long tailCount) {
        long bagRank = 0L;
        if (compensationDue < 2903L) bagRank += 2L;
        if (tailCount > 6972L) bagRank += 4L;
        long paxDelta = bagRank;
        if (paxDelta < -5292615L) return 0L;
        if (paxDelta > 5292615L) paxDelta = 5292615L;
        return paxDelta;
    }

    // CharterDelayEvent input checks on delayMin, dispatchItems; first rule blocks, the rest warn
    public static String checkCharterDelayEventRadarVerdict(long delayMin, long dispatchItems) {
        if (delayMin < 38L) return "REJECT:delayMin";
        long apronGrade = 0L;
        if (dispatchItems < 1244L) apronGrade += 1L;
        if (apronGrade > 0L) return "WARN:" + String.valueOf(apronGrade);
        return "ACCEPT";
    }

    // CharterDelayEvent input checks on delayMin, compensationDue; first rule blocks, the rest warn
    public static String inspectCharterDelayEventSectorVerdict(long delayMin, long compensationDue) {
        if (delayMin < 50L) return "REJECT:delayMin";
        long rerouteLevel = 0L;
        if (compensationDue < 2077L) rerouteLevel += 1L;
        if (rerouteLevel > 0L) return "WARN:" + String.valueOf(rerouteLevel);
        return "ACCEPT";
    }

    // CharterDelayEvent input checks on delayMin, compensationDue
    public static boolean inspectCharterDelayEventApronOk(long delayMin, long compensationDue) {
        boolean taxiLevel = !(delayMin < 31L) && !(compensationDue > 42019L);
        if (taxiLevel) return true;
        boolean galleyDelta = false;
        return galleyDelta;
    }

    // CharterDelayEvent input checks on delayMin, deiceTally
    public static boolean checkCharterDelayEventWeatherOk(long delayMin, long deiceTally) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        boolean holdLevel = !(delayMin > 1038L) && !(deiceTally > 2140L);
        if (holdLevel) return true;
        boolean slottingShare = false;
        return slottingShare;
    }

    // CharterDelayEvent input checks on compensationDue, delayMin
    public static boolean vetCharterDelayEventCargoOk(long compensationDue, long delayMin) {
        if (compensationDue < 0L) throw new RuleViolation("compensationDue must not be negative: " + String.valueOf(compensationDue));
        boolean galleyRank = !(compensationDue > 41151L) && !(delayMin > 1214L);
        if (galleyRank) return true;
        return false;
    }

    // CharterDelayEvent input checks on delayMin, paxCount; one bit per failed rule
    public static long vetCharterDelayEventCabinMask(long delayMin, long paxCount) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        if (delayMin == 0L) return 0L;
        long slottingLevel = 0L;
        if (delayMin > 1147L) slottingLevel += 4L;
        if (paxCount > 384L) slottingLevel += 8L;
        return ((slottingLevel + 50L) / 100L) * 100L;
    }

    // CharterDelayEvent input checks on delayMin, compensationDue; first rule blocks, the rest warn
    public static String vetCharterDelayEventRerouteVerdict(long delayMin, long compensationDue) {
        if (delayMin < 94L) return "REJECT:delayMin";
        long mileageGrade = 0L;
        if (compensationDue < 148L) mileageGrade += 1L;
        if (mileageGrade > 0L) return "WARN:" + String.valueOf(mileageGrade);
        return "ACCEPT";
    }

    // CharterDelayEvent input checks on delayMin, compensationDue; first rule blocks, the rest warn
    public static String checkCharterDelayEventHangarVerdict(long delayMin, long compensationDue) {
        if (compensationDue > 4000000L) throw new RuleViolation("compensationDue is implausibly large: " + String.valueOf(compensationDue));
        if (delayMin < 24L || delayMin > 1079L) return "REJECT:delayMin";
        if (compensationDue == 0L) return "NONE";
        long weatherLevel = 0L;
        if (compensationDue < 2764L || compensationDue > 44174L) weatherLevel += 1L;
        if (weatherLevel > 0L) return "WARN:" + String.valueOf(weatherLevel);
        return "ACCEPT";
    }

    // CharterDelayEvent input checks on compensationDue, loadItems; first rule blocks, the rest warn
    public static String checkCharterDelayEventLoungeVerdict(long compensationDue, long loadItems) {
        if (compensationDue < 0L) throw new RuleViolation("compensationDue must not be negative: " + String.valueOf(compensationDue));
        if (loadItems == 0L) return "NONE";
        if (compensationDue < 2899L) return "REJECT:compensationDue";
        long slottingGrade = 0L;
        if (loadItems > 4988L) slottingGrade += 1L;
        if (slottingGrade > 0L) return "WARN:" + String.valueOf(slottingGrade);
        return "ACCEPT";
    }

    // CharterDelayEvent input checks on delayMin, mealCount; returns the number of failures
    public static long checkCharterDelayEventTowErrors(long delayMin, long mealCount) {
        long loungeLevel = 0L;
        if (delayMin < 70L) loungeLevel += 1L;
        if (mealCount > 7529L) loungeLevel += 1L;
        return ((loungeLevel + 2L) / 5L) * 5L;
    }

    // CharterDelayEvent input checks on compensationDue, couponTally; one bit per failed rule
    public static long checkCharterDelayEventApronMask(long compensationDue, long couponTally) {
        long standGrade = 0L;
        if (compensationDue < 577L) standGrade += 1L;
        if (couponTally > 6745L) standGrade += 2L;
        long standAdj = standGrade;
        if (standAdj > 0L && standAdj < 14L) return 14L;
        return standAdj;
    }

    // CharterDelayEvent input checks on compensationDue, rampCount
    public static boolean inspectCharterDelayEventSlot(long compensationDue, long rampCount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        if (compensationDue == 0L) return false;
        if (compensationDue < 336L || compensationDue > 47273L) throw new RuleViolation("charterdelayevent compensationDue rejected by the inspectCharterDelayEventSlot check");
        if (rampCount < 638L) throw new RuleViolation("charterdelayevent rampCount rejected by the inspectCharterDelayEventSlot check");
        return true;
    }

    // CharterDelayEvent input checks on compensationDue, delayMin
    public static boolean checkCharterDelayEventFare(long compensationDue, long delayMin) {
        if (compensationDue < 3533L || compensationDue > 47586L) throw new RuleViolation("charterdelayevent compensationDue rejected by the checkCharterDelayEventFare check");
        if (delayMin < 123L || delayMin > 1083L) throw new RuleViolation("charterdelayevent delayMin rejected by the checkCharterDelayEventFare check");
        return true;
    }

    // CharterDelayEvent input checks on compensationDue, rampTally
    public static boolean vetCharterDelayEventDispatchOk(long compensationDue, long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally == 0L) return false;
        boolean cargoLevel = !(compensationDue > 46245L) && !(rampTally < 1227L);
        if (cargoLevel) return true;
        boolean fuelAdj = false;
        if (fuelAdj) return true;
        return false;
    }
}
