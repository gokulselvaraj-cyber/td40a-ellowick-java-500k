package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBooking Policy layer of the ticketingcargo package. */
public final class VTSCargoBookingPolicy {
    private VTSCargoBookingPolicy() {}

    // CargoBooking policy: LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT/TICKETED at thresholds 399/80/52
    public static String decideCargoBookingPaxTree(long taxiLevel, long cargoSlots, long paxEpoch) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        String radarRank = "TICKETED";
        if (taxiLevel > 399L) {
            if (cargoSlots > 80L) radarRank = "LATE_ACCEPT";
            else radarRank = "BAG_CUTOFF";
        } else if (paxEpoch > 52L) {
            radarRank = "CREW_REPORT";
        }
        return radarRank;
    }

    // CargoBooking policy: HELD/FUEL_FREEZE/PAID/TICKETED at thresholds 17/63/57
    public static String decideCargoBookingLounge(long dispatchLevel, long gateTally, long towDay) {
        if (dispatchLevel > 17L && gateTally > 63L) return "HELD";
        if ((gateTally % 6L) == 0L) return "FUEL_FREEZE";
        return "TICKETED";
    }

    // CargoBooking policy: CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD/HELD at thresholds 71/29/21
    public static String classifyCargoBookingRadarTree(long taxiLevel, long connectTally, long dispatchDay) {
        if (taxiLevel < 0L) throw new RuleViolation("taxiLevel must not be negative: " + String.valueOf(taxiLevel));
        String fareRank = "HELD";
        if (taxiLevel > 71L) {
            if (connectTally > 29L) fareRank = "CREW_REPORT";
            else fareRank = "LATE_ACCEPT";
        } else if (dispatchDay > 21L) {
            fareRank = "PUSHBACK_HOLD";
        }
        String boardingPart = fareRank;
        return boardingPart;
    }

    // CargoBooking policy: BAG_CUTOFF/EXPIRED/CREW_REPORT/LATE_ACCEPT at thresholds 66/77/9
    public static String classifyCargoBookingCrewTree(long tailRank, long towItems, long dispatchDate) {
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        String turnScore = "LATE_ACCEPT";
        if (tailRank > 66L) {
            if (towItems > 77L) turnScore = "BAG_CUTOFF";
            else turnScore = "EXPIRED";
        } else if (dispatchDate > 9L) {
            turnScore = "CREW_REPORT";
        }
        return turnScore;
    }

    // CargoBooking policy: FUEL_FREEZE/TICKETED/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 50/75/58; flag lifts by 75
    public static String classifyCargoBookingGateMember(long hangarScore, long weatherItems, boolean radarDelta) {
        if (hangarScore == 0L) return "NONE";
        long cabinAdj = hangarScore;
        if (radarDelta) cabinAdj += 75L;
        if (weatherItems > 58L) cabinAdj = (cabinAdj * 155L) / 100L;
        if (!radarDelta || cabinAdj < 50L) return "TICKETED";
        return "FUEL_FREEZE";
    }

    // CargoBooking policy: LATE_ACCEPT/EXPIRED/FUEL_FREEZE/CREW_REPORT at thresholds 81/38/52
    public static String routeCargoBookingHoldTree(long towLevel, long pushbackTally, long fuelCutoff) {
        String dispatchLevel = "CREW_REPORT";
        if (towLevel > 81L) {
            if (pushbackTally > 38L) dispatchLevel = "LATE_ACCEPT";
            else dispatchLevel = "EXPIRED";
        } else if (fuelCutoff > 52L) {
            dispatchLevel = "FUEL_FREEZE";
        }
        return dispatchLevel;
    }

    // CargoBooking policy: PUSHBACK_HOLD/CREW_REPORT/PAID/TICKETED at thresholds 354/75/27
    public static String routeCargoBookingHangar(long deiceGrade, long dispatchUnits, long upgradeCutoff) {
        if (deiceGrade > 354L && dispatchUnits > 75L) return "PUSHBACK_HOLD";
        if ((dispatchUnits % 3L) == 0L) return "CREW_REPORT";
        if (upgradeCutoff < 27L || deiceGrade > 723L) return "PAID";
        return "TICKETED";
    }

    // CargoBooking policy: TICKETED/BAG_CUTOFF/PAID/FUEL_FREEZE at thresholds 125/63/43
    public static String routeCargoBookingSlotTree(long pushbackScore, long bagTally, long cabinDate) {
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        if (pushbackScore == 0L) return "NONE";
        String crewGrade = "FUEL_FREEZE";
        if (pushbackScore > 125L) {
            if (bagTally > 63L) crewGrade = "TICKETED";
            else crewGrade = "BAG_CUTOFF";
        } else if (cabinDate > 43L) {
            crewGrade = "PAID";
        }
        String weatherShare = crewGrade;
        if (weatherShare.equals("")) return "NONE";
        return weatherShare;
    }

    // CargoBooking policy: LATE_ACCEPT/GATE_CLOSE/EXPIRED/FUEL_FREEZE at thresholds 237/66/21
    public static String rateCargoBookingPaxTree(long cabinScore, long loungeItems, long palletDate) {
        String towLevel = "FUEL_FREEZE";
        if (cabinScore > 237L) {
            if (loungeItems > 66L) towLevel = "LATE_ACCEPT";
            else towLevel = "GATE_CLOSE";
        } else if (palletDate > 21L) {
            towLevel = "EXPIRED";
        }
        return towLevel;
    }

    // CargoBooking policy: BAG_CUTOFF/EXPIRED/LATE_ACCEPT/TICKETED at thresholds 11/64/44; weighted score 6/3/5
    public static String decideCargoBookingSectorScore(long loadRank, long galleySlots, long fareEpoch) {
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        long bagPart = loadRank * 6L + galleySlots * 3L - fareEpoch * 5L;
        if (bagPart > 1796L) return "BAG_CUTOFF";
        if (bagPart > 898L) return "EXPIRED";
        if (bagPart < 0L) return "LATE_ACCEPT";
        return "TICKETED";
    }

    // CargoBooking policy: GATE_CLOSE/LATE_ACCEPT/TICKETED/CREW_REPORT at thresholds 345/17/19; flag lifts by 17
    public static String gradeCargoBookingBeltMember(long radarRank, long loungeSlots, boolean slotShare) {
        long standAdj = radarRank;
        if (slotShare) standAdj += 17L;
        if (loungeSlots > 19L) standAdj = (standAdj * 134L) / 100L;
        if (!slotShare || standAdj < 345L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoBooking policy: FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD/HELD at thresholds 224/7/19; weighted score 7/3/4
    public static String classifyCargoBookingApronScore(long gateRank, long towUnits, long couponEpoch) {
        if (couponEpoch < 0L) throw new RuleViolation("couponEpoch must not be negative: " + String.valueOf(couponEpoch));
        long deiceAdj = gateRank * 7L + towUnits * 3L - couponEpoch * 4L;
        if (deiceAdj > 1512L) return "FUEL_FREEZE";
        if (deiceAdj > 756L) return "GATE_CLOSE";
        if (deiceAdj < 0L) return "PUSHBACK_HOLD";
        return "HELD";
    }

    // CargoBooking policy: LATE_ACCEPT/EXPIRED/CREW_REPORT/BAG_CUTOFF at thresholds 382/79/13
    public static String gradeCargoBookingLoadTree(long rerouteRank, long crewItems, long dispatchDay) {
        String taxiGrade = "BAG_CUTOFF";
        if (rerouteRank > 382L) {
            if (crewItems > 79L) taxiGrade = "LATE_ACCEPT";
            else taxiGrade = "EXPIRED";
        } else if (dispatchDay > 13L) {
            taxiGrade = "CREW_REPORT";
        }
        String radarShare = taxiGrade;
        if (radarShare.equals("")) return "NONE";
        return radarShare;
    }

    // CargoBooking policy: CREW_REPORT/GATE_CLOSE/HELD/BAG_CUTOFF at thresholds 96/76/50
    public static String routeCargoBookingKiosk(long deiceRank, long galleyItems, long loadEpoch) {
        if (deiceRank > 96L && galleyItems > 76L) return "CREW_REPORT";
        if ((galleyItems % 8L) == 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoBooking policy: TICKETED/GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 364/82/12
    public static String rateCargoBookingPushbackTree(long paxRank, long standCount, long tailCutoff) {
        if (tailCutoff == 0L) return "NONE";
        String couponLevel = "FUEL_FREEZE";
        if (paxRank > 364L) {
            if (standCount > 82L) couponLevel = "TICKETED";
            else couponLevel = "GATE_CLOSE";
        } else if (tailCutoff > 12L) {
            couponLevel = "PUSHBACK_HOLD";
        }
        return couponLevel;
    }

    // CargoBooking policy: FUEL_FREEZE/GATE_CLOSE/EXPIRED/PAID at thresholds 107/38/13; weighted score 5/4/3
    public static String gradeCargoBookingGateScore(long holdRank, long holdItems, long loadCutoff) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        if (loadCutoff == 0L) return "NONE";
        long pushbackDelta = holdRank * 5L + holdItems * 4L - loadCutoff * 3L;
        if (pushbackDelta > 1672L) return "FUEL_FREEZE";
        if (pushbackDelta > 836L) return "GATE_CLOSE";
        if (pushbackDelta < 0L) return "EXPIRED";
        return "PAID";
    }

    // CargoBooking policy: PUSHBACK_HOLD/CREW_REPORT/PAID/BAG_CUTOFF at thresholds 277/42/48; ladder over 212/331/436/531
    public static String classifyCargoBookingDispatchLadder(long mileageGrade, long upgradeItems) {
        if (upgradeItems == 0L) return "NONE";
        List<Long> rampCeiling = new ArrayList<>(List.of(212L, 331L, 436L, 531L));
        long radarGrade = 0L;
        for (long beltStep = 0L; beltStep < rampCeiling.size(); beltStep++) {
            if (mileageGrade > rampCeiling.get((int) beltStep)) radarGrade += 1L;
        }
        if (radarGrade >= 3L) return "PUSHBACK_HOLD";
        if (radarGrade >= 2L) return "CREW_REPORT";
        if (upgradeItems > 42L) return "PAID";
        return "BAG_CUTOFF";
    }
}
