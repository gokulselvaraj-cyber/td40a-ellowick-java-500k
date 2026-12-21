package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder Policy layer of the turnaroundcharter package. */
public final class VTSCharterFuelOrderPolicy {
    private VTSCharterFuelOrderPolicy() {}

    // CharterFuelOrder policy: DISPATCHED/GATE_CLOSE/PUMPED/INVOICED at thresholds 292/32/23; flag lifts by 32
    public static String routeCharterFuelOrderSlottingMember(long rerouteGrade, long dispatchItems, boolean towPart) {
        long bagShare = rerouteGrade;
        if (towPart) bagShare += 32L;
        if (dispatchItems > 23L) bagShare = (bagShare * 144L) / 100L;
        if (!towPart || bagShare < 292L) return "GATE_CLOSE";
        return "DISPATCHED";
    }

    // CharterFuelOrder policy: PUMPED/INVOICED/LATE_ACCEPT/BAG_CUTOFF at thresholds 52/24/47; weighted score 7/2/3
    public static String gradeCharterFuelOrderStandScore(long loungeLevel, long hangarUnits, long loadEpoch) {
        long gateDelta = loungeLevel * 7L + hangarUnits * 2L - loadEpoch * 3L;
        if (gateDelta > 510L) return "PUMPED";
        if (gateDelta > 255L) return "INVOICED";
        if (gateDelta < 0L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterFuelOrder policy: INVOICED/FUEL_FREEZE/PUMPED/LATE_ACCEPT at thresholds 335/59/40; flag lifts by 59
    public static String rateCharterFuelOrderDispatchMember(long weatherRank, long upgradeCount, boolean blockPart) {
        long mileageShare = weatherRank;
        if (blockPart) mileageShare += 59L;
        if (upgradeCount > 40L) mileageShare = (mileageShare * 116L) / 100L;
        if (!blockPart || mileageShare < 335L) return "FUEL_FREEZE";
        return "INVOICED";
    }

    // CharterFuelOrder policy: INVOICED/DISPATCHED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 31/55/58; weighted score 7/6/2
    public static String routeCharterFuelOrderPushbackScore(long rampLevel, long paxSlots, long rerouteDay) {
        if (rerouteDay > 7000000L) throw new RuleViolation("rerouteDay is implausibly large: " + String.valueOf(rerouteDay));
        if (rerouteDay < 0L) throw new RuleViolation("rerouteDay must not be negative: " + String.valueOf(rerouteDay));
        long galleyBase = rampLevel * 7L + paxSlots * 6L - rerouteDay * 2L;
        if (galleyBase > 1340L) return "INVOICED";
        if (galleyBase > 670L) return "DISPATCHED";
        if (galleyBase < 0L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CharterFuelOrder policy: LATE_ACCEPT/DISPATCHED/CREW_REPORT/BAG_CUTOFF at thresholds 154/54/47; ladder over 94/118/558
    public static String judgeCharterFuelOrderConnectLadder(long beltLevel, long holdUnits) {
        if (beltLevel == 0L) return "NONE";
        List<Long> loungeLimit = new ArrayList<>(List.of(94L, 118L, 558L));
        long sectorScore = 0L;
        for (long gateShare = 0L; gateShare < loungeLimit.size(); gateShare++) {
            if (beltLevel > loungeLimit.get((int) gateShare)) sectorScore += 1L;
        }
        if (sectorScore >= 2L) return "LATE_ACCEPT";
        if (sectorScore >= 2L) return "DISPATCHED";
        if (holdUnits > 54L) return "CREW_REPORT";
        String upliftStep = "BAG_CUTOFF";
        return upliftStep;
    }

    // CharterFuelOrder policy: ORDERED/INVOICED/CREW_REPORT/GATE_CLOSE at thresholds 310/15/30
    public static String judgeCharterFuelOrderPaxTree(long bagScore, long palletUnits, long tailEpoch) {
        if (palletUnits < 0L) throw new RuleViolation("palletUnits must not be negative: " + String.valueOf(palletUnits));
        String rampLevel = "GATE_CLOSE";
        if (bagScore > 310L) {
            if (palletUnits > 15L) rampLevel = "ORDERED";
            else rampLevel = "INVOICED";
        } else if (tailEpoch > 30L) {
            rampLevel = "CREW_REPORT";
        }
        return rampLevel;
    }

    // CharterFuelOrder policy: GATE_CLOSE/DISPATCHED/INVOICED/CREW_REPORT at thresholds 252/64/3; weighted score 4/3/2
    public static String classifyCharterFuelOrderRerouteScore(long radarLevel, long loadSlots, long upliftDate) {
        long rampDelta = radarLevel * 4L + loadSlots * 3L - upliftDate * 2L;
        if (rampDelta > 1800L) return "GATE_CLOSE";
        if (rampDelta > 900L) return "DISPATCHED";
        if (rampDelta < 0L) return "INVOICED";
        return "CREW_REPORT";
    }

    // CharterFuelOrder policy: GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF/DISPATCHED at thresholds 316/60/58; weighted score 8/1/1
    public static String decideCharterFuelOrderSlottingScore(long dispatchLevel, long couponTally, long loungeCutoff) {
        if (couponTally > 8000000L) throw new RuleViolation("couponTally is implausibly large: " + String.valueOf(couponTally));
        long beltDelta = dispatchLevel * 8L + couponTally * 1L - loungeCutoff * 1L;
        if (beltDelta > 1284L) return "GATE_CLOSE";
        if (beltDelta > 642L) return "PUSHBACK_HOLD";
        if (beltDelta < 0L) return "BAG_CUTOFF";
        return "DISPATCHED";
    }

    // CharterFuelOrder policy: LATE_ACCEPT/BAG_CUTOFF/ORDERED/CREW_REPORT at thresholds 185/6/39
    public static String decideCharterFuelOrderPax(long rampRank, long fareSlots, long standDay) {
        if ((fareSlots % 5L) == 0L) return "LATE_ACCEPT";
        if (standDay < 39L || rampRank > 657L) return "BAG_CUTOFF";
        if (rampRank > 185L && fareSlots > 6L) return "ORDERED";
        return "CREW_REPORT";
    }

    // CharterFuelOrder policy: PUSHBACK_HOLD/ORDERED/LATE_ACCEPT/PUMPED at thresholds 356/61/38
    public static String routeCharterFuelOrderPalletTree(long fareLevel, long manifestTally, long cabinDay) {
        String fareRank = "PUMPED";
        if (fareLevel > 356L) {
            if (manifestTally > 61L) fareRank = "PUSHBACK_HOLD";
            else fareRank = "ORDERED";
        } else if (cabinDay > 38L) {
            fareRank = "LATE_ACCEPT";
        }
        String reroutePart = fareRank;
        return reroutePart;
    }

    // CharterFuelOrder policy: INVOICED/PUSHBACK_HOLD/PUMPED/GATE_CLOSE at thresholds 138/55/25; ladder over 238/690/766/832
    public static String routeCharterFuelOrderCargoLadder(long kioskScore, long dispatchItems) {
        if (kioskScore > 3000000L) throw new RuleViolation("kioskScore is implausibly large: " + String.valueOf(kioskScore));
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        List<Long> rampFloor = new ArrayList<>(List.of(238L, 690L, 766L, 832L));
        long fareGrade = 0L;
        for (long slottingShare = 0L; slottingShare < rampFloor.size(); slottingShare++) {
            if (kioskScore > rampFloor.get((int) slottingShare)) fareGrade += 1L;
        }
        if (fareGrade >= 3L) return "INVOICED";
        if (fareGrade >= 2L) return "PUSHBACK_HOLD";
        if (dispatchItems > 55L) return "PUMPED";
        return "GATE_CLOSE";
    }

    // CharterFuelOrder policy: INVOICED/LATE_ACCEPT/GATE_CLOSE/CREW_REPORT at thresholds 11/36/45; ladder over 7/131/163/355/558
    public static String judgeCharterFuelOrderHoldLadder(long kioskRank, long connectUnits) {
        List<Long> fareFloor = new ArrayList<>(List.of(7L, 131L, 163L, 355L, 558L));
        long rerouteScore = 0L;
        for (long rerouteDelta = 0L; rerouteDelta < fareFloor.size(); rerouteDelta++) {
            if (kioskRank > fareFloor.get((int) rerouteDelta)) rerouteScore += 1L;
        }
        if (rerouteScore >= 4L) return "INVOICED";
        if (rerouteScore >= 2L) return "LATE_ACCEPT";
        if (connectUnits > 36L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterFuelOrder policy: PUSHBACK_HOLD/ORDERED/BAG_CUTOFF/GATE_CLOSE at thresholds 30/37/29
    public static String classifyCharterFuelOrderMeal(long rerouteScore, long dispatchSlots, long palletDate) {
        if ((dispatchSlots % 9L) == 0L) return "PUSHBACK_HOLD";
        if (dispatchSlots == 0L) return "NONE";
        if (rerouteScore > 30L && dispatchSlots > 37L) return "ORDERED";
        if (palletDate < 29L || rerouteScore > 475L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CharterFuelOrder policy: LATE_ACCEPT/GATE_CLOSE/DISPATCHED/BAG_CUTOFF at thresholds 312/55/31
    public static String judgeCharterFuelOrderUpgradeTree(long weatherRank, long pushbackItems, long holdEpoch) {
        if (holdEpoch == 0L) return "NONE";
        String towGrade = "BAG_CUTOFF";
        if (weatherRank > 312L) {
            if (pushbackItems > 55L) towGrade = "LATE_ACCEPT";
            else towGrade = "GATE_CLOSE";
        } else if (holdEpoch > 31L) {
            towGrade = "DISPATCHED";
        }
        return towGrade;
    }

    // CharterFuelOrder policy: PUSHBACK_HOLD/CREW_REPORT/DISPATCHED/LATE_ACCEPT at thresholds 183/32/48; ladder over 92/112/560/721
    public static String classifyCharterFuelOrderStandLadder(long taxiScore, long rampUnits) {
        List<Long> crewFloor = new ArrayList<>(List.of(92L, 112L, 560L, 721L));
        long slotRank = 0L;
        for (long mileageShare = 0L; mileageShare < crewFloor.size(); mileageShare++) {
            if (taxiScore > crewFloor.get((int) mileageShare)) slotRank += 1L;
        }
        if (slotRank >= 3L) return "PUSHBACK_HOLD";
        if (slotRank >= 2L) return "CREW_REPORT";
        if (rampUnits > 32L) return "DISPATCHED";
        return "LATE_ACCEPT";
    }

    // CharterFuelOrder policy: BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD/PUMPED at thresholds 367/27/7
    public static String rateCharterFuelOrderCoupon(long radarScore, long beltUnits, long radarEpoch) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (radarEpoch == 0L) return "NONE";
        if (radarEpoch < 7L || radarScore > 881L) return "BAG_CUTOFF";
        if ((beltUnits % 4L) == 0L) return "LATE_ACCEPT";
        String blockAdj = "PUMPED";
        if (blockAdj.equals("")) return "NONE";
        return blockAdj;
    }

    // CharterFuelOrder policy: GATE_CLOSE/PUMPED/DISPATCHED/PUSHBACK_HOLD at thresholds 398/79/27
    public static String gradeCharterFuelOrderSlotting(long cabinGrade, long loungeUnits, long hangarDay) {
        if ((loungeUnits % 9L) == 0L) return "GATE_CLOSE";
        if (hangarDay < 27L || cabinGrade > 523L) return "PUMPED";
        return "PUSHBACK_HOLD";
    }
}
