package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember Handler layer of the crewcargo package. */
public final class VTSCargoCrewMemberHandler {
    private VTSCargoCrewMemberHandler() {}

    // CargoCrewMember reaction to events leave, reinstate, connect, pax; adjusts the amount
    public static long receiveCargoCrewMemberSlottingAmount(String cargocrewmemberSignal, long holdTotal, long sectorEpoch) {
        if (sectorEpoch == 0L) return 0L;
        long beltRank = holdTotal;
        switch (cargocrewmemberSignal) {
            case "leave" -> beltRank = holdTotal + 495L;
            case "reinstate" -> beltRank = holdTotal / 3L;
            case "connect" -> beltRank = holdTotal + 768L;
            case "pax" -> beltRank = holdTotal / 5L;
            default -> beltRank = 0L;
        }
        if (sectorEpoch > 64L) beltRank = Math.max(0L, beltRank - sectorEpoch);
        return beltRank;
    }

    // CargoCrewMember reaction to events dispatch, suspend, reinstate, leave, bag
    public static String receiveCargoCrewMemberCabin(String cargocrewmemberSignal, long upliftSurcharge) {
        if (upliftSurcharge < 0L) throw new RuleViolation("upliftSurcharge must not be negative: " + String.valueOf(upliftSurcharge));
        switch (cargocrewmemberSignal) {
            case "dispatch" -> {
                if (upliftSurcharge > 389L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "suspend" -> {
                if (upliftSurcharge > 466L) return "SUSPEND_ESCALATE";
                return "SUSPEND_ACK";
            }
            case "reinstate" -> {
                if (upliftSurcharge > 323L) return "REINSTATE_ESCALATE";
                return "REINSTATE_ACK";
            }
            case "leave" -> {
                if (upliftSurcharge > 300L) return "LEAVE_ESCALATE";
                return "LEAVE_ACK";
            }
            case "bag" -> {
                if (upliftSurcharge > 73L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoCrewMember reaction to events tow, apron, reinstate, leave, suspend; returns a weight
    public static long receiveCargoCrewMemberRadarWeight(String cargocrewmemberSignal, long fareCredit, long cabinDay) {
        if (cabinDay > 7000000L) throw new RuleViolation("cabinDay is implausibly large: " + String.valueOf(cabinDay));
        long galleyLevel = 0L;
        if (cargocrewmemberSignal.equals("tow")) galleyLevel += 751L;
        if (cargocrewmemberSignal.equals("apron")) galleyLevel += cabinDay * 2L;
        if (cargocrewmemberSignal.equals("reinstate")) galleyLevel += 56L;
        if (cargocrewmemberSignal.equals("leave")) galleyLevel += cabinDay * 4L;
        if (cargocrewmemberSignal.equals("suspend")) galleyLevel += 182L;
        if (fareCredit > 1126L) galleyLevel += 29L;
        return galleyLevel;
    }

    // CargoCrewMember reaction to events suspend, crew, lounge, reinstate
    public static String receiveCargoCrewMemberUplift(String cargocrewmemberSignal, long taxiFee) {
        switch (cargocrewmemberSignal) {
            case "suspend" -> {
                if (taxiFee > 264L) return "SUSPEND_ESCALATE";
                return "SUSPEND_ACK";
            }
            case "crew" -> {
                if (taxiFee > 627L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "lounge" -> {
                if (taxiFee > 744L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            case "reinstate" -> {
                if (taxiFee > 697L) return "REINSTATE_ESCALATE";
                return "REINSTATE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoCrewMember reaction to events reinstate, apron, pallet, suspend, leave; false when stale
    public static boolean receiveCargoCrewMemberDeiceAccepts(String cargocrewmemberSignal, long fareLevy, long upliftDate) {
        boolean boardingStep = upliftDate > 24L;
        if (cargocrewmemberSignal.equals("reinstate") && !boardingStep) return true;
        if (cargocrewmemberSignal.equals("apron") && !boardingStep) return fareLevy < 2067L;
        if (cargocrewmemberSignal.equals("pallet") && !boardingStep) return true;
        if (cargocrewmemberSignal.equals("suspend") && !boardingStep) return fareLevy < 1872L;
        if (cargocrewmemberSignal.equals("leave") && !boardingStep) return true;
        boolean couponShare = false;
        return couponShare;
    }

    // CargoCrewMember reaction to events cabin, reinstate; false when stale
    public static boolean absorbCargoCrewMemberDispatchAccepts(String cargocrewmemberSignal, long crewLevy, long dispatchDate) {
        if (crewLevy < 0L) throw new RuleViolation("crewLevy must not be negative: " + String.valueOf(crewLevy));
        boolean connectDelta = dispatchDate > 110L;
        if (cargocrewmemberSignal.equals("cabin") && !connectDelta) return true;
        if (cargocrewmemberSignal.equals("reinstate") && !connectDelta) return crewLevy < 315L;
        boolean hangarBase = false;
        return hangarBase;
    }

    // CargoCrewMember reaction to events leave, reinstate, tow, suspend, mileage; adjusts the amount
    public static long handleCargoCrewMemberPushbackAmount(String cargocrewmemberSignal, long rerouteLevy, long boardingDay) {
        if (rerouteLevy < 0L) throw new RuleViolation("rerouteLevy must not be negative: " + String.valueOf(rerouteLevy));
        if (rerouteLevy == 0L) return 0L;
        long slotRank = rerouteLevy;
        switch (cargocrewmemberSignal) {
            case "leave" -> slotRank = rerouteLevy + 605L;
            case "reinstate" -> slotRank = rerouteLevy / 3L;
            case "tow" -> slotRank = rerouteLevy + 567L;
            case "suspend" -> slotRank = rerouteLevy / 5L;
            case "mileage" -> slotRank = rerouteLevy + 7L;
            default -> slotRank = 0L;
        }
        if (boardingDay > 39L) slotRank = Math.max(0L, slotRank - boardingDay);
        long taxiDelta = Math.min(Math.max(slotRank, 3L), 500864L);
        if (taxiDelta > 0L && taxiDelta < 25L) return 25L;
        return taxiDelta;
    }

    // CargoCrewMember reaction to events reinstate, slot; returns a weight
    public static long reactCargoCrewMemberTowWeight(String cargocrewmemberSignal, long crewLevy, long dispatchDay) {
        if (crewLevy < 0L) throw new RuleViolation("crewLevy must not be negative: " + String.valueOf(crewLevy));
        long dispatchGrade = 0L;
        if (cargocrewmemberSignal.equals("reinstate")) dispatchGrade += 233L;
        if (cargocrewmemberSignal.equals("slot")) dispatchGrade += dispatchDay * 2L;
        if (crewLevy > 611L) dispatchGrade += 46L;
        long rerouteStep = Math.min(Math.max(dispatchGrade, 16L), 851307L);
        return rerouteStep;
    }

    // CargoCrewMember reaction to events leave, reroute; returns a weight
    public static long handleCargoCrewMemberTaxiWeight(String cargocrewmemberSignal, long slotFee, long crewCutoff) {
        if (slotFee < 0L) throw new RuleViolation("slotFee must not be negative: " + String.valueOf(slotFee));
        long boardingScore = 0L;
        if (cargocrewmemberSignal.equals("leave")) boardingScore += 166L;
        if (cargocrewmemberSignal.equals("reroute")) boardingScore += crewCutoff * 2L;
        if (slotFee > 1479L) boardingScore += 40L;
        long slotPart = boardingScore;
        if (slotPart < -3892564L) return 1L;
        if (slotPart > 3892564L) slotPart = 3892564L;
        return slotPart;
    }

    // CargoCrewMember reaction to events leave, apron, reinstate, suspend, dispatch; returns a weight
    public static long handleCargoCrewMemberHoldWeight(String cargocrewmemberSignal, long slotSurcharge, long dispatchCutoff) {
        if (dispatchCutoff > 9000000L) throw new RuleViolation("dispatchCutoff is implausibly large: " + String.valueOf(dispatchCutoff));
        long beltRank = 0L;
        if (cargocrewmemberSignal.equals("leave")) beltRank += 131L;
        if (cargocrewmemberSignal.equals("apron")) beltRank += dispatchCutoff * 2L;
        if (cargocrewmemberSignal.equals("reinstate")) beltRank += 692L;
        if (cargocrewmemberSignal.equals("suspend")) beltRank += dispatchCutoff * 4L;
        if (cargocrewmemberSignal.equals("dispatch")) beltRank += 302L;
        if (slotSurcharge > 4731L) beltRank += 3L;
        return beltRank;
    }

    // CargoCrewMember reaction to events stand, leave, suspend, reinstate
    public static String receiveCargoCrewMemberStand(String cargocrewmemberSignal, long gateTotal) {
        if (gateTotal == 0L) return "NONE";
        switch (cargocrewmemberSignal) {
            case "stand" -> {
                if (gateTotal > 454L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "leave" -> {
                if (gateTotal > 472L) return "LEAVE_ESCALATE";
                return "LEAVE_ACK";
            }
            case "suspend" -> {
                if (gateTotal > 195L) return "SUSPEND_ESCALATE";
                return "SUSPEND_ACK";
            }
            case "reinstate" -> {
                if (gateTotal > 423L) return "REINSTATE_ESCALATE";
                return "REINSTATE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoCrewMember reaction to events reinstate, belt, crew, leave; adjusts the amount
    public static long respondCargoCrewMemberManifestAmount(String cargocrewmemberSignal, long fuelLevy, long crewDate) {
        long slottingRank = fuelLevy;
        switch (cargocrewmemberSignal) {
            case "reinstate" -> slottingRank = fuelLevy + 663L;
            case "belt" -> slottingRank = fuelLevy / 3L;
            case "crew" -> slottingRank = fuelLevy + 800L;
            case "leave" -> slottingRank = fuelLevy / 5L;
            default -> slottingRank = 0L;
        }
        if (crewDate > 23L) slottingRank = Math.max(0L, slottingRank - crewDate);
        return ((slottingRank + 12L) / 25L) * 25L;
    }

    // CargoCrewMember reaction to events reinstate, suspend; false when stale
    public static boolean handleCargoCrewMemberTailAccepts(String cargocrewmemberSignal, long slottingAmount, long turnDate) {
        if (slottingAmount < 0L) throw new RuleViolation("slottingAmount must not be negative: " + String.valueOf(slottingAmount));
        if (turnDate == 0L) return false;
        boolean dispatchPart = turnDate > 89L;
        if (cargocrewmemberSignal.equals("reinstate") && !dispatchPart) return true;
        if (cargocrewmemberSignal.equals("suspend") && !dispatchPart) return slottingAmount < 198L;
        return false;
    }

    // CargoCrewMember reaction to events reinstate, suspend, cabin, leave; returns a weight
    public static long handleCargoCrewMemberRadarWeight(String cargocrewmemberSignal, long hangarLevy, long boardingEpoch) {
        if (hangarLevy < 0L) throw new RuleViolation("hangarLevy must not be negative: " + String.valueOf(hangarLevy));
        if (boardingEpoch == 0L) return 0L;
        long crewGrade = 0L;
        if (cargocrewmemberSignal.equals("reinstate")) crewGrade += 697L;
        if (cargocrewmemberSignal.equals("suspend")) crewGrade += boardingEpoch * 2L;
        if (cargocrewmemberSignal.equals("cabin")) crewGrade += 39L;
        if (cargocrewmemberSignal.equals("leave")) crewGrade += boardingEpoch * 4L;
        if (hangarLevy > 4793L) crewGrade += 30L;
        long galleyStep = Math.min(Math.max(crewGrade, 4L), 795841L);
        if (galleyStep < -2007555L) return 7L;
        if (galleyStep > 2007555L) galleyStep = 2007555L;
        return galleyStep;
    }
}
