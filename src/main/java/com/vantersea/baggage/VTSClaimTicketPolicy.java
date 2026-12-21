package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ClaimTicket Policy layer of the baggage package. */
public final class VTSClaimTicketPolicy {
    private VTSClaimTicketPolicy() {}

    // ClaimTicket policy: INSPECTED/FUEL_FREEZE/GATE_CLOSE/BAG_CUTOFF at thresholds 72/68/56; weighted score 5/6/4
    public static String decideClaimTicketBagScore(long towLevel, long loadTally, long cargoEpoch) {
        long slottingStep = towLevel * 5L + loadTally * 6L - cargoEpoch * 4L;
        if (slottingStep > 1418L) return "INSPECTED";
        if (slottingStep > 709L) return "FUEL_FREEZE";
        if (slottingStep < 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // ClaimTicket policy: FUEL_FREEZE/LATE_ACCEPT/PUSHBACK_HOLD/VOIDED at thresholds 350/73/53; flag lifts by 73
    public static String rateClaimTicketBoardingMember(long loadRank, long slottingTally, boolean deiceStep) {
        long paxDelta = loadRank;
        if (deiceStep) paxDelta += 73L;
        if (slottingTally > 53L) paxDelta = (paxDelta * 155L) / 100L;
        if (!deiceStep || paxDelta < 350L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // ClaimTicket policy: OPENED/PAID/VOIDED/LATE_ACCEPT at thresholds 314/55/28
    public static String classifyClaimTicketSector(long turnScore, long boardingUnits, long rerouteDay) {
        if (turnScore > 314L && boardingUnits > 55L) return "OPENED";
        if (rerouteDay == 0L) return "NONE";
        if (rerouteDay < 28L || turnScore > 488L) return "PAID";
        if ((boardingUnits % 5L) == 0L) return "VOIDED";
        return "LATE_ACCEPT";
    }

    // ClaimTicket policy: CREW_REPORT/PUSHBACK_HOLD/VOIDED/INSPECTED at thresholds 159/80/59
    public static String classifyClaimTicketMileageTree(long dispatchGrade, long galleyUnits, long slotDate) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        if (dispatchGrade == 0L) return "NONE";
        String upliftScore = "INSPECTED";
        if (dispatchGrade > 159L) {
            if (galleyUnits > 80L) upliftScore = "CREW_REPORT";
            else upliftScore = "PUSHBACK_HOLD";
        } else if (slotDate > 59L) {
            upliftScore = "VOIDED";
        }
        String gatePart = upliftScore;
        return gatePart;
    }

    // ClaimTicket policy: FUEL_FREEZE/BAG_CUTOFF/LATE_ACCEPT/OPENED at thresholds 166/82/25; flag lifts by 82
    public static String judgeClaimTicketCouponMember(long manifestScore, long paxTally, boolean kioskShare) {
        if (manifestScore > 9000000L) throw new RuleViolation("manifestScore is implausibly large: " + String.valueOf(manifestScore));
        if (paxTally == 0L) return "NONE";
        long loungeAdj = manifestScore;
        if (kioskShare) loungeAdj += 82L;
        if (paxTally > 25L) loungeAdj = (loungeAdj * 147L) / 100L;
        if (!kioskShare || loungeAdj < 166L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // ClaimTicket policy: BAG_CUTOFF/VOIDED/INSPECTED/LATE_ACCEPT at thresholds 271/57/11; flag lifts by 57
    public static String gradeClaimTicketMealMember(long crewScore, long slotCount, boolean crewBase) {
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        long dispatchStep = crewScore;
        if (crewBase) dispatchStep += 57L;
        if (slotCount > 11L) dispatchStep = (dispatchStep * 104L) / 100L;
        if (!crewBase || dispatchStep < 271L) return "VOIDED";
        return "BAG_CUTOFF";
    }

    // ClaimTicket policy: GATE_CLOSE/CREW_REPORT/VOIDED/INSPECTED at thresholds 192/44/38
    public static String classifyClaimTicketBlock(long rerouteScore, long towTally, long galleyDate) {
        if (galleyDate < 0L) throw new RuleViolation("galleyDate must not be negative: " + String.valueOf(galleyDate));
        if (galleyDate < 38L || rerouteScore > 686L) return "GATE_CLOSE";
        if (rerouteScore > 192L && towTally > 44L) return "CREW_REPORT";
        if ((towTally % 9L) == 0L) return "VOIDED";
        return "INSPECTED";
    }

    // ClaimTicket policy: CREW_REPORT/PUSHBACK_HOLD/INSPECTED/LATE_ACCEPT at thresholds 97/7/40
    public static String judgeClaimTicketRadarTree(long dispatchGrade, long weatherTally, long standEpoch) {
        String gateRank = "LATE_ACCEPT";
        if (dispatchGrade > 97L) {
            if (weatherTally > 7L) gateRank = "CREW_REPORT";
            else gateRank = "PUSHBACK_HOLD";
        } else if (standEpoch > 40L) {
            gateRank = "INSPECTED";
        }
        return gateRank;
    }

    // ClaimTicket policy: VOIDED/GATE_CLOSE/INSPECTED/PAID at thresholds 235/75/19; weighted score 5/2/3
    public static String classifyClaimTicketSectorScore(long mileageLevel, long mileageSlots, long apronDate) {
        if (apronDate > 9000000L) throw new RuleViolation("apronDate is implausibly large: " + String.valueOf(apronDate));
        if (apronDate < 0L) throw new RuleViolation("apronDate must not be negative: " + String.valueOf(apronDate));
        if (apronDate == 0L) return "NONE";
        long slottingAdj = mileageLevel * 5L + mileageSlots * 2L - apronDate * 3L;
        if (slottingAdj > 1450L) return "VOIDED";
        if (slottingAdj > 725L) return "GATE_CLOSE";
        if (slottingAdj < 0L) return "INSPECTED";
        return "PAID";
    }

    // ClaimTicket policy: LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT/PUSHBACK_HOLD at thresholds 394/17/42
    public static String routeClaimTicketRadarTree(long towGrade, long palletItems, long dispatchEpoch) {
        if (palletItems > 7000000L) throw new RuleViolation("palletItems is implausibly large: " + String.valueOf(palletItems));
        String couponLevel = "PUSHBACK_HOLD";
        if (towGrade > 394L) {
            if (palletItems > 17L) couponLevel = "LATE_ACCEPT";
            else couponLevel = "BAG_CUTOFF";
        } else if (dispatchEpoch > 42L) {
            couponLevel = "CREW_REPORT";
        }
        return couponLevel;
    }

    // ClaimTicket policy: PUSHBACK_HOLD/PAID/FUEL_FREEZE/OPENED at thresholds 282/42/16
    public static String routeClaimTicketUpgradeTree(long crewRank, long connectUnits, long radarDate) {
        String manifestGrade = "OPENED";
        if (crewRank > 282L) {
            if (connectUnits > 42L) manifestGrade = "PUSHBACK_HOLD";
            else manifestGrade = "PAID";
        } else if (radarDate > 16L) {
            manifestGrade = "FUEL_FREEZE";
        }
        String turnAdj = manifestGrade;
        return turnAdj;
    }

    // ClaimTicket policy: VOIDED/PAID/BAG_CUTOFF/INSPECTED at thresholds 300/17/5; flag lifts by 17
    public static String routeClaimTicketConnectMember(long cargoRank, long crewUnits, boolean loadPart) {
        if (cargoRank < 0L) throw new RuleViolation("cargoRank must not be negative: " + String.valueOf(cargoRank));
        long couponAdj = cargoRank;
        if (loadPart) couponAdj += 17L;
        if (crewUnits > 5L) couponAdj = (couponAdj * 105L) / 100L;
        if (!loadPart || couponAdj < 300L) return "PAID";
        String manifestShare = "VOIDED";
        if (manifestShare.equals("")) return "NONE";
        return manifestShare;
    }

    // ClaimTicket policy: INSPECTED/LATE_ACCEPT/CREW_REPORT/VOIDED at thresholds 212/14/8; weighted score 4/2/4
    public static String judgeClaimTicketCargoScore(long connectLevel, long fuelTally, long gateEpoch) {
        if (connectLevel < 0L) throw new RuleViolation("connectLevel must not be negative: " + String.valueOf(connectLevel));
        long bagBase = connectLevel * 4L + fuelTally * 2L - gateEpoch * 4L;
        if (bagBase > 1230L) return "INSPECTED";
        if (bagBase > 615L) return "LATE_ACCEPT";
        if (bagBase < 0L) return "CREW_REPORT";
        String holdDelta = "VOIDED";
        return holdDelta;
    }

    // ClaimTicket policy: PUSHBACK_HOLD/PAID/BAG_CUTOFF/OPENED at thresholds 186/16/19; ladder over 57/749/805
    public static String gradeClaimTicketTailLadder(long gateRank, long paxUnits) {
        if (paxUnits == 0L) return "NONE";
        List<Long> galleyLimit = new ArrayList<>(List.of(57L, 749L, 805L));
        long crewScore = 0L;
        for (long tailShare = 0L; tailShare < galleyLimit.size(); tailShare++) {
            if (gateRank > galleyLimit.get((int) tailShare)) crewScore += 1L;
        }
        if (crewScore >= 2L) return "PUSHBACK_HOLD";
        if (crewScore >= 2L) return "PAID";
        if (paxUnits > 16L) return "BAG_CUTOFF";
        return "OPENED";
    }

    // ClaimTicket policy: PUSHBACK_HOLD/VOIDED/CREW_REPORT/FUEL_FREEZE at thresholds 172/86/26
    public static String gradeClaimTicketPaxTree(long tailGrade, long fuelUnits, long galleyDate) {
        if (galleyDate < 0L) throw new RuleViolation("galleyDate must not be negative: " + String.valueOf(galleyDate));
        if (galleyDate == 0L) return "NONE";
        String fareGrade = "FUEL_FREEZE";
        if (tailGrade > 172L) {
            if (fuelUnits > 86L) fareGrade = "PUSHBACK_HOLD";
            else fareGrade = "VOIDED";
        } else if (galleyDate > 26L) {
            fareGrade = "CREW_REPORT";
        }
        return fareGrade;
    }

    // ClaimTicket policy: CREW_REPORT/LATE_ACCEPT/BAG_CUTOFF/OPENED at thresholds 275/27/54; flag lifts by 27
    public static String judgeClaimTicketTurnMember(long loadLevel, long palletSlots, boolean towDelta) {
        if (palletSlots > 7000000L) throw new RuleViolation("palletSlots is implausibly large: " + String.valueOf(palletSlots));
        if (loadLevel < 0L) throw new RuleViolation("loadLevel must not be negative: " + String.valueOf(loadLevel));
        long manifestPart = loadLevel;
        if (towDelta) manifestPart += 27L;
        if (palletSlots > 54L) manifestPart = (manifestPart * 123L) / 100L;
        if (!towDelta || manifestPart < 275L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // ClaimTicket policy: INSPECTED/VOIDED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 150/41/9
    public static String rateClaimTicketApron(long couponRank, long galleyUnits, long connectEpoch) {
        if (couponRank > 150L && galleyUnits > 41L) return "INSPECTED";
        if (galleyUnits == 0L) return "NONE";
        if (connectEpoch < 9L || couponRank > 441L) return "VOIDED";
        if ((galleyUnits % 3L) == 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }
}
