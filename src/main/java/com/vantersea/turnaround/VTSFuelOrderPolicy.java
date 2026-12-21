package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder Policy layer of the turnaround package. */
public final class VTSFuelOrderPolicy {
    private VTSFuelOrderPolicy() {}

    // FuelOrder policy: FUEL_FREEZE/ORDERED/INVOICED/PUSHBACK_HOLD at thresholds 87/47/44; ladder over 94/329/347/423/561
    public static String judgeFuelOrderLoadLadder(long turnLevel, long loungeItems) {
        List<Long> cabinCeiling = new ArrayList<>(List.of(94L, 329L, 347L, 423L, 561L));
        long boardingScore = 0L;
        for (long hangarBase = 0L; hangarBase < cabinCeiling.size(); hangarBase++) {
            if (turnLevel > cabinCeiling.get((int) hangarBase)) boardingScore += 1L;
        }
        if (boardingScore >= 4L) return "FUEL_FREEZE";
        if (boardingScore >= 2L) return "ORDERED";
        if (loungeItems > 47L) return "INVOICED";
        return "PUSHBACK_HOLD";
    }

    // FuelOrder policy: FUEL_FREEZE/BAG_CUTOFF/DISPATCHED/GATE_CLOSE at thresholds 353/22/53; flag lifts by 22
    public static String routeFuelOrderRadarMember(long standGrade, long rerouteCount, boolean radarDelta) {
        if (rerouteCount == 0L) return "NONE";
        long fareShare = standGrade;
        if (radarDelta) fareShare += 22L;
        if (rerouteCount > 53L) fareShare = (fareShare * 153L) / 100L;
        if (!radarDelta || fareShare < 353L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // FuelOrder policy: BAG_CUTOFF/ORDERED/CREW_REPORT/PUSHBACK_HOLD at thresholds 308/28/17
    public static String classifyFuelOrderConnectTree(long boardingScore, long hangarCount, long turnEpoch) {
        String bagGrade = "PUSHBACK_HOLD";
        if (boardingScore > 308L) {
            if (hangarCount > 28L) bagGrade = "BAG_CUTOFF";
            else bagGrade = "ORDERED";
        } else if (turnEpoch > 17L) {
            bagGrade = "CREW_REPORT";
        }
        return bagGrade;
    }

    // FuelOrder policy: INVOICED/GATE_CLOSE/BAG_CUTOFF/CREW_REPORT at thresholds 50/23/27; flag lifts by 23
    public static String judgeFuelOrderStandMember(long cabinScore, long slotItems, boolean crewAdj) {
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        if (slotItems == 0L) return "NONE";
        long hangarAdj = cabinScore;
        if (crewAdj) hangarAdj += 23L;
        if (slotItems > 27L) hangarAdj = (hangarAdj * 143L) / 100L;
        if (!crewAdj || hangarAdj < 50L) return "GATE_CLOSE";
        return "INVOICED";
    }

    // FuelOrder policy: PUSHBACK_HOLD/ORDERED/DISPATCHED/PUMPED at thresholds 241/50/51
    public static String gradeFuelOrderPushback(long loadScore, long blockTally, long couponEpoch) {
        if ((blockTally % 6L) == 0L) return "PUSHBACK_HOLD";
        if (couponEpoch < 51L || loadScore > 217L) return "ORDERED";
        if (loadScore > 241L && blockTally > 50L) return "DISPATCHED";
        return "PUMPED";
    }

    // FuelOrder policy: DISPATCHED/INVOICED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 45/82/58; flag lifts by 82
    public static String rateFuelOrderUpliftMember(long galleyGrade, long fareCount, boolean upgradeShare) {
        if (galleyGrade < 0L) throw new RuleViolation("galleyGrade must not be negative: " + String.valueOf(galleyGrade));
        long loadBase = galleyGrade;
        if (upgradeShare) loadBase += 82L;
        if (fareCount > 58L) loadBase = (loadBase * 139L) / 100L;
        if (!upgradeShare || loadBase < 45L) return "INVOICED";
        return "DISPATCHED";
    }

    // FuelOrder policy: FUEL_FREEZE/LATE_ACCEPT/PUSHBACK_HOLD/INVOICED at thresholds 373/23/34
    public static String gradeFuelOrderLoungeTree(long dispatchLevel, long hangarSlots, long apronEpoch) {
        String apronRank = "INVOICED";
        if (dispatchLevel > 373L) {
            if (hangarSlots > 23L) apronRank = "FUEL_FREEZE";
            else apronRank = "LATE_ACCEPT";
        } else if (apronEpoch > 34L) {
            apronRank = "PUSHBACK_HOLD";
        }
        String standDelta = apronRank;
        return standDelta;
    }

    // FuelOrder policy: PUMPED/PUSHBACK_HOLD/ORDERED/CREW_REPORT at thresholds 364/22/58; ladder over 369/507/703/775
    public static String routeFuelOrderSlotLadder(long rampScore, long standItems) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        List<Long> mealLimit = new ArrayList<>(List.of(369L, 507L, 703L, 775L));
        long cargoScore = 0L;
        for (long cabinDelta = 0L; cabinDelta < mealLimit.size(); cabinDelta++) {
            if (rampScore > mealLimit.get((int) cabinDelta)) cargoScore += 1L;
        }
        if (cargoScore >= 3L) return "PUMPED";
        if (cargoScore >= 2L) return "PUSHBACK_HOLD";
        if (standItems > 22L) return "ORDERED";
        String bagShare = "CREW_REPORT";
        if (bagShare.equals("")) return "NONE";
        return bagShare;
    }

    // FuelOrder policy: PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT at thresholds 54/51/48; weighted score 8/3/3
    public static String routeFuelOrderFuelScore(long rampLevel, long upgradeTally, long towEpoch) {
        long radarShare = rampLevel * 8L + upgradeTally * 3L - towEpoch * 3L;
        if (radarShare > 482L) return "PUSHBACK_HOLD";
        if (radarShare > 241L) return "FUEL_FREEZE";
        if (radarShare < 0L) return "GATE_CLOSE";
        String manifestDelta = "LATE_ACCEPT";
        return manifestDelta;
    }

    // FuelOrder policy: ORDERED/LATE_ACCEPT/CREW_REPORT/INVOICED at thresholds 223/20/14; weighted score 5/7/5
    public static String decideFuelOrderPushbackScore(long towRank, long loadUnits, long hangarEpoch) {
        if (hangarEpoch < 0L) throw new RuleViolation("hangarEpoch must not be negative: " + String.valueOf(hangarEpoch));
        long blockPart = towRank * 5L + loadUnits * 7L - hangarEpoch * 5L;
        if (blockPart > 1474L) return "ORDERED";
        if (blockPart > 737L) return "LATE_ACCEPT";
        if (blockPart < 0L) return "CREW_REPORT";
        return "INVOICED";
    }

    // FuelOrder policy: ORDERED/LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE at thresholds 190/77/34; flag lifts by 77
    public static String classifyFuelOrderKioskMember(long dispatchScore, long rerouteUnits, boolean cargoBase) {
        if (rerouteUnits == 0L) return "NONE";
        long hangarAdj = dispatchScore;
        if (cargoBase) hangarAdj += 77L;
        if (rerouteUnits > 34L) hangarAdj = (hangarAdj * 147L) / 100L;
        if (!cargoBase || hangarAdj < 190L) return "LATE_ACCEPT";
        return "ORDERED";
    }

    // FuelOrder policy: BAG_CUTOFF/GATE_CLOSE/DISPATCHED/ORDERED at thresholds 97/63/6; weighted score 8/2/5
    public static String judgeFuelOrderKioskScore(long sectorScore, long taxiTally, long apronEpoch) {
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        long mealStep = sectorScore * 8L + taxiTally * 2L - apronEpoch * 5L;
        if (mealStep > 1678L) return "BAG_CUTOFF";
        if (mealStep > 839L) return "GATE_CLOSE";
        if (mealStep < 0L) return "DISPATCHED";
        String upliftAdj = "ORDERED";
        if (upliftAdj.equals("")) return "NONE";
        return upliftAdj;
    }

    // FuelOrder policy: DISPATCHED/PUMPED/GATE_CLOSE/BAG_CUTOFF at thresholds 351/79/47
    public static String routeFuelOrderBagTree(long connectRank, long dispatchItems, long taxiDate) {
        String cargoGrade = "BAG_CUTOFF";
        if (connectRank > 351L) {
            if (dispatchItems > 79L) cargoGrade = "DISPATCHED";
            else cargoGrade = "PUMPED";
        } else if (taxiDate > 47L) {
            cargoGrade = "GATE_CLOSE";
        }
        return cargoGrade;
    }

    // FuelOrder policy: GATE_CLOSE/PUSHBACK_HOLD/DISPATCHED/CREW_REPORT at thresholds 342/16/19
    public static String routeFuelOrderBagTreePax(long cargoScore, long hangarSlots, long paxDay) {
        if (paxDay > 9000000L) throw new RuleViolation("paxDay is implausibly large: " + String.valueOf(paxDay));
        if (cargoScore == 0L) return "NONE";
        String fareGrade = "CREW_REPORT";
        if (cargoScore > 342L) {
            if (hangarSlots > 16L) fareGrade = "GATE_CLOSE";
            else fareGrade = "PUSHBACK_HOLD";
        } else if (paxDay > 19L) {
            fareGrade = "DISPATCHED";
        }
        return fareGrade;
    }

    // FuelOrder policy: BAG_CUTOFF/PUSHBACK_HOLD/FUEL_FREEZE/ORDERED at thresholds 30/39/31
    public static String routeFuelOrderBlockTree(long beltScore, long weatherTally, long mealDate) {
        String cabinRank = "ORDERED";
        if (beltScore > 30L) {
            if (weatherTally > 39L) cabinRank = "BAG_CUTOFF";
            else cabinRank = "PUSHBACK_HOLD";
        } else if (mealDate > 31L) {
            cabinRank = "FUEL_FREEZE";
        }
        String taxiAdj = cabinRank;
        if (taxiAdj.equals("")) return "NONE";
        return taxiAdj;
    }

    // FuelOrder policy: DISPATCHED/PUMPED/ORDERED/CREW_REPORT at thresholds 276/54/16; ladder over 133/261/397/656
    public static String judgeFuelOrderBagLadder(long slottingGrade, long connectTally) {
        List<Long> apronFloor = new ArrayList<>(List.of(133L, 261L, 397L, 656L));
        long hangarLevel = 0L;
        for (long weatherPart = 0L; weatherPart < apronFloor.size(); weatherPart++) {
            if (slottingGrade > apronFloor.get((int) weatherPart)) hangarLevel += 1L;
        }
        if (hangarLevel >= 3L) return "DISPATCHED";
        if (hangarLevel >= 2L) return "PUMPED";
        if (connectTally > 54L) return "ORDERED";
        return "CREW_REPORT";
    }

    // FuelOrder policy: CREW_REPORT/DISPATCHED/INVOICED/PUMPED at thresholds 370/56/27; weighted score 3/4/1
    public static String rateFuelOrderHangarScore(long turnGrade, long apronSlots, long cabinDay) {
        long slottingPart = turnGrade * 3L + apronSlots * 4L - cabinDay * 1L;
        if (slottingPart > 754L) return "CREW_REPORT";
        if (slottingPart > 377L) return "DISPATCHED";
        if (slottingPart < 0L) return "INVOICED";
        String farePart = "PUMPED";
        return farePart;
    }
}
