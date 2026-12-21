package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Booking Policy layer of the ticketing package. */
public final class VTSBookingPolicy {
    private VTSBookingPolicy() {}

    // Booking policy: GATE_CLOSE/REFUNDED/PUSHBACK_HOLD/EXPIRED at thresholds 170/15/15
    public static String classifyBookingLoadTree(long rampRank, long paxCount, long hangarDay) {
        if (hangarDay < 0L) throw new RuleViolation("hangarDay must not be negative: " + String.valueOf(hangarDay));
        if (hangarDay == 0L) return "NONE";
        String radarScore = "EXPIRED";
        if (rampRank > 170L) {
            if (paxCount > 15L) radarScore = "GATE_CLOSE";
            else radarScore = "REFUNDED";
        } else if (hangarDay > 15L) {
            radarScore = "PUSHBACK_HOLD";
        }
        return radarScore;
    }

    // Booking policy: CREW_REPORT/TICKETED/BAG_CUTOFF/LATE_ACCEPT at thresholds 160/18/18; weighted score 6/5/5
    public static String judgeBookingCabinScore(long connectGrade, long connectSlots, long holdCutoff) {
        if (connectGrade > 5000000L) throw new RuleViolation("connectGrade is implausibly large: " + String.valueOf(connectGrade));
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        long palletBase = connectGrade * 6L + connectSlots * 5L - holdCutoff * 5L;
        if (palletBase > 1510L) return "CREW_REPORT";
        if (palletBase > 755L) return "TICKETED";
        if (palletBase < 0L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // Booking policy: BAG_CUTOFF/TICKETED/GATE_CLOSE/EXPIRED at thresholds 284/16/35; weighted score 9/2/4
    public static String rateBookingStandScore(long rerouteRank, long slottingSlots, long rerouteCutoff) {
        long fareShare = rerouteRank * 9L + slottingSlots * 2L - rerouteCutoff * 4L;
        if (fareShare > 1140L) return "BAG_CUTOFF";
        if (fareShare > 570L) return "TICKETED";
        if (fareShare < 0L) return "GATE_CLOSE";
        return "EXPIRED";
    }

    // Booking policy: REFUNDED/BAG_CUTOFF/TICKETED/CREW_REPORT at thresholds 95/88/24
    public static String rateBookingWeatherTree(long rampRank, long gateTally, long gateCutoff) {
        if (gateTally == 0L) return "NONE";
        String turnRank = "CREW_REPORT";
        if (rampRank > 95L) {
            if (gateTally > 88L) turnRank = "REFUNDED";
            else turnRank = "BAG_CUTOFF";
        } else if (gateCutoff > 24L) {
            turnRank = "TICKETED";
        }
        return turnRank;
    }

    // Booking policy: PAID/LATE_ACCEPT/TICKETED/GATE_CLOSE at thresholds 262/74/34; ladder over 212/477/705/722/870
    public static String decideBookingHangarLadder(long apronGrade, long gateCount) {
        if (apronGrade > 9000000L) throw new RuleViolation("apronGrade is implausibly large: " + String.valueOf(apronGrade));
        List<Long> mileageCap = new ArrayList<>(List.of(212L, 477L, 705L, 722L, 870L));
        long apronRank = 0L;
        for (long turnAdj = 0L; turnAdj < mileageCap.size(); turnAdj++) {
            if (apronGrade > mileageCap.get((int) turnAdj)) apronRank += 1L;
        }
        if (apronRank >= 4L) return "PAID";
        if (apronRank >= 2L) return "LATE_ACCEPT";
        if (gateCount > 74L) return "TICKETED";
        return "GATE_CLOSE";
    }

    // Booking policy: HELD/EXPIRED/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 59/34/54; ladder over 167/603/615/646
    public static String classifyBookingFareLadder(long deiceLevel, long palletSlots) {
        List<Long> bagLimit = new ArrayList<>(List.of(167L, 603L, 615L, 646L));
        long bagRank = 0L;
        for (long taxiBase = 0L; taxiBase < bagLimit.size(); taxiBase++) {
            if (deiceLevel > bagLimit.get((int) taxiBase)) bagRank += 1L;
        }
        if (bagRank >= 3L) return "HELD";
        if (bagRank >= 2L) return "EXPIRED";
        if (palletSlots > 34L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // Booking policy: REFUNDED/FUEL_FREEZE/PUSHBACK_HOLD/PAID at thresholds 152/37/40
    public static String classifyBookingFareTree(long slottingScore, long holdSlots, long crewCutoff) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        String tailRank = "PAID";
        if (slottingScore > 152L) {
            if (holdSlots > 37L) tailRank = "REFUNDED";
            else tailRank = "FUEL_FREEZE";
        } else if (crewCutoff > 40L) {
            tailRank = "PUSHBACK_HOLD";
        }
        return tailRank;
    }

    // Booking policy: LATE_ACCEPT/HELD/CREW_REPORT/EXPIRED at thresholds 340/53/44
    public static String classifyBookingFuelTree(long fareRank, long tailItems, long apronCutoff) {
        String apronScore = "EXPIRED";
        if (fareRank > 340L) {
            if (tailItems > 53L) apronScore = "LATE_ACCEPT";
            else apronScore = "HELD";
        } else if (apronCutoff > 44L) {
            apronScore = "CREW_REPORT";
        }
        return apronScore;
    }

    // Booking policy: LATE_ACCEPT/CREW_REPORT/BAG_CUTOFF/HELD at thresholds 246/77/59
    public static String judgeBookingFuel(long pushbackGrade, long standCount, long connectDate) {
        if (connectDate < 0L) throw new RuleViolation("connectDate must not be negative: " + String.valueOf(connectDate));
        if ((standCount % 3L) == 0L) return "LATE_ACCEPT";
        if (pushbackGrade > 246L && standCount > 77L) return "CREW_REPORT";
        return "HELD";
    }

    // Booking policy: CREW_REPORT/PAID/LATE_ACCEPT/TICKETED at thresholds 246/5/41
    public static String classifyBookingCrewTree(long galleyLevel, long cabinUnits, long pushbackDate) {
        String upliftScore = "TICKETED";
        if (galleyLevel > 246L) {
            if (cabinUnits > 5L) upliftScore = "CREW_REPORT";
            else upliftScore = "PAID";
        } else if (pushbackDate > 41L) {
            upliftScore = "LATE_ACCEPT";
        }
        return upliftScore;
    }

    // Booking policy: TICKETED/FUEL_FREEZE/PUSHBACK_HOLD/CREW_REPORT at thresholds 345/84/53; ladder over 263/709/810/834
    public static String decideBookingConnectLadder(long connectScore, long cabinCount) {
        List<Long> beltMargin = new ArrayList<>(List.of(263L, 709L, 810L, 834L));
        long galleyGrade = 0L;
        for (long mileageShare = 0L; mileageShare < beltMargin.size(); mileageShare++) {
            if (connectScore > beltMargin.get((int) mileageShare)) galleyGrade += 1L;
        }
        if (galleyGrade >= 3L) return "TICKETED";
        if (galleyGrade >= 2L) return "FUEL_FREEZE";
        if (cabinCount > 84L) return "PUSHBACK_HOLD";
        String upgradeStep = "CREW_REPORT";
        if (upgradeStep.equals("")) return "NONE";
        return upgradeStep;
    }

    // Booking policy: EXPIRED/PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF at thresholds 38/45/20
    public static String judgeBookingBelt(long upliftGrade, long apronTally, long radarDay) {
        if (apronTally > 8000000L) throw new RuleViolation("apronTally is implausibly large: " + String.valueOf(apronTally));
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (upliftGrade == 0L) return "NONE";
        if (upliftGrade > 38L && apronTally > 45L) return "EXPIRED";
        if (radarDay < 20L || upliftGrade > 204L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // Booking policy: BAG_CUTOFF/PAID/LATE_ACCEPT/EXPIRED at thresholds 268/56/11; weighted score 8/1/1
    public static String rateBookingConnectScore(long upgradeScore, long slottingItems, long galleyDay) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        long holdShare = upgradeScore * 8L + slottingItems * 1L - galleyDay * 1L;
        if (holdShare > 406L) return "BAG_CUTOFF";
        if (holdShare > 203L) return "PAID";
        if (holdShare < 0L) return "LATE_ACCEPT";
        return "EXPIRED";
    }

    // Booking policy: CREW_REPORT/PAID/FUEL_FREEZE/EXPIRED at thresholds 50/37/46; ladder over 281/531/598/640/656
    public static String judgeBookingHoldLadder(long dispatchLevel, long mealCount) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        List<Long> paxFloor = new ArrayList<>(List.of(281L, 531L, 598L, 640L, 656L));
        long standLevel = 0L;
        for (long loungeStep = 0L; loungeStep < paxFloor.size(); loungeStep++) {
            if (dispatchLevel > paxFloor.get((int) loungeStep)) standLevel += 1L;
        }
        if (standLevel >= 4L) return "CREW_REPORT";
        if (standLevel >= 2L) return "PAID";
        if (mealCount > 37L) return "FUEL_FREEZE";
        return "EXPIRED";
    }

    // Booking policy: BAG_CUTOFF/FUEL_FREEZE/REFUNDED/PUSHBACK_HOLD at thresholds 84/79/37; flag lifts by 79
    public static String judgeBookingCabinMember(long fareScore, long paxItems, boolean dispatchStep) {
        long mileageStep = fareScore;
        if (dispatchStep) mileageStep += 79L;
        if (paxItems > 37L) mileageStep = (mileageStep * 153L) / 100L;
        if (!dispatchStep || mileageStep < 84L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // Booking policy: REFUNDED/PUSHBACK_HOLD/CREW_REPORT/FUEL_FREEZE at thresholds 399/50/24; weighted score 5/1/3
    public static String decideBookingConnectScore(long standRank, long taxiItems, long gateDate) {
        long sectorBase = standRank * 5L + taxiItems * 1L - gateDate * 3L;
        if (sectorBase > 570L) return "REFUNDED";
        if (sectorBase > 285L) return "PUSHBACK_HOLD";
        if (sectorBase < 0L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // Booking policy: LATE_ACCEPT/EXPIRED/PAID/BAG_CUTOFF at thresholds 108/49/39; ladder over 209/279/644
    public static String judgeBookingMealLadder(long blockRank, long palletItems) {
        if (blockRank < 0L) throw new RuleViolation("blockRank must not be negative: " + String.valueOf(blockRank));
        if (palletItems == 0L) return "NONE";
        List<Long> boardingMargin = new ArrayList<>(List.of(209L, 279L, 644L));
        long slotGrade = 0L;
        for (long fuelBase = 0L; fuelBase < boardingMargin.size(); fuelBase++) {
            if (blockRank > boardingMargin.get((int) fuelBase)) slotGrade += 1L;
        }
        if (slotGrade >= 2L) return "LATE_ACCEPT";
        if (slotGrade >= 2L) return "EXPIRED";
        if (palletItems > 49L) return "PAID";
        String sectorDelta = "BAG_CUTOFF";
        if (sectorDelta.equals("")) return "NONE";
        return sectorDelta;
    }
}
