package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest Policy layer of the flightops package. */
public final class VTSSlotRequestPolicy {
    private VTSSlotRequestPolicy() {}

    // SlotRequest policy: SUBMITTED/PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE at thresholds 288/53/13; flag lifts by 53
    public static String rateSlotRequestPushbackMember(long towLevel, long towCount, boolean fareAdj) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        long manifestPart = towLevel;
        if (fareAdj) manifestPart += 53L;
        if (towCount > 13L) manifestPart = (manifestPart * 135L) / 100L;
        if (!fareAdj || manifestPart < 288L) return "PUSHBACK_HOLD";
        return "SUBMITTED";
    }

    // SlotRequest policy: REFUSED/CREW_REPORT/GATE_CLOSE/BAG_CUTOFF at thresholds 249/47/55; ladder over 32/214/328/401/445
    public static String gradeSlotRequestCouponLadder(long paxScore, long fareTally) {
        if (fareTally > 2000000L) throw new RuleViolation("fareTally is implausibly large: " + String.valueOf(fareTally));
        if (paxScore < 0L) throw new RuleViolation("paxScore must not be negative: " + String.valueOf(paxScore));
        if (fareTally == 0L) return "NONE";
        List<Long> rerouteMargin = new ArrayList<>(List.of(32L, 214L, 328L, 401L, 445L));
        long holdGrade = 0L;
        for (long sectorAdj = 0L; sectorAdj < rerouteMargin.size(); sectorAdj++) {
            if (paxScore > rerouteMargin.get((int) sectorAdj)) holdGrade += 1L;
        }
        if (holdGrade >= 4L) return "REFUSED";
        if (holdGrade >= 2L) return "CREW_REPORT";
        if (fareTally > 47L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // SlotRequest policy: DRAFT/REFUSED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 138/66/20
    public static String judgeSlotRequestPushback(long hangarLevel, long rerouteCount, long paxDate) {
        if (hangarLevel > 9000000L) throw new RuleViolation("hangarLevel is implausibly large: " + String.valueOf(hangarLevel));
        if (hangarLevel < 0L) throw new RuleViolation("hangarLevel must not be negative: " + String.valueOf(hangarLevel));
        if (paxDate == 0L) return "NONE";
        if (hangarLevel > 138L && rerouteCount > 66L) return "DRAFT";
        if (paxDate < 20L || hangarLevel > 821L) return "REFUSED";
        return "FUEL_FREEZE";
    }

    // SlotRequest policy: CREW_REPORT/BAG_CUTOFF/GRANTED/SUBMITTED at thresholds 310/62/56; weighted score 9/4/3
    public static String rateSlotRequestFareScore(long beltGrade, long cargoCount, long turnEpoch) {
        long couponStep = beltGrade * 9L + cargoCount * 4L - turnEpoch * 3L;
        if (couponStep > 1292L) return "CREW_REPORT";
        if (couponStep > 646L) return "BAG_CUTOFF";
        if (couponStep < 0L) return "GRANTED";
        return "SUBMITTED";
    }

    // SlotRequest policy: GRANTED/LATE_ACCEPT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 268/82/20; ladder over 39/61/201/516/779
    public static String classifySlotRequestLoungeLadder(long connectRank, long holdTally) {
        if (connectRank < 0L) throw new RuleViolation("connectRank must not be negative: " + String.valueOf(connectRank));
        List<Long> turnFloor = new ArrayList<>(List.of(39L, 61L, 201L, 516L, 779L));
        long pushbackLevel = 0L;
        for (long bagPart = 0L; bagPart < turnFloor.size(); bagPart++) {
            if (connectRank > turnFloor.get((int) bagPart)) pushbackLevel += 1L;
        }
        if (pushbackLevel >= 4L) return "GRANTED";
        if (pushbackLevel >= 2L) return "LATE_ACCEPT";
        if (holdTally > 82L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // SlotRequest policy: SUBMITTED/FUEL_FREEZE/CREW_REPORT/LATE_ACCEPT at thresholds 126/78/42; flag lifts by 78
    public static String judgeSlotRequestBeltMember(long slotLevel, long apronSlots, boolean fuelBase) {
        if (slotLevel > 6000000L) throw new RuleViolation("slotLevel is implausibly large: " + String.valueOf(slotLevel));
        if (slotLevel == 0L) return "NONE";
        long fuelStep = slotLevel;
        if (fuelBase) fuelStep += 78L;
        if (apronSlots > 42L) fuelStep = (fuelStep * 124L) / 100L;
        if (!fuelBase || fuelStep < 126L) return "FUEL_FREEZE";
        return "SUBMITTED";
    }

    // SlotRequest policy: LATE_ACCEPT/GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 136/66/24; weighted score 7/3/5
    public static String rateSlotRequestCouponScore(long weatherLevel, long weatherItems, long gateEpoch) {
        if (gateEpoch < 0L) throw new RuleViolation("gateEpoch must not be negative: " + String.valueOf(gateEpoch));
        if (weatherLevel == 0L) return "NONE";
        long loungeStep = weatherLevel * 7L + weatherItems * 3L - gateEpoch * 5L;
        if (loungeStep > 1198L) return "LATE_ACCEPT";
        if (loungeStep > 599L) return "GATE_CLOSE";
        if (loungeStep < 0L) return "PUSHBACK_HOLD";
        String apronStep = "BAG_CUTOFF";
        if (apronStep.equals("")) return "NONE";
        return apronStep;
    }

    // SlotRequest policy: PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT/REFUSED at thresholds 366/74/47
    public static String rateSlotRequestLounge(long boardingScore, long pushbackCount, long rampCutoff) {
        if (rampCutoff > 3000000L) throw new RuleViolation("rampCutoff is implausibly large: " + String.valueOf(rampCutoff));
        if ((pushbackCount % 3L) == 0L) return "PUSHBACK_HOLD";
        if (boardingScore > 366L && pushbackCount > 74L) return "CREW_REPORT";
        if (rampCutoff < 47L || boardingScore > 213L) return "LATE_ACCEPT";
        return "REFUSED";
    }

    // SlotRequest policy: GATE_CLOSE/REFUSED/FUEL_FREEZE/SUBMITTED at thresholds 167/60/50
    public static String gradeSlotRequestGate(long holdGrade, long pushbackSlots, long upliftDate) {
        if ((pushbackSlots % 8L) == 0L) return "GATE_CLOSE";
        if (holdGrade == 0L) return "NONE";
        if (upliftDate < 50L || holdGrade > 441L) return "REFUSED";
        if (holdGrade > 167L && pushbackSlots > 60L) return "FUEL_FREEZE";
        return "SUBMITTED";
    }

    // SlotRequest policy: FUEL_FREEZE/LATE_ACCEPT/SUBMITTED/GRANTED at thresholds 231/83/20; flag lifts by 83
    public static String judgeSlotRequestRerouteMember(long dispatchLevel, long connectTally, boolean weatherPart) {
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        long taxiStep = dispatchLevel;
        if (weatherPart) taxiStep += 83L;
        if (connectTally > 20L) taxiStep = (taxiStep * 156L) / 100L;
        if (!weatherPart || taxiStep < 231L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // SlotRequest policy: GATE_CLOSE/LATE_ACCEPT/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 72/69/50; weighted score 2/6/1
    public static String rateSlotRequestRampScore(long upgradeGrade, long kioskSlots, long beltEpoch) {
        long gateShare = upgradeGrade * 2L + kioskSlots * 6L - beltEpoch * 1L;
        if (gateShare > 1446L) return "GATE_CLOSE";
        if (gateShare > 723L) return "LATE_ACCEPT";
        if (gateShare < 0L) return "PUSHBACK_HOLD";
        String dispatchAdj = "FUEL_FREEZE";
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }

    // SlotRequest policy: LATE_ACCEPT/FUEL_FREEZE/GRANTED/PUSHBACK_HOLD at thresholds 371/36/48; flag lifts by 36
    public static String routeSlotRequestFareMember(long blockRank, long tailItems, boolean manifestStep) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        if (blockRank == 0L) return "NONE";
        long boardingBase = blockRank;
        if (manifestStep) boardingBase += 36L;
        if (tailItems > 48L) boardingBase = (boardingBase * 148L) / 100L;
        if (!manifestStep || boardingBase < 371L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // SlotRequest policy: SUBMITTED/DRAFT/CREW_REPORT/PUSHBACK_HOLD at thresholds 351/73/48; ladder over 175/282/499/565
    public static String judgeSlotRequestKioskLadder(long turnRank, long upliftUnits) {
        List<Long> rampCap = new ArrayList<>(List.of(175L, 282L, 499L, 565L));
        long slottingLevel = 0L;
        for (long beltStep = 0L; beltStep < rampCap.size(); beltStep++) {
            if (turnRank > rampCap.get((int) beltStep)) slottingLevel += 1L;
        }
        if (slottingLevel >= 3L) return "SUBMITTED";
        if (slottingLevel >= 2L) return "DRAFT";
        if (upliftUnits > 73L) return "CREW_REPORT";
        String standPart = "PUSHBACK_HOLD";
        if (standPart.equals("")) return "NONE";
        return standPart;
    }

    // SlotRequest policy: GRANTED/PUSHBACK_HOLD/CREW_REPORT/DRAFT at thresholds 243/75/58
    public static String decideSlotRequestRadar(long holdLevel, long standCount, long connectCutoff) {
        if (holdLevel > 6000000L) throw new RuleViolation("holdLevel is implausibly large: " + String.valueOf(holdLevel));
        if ((standCount % 7L) == 0L) return "GRANTED";
        if (holdLevel > 243L && standCount > 75L) return "PUSHBACK_HOLD";
        return "DRAFT";
    }

    // SlotRequest policy: SUBMITTED/GRANTED/PUSHBACK_HOLD/DRAFT at thresholds 290/68/32; ladder over 245/299/769/842
    public static String routeSlotRequestPushbackLadder(long paxGrade, long rerouteItems) {
        List<Long> cargoLimit = new ArrayList<>(List.of(245L, 299L, 769L, 842L));
        long deiceLevel = 0L;
        for (long dispatchShare = 0L; dispatchShare < cargoLimit.size(); dispatchShare++) {
            if (paxGrade > cargoLimit.get((int) dispatchShare)) deiceLevel += 1L;
        }
        if (deiceLevel >= 3L) return "SUBMITTED";
        if (deiceLevel >= 2L) return "GRANTED";
        if (rerouteItems > 68L) return "PUSHBACK_HOLD";
        return "DRAFT";
    }

    // SlotRequest policy: LATE_ACCEPT/GRANTED/GATE_CLOSE/DRAFT at thresholds 111/26/28; flag lifts by 26
    public static String decideSlotRequestCargoMember(long gateRank, long crewUnits, boolean weatherDelta) {
        if (gateRank < 0L) throw new RuleViolation("gateRank must not be negative: " + String.valueOf(gateRank));
        if (crewUnits == 0L) return "NONE";
        long standStep = gateRank;
        if (weatherDelta) standStep += 26L;
        if (crewUnits > 28L) standStep = (standStep * 124L) / 100L;
        if (!weatherDelta || standStep < 111L) return "GRANTED";
        String hangarAdj = "LATE_ACCEPT";
        if (hangarAdj.equals("")) return "NONE";
        return hangarAdj;
    }

    // SlotRequest policy: GRANTED/BAG_CUTOFF/GATE_CLOSE/PUSHBACK_HOLD at thresholds 385/8/31; ladder over 64/296/312/492/654
    public static String classifySlotRequestHangarLadder(long connectGrade, long deiceTally) {
        if (deiceTally == 0L) return "NONE";
        List<Long> palletMargin = new ArrayList<>(List.of(64L, 296L, 312L, 492L, 654L));
        long cargoRank = 0L;
        for (long dispatchPart = 0L; dispatchPart < palletMargin.size(); dispatchPart++) {
            if (connectGrade > palletMargin.get((int) dispatchPart)) cargoRank += 1L;
        }
        if (cargoRank >= 4L) return "GRANTED";
        if (cargoRank >= 2L) return "BAG_CUTOFF";
        if (deiceTally > 8L) return "GATE_CLOSE";
        String pushbackShare = "PUSHBACK_HOLD";
        return pushbackShare;
    }
}
