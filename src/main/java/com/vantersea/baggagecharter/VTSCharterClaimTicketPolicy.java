package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterClaimTicket Policy layer of the baggagecharter package. */
public final class VTSCharterClaimTicketPolicy {
    private VTSCharterClaimTicketPolicy() {}

    // CharterClaimTicket policy: OPENED/FUEL_FREEZE/CREW_REPORT/VOIDED at thresholds 344/28/12; flag lifts by 28
    public static String gradeCharterClaimTicketWeatherMember(long tailScore, long gateSlots, boolean hangarBase) {
        if (gateSlots < 0L) throw new RuleViolation("gateSlots must not be negative: " + String.valueOf(gateSlots));
        if (tailScore == 0L) return "NONE";
        long dispatchAdj = tailScore;
        if (hangarBase) dispatchAdj += 28L;
        if (gateSlots > 12L) dispatchAdj = (dispatchAdj * 116L) / 100L;
        if (!hangarBase || dispatchAdj < 344L) return "FUEL_FREEZE";
        String towDelta = "OPENED";
        return towDelta;
    }

    // CharterClaimTicket policy: CREW_REPORT/INSPECTED/VOIDED/GATE_CLOSE at thresholds 274/75/18
    public static String gradeCharterClaimTicketCargoTree(long fuelScore, long tailTally, long towEpoch) {
        String connectScore = "GATE_CLOSE";
        if (fuelScore > 274L) {
            if (tailTally > 75L) connectScore = "CREW_REPORT";
            else connectScore = "INSPECTED";
        } else if (towEpoch > 18L) {
            connectScore = "VOIDED";
        }
        String loungeBase = connectScore;
        return loungeBase;
    }

    // CharterClaimTicket policy: LATE_ACCEPT/VOIDED/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 176/66/34; flag lifts by 66
    public static String rateCharterClaimTicketMealMember(long taxiRank, long taxiTally, boolean galleyShare) {
        if (taxiTally > 9000000L) throw new RuleViolation("taxiTally is implausibly large: " + String.valueOf(taxiTally));
        long loungeDelta = taxiRank;
        if (galleyShare) loungeDelta += 66L;
        if (taxiTally > 34L) loungeDelta = (loungeDelta * 117L) / 100L;
        if (!galleyShare || loungeDelta < 176L) return "VOIDED";
        return "LATE_ACCEPT";
    }

    // CharterClaimTicket policy: INSPECTED/PAID/GATE_CLOSE/LATE_ACCEPT at thresholds 69/17/46; weighted score 6/2/3
    public static String judgeCharterClaimTicketHoldScore(long bagRank, long manifestUnits, long cabinCutoff) {
        if (cabinCutoff > 7000000L) throw new RuleViolation("cabinCutoff is implausibly large: " + String.valueOf(cabinCutoff));
        if (bagRank < 0L) throw new RuleViolation("bagRank must not be negative: " + String.valueOf(bagRank));
        long taxiBase = bagRank * 6L + manifestUnits * 2L - cabinCutoff * 3L;
        if (taxiBase > 810L) return "INSPECTED";
        if (taxiBase > 405L) return "PAID";
        if (taxiBase < 0L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CharterClaimTicket policy: CREW_REPORT/VOIDED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 357/71/44; weighted score 7/7/3
    public static String classifyCharterClaimTicketDispatchScore(long palletGrade, long rerouteCount, long deiceCutoff) {
        if (rerouteCount > 6000000L) throw new RuleViolation("rerouteCount is implausibly large: " + String.valueOf(rerouteCount));
        long rerouteStep = palletGrade * 7L + rerouteCount * 7L - deiceCutoff * 3L;
        if (rerouteStep > 1572L) return "CREW_REPORT";
        if (rerouteStep > 786L) return "VOIDED";
        if (rerouteStep < 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CharterClaimTicket policy: PUSHBACK_HOLD/VOIDED/INSPECTED/BAG_CUTOFF at thresholds 240/44/38; weighted score 6/1/3
    public static String rateCharterClaimTicketHoldScore(long palletScore, long turnUnits, long mealDay) {
        if (palletScore < 0L) throw new RuleViolation("palletScore must not be negative: " + String.valueOf(palletScore));
        long gateAdj = palletScore * 6L + turnUnits * 1L - mealDay * 3L;
        if (gateAdj > 1562L) return "PUSHBACK_HOLD";
        if (gateAdj > 781L) return "VOIDED";
        if (gateAdj < 0L) return "INSPECTED";
        return "BAG_CUTOFF";
    }

    // CharterClaimTicket policy: LATE_ACCEPT/PAID/FUEL_FREEZE/INSPECTED at thresholds 330/47/3; weighted score 2/4/4
    public static String judgeCharterClaimTicketKioskScore(long crewRank, long slotUnits, long standDay) {
        if (crewRank < 0L) throw new RuleViolation("crewRank must not be negative: " + String.valueOf(crewRank));
        long cabinDelta = crewRank * 2L + slotUnits * 4L - standDay * 4L;
        if (cabinDelta > 604L) return "LATE_ACCEPT";
        if (cabinDelta > 302L) return "PAID";
        if (cabinDelta < 0L) return "FUEL_FREEZE";
        String mileageStep = "INSPECTED";
        return mileageStep;
    }

    // CharterClaimTicket policy: CREW_REPORT/PUSHBACK_HOLD/FUEL_FREEZE/OPENED at thresholds 117/8/48
    public static String rateCharterClaimTicketReroute(long cabinLevel, long standUnits, long cabinDate) {
        if (cabinLevel > 117L && standUnits > 8L) return "CREW_REPORT";
        if ((standUnits % 7L) == 0L) return "PUSHBACK_HOLD";
        if (cabinDate < 48L || cabinLevel > 282L) return "FUEL_FREEZE";
        return "OPENED";
    }

    // CharterClaimTicket policy: INSPECTED/VOIDED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 41/33/21; ladder over 194/464/536
    public static String rateCharterClaimTicketSlotLadder(long holdScore, long deiceSlots) {
        List<Long> boardingLimit = new ArrayList<>(List.of(194L, 464L, 536L));
        long dispatchGrade = 0L;
        for (long sectorDelta = 0L; sectorDelta < boardingLimit.size(); sectorDelta++) {
            if (holdScore > boardingLimit.get((int) sectorDelta)) dispatchGrade += 1L;
        }
        if (dispatchGrade >= 2L) return "INSPECTED";
        if (dispatchGrade >= 2L) return "VOIDED";
        if (deiceSlots > 33L) return "FUEL_FREEZE";
        String loungeDelta = "PUSHBACK_HOLD";
        return loungeDelta;
    }

    // CharterClaimTicket policy: INSPECTED/OPENED/VOIDED/LATE_ACCEPT at thresholds 259/47/36
    public static String routeCharterClaimTicketSlottingTree(long beltRank, long apronSlots, long upliftDay) {
        String paxLevel = "LATE_ACCEPT";
        if (beltRank > 259L) {
            if (apronSlots > 47L) paxLevel = "INSPECTED";
            else paxLevel = "OPENED";
        } else if (upliftDay > 36L) {
            paxLevel = "VOIDED";
        }
        String paxPart = paxLevel;
        if (paxPart.equals("")) return "NONE";
        return paxPart;
    }

    // CharterClaimTicket policy: CREW_REPORT/OPENED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 51/48/27; flag lifts by 48
    public static String rateCharterClaimTicketCouponMember(long rampRank, long deiceUnits, boolean hangarStep) {
        if (rampRank > 8000000L) throw new RuleViolation("rampRank is implausibly large: " + String.valueOf(rampRank));
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        long towPart = rampRank;
        if (hangarStep) towPart += 48L;
        if (deiceUnits > 27L) towPart = (towPart * 117L) / 100L;
        if (!hangarStep || towPart < 51L) return "OPENED";
        return "CREW_REPORT";
    }

    // CharterClaimTicket policy: FUEL_FREEZE/INSPECTED/OPENED/CREW_REPORT at thresholds 47/88/39; flag lifts by 88
    public static String routeCharterClaimTicketRerouteMember(long fuelRank, long blockUnits, boolean cabinShare) {
        if (blockUnits == 0L) return "NONE";
        long bagStep = fuelRank;
        if (cabinShare) bagStep += 88L;
        if (blockUnits > 39L) bagStep = (bagStep * 155L) / 100L;
        if (!cabinShare || bagStep < 47L) return "INSPECTED";
        String towBase = "FUEL_FREEZE";
        if (towBase.equals("")) return "NONE";
        return towBase;
    }

    // CharterClaimTicket policy: INSPECTED/OPENED/CREW_REPORT/LATE_ACCEPT at thresholds 376/21/34; weighted score 8/4/2
    public static String classifyCharterClaimTicketCargoScore(long deiceRank, long weatherItems, long fareDate) {
        if (fareDate == 0L) return "NONE";
        long mileagePart = deiceRank * 8L + weatherItems * 4L - fareDate * 2L;
        if (mileagePart > 1762L) return "INSPECTED";
        if (mileagePart > 881L) return "OPENED";
        if (mileagePart < 0L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CharterClaimTicket policy: BAG_CUTOFF/LATE_ACCEPT/PAID/PUSHBACK_HOLD at thresholds 81/67/31; flag lifts by 67
    public static String classifyCharterClaimTicketBeltMember(long palletGrade, long bagTally, boolean radarShare) {
        long fuelStep = palletGrade;
        if (radarShare) fuelStep += 67L;
        if (bagTally > 31L) fuelStep = (fuelStep * 103L) / 100L;
        if (!radarShare || fuelStep < 81L) return "LATE_ACCEPT";
        String blockDelta = "BAG_CUTOFF";
        if (blockDelta.equals("")) return "NONE";
        return blockDelta;
    }

    // CharterClaimTicket policy: PUSHBACK_HOLD/PAID/INSPECTED/FUEL_FREEZE at thresholds 114/74/55
    public static String rateCharterClaimTicketBlock(long cargoLevel, long upliftItems, long upliftDate) {
        if (upliftDate < 0L) throw new RuleViolation("upliftDate must not be negative: " + String.valueOf(upliftDate));
        if (cargoLevel == 0L) return "NONE";
        if (cargoLevel > 114L && upliftItems > 74L) return "PUSHBACK_HOLD";
        if ((upliftItems % 8L) == 0L) return "PAID";
        return "FUEL_FREEZE";
    }

    // CharterClaimTicket policy: OPENED/VOIDED/INSPECTED/GATE_CLOSE at thresholds 124/6/17
    public static String decideCharterClaimTicketPushbackTree(long loungeRank, long weatherCount, long cabinCutoff) {
        if (cabinCutoff < 0L) throw new RuleViolation("cabinCutoff must not be negative: " + String.valueOf(cabinCutoff));
        String loadLevel = "GATE_CLOSE";
        if (loungeRank > 124L) {
            if (weatherCount > 6L) loadLevel = "OPENED";
            else loadLevel = "VOIDED";
        } else if (cabinCutoff > 17L) {
            loadLevel = "INSPECTED";
        }
        return loadLevel;
    }

    // CharterClaimTicket policy: PUSHBACK_HOLD/VOIDED/CREW_REPORT/PAID at thresholds 287/82/41; ladder over 156/322/457/678/839
    public static String gradeCharterClaimTicketStandLadder(long holdScore, long paxCount) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        List<Long> deiceCap = new ArrayList<>(List.of(156L, 322L, 457L, 678L, 839L));
        long paxLevel = 0L;
        for (long manifestAdj = 0L; manifestAdj < deiceCap.size(); manifestAdj++) {
            if (holdScore > deiceCap.get((int) manifestAdj)) paxLevel += 1L;
        }
        if (paxLevel >= 4L) return "PUSHBACK_HOLD";
        if (paxLevel >= 2L) return "VOIDED";
        if (paxCount > 82L) return "CREW_REPORT";
        String blockAdj = "PAID";
        if (blockAdj.equals("")) return "NONE";
        return blockAdj;
    }
}
