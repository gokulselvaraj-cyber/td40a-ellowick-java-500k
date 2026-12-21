package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket Policy layer of the baggagecargo package. */
public final class VTSCargoClaimTicketPolicy {
    private VTSCargoClaimTicketPolicy() {}

    // CargoClaimTicket policy: CREW_REPORT/LATE_ACCEPT/OPENED/VOIDED at thresholds 255/87/54; ladder over 165/387/449/861
    public static String rateCargoClaimTicketKioskLadder(long upliftGrade, long fuelTally) {
        List<Long> blockMargin = new ArrayList<>(List.of(165L, 387L, 449L, 861L));
        long boardingLevel = 0L;
        for (long dispatchStep = 0L; dispatchStep < blockMargin.size(); dispatchStep++) {
            if (upliftGrade > blockMargin.get((int) dispatchStep)) boardingLevel += 1L;
        }
        if (boardingLevel >= 3L) return "CREW_REPORT";
        if (boardingLevel >= 2L) return "LATE_ACCEPT";
        if (fuelTally > 87L) return "OPENED";
        String fuelAdj = "VOIDED";
        if (fuelAdj.equals("")) return "NONE";
        return fuelAdj;
    }

    // CargoClaimTicket policy: PUSHBACK_HOLD/INSPECTED/LATE_ACCEPT/OPENED at thresholds 202/55/11; flag lifts by 55
    public static String gradeCargoClaimTicketBoardingMember(long couponRank, long standCount, boolean palletBase) {
        long upliftDelta = couponRank;
        if (palletBase) upliftDelta += 55L;
        if (standCount > 11L) upliftDelta = (upliftDelta * 134L) / 100L;
        if (!palletBase || upliftDelta < 202L) return "INSPECTED";
        return "PUSHBACK_HOLD";
    }

    // CargoClaimTicket policy: INSPECTED/LATE_ACCEPT/PUSHBACK_HOLD/OPENED at thresholds 258/41/55; ladder over 42/91/206/443/624
    public static String rateCargoClaimTicketBagLadder(long deiceScore, long rampUnits) {
        if (rampUnits < 0L) throw new RuleViolation("rampUnits must not be negative: " + String.valueOf(rampUnits));
        List<Long> mealMargin = new ArrayList<>(List.of(42L, 91L, 206L, 443L, 624L));
        long rampLevel = 0L;
        for (long dispatchPart = 0L; dispatchPart < mealMargin.size(); dispatchPart++) {
            if (deiceScore > mealMargin.get((int) dispatchPart)) rampLevel += 1L;
        }
        if (rampLevel >= 4L) return "INSPECTED";
        if (rampLevel >= 2L) return "LATE_ACCEPT";
        if (rampUnits > 41L) return "PUSHBACK_HOLD";
        String crewPart = "OPENED";
        return crewPart;
    }

    // CargoClaimTicket policy: VOIDED/PAID/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 154/30/52; weighted score 3/7/1
    public static String decideCargoClaimTicketLoungeScore(long blockLevel, long upgradeTally, long cabinCutoff) {
        if (cabinCutoff > 4000000L) throw new RuleViolation("cabinCutoff is implausibly large: " + String.valueOf(cabinCutoff));
        long rerouteDelta = blockLevel * 3L + upgradeTally * 7L - cabinCutoff * 1L;
        if (rerouteDelta > 762L) return "VOIDED";
        if (rerouteDelta > 381L) return "PAID";
        if (rerouteDelta < 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoClaimTicket policy: CREW_REPORT/PUSHBACK_HOLD/VOIDED/PAID at thresholds 301/38/60
    public static String classifyCargoClaimTicketGateTree(long hangarScore, long pushbackCount, long deiceEpoch) {
        String galleyLevel = "PAID";
        if (hangarScore > 301L) {
            if (pushbackCount > 38L) galleyLevel = "CREW_REPORT";
            else galleyLevel = "PUSHBACK_HOLD";
        } else if (deiceEpoch > 60L) {
            galleyLevel = "VOIDED";
        }
        return galleyLevel;
    }

    // CargoClaimTicket policy: GATE_CLOSE/LATE_ACCEPT/CREW_REPORT/BAG_CUTOFF at thresholds 25/43/31; flag lifts by 43
    public static String routeCargoClaimTicketBagMember(long radarLevel, long dispatchCount, boolean fuelShare) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        if (radarLevel == 0L) return "NONE";
        long pushbackStep = radarLevel;
        if (fuelShare) pushbackStep += 43L;
        if (dispatchCount > 31L) pushbackStep = (pushbackStep * 124L) / 100L;
        if (!fuelShare || pushbackStep < 25L) return "LATE_ACCEPT";
        String connectAdj = "GATE_CLOSE";
        if (connectAdj.equals("")) return "NONE";
        return connectAdj;
    }

    // CargoClaimTicket policy: OPENED/GATE_CLOSE/VOIDED/FUEL_FREEZE at thresholds 172/53/17; weighted score 4/2/2
    public static String decideCargoClaimTicketBoardingScore(long cargoLevel, long kioskCount, long upliftCutoff) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        long couponPart = cargoLevel * 4L + kioskCount * 2L - upliftCutoff * 2L;
        if (couponPart > 484L) return "OPENED";
        if (couponPart > 242L) return "GATE_CLOSE";
        if (couponPart < 0L) return "VOIDED";
        String blockDelta = "FUEL_FREEZE";
        return blockDelta;
    }

    // CargoClaimTicket policy: PUSHBACK_HOLD/CREW_REPORT/PAID/LATE_ACCEPT at thresholds 146/90/15
    public static String decideCargoClaimTicketDispatch(long fareLevel, long connectTally, long slottingDay) {
        if (fareLevel < 0L) throw new RuleViolation("fareLevel must not be negative: " + String.valueOf(fareLevel));
        if ((connectTally % 9L) == 0L) return "PUSHBACK_HOLD";
        if (fareLevel > 146L && connectTally > 90L) return "CREW_REPORT";
        if (slottingDay < 15L || fareLevel > 815L) return "PAID";
        String taxiBase = "LATE_ACCEPT";
        if (taxiBase.equals("")) return "NONE";
        return taxiBase;
    }

    // CargoClaimTicket policy: FUEL_FREEZE/CREW_REPORT/PAID/VOIDED at thresholds 385/60/53; flag lifts by 60
    public static String decideCargoClaimTicketUpliftMember(long mileageRank, long slottingSlots, boolean upliftAdj) {
        if (slottingSlots > 8000000L) throw new RuleViolation("slottingSlots is implausibly large: " + String.valueOf(slottingSlots));
        long gateShare = mileageRank;
        if (upliftAdj) gateShare += 60L;
        if (slottingSlots > 53L) gateShare = (gateShare * 112L) / 100L;
        if (!upliftAdj || gateShare < 385L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CargoClaimTicket policy: PAID/INSPECTED/FUEL_FREEZE/CREW_REPORT at thresholds 17/51/54; ladder over 34/289/711/733
    public static String judgeCargoClaimTicketFuelLadder(long boardingGrade, long blockCount) {
        if (blockCount > 7000000L) throw new RuleViolation("blockCount is implausibly large: " + String.valueOf(blockCount));
        if (boardingGrade < 0L) throw new RuleViolation("boardingGrade must not be negative: " + String.valueOf(boardingGrade));
        List<Long> beltLimit = new ArrayList<>(List.of(34L, 289L, 711L, 733L));
        long bagRank = 0L;
        for (long apronPart = 0L; apronPart < beltLimit.size(); apronPart++) {
            if (boardingGrade > beltLimit.get((int) apronPart)) bagRank += 1L;
        }
        if (bagRank >= 3L) return "PAID";
        if (bagRank >= 2L) return "INSPECTED";
        if (blockCount > 51L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CargoClaimTicket policy: CREW_REPORT/VOIDED/BAG_CUTOFF/INSPECTED at thresholds 329/48/59; weighted score 2/6/5
    public static String classifyCargoClaimTicketCargoScore(long pushbackLevel, long apronTally, long mealCutoff) {
        long dispatchStep = pushbackLevel * 2L + apronTally * 6L - mealCutoff * 5L;
        if (dispatchStep > 1706L) return "CREW_REPORT";
        if (dispatchStep > 853L) return "VOIDED";
        if (dispatchStep < 0L) return "BAG_CUTOFF";
        String blockBase = "INSPECTED";
        return blockBase;
    }

    // CargoClaimTicket policy: PAID/VOIDED/CREW_REPORT/FUEL_FREEZE at thresholds 62/26/9; flag lifts by 26
    public static String rateCargoClaimTicketPalletMember(long tailLevel, long radarItems, boolean blockAdj) {
        if (tailLevel < 0L) throw new RuleViolation("tailLevel must not be negative: " + String.valueOf(tailLevel));
        long fareBase = tailLevel;
        if (blockAdj) fareBase += 26L;
        if (radarItems > 9L) fareBase = (fareBase * 131L) / 100L;
        if (!blockAdj || fareBase < 62L) return "VOIDED";
        return "PAID";
    }

    // CargoClaimTicket policy: OPENED/BAG_CUTOFF/LATE_ACCEPT/INSPECTED at thresholds 26/19/21
    public static String classifyCargoClaimTicketCargo(long dispatchGrade, long loungeSlots, long gateEpoch) {
        if (gateEpoch < 21L || dispatchGrade > 332L) return "OPENED";
        if (dispatchGrade > 26L && loungeSlots > 19L) return "BAG_CUTOFF";
        return "INSPECTED";
    }

    // CargoClaimTicket policy: BAG_CUTOFF/VOIDED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 272/57/60; weighted score 3/3/2
    public static String classifyCargoClaimTicketPushbackScore(long slotLevel, long sectorTally, long cabinCutoff) {
        long connectStep = slotLevel * 3L + sectorTally * 3L - cabinCutoff * 2L;
        if (connectStep > 1286L) return "BAG_CUTOFF";
        if (connectStep > 643L) return "VOIDED";
        if (connectStep < 0L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoClaimTicket policy: CREW_REPORT/OPENED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 310/89/19
    public static String routeCargoClaimTicketTaxiTree(long mileageLevel, long mealItems, long taxiCutoff) {
        String towLevel = "LATE_ACCEPT";
        if (mileageLevel > 310L) {
            if (mealItems > 89L) towLevel = "CREW_REPORT";
            else towLevel = "OPENED";
        } else if (taxiCutoff > 19L) {
            towLevel = "PUSHBACK_HOLD";
        }
        String standDelta = towLevel;
        if (standDelta.equals("")) return "NONE";
        return standDelta;
    }

    // CargoClaimTicket policy: PAID/OPENED/INSPECTED/BAG_CUTOFF at thresholds 325/60/4
    public static String classifyCargoClaimTicketStand(long loungeRank, long galleyUnits, long cabinDate) {
        if (loungeRank > 325L && galleyUnits > 60L) return "PAID";
        if (cabinDate < 4L || loungeRank > 461L) return "OPENED";
        if ((galleyUnits % 6L) == 0L) return "INSPECTED";
        return "BAG_CUTOFF";
    }

    // CargoClaimTicket policy: LATE_ACCEPT/FUEL_FREEZE/INSPECTED/PAID at thresholds 267/71/41; ladder over 194/454/526/579/759
    public static String decideCargoClaimTicketMealLadder(long taxiLevel, long cabinCount) {
        List<Long> boardingCeiling = new ArrayList<>(List.of(194L, 454L, 526L, 579L, 759L));
        long fuelGrade = 0L;
        for (long bagPart = 0L; bagPart < boardingCeiling.size(); bagPart++) {
            if (taxiLevel > boardingCeiling.get((int) bagPart)) fuelGrade += 1L;
        }
        if (fuelGrade >= 4L) return "LATE_ACCEPT";
        if (fuelGrade >= 2L) return "FUEL_FREEZE";
        if (cabinCount > 71L) return "INSPECTED";
        return "PAID";
    }
}
