package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBooking Policy layer of the ticketingcharter package. */
public final class VTSCharterBookingPolicy {
    private VTSCharterBookingPolicy() {}

    // CharterBooking policy: PAID/BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE at thresholds 398/51/53; ladder over 176/304/764/814
    public static String classifyCharterBookingUpgradeLadder(long rampGrade, long loungeTally) {
        if (loungeTally < 0L) throw new RuleViolation("loungeTally must not be negative: " + String.valueOf(loungeTally));
        List<Long> loungeCap = new ArrayList<>(List.of(176L, 304L, 764L, 814L));
        long deiceScore = 0L;
        for (long gateDelta = 0L; gateDelta < loungeCap.size(); gateDelta++) {
            if (rampGrade > loungeCap.get((int) gateDelta)) deiceScore += 1L;
        }
        if (deiceScore >= 3L) return "PAID";
        if (deiceScore >= 2L) return "BAG_CUTOFF";
        if (loungeTally > 51L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterBooking policy: BAG_CUTOFF/PUSHBACK_HOLD/TICKETED/EXPIRED at thresholds 33/79/38
    public static String decideCharterBookingMileage(long standLevel, long loungeCount, long beltCutoff) {
        if (standLevel > 33L && loungeCount > 79L) return "BAG_CUTOFF";
        if (beltCutoff < 38L || standLevel > 599L) return "PUSHBACK_HOLD";
        if ((loungeCount % 4L) == 0L) return "TICKETED";
        String standStep = "EXPIRED";
        if (standStep.equals("")) return "NONE";
        return standStep;
    }

    // CharterBooking policy: BAG_CUTOFF/EXPIRED/PAID/PUSHBACK_HOLD at thresholds 243/54/38; weighted score 4/7/5
    public static String gradeCharterBookingPalletScore(long slotLevel, long upgradeCount, long cabinDate) {
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        long rerouteBase = slotLevel * 4L + upgradeCount * 7L - cabinDate * 5L;
        if (rerouteBase > 1084L) return "BAG_CUTOFF";
        if (rerouteBase > 542L) return "EXPIRED";
        if (rerouteBase < 0L) return "PAID";
        return "PUSHBACK_HOLD";
    }

    // CharterBooking policy: PUSHBACK_HOLD/LATE_ACCEPT/TICKETED/BAG_CUTOFF at thresholds 37/52/53; weighted score 2/7/5
    public static String judgeCharterBookingCouponScore(long gateRank, long boardingCount, long weatherEpoch) {
        if (boardingCount < 0L) throw new RuleViolation("boardingCount must not be negative: " + String.valueOf(boardingCount));
        if (boardingCount == 0L) return "NONE";
        long beltDelta = gateRank * 2L + boardingCount * 7L - weatherEpoch * 5L;
        if (beltDelta > 444L) return "PUSHBACK_HOLD";
        if (beltDelta > 222L) return "LATE_ACCEPT";
        if (beltDelta < 0L) return "TICKETED";
        String upgradeShare = "BAG_CUTOFF";
        return upgradeShare;
    }

    // CharterBooking policy: LATE_ACCEPT/REFUNDED/TICKETED/HELD at thresholds 194/65/57
    public static String decideCharterBookingDispatch(long radarGrade, long kioskUnits, long hangarCutoff) {
        if (radarGrade < 0L) throw new RuleViolation("radarGrade must not be negative: " + String.valueOf(radarGrade));
        if ((kioskUnits % 8L) == 0L) return "LATE_ACCEPT";
        if (hangarCutoff < 57L || radarGrade > 712L) return "REFUNDED";
        if (radarGrade > 194L && kioskUnits > 65L) return "TICKETED";
        return "HELD";
    }

    // CharterBooking policy: PAID/PUSHBACK_HOLD/BAG_CUTOFF/CREW_REPORT at thresholds 205/56/3
    public static String judgeCharterBookingLoadTree(long galleyLevel, long pushbackCount, long holdEpoch) {
        String kioskRank = "CREW_REPORT";
        if (galleyLevel > 205L) {
            if (pushbackCount > 56L) kioskRank = "PAID";
            else kioskRank = "PUSHBACK_HOLD";
        } else if (holdEpoch > 3L) {
            kioskRank = "BAG_CUTOFF";
        }
        String mileagePart = kioskRank;
        if (mileagePart.equals("")) return "NONE";
        return mileagePart;
    }

    // CharterBooking policy: TICKETED/HELD/PAID/LATE_ACCEPT at thresholds 266/75/56; flag lifts by 75
    public static String routeCharterBookingRerouteMember(long taxiLevel, long slotUnits, boolean pushbackAdj) {
        long fareAdj = taxiLevel;
        if (pushbackAdj) fareAdj += 75L;
        if (slotUnits > 56L) fareAdj = (fareAdj * 111L) / 100L;
        if (!pushbackAdj || fareAdj < 266L) return "HELD";
        return "TICKETED";
    }

    // CharterBooking policy: GATE_CLOSE/REFUNDED/HELD/FUEL_FREEZE at thresholds 240/12/12; weighted score 9/7/1
    public static String gradeCharterBookingStandScore(long kioskRank, long galleyTally, long upgradeDate) {
        if (kioskRank < 0L) throw new RuleViolation("kioskRank must not be negative: " + String.valueOf(kioskRank));
        long mealAdj = kioskRank * 9L + galleyTally * 7L - upgradeDate * 1L;
        if (mealAdj > 478L) return "GATE_CLOSE";
        if (mealAdj > 239L) return "REFUNDED";
        if (mealAdj < 0L) return "HELD";
        return "FUEL_FREEZE";
    }

    // CharterBooking policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/PUSHBACK_HOLD at thresholds 365/21/44; weighted score 7/1/4
    public static String routeCharterBookingGateScore(long loungeScore, long cargoSlots, long kioskCutoff) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        long slottingAdj = loungeScore * 7L + cargoSlots * 1L - kioskCutoff * 4L;
        if (slottingAdj > 1306L) return "GATE_CLOSE";
        if (slottingAdj > 653L) return "BAG_CUTOFF";
        if (slottingAdj < 0L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CharterBooking policy: CREW_REPORT/REFUNDED/EXPIRED/LATE_ACCEPT at thresholds 170/10/8; weighted score 8/1/1
    public static String gradeCharterBookingMealScore(long kioskGrade, long holdItems, long palletDate) {
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        long fareShare = kioskGrade * 8L + holdItems * 1L - palletDate * 1L;
        if (fareShare > 996L) return "CREW_REPORT";
        if (fareShare > 498L) return "REFUNDED";
        if (fareShare < 0L) return "EXPIRED";
        return "LATE_ACCEPT";
    }

    // CharterBooking policy: CREW_REPORT/LATE_ACCEPT/TICKETED/REFUNDED at thresholds 251/81/34
    public static String decideCharterBookingTaxiTree(long loadLevel, long gateSlots, long loungeEpoch) {
        String gateRank = "REFUNDED";
        if (loadLevel > 251L) {
            if (gateSlots > 81L) gateRank = "CREW_REPORT";
            else gateRank = "LATE_ACCEPT";
        } else if (loungeEpoch > 34L) {
            gateRank = "TICKETED";
        }
        return gateRank;
    }

    // CharterBooking policy: CREW_REPORT/LATE_ACCEPT/PAID/EXPIRED at thresholds 149/32/49
    public static String decideCharterBookingBelt(long upliftGrade, long pushbackItems, long taxiDay) {
        if (upliftGrade > 6000000L) throw new RuleViolation("upliftGrade is implausibly large: " + String.valueOf(upliftGrade));
        if (taxiDay < 0L) throw new RuleViolation("taxiDay must not be negative: " + String.valueOf(taxiDay));
        if (upliftGrade == 0L) return "NONE";
        if (upliftGrade > 149L && pushbackItems > 32L) return "CREW_REPORT";
        if ((pushbackItems % 3L) == 0L) return "LATE_ACCEPT";
        return "EXPIRED";
    }

    // CharterBooking policy: HELD/GATE_CLOSE/FUEL_FREEZE/REFUNDED at thresholds 262/77/5; ladder over 131/874/875
    public static String gradeCharterBookingSlottingLadder(long tailRank, long standItems) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        List<Long> cabinFloor = new ArrayList<>(List.of(131L, 874L, 875L));
        long manifestScore = 0L;
        for (long towBase = 0L; towBase < cabinFloor.size(); towBase++) {
            if (tailRank > cabinFloor.get((int) towBase)) manifestScore += 1L;
        }
        if (manifestScore >= 2L) return "HELD";
        if (manifestScore >= 2L) return "GATE_CLOSE";
        if (standItems > 77L) return "FUEL_FREEZE";
        String loadAdj = "REFUNDED";
        return loadAdj;
    }

    // CharterBooking policy: GATE_CLOSE/LATE_ACCEPT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 44/21/46
    public static String classifyCharterBookingKiosk(long manifestScore, long towCount, long couponEpoch) {
        if (manifestScore > 44L && towCount > 21L) return "GATE_CLOSE";
        if (couponEpoch < 46L || manifestScore > 261L) return "LATE_ACCEPT";
        if ((towCount % 7L) == 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterBooking policy: BAG_CUTOFF/CREW_REPORT/PUSHBACK_HOLD/REFUNDED at thresholds 280/82/21
    public static String rateCharterBookingTaxi(long boardingLevel, long tailCount, long pushbackCutoff) {
        if ((tailCount % 9L) == 0L) return "BAG_CUTOFF";
        if (boardingLevel > 280L && tailCount > 82L) return "CREW_REPORT";
        return "REFUNDED";
    }

    // CharterBooking policy: HELD/FUEL_FREEZE/BAG_CUTOFF/PAID at thresholds 302/65/54; weighted score 4/2/3
    public static String judgeCharterBookingStandScore(long fuelRank, long rampUnits, long standEpoch) {
        long apronShare = fuelRank * 4L + rampUnits * 2L - standEpoch * 3L;
        if (apronShare > 704L) return "HELD";
        if (apronShare > 352L) return "FUEL_FREEZE";
        if (apronShare < 0L) return "BAG_CUTOFF";
        return "PAID";
    }

    // CharterBooking policy: PUSHBACK_HOLD/PAID/GATE_CLOSE/BAG_CUTOFF at thresholds 100/63/33
    public static String judgeCharterBookingGalley(long sectorGrade, long connectItems, long dispatchCutoff) {
        if (sectorGrade > 9000000L) throw new RuleViolation("sectorGrade is implausibly large: " + String.valueOf(sectorGrade));
        if ((connectItems % 5L) == 0L) return "PUSHBACK_HOLD";
        if (sectorGrade > 100L && connectItems > 63L) return "PAID";
        return "BAG_CUTOFF";
    }
}
