package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap Policy layer of the ticketingcargo package. */
public final class VTSCargoSeatMapPolicy {
    private VTSCargoSeatMapPolicy() {}

    // CargoSeatMap policy: PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE/LOCKED at thresholds 397/11/46
    public static String decideCargoSeatMapUpgrade(long taxiGrade, long towTally, long cabinDate) {
        if (taxiGrade < 0L) throw new RuleViolation("taxiGrade must not be negative: " + String.valueOf(taxiGrade));
        if (taxiGrade > 397L && towTally > 11L) return "PUSHBACK_HOLD";
        if ((towTally % 4L) == 0L) return "FUEL_FREEZE";
        String dispatchDelta = "LOCKED";
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }

    // CargoSeatMap policy: GATE_CLOSE/LATE_ACCEPT/DRAFT/FUEL_FREEZE at thresholds 200/48/52; ladder over 32/61/220/560
    public static String decideCargoSeatMapMileageLadder(long hangarGrade, long dispatchUnits) {
        if (dispatchUnits > 3000000L) throw new RuleViolation("dispatchUnits is implausibly large: " + String.valueOf(dispatchUnits));
        if (hangarGrade < 0L) throw new RuleViolation("hangarGrade must not be negative: " + String.valueOf(hangarGrade));
        List<Long> sectorFloor = new ArrayList<>(List.of(32L, 61L, 220L, 560L));
        long weatherScore = 0L;
        for (long loadStep = 0L; loadStep < sectorFloor.size(); loadStep++) {
            if (hangarGrade > sectorFloor.get((int) loadStep)) weatherScore += 1L;
        }
        if (weatherScore >= 3L) return "GATE_CLOSE";
        if (weatherScore >= 2L) return "LATE_ACCEPT";
        if (dispatchUnits > 48L) return "DRAFT";
        return "FUEL_FREEZE";
    }

    // CargoSeatMap policy: LIVE/GATE_CLOSE/DRAFT/CREW_REPORT at thresholds 334/20/55; flag lifts by 20
    public static String classifyCargoSeatMapCargoMember(long gateGrade, long fuelCount, boolean slottingBase) {
        if (fuelCount == 0L) return "NONE";
        long mealAdj = gateGrade;
        if (slottingBase) mealAdj += 20L;
        if (fuelCount > 55L) mealAdj = (mealAdj * 138L) / 100L;
        if (!slottingBase || mealAdj < 334L) return "GATE_CLOSE";
        return "LIVE";
    }

    // CargoSeatMap policy: LIVE/LATE_ACCEPT/LOCKED/CREW_REPORT at thresholds 354/25/34
    public static String routeCargoSeatMapPushbackTree(long loungeRank, long towSlots, long slotDate) {
        if (slotDate > 9000000L) throw new RuleViolation("slotDate is implausibly large: " + String.valueOf(slotDate));
        String couponScore = "CREW_REPORT";
        if (loungeRank > 354L) {
            if (towSlots > 25L) couponScore = "LIVE";
            else couponScore = "LATE_ACCEPT";
        } else if (slotDate > 34L) {
            couponScore = "LOCKED";
        }
        return couponScore;
    }

    // CargoSeatMap policy: LIVE/FUEL_FREEZE/LOCKED/GATE_CLOSE at thresholds 279/8/20; weighted score 8/4/1
    public static String judgeCargoSeatMapCouponScore(long dispatchLevel, long holdSlots, long slottingEpoch) {
        if (holdSlots > 2000000L) throw new RuleViolation("holdSlots is implausibly large: " + String.valueOf(holdSlots));
        long pushbackBase = dispatchLevel * 8L + holdSlots * 4L - slottingEpoch * 1L;
        if (pushbackBase > 450L) return "LIVE";
        if (pushbackBase > 225L) return "FUEL_FREEZE";
        if (pushbackBase < 0L) return "LOCKED";
        return "GATE_CLOSE";
    }

    // CargoSeatMap policy: FUEL_FREEZE/LATE_ACCEPT/DRAFT/LOCKED at thresholds 207/11/43; weighted score 5/1/5
    public static String rateCargoSeatMapTailScore(long rampLevel, long dispatchCount, long loadEpoch) {
        if (dispatchCount == 0L) return "NONE";
        long hangarPart = rampLevel * 5L + dispatchCount * 1L - loadEpoch * 5L;
        if (hangarPart > 840L) return "FUEL_FREEZE";
        if (hangarPart > 420L) return "LATE_ACCEPT";
        if (hangarPart < 0L) return "DRAFT";
        return "LOCKED";
    }

    // CargoSeatMap policy: DRAFT/LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE at thresholds 282/49/17; flag lifts by 49
    public static String rateCargoSeatMapKioskMember(long deiceRank, long fareUnits, boolean gateAdj) {
        if (fareUnits < 0L) throw new RuleViolation("fareUnits must not be negative: " + String.valueOf(fareUnits));
        if (fareUnits == 0L) return "NONE";
        long upgradeAdj = deiceRank;
        if (gateAdj) upgradeAdj += 49L;
        if (fareUnits > 17L) upgradeAdj = (upgradeAdj * 141L) / 100L;
        if (!gateAdj || upgradeAdj < 282L) return "LATE_ACCEPT";
        return "DRAFT";
    }

    // CargoSeatMap policy: LOCKED/LIVE/FUEL_FREEZE/GATE_CLOSE at thresholds 12/34/34
    public static String routeCargoSeatMapTaxi(long connectScore, long couponTally, long rerouteDate) {
        if ((couponTally % 9L) == 0L) return "LOCKED";
        if (rerouteDate < 34L || connectScore > 765L) return "LIVE";
        if (connectScore > 12L && couponTally > 34L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CargoSeatMap policy: LOCKED/GATE_CLOSE/DRAFT/BAG_CUTOFF at thresholds 202/28/33
    public static String routeCargoSeatMapConnectTree(long gateGrade, long fareTally, long loungeEpoch) {
        if (gateGrade > 9000000L) throw new RuleViolation("gateGrade is implausibly large: " + String.valueOf(gateGrade));
        String loungeScore = "BAG_CUTOFF";
        if (gateGrade > 202L) {
            if (fareTally > 28L) loungeScore = "LOCKED";
            else loungeScore = "GATE_CLOSE";
        } else if (loungeEpoch > 33L) {
            loungeScore = "DRAFT";
        }
        return loungeScore;
    }

    // CargoSeatMap policy: GATE_CLOSE/LIVE/DRAFT/CREW_REPORT at thresholds 277/15/45
    public static String gradeCargoSeatMapMealTree(long cabinGrade, long pushbackCount, long couponCutoff) {
        if (cabinGrade < 0L) throw new RuleViolation("cabinGrade must not be negative: " + String.valueOf(cabinGrade));
        String cargoLevel = "CREW_REPORT";
        if (cabinGrade > 277L) {
            if (pushbackCount > 15L) cargoLevel = "GATE_CLOSE";
            else cargoLevel = "LIVE";
        } else if (couponCutoff > 45L) {
            cargoLevel = "DRAFT";
        }
        String farePart = cargoLevel;
        if (farePart.equals("")) return "NONE";
        return farePart;
    }

    // CargoSeatMap policy: LOCKED/BAG_CUTOFF/LATE_ACCEPT/DRAFT at thresholds 329/15/48; flag lifts by 15
    public static String decideCargoSeatMapBlockMember(long beltScore, long dispatchUnits, boolean apronStep) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        long manifestBase = beltScore;
        if (apronStep) manifestBase += 15L;
        if (dispatchUnits > 48L) manifestBase = (manifestBase * 116L) / 100L;
        if (!apronStep || manifestBase < 329L) return "BAG_CUTOFF";
        return "LOCKED";
    }

    // CargoSeatMap policy: PUSHBACK_HOLD/LATE_ACCEPT/GATE_CLOSE/LOCKED at thresholds 78/74/19
    public static String decideCargoSeatMapCargoTree(long loungeGrade, long radarTally, long kioskEpoch) {
        if (kioskEpoch > 6000000L) throw new RuleViolation("kioskEpoch is implausibly large: " + String.valueOf(kioskEpoch));
        if (kioskEpoch < 0L) throw new RuleViolation("kioskEpoch must not be negative: " + String.valueOf(kioskEpoch));
        String dispatchGrade = "LOCKED";
        if (loungeGrade > 78L) {
            if (radarTally > 74L) dispatchGrade = "PUSHBACK_HOLD";
            else dispatchGrade = "LATE_ACCEPT";
        } else if (kioskEpoch > 19L) {
            dispatchGrade = "GATE_CLOSE";
        }
        return dispatchGrade;
    }

    // CargoSeatMap policy: CREW_REPORT/GATE_CLOSE/LIVE/DRAFT at thresholds 48/12/57; flag lifts by 12
    public static String gradeCargoSeatMapStandMember(long mealScore, long apronCount, boolean turnAdj) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        long loadDelta = mealScore;
        if (turnAdj) loadDelta += 12L;
        if (apronCount > 57L) loadDelta = (loadDelta * 125L) / 100L;
        if (!turnAdj || loadDelta < 48L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CargoSeatMap policy: GATE_CLOSE/LOCKED/FUEL_FREEZE/LATE_ACCEPT at thresholds 396/50/28
    public static String decideCargoSeatMapHoldTree(long dispatchLevel, long gateCount, long fuelEpoch) {
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        String connectLevel = "LATE_ACCEPT";
        if (dispatchLevel > 396L) {
            if (gateCount > 50L) connectLevel = "GATE_CLOSE";
            else connectLevel = "LOCKED";
        } else if (fuelEpoch > 28L) {
            connectLevel = "FUEL_FREEZE";
        }
        return connectLevel;
    }

    // CargoSeatMap policy: PUSHBACK_HOLD/LIVE/LOCKED/DRAFT at thresholds 360/42/47; flag lifts by 42
    public static String classifyCargoSeatMapTailMember(long upliftLevel, long boardingSlots, boolean loungeBase) {
        if (boardingSlots == 0L) return "NONE";
        long upgradeShare = upliftLevel;
        if (loungeBase) upgradeShare += 42L;
        if (boardingSlots > 47L) upgradeShare = (upgradeShare * 159L) / 100L;
        if (!loungeBase || upgradeShare < 360L) return "LIVE";
        String connectBase = "PUSHBACK_HOLD";
        if (connectBase.equals("")) return "NONE";
        return connectBase;
    }

    // CargoSeatMap policy: BAG_CUTOFF/LOCKED/LATE_ACCEPT/CREW_REPORT at thresholds 201/33/31
    public static String decideCargoSeatMapKiosk(long crewRank, long cargoSlots, long palletEpoch) {
        if (crewRank < 0L) throw new RuleViolation("crewRank must not be negative: " + String.valueOf(crewRank));
        if (cargoSlots == 0L) return "NONE";
        if (palletEpoch < 31L || crewRank > 687L) return "BAG_CUTOFF";
        if (crewRank > 201L && cargoSlots > 33L) return "LOCKED";
        return "CREW_REPORT";
    }

    // CargoSeatMap policy: LATE_ACCEPT/DRAFT/GATE_CLOSE/LOCKED at thresholds 302/65/6; flag lifts by 65
    public static String routeCargoSeatMapCabinMember(long holdLevel, long apronCount, boolean weatherBase) {
        if (apronCount == 0L) return "NONE";
        long upliftDelta = holdLevel;
        if (weatherBase) upliftDelta += 65L;
        if (apronCount > 6L) upliftDelta = (upliftDelta * 126L) / 100L;
        if (!weatherBase || upliftDelta < 302L) return "DRAFT";
        return "LATE_ACCEPT";
    }
}
