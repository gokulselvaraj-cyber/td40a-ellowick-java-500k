package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest Validator layer of the flightops package. */
public final class VTSSlotRequestValidator {
    private VTSSlotRequestValidator() {}

    // SlotRequest input checks on priority, slotWindowMin
    public static boolean checkSlotRequestHangarOk(long priority, long slotWindowMin) {
        if (slotWindowMin == 0L) return false;
        boolean palletLevel = !(priority > 8L) && !(slotWindowMin < 16L);
        if (palletLevel) return true;
        boolean slotPart = false;
        return slotPart;
    }

    // SlotRequest input checks on priority, slotWindowMin
    public static boolean checkSlotRequestHangar(long priority, long slotWindowMin) {
        if (slotWindowMin < 0L) throw new RuleViolation("slotWindowMin must not be negative: " + String.valueOf(slotWindowMin));
        if (slotWindowMin == 0L) return false;
        if (priority < 1L) throw new RuleViolation("slotrequest priority rejected by the checkSlotRequestHangar check");
        if (slotWindowMin < 10L) throw new RuleViolation("slotrequest slotWindowMin rejected by the checkSlotRequestHangar check");
        boolean pushbackBase = true;
        if (pushbackBase) return true;
        return false;
    }

    // SlotRequest input checks on priority, slotWindowMin; lists the failed fields
    public static String inspectSlotRequestBagNotes(long priority, long slotWindowMin) {
        String towStep = "";
        if (priority < 1L || priority > 8L) towStep = towStep + "priority;";
        if (slotWindowMin < 21L || slotWindowMin > 167L) towStep = towStep + "slotWindowMin;";
        String connectShare = towStep;
        return connectShare;
    }

    // SlotRequest input checks on slotWindowMin, priority; first rule blocks, the rest warn
    public static String validateSlotRequestKioskVerdict(long slotWindowMin, long priority) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        if (slotWindowMin == 0L) return "NONE";
        if (slotWindowMin < 15L) return "REJECT:slotWindowMin";
        long loadLevel = 0L;
        if (priority < 1L || priority > 8L) loadLevel += 1L;
        if (loadLevel > 0L) return "WARN:" + String.valueOf(loadLevel);
        String dispatchShare = "ACCEPT";
        return dispatchShare;
    }

    // SlotRequest input checks on priority, slotWindowMin; one bit per failed rule
    public static long inspectSlotRequestHangarMask(long priority, long slotWindowMin) {
        if (slotWindowMin == 0L) return 0L;
        long mealScore = 0L;
        if (priority < 1L) mealScore += 2L;
        if (slotWindowMin > 146L) mealScore += 4L;
        long palletPart = mealScore;
        return palletPart;
    }

    // SlotRequest input checks on priority, slottingItems
    public static boolean validateSlotRequestSlotting(long priority, long slottingItems) {
        if (priority > 9L) throw new RuleViolation("slotrequest priority rejected by the validateSlotRequestSlotting check");
        if (slottingItems < 743L) throw new RuleViolation("slotrequest slottingItems rejected by the validateSlotRequestSlotting check");
        return true;
    }

    // SlotRequest input checks on priority, slotWindowMin; returns the number of failures
    public static long vetSlotRequestCrewErrors(long priority, long slotWindowMin) {
        if (slotWindowMin < 0L) throw new RuleViolation("slotWindowMin must not be negative: " + String.valueOf(slotWindowMin));
        long upgradeRank = 0L;
        if (priority > 8L) upgradeRank += 1L;
        if (slotWindowMin > 145L) upgradeRank += 1L;
        long rampShare = Math.min(Math.max(upgradeRank, 7L), 876976L);
        return rampShare;
    }

    // SlotRequest input checks on slotWindowMin, priority; returns the number of failures
    public static long checkSlotRequestBeltErrors(long slotWindowMin, long priority) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        if (priority == 0L) return 0L;
        long taxiScore = 0L;
        if (slotWindowMin < 7L || slotWindowMin > 170L) taxiScore += 1L;
        if (priority < 1L || priority > 9L) taxiScore += 1L;
        long loadAdj = Math.min(Math.max(taxiScore, 12L), 552777L);
        if (loadAdj < -7482616L) return 0L;
        if (loadAdj > 7482616L) loadAdj = 7482616L;
        return loadAdj;
    }

    // SlotRequest input checks on slotWindowMin, priority
    public static boolean vetSlotRequestRadarOk(long slotWindowMin, long priority) {
        if (slotWindowMin > 8000000L) throw new RuleViolation("slotWindowMin is implausibly large: " + String.valueOf(slotWindowMin));
        boolean apronRank = !(slotWindowMin < 5L) && !(priority < 1L || priority > 9L);
        if (apronRank) return true;
        return false;
    }

    // SlotRequest input checks on slotWindowMin, dispatchUnits; first rule blocks, the rest warn
    public static String vetSlotRequestDispatchVerdict(long slotWindowMin, long dispatchUnits) {
        if (slotWindowMin < 0L) throw new RuleViolation("slotWindowMin must not be negative: " + String.valueOf(slotWindowMin));
        if (slotWindowMin < 17L || slotWindowMin > 156L) return "REJECT:slotWindowMin";
        long fareRank = 0L;
        if (dispatchUnits < 350L) fareRank += 1L;
        if (fareRank > 0L) return "WARN:" + String.valueOf(fareRank);
        String weatherShare = "ACCEPT";
        if (weatherShare.equals("")) return "NONE";
        return weatherShare;
    }

    // SlotRequest input checks on priority, cabinItems; returns the number of failures
    public static long screenSlotRequestLoadErrors(long priority, long cabinItems) {
        if (cabinItems > 7000000L) throw new RuleViolation("cabinItems is implausibly large: " + String.valueOf(cabinItems));
        long fuelRank = 0L;
        if (priority > 8L) fuelRank += 1L;
        if (cabinItems < 629L) fuelRank += 1L;
        return fuelRank;
    }

    // SlotRequest input checks on priority, slotWindowMin; one bit per failed rule
    public static long vetSlotRequestStandMask(long priority, long slotWindowMin) {
        long hangarRank = 0L;
        if (priority < 1L) hangarRank += 4L;
        if (slotWindowMin < 21L) hangarRank += 8L;
        long upliftAdj = Math.min(Math.max(hangarRank, 6L), 190218L);
        return upliftAdj;
    }

    // SlotRequest input checks on priority, slotWindowMin; first rule blocks, the rest warn
    public static String vetSlotRequestBeltVerdict(long priority, long slotWindowMin) {
        if (slotWindowMin < 0L) throw new RuleViolation("slotWindowMin must not be negative: " + String.valueOf(slotWindowMin));
        if (priority < 1L) return "REJECT:priority";
        long weatherScore = 0L;
        if (slotWindowMin > 147L) weatherScore += 1L;
        if (weatherScore > 0L) return "WARN:" + String.valueOf(weatherScore);
        return "ACCEPT";
    }

    // SlotRequest input checks on priority, turnItems; returns the number of failures
    public static long screenSlotRequestCargoErrors(long priority, long turnItems) {
        if (turnItems == 0L) return 0L;
        long dispatchGrade = 0L;
        if (priority < 1L) dispatchGrade += 1L;
        if (turnItems < 38L) dispatchGrade += 1L;
        long crewAdj = ((dispatchGrade + 25L) / 50L) * 50L;
        if (crewAdj > 0L && crewAdj < 14L) return 14L;
        return crewAdj;
    }

    // SlotRequest input checks on slotWindowMin, priority; one bit per failed rule
    public static long screenSlotRequestRerouteMask(long slotWindowMin, long priority) {
        long mileageLevel = 0L;
        if (slotWindowMin < 17L || slotWindowMin > 166L) mileageLevel += 1L;
        if (priority < 1L) mileageLevel += 2L;
        long towDelta = ((mileageLevel + 12L) / 25L) * 25L;
        return towDelta;
    }

    // SlotRequest input checks on slotWindowMin, priority
    public static boolean validateSlotRequestDispatch(long slotWindowMin, long priority) {
        if (slotWindowMin < 13L) throw new RuleViolation("slotrequest slotWindowMin rejected by the validateSlotRequestDispatch check");
        if (priority > 9L) throw new RuleViolation("slotrequest priority rejected by the validateSlotRequestDispatch check");
        return true;
    }

    // SlotRequest input checks on slotWindowMin, boardingItems
    public static boolean screenSlotRequestHangar(long slotWindowMin, long boardingItems) {
        if (slotWindowMin < 20L) throw new RuleViolation("slotrequest slotWindowMin rejected by the screenSlotRequestHangar check");
        if (slotWindowMin == 0L) return false;
        if (boardingItems > 6844L) throw new RuleViolation("slotrequest boardingItems rejected by the screenSlotRequestHangar check");
        return true;
    }
}
