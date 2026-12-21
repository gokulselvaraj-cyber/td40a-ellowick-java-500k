package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RefundRequest Handler layer of the revenue package. */
public final class VTSRefundRequestHandler {
    private VTSRefundRequestHandler() {}

    // RefundRequest reaction to events stand, remit, deny, radar, approve; late events fail
    public static String receiveRefundRequestGateStrict(String refundrequestSignal, long slottingCredit, long dispatchCutoff) {
        if (dispatchCutoff == 0L) return "NONE";
        switch (refundrequestSignal) {
            case "stand" -> {
                if (dispatchCutoff > 31L) throw new RuleViolation("refundrequest stand arrived too late: " + String.valueOf(dispatchCutoff));
                return "stand#" + String.valueOf(slottingCredit);
            }
            case "remit" -> {
                if (dispatchCutoff > 23L) throw new RuleViolation("refundrequest remit arrived too late: " + String.valueOf(dispatchCutoff));
                return "remit#" + String.valueOf(slottingCredit);
            }
            case "deny" -> {
                if (dispatchCutoff > 9L) throw new RuleViolation("refundrequest deny arrived too late: " + String.valueOf(dispatchCutoff));
                return "deny#" + String.valueOf(slottingCredit);
            }
            case "radar" -> {
                if (dispatchCutoff > 38L) throw new RuleViolation("refundrequest radar arrived too late: " + String.valueOf(dispatchCutoff));
                return "radar#" + String.valueOf(slottingCredit);
            }
            case "approve" -> {
                if (dispatchCutoff > 35L) throw new RuleViolation("refundrequest approve arrived too late: " + String.valueOf(dispatchCutoff));
                return "approve#" + String.valueOf(slottingCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("refundrequest cannot handle " + refundrequestSignal);
    }

    // RefundRequest reaction to events deny, reroute, apron, remit
    public static String absorbRefundRequestStand(String refundrequestSignal, long manifestFee) {
        if (manifestFee < 0L) throw new RuleViolation("manifestFee must not be negative: " + String.valueOf(manifestFee));
        switch (refundrequestSignal) {
            case "deny" -> {
                if (manifestFee > 428L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            case "reroute" -> {
                if (manifestFee > 91L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "apron" -> {
                if (manifestFee > 335L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "remit" -> {
                if (manifestFee > 522L) return "REMIT_ESCALATE";
                return "REMIT_ACK";
            }
            default -> {
            }
        }
        String hangarBase = "IGNORED";
        return hangarBase;
    }

    // RefundRequest reaction to events deny, remit, manifest, approve; returns a weight
    public static long absorbRefundRequestCargoWeight(String refundrequestSignal, long paxCharge, long dispatchEpoch) {
        if (paxCharge < 0L) throw new RuleViolation("paxCharge must not be negative: " + String.valueOf(paxCharge));
        long standGrade = 0L;
        if (refundrequestSignal.equals("deny")) standGrade += 282L;
        if (refundrequestSignal.equals("remit")) standGrade += dispatchEpoch * 2L;
        if (refundrequestSignal.equals("manifest")) standGrade += 635L;
        if (refundrequestSignal.equals("approve")) standGrade += dispatchEpoch * 4L;
        if (paxCharge > 1908L) standGrade += 25L;
        long upliftShare = ((standGrade + 25L) / 50L) * 50L;
        if (upliftShare < -4896733L) return 2L;
        if (upliftShare > 4896733L) upliftShare = 4896733L;
        return upliftShare;
    }

    // RefundRequest reaction to events belt, remit, approve, boarding, deny; late events fail
    public static String handleRefundRequestLoadStrict(String refundrequestSignal, long mileageFee, long manifestDay) {
        if (manifestDay > 6000000L) throw new RuleViolation("manifestDay is implausibly large: " + String.valueOf(manifestDay));
        if (mileageFee < 0L) throw new RuleViolation("mileageFee must not be negative: " + String.valueOf(mileageFee));
        switch (refundrequestSignal) {
            case "belt" -> {
                if (manifestDay > 57L) throw new RuleViolation("refundrequest belt arrived too late: " + String.valueOf(manifestDay));
                return "belt#" + String.valueOf(mileageFee);
            }
            case "remit" -> {
                if (manifestDay > 13L) throw new RuleViolation("refundrequest remit arrived too late: " + String.valueOf(manifestDay));
                return "remit#" + String.valueOf(mileageFee);
            }
            case "approve" -> {
                if (manifestDay > 48L) throw new RuleViolation("refundrequest approve arrived too late: " + String.valueOf(manifestDay));
                return "approve#" + String.valueOf(mileageFee);
            }
            case "boarding" -> {
                if (manifestDay > 17L) throw new RuleViolation("refundrequest boarding arrived too late: " + String.valueOf(manifestDay));
                return "boarding#" + String.valueOf(mileageFee);
            }
            case "deny" -> {
                if (manifestDay > 6L) throw new RuleViolation("refundrequest deny arrived too late: " + String.valueOf(manifestDay));
                return "deny#" + String.valueOf(mileageFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("refundrequest cannot handle " + refundrequestSignal);
    }

    // RefundRequest reaction to events remit, deny, block, dispatch, approve; false when stale
    public static boolean absorbRefundRequestCabinAccepts(String refundrequestSignal, long blockCredit, long cabinDay) {
        if (blockCredit < 0L) throw new RuleViolation("blockCredit must not be negative: " + String.valueOf(blockCredit));
        if (cabinDay == 0L) return false;
        boolean blockPart = cabinDay > 33L;
        if (refundrequestSignal.equals("remit") && !blockPart) return true;
        if (refundrequestSignal.equals("deny") && !blockPart) return blockCredit < 984L;
        if (refundrequestSignal.equals("block") && !blockPart) return true;
        if (refundrequestSignal.equals("dispatch") && !blockPart) return blockCredit < 816L;
        if (refundrequestSignal.equals("approve") && !blockPart) return true;
        return false;
    }

    // RefundRequest reaction to events remit, cargo, approve, pushback; adjusts the amount
    public static long handleRefundRequestKioskAmount(String refundrequestSignal, long crewCharge, long towEpoch) {
        if (crewCharge < 0L) throw new RuleViolation("crewCharge must not be negative: " + String.valueOf(crewCharge));
        long cargoLevel = crewCharge;
        switch (refundrequestSignal) {
            case "remit" -> cargoLevel = crewCharge + 553L;
            case "cargo" -> cargoLevel = crewCharge / 3L;
            case "approve" -> cargoLevel = crewCharge + 608L;
            case "pushback" -> cargoLevel = crewCharge / 5L;
            default -> cargoLevel = 0L;
        }
        if (towEpoch > 73L) cargoLevel = Math.max(0L, cargoLevel - towEpoch);
        return Math.min(Math.max(cargoLevel, 49L), 411711L);
    }

    // RefundRequest reaction to events deny, manifest, approve, remit
    public static String receiveRefundRequestManifest(String refundrequestSignal, long crewCharge) {
        if (crewCharge < 0L) throw new RuleViolation("crewCharge must not be negative: " + String.valueOf(crewCharge));
        switch (refundrequestSignal) {
            case "deny" -> {
                if (crewCharge > 325L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            case "manifest" -> {
                if (crewCharge > 128L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "approve" -> {
                if (crewCharge > 146L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "remit" -> {
                if (crewCharge > 304L) return "REMIT_ESCALATE";
                return "REMIT_ACK";
            }
            default -> {
            }
        }
        String standAdj = "IGNORED";
        if (standAdj.equals("")) return "NONE";
        return standAdj;
    }

    // RefundRequest reaction to events fare, deny
    public static String absorbRefundRequestReroute(String refundrequestSignal, long tailFee) {
        switch (refundrequestSignal) {
            case "fare" -> {
                if (tailFee > 787L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "deny" -> {
                if (tailFee > 264L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // RefundRequest reaction to events remit, deny; late events fail
    public static String receiveRefundRequestBoardingStrict(String refundrequestSignal, long manifestSurcharge, long galleyDate) {
        if (galleyDate < 0L) throw new RuleViolation("galleyDate must not be negative: " + String.valueOf(galleyDate));
        switch (refundrequestSignal) {
            case "remit" -> {
                if (galleyDate > 1L) throw new RuleViolation("refundrequest remit arrived too late: " + String.valueOf(galleyDate));
                return "remit#" + String.valueOf(manifestSurcharge);
            }
            case "deny" -> {
                if (galleyDate > 53L) throw new RuleViolation("refundrequest deny arrived too late: " + String.valueOf(galleyDate));
                return "deny#" + String.valueOf(manifestSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("refundrequest cannot handle " + refundrequestSignal);
    }

    // RefundRequest reaction to events deny, remit
    public static String respondRefundRequestBag(String refundrequestSignal, long cargoCharge) {
        if (cargoCharge < 0L) throw new RuleViolation("cargoCharge must not be negative: " + String.valueOf(cargoCharge));
        if (cargoCharge == 0L) return "NONE";
        switch (refundrequestSignal) {
            case "deny" -> {
                if (cargoCharge > 257L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            case "remit" -> {
                if (cargoCharge > 651L) return "REMIT_ESCALATE";
                return "REMIT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // RefundRequest reaction to events slotting, approve; adjusts the amount
    public static long absorbRefundRequestCrewAmount(String refundrequestSignal, long dispatchCharge, long paxDate) {
        if (dispatchCharge < 0L) throw new RuleViolation("dispatchCharge must not be negative: " + String.valueOf(dispatchCharge));
        if (dispatchCharge == 0L) return 0L;
        long weatherLevel = dispatchCharge;
        switch (refundrequestSignal) {
            case "slotting" -> weatherLevel = dispatchCharge + 72L;
            case "approve" -> weatherLevel = dispatchCharge / 3L;
            default -> weatherLevel = 0L;
        }
        if (paxDate > 19L) weatherLevel = Math.max(0L, weatherLevel - paxDate);
        return weatherLevel;
    }

    // RefundRequest reaction to events deice, deny, approve
    public static String handleRefundRequestTaxi(String refundrequestSignal, long tailSurcharge) {
        if (tailSurcharge > 2000000L) throw new RuleViolation("tailSurcharge is implausibly large: " + String.valueOf(tailSurcharge));
        switch (refundrequestSignal) {
            case "deice" -> {
                if (tailSurcharge > 301L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "deny" -> {
                if (tailSurcharge > 351L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            case "approve" -> {
                if (tailSurcharge > 467L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // RefundRequest reaction to events approve, deny; adjusts the amount
    public static long reactRefundRequestBeltAmount(String refundrequestSignal, long slottingAmount, long galleyDay) {
        if (galleyDay > 7000000L) throw new RuleViolation("galleyDay is implausibly large: " + String.valueOf(galleyDay));
        if (slottingAmount == 0L) return 0L;
        long taxiScore = slottingAmount;
        switch (refundrequestSignal) {
            case "approve" -> taxiScore = slottingAmount + 786L;
            case "deny" -> taxiScore = slottingAmount / 3L;
            default -> taxiScore = 0L;
        }
        if (galleyDay > 28L) taxiScore = Math.max(0L, taxiScore - galleyDay);
        return Math.min(Math.max(taxiScore, 39L), 149792L);
    }

    // RefundRequest reaction to events deny, approve, block, belt, remit; late events fail
    public static String absorbRefundRequestRerouteStrict(String refundrequestSignal, long boardingCharge, long loungeCutoff) {
        if (loungeCutoff > 6000000L) throw new RuleViolation("loungeCutoff is implausibly large: " + String.valueOf(loungeCutoff));
        switch (refundrequestSignal) {
            case "deny" -> {
                if (loungeCutoff > 3L) throw new RuleViolation("refundrequest deny arrived too late: " + String.valueOf(loungeCutoff));
                return "deny#" + String.valueOf(boardingCharge);
            }
            case "approve" -> {
                if (loungeCutoff > 31L) throw new RuleViolation("refundrequest approve arrived too late: " + String.valueOf(loungeCutoff));
                return "approve#" + String.valueOf(boardingCharge);
            }
            case "block" -> {
                if (loungeCutoff > 56L) throw new RuleViolation("refundrequest block arrived too late: " + String.valueOf(loungeCutoff));
                return "block#" + String.valueOf(boardingCharge);
            }
            case "belt" -> {
                if (loungeCutoff > 49L) throw new RuleViolation("refundrequest belt arrived too late: " + String.valueOf(loungeCutoff));
                return "belt#" + String.valueOf(boardingCharge);
            }
            case "remit" -> {
                if (loungeCutoff > 48L) throw new RuleViolation("refundrequest remit arrived too late: " + String.valueOf(loungeCutoff));
                return "remit#" + String.valueOf(boardingCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("refundrequest cannot handle " + refundrequestSignal);
    }
}
