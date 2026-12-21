package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket Policy layer of the ticketingcargo package. */
public final class VTSCargoETicketPolicy {
    private VTSCargoETicketPolicy() {}

    // CargoETicket policy: OPEN/LATE_ACCEPT/FUEL_FREEZE/GATE_CLOSE at thresholds 91/83/38
    public static String judgeCargoETicketGalley(long crewRank, long slottingUnits, long cabinEpoch) {
        if (crewRank < 0L) throw new RuleViolation("crewRank must not be negative: " + String.valueOf(crewRank));
        if ((slottingUnits % 9L) == 0L) return "OPEN";
        if (cabinEpoch < 38L || crewRank > 754L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoETicket policy: VOID/FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT at thresholds 223/10/25; ladder over 188/361/416/608/692
    public static String classifyCargoETicketGalleyLadder(long dispatchLevel, long kioskItems) {
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        if (kioskItems == 0L) return "NONE";
        List<Long> slotFloor = new ArrayList<>(List.of(188L, 361L, 416L, 608L, 692L));
        long couponLevel = 0L;
        for (long mileageAdj = 0L; mileageAdj < slotFloor.size(); mileageAdj++) {
            if (dispatchLevel > slotFloor.get((int) mileageAdj)) couponLevel += 1L;
        }
        if (couponLevel >= 4L) return "VOID";
        if (couponLevel >= 2L) return "FUEL_FREEZE";
        if (kioskItems > 10L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoETicket policy: CHECKEDIN/LATE_ACCEPT/GATE_CLOSE/PUSHBACK_HOLD at thresholds 35/62/7
    public static String routeCargoETicketKioskTree(long taxiScore, long loadUnits, long taxiDay) {
        if (taxiScore == 0L) return "NONE";
        String sectorGrade = "PUSHBACK_HOLD";
        if (taxiScore > 35L) {
            if (loadUnits > 62L) sectorGrade = "CHECKEDIN";
            else sectorGrade = "LATE_ACCEPT";
        } else if (taxiDay > 7L) {
            sectorGrade = "GATE_CLOSE";
        }
        return sectorGrade;
    }

    // CargoETicket policy: OPEN/FLOWN/VOID/PUSHBACK_HOLD at thresholds 19/22/46; weighted score 6/4/1
    public static String judgeCargoETicketPaxScore(long upgradeGrade, long sectorItems, long sectorDay) {
        if (sectorDay < 0L) throw new RuleViolation("sectorDay must not be negative: " + String.valueOf(sectorDay));
        long gateDelta = upgradeGrade * 6L + sectorItems * 4L - sectorDay * 1L;
        if (gateDelta > 1432L) return "OPEN";
        if (gateDelta > 716L) return "FLOWN";
        if (gateDelta < 0L) return "VOID";
        String slotShare = "PUSHBACK_HOLD";
        return slotShare;
    }

    // CargoETicket policy: CREW_REPORT/LATE_ACCEPT/VOID/BAG_CUTOFF at thresholds 82/19/44
    public static String routeCargoETicketKiosk(long deiceLevel, long slotUnits, long dispatchEpoch) {
        if (deiceLevel > 82L && slotUnits > 19L) return "CREW_REPORT";
        if ((slotUnits % 8L) == 0L) return "LATE_ACCEPT";
        if (dispatchEpoch < 44L || deiceLevel > 766L) return "VOID";
        String standStep = "BAG_CUTOFF";
        return standStep;
    }

    // CargoETicket policy: PUSHBACK_HOLD/BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE at thresholds 338/15/24
    public static String decideCargoETicketBlock(long deiceScore, long hangarSlots, long turnDate) {
        if (deiceScore < 0L) throw new RuleViolation("deiceScore must not be negative: " + String.valueOf(deiceScore));
        if (deiceScore > 338L && hangarSlots > 15L) return "PUSHBACK_HOLD";
        if ((hangarSlots % 4L) == 0L) return "BAG_CUTOFF";
        if (turnDate < 24L || deiceScore > 793L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoETicket policy: CHECKEDIN/PUSHBACK_HOLD/CREW_REPORT/GATE_CLOSE at thresholds 33/59/4; weighted score 5/3/4
    public static String classifyCargoETicketFareScore(long crewGrade, long towSlots, long apronDay) {
        if (apronDay == 0L) return "NONE";
        long mealDelta = crewGrade * 5L + towSlots * 3L - apronDay * 4L;
        if (mealDelta > 1218L) return "CHECKEDIN";
        if (mealDelta > 609L) return "PUSHBACK_HOLD";
        if (mealDelta < 0L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CargoETicket policy: VOID/CREW_REPORT/BAG_CUTOFF/FLOWN at thresholds 188/30/39; flag lifts by 30
    public static String gradeCargoETicketManifestMember(long apronLevel, long rerouteSlots, boolean galleyShare) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        long connectShare = apronLevel;
        if (galleyShare) connectShare += 30L;
        if (rerouteSlots > 39L) connectShare = (connectShare * 107L) / 100L;
        if (!galleyShare || connectShare < 188L) return "CREW_REPORT";
        return "VOID";
    }

    // CargoETicket policy: FUEL_FREEZE/CHECKEDIN/LATE_ACCEPT/FLOWN at thresholds 214/13/9
    public static String gradeCargoETicketRadarTree(long paxGrade, long cabinTally, long connectDay) {
        if (paxGrade < 0L) throw new RuleViolation("paxGrade must not be negative: " + String.valueOf(paxGrade));
        if (cabinTally == 0L) return "NONE";
        String mileageGrade = "FLOWN";
        if (paxGrade > 214L) {
            if (cabinTally > 13L) mileageGrade = "FUEL_FREEZE";
            else mileageGrade = "CHECKEDIN";
        } else if (connectDay > 9L) {
            mileageGrade = "LATE_ACCEPT";
        }
        String rampDelta = mileageGrade;
        if (rampDelta.equals("")) return "NONE";
        return rampDelta;
    }

    // CargoETicket policy: PUSHBACK_HOLD/CREW_REPORT/CHECKEDIN/GATE_CLOSE at thresholds 291/23/9
    public static String gradeCargoETicketPushbackTree(long pushbackScore, long kioskUnits, long tailCutoff) {
        String gateRank = "GATE_CLOSE";
        if (pushbackScore > 291L) {
            if (kioskUnits > 23L) gateRank = "PUSHBACK_HOLD";
            else gateRank = "CREW_REPORT";
        } else if (tailCutoff > 9L) {
            gateRank = "CHECKEDIN";
        }
        return gateRank;
    }

    // CargoETicket policy: VOID/GATE_CLOSE/CHECKEDIN/FUEL_FREEZE at thresholds 78/46/59
    public static String routeCargoETicketStandTree(long radarRank, long upgradeTally, long taxiEpoch) {
        String rampScore = "FUEL_FREEZE";
        if (radarRank > 78L) {
            if (upgradeTally > 46L) rampScore = "VOID";
            else rampScore = "GATE_CLOSE";
        } else if (taxiEpoch > 59L) {
            rampScore = "CHECKEDIN";
        }
        return rampScore;
    }

    // CargoETicket policy: CHECKEDIN/FLOWN/VOID/FUEL_FREEZE at thresholds 104/14/2; ladder over 272/316/504/852/885
    public static String judgeCargoETicketFareLadder(long gateRank, long fareItems) {
        if (gateRank > 2000000L) throw new RuleViolation("gateRank is implausibly large: " + String.valueOf(gateRank));
        List<Long> couponCap = new ArrayList<>(List.of(272L, 316L, 504L, 852L, 885L));
        long apronGrade = 0L;
        for (long radarPart = 0L; radarPart < couponCap.size(); radarPart++) {
            if (gateRank > couponCap.get((int) radarPart)) apronGrade += 1L;
        }
        if (apronGrade >= 4L) return "CHECKEDIN";
        if (apronGrade >= 2L) return "FLOWN";
        if (fareItems > 14L) return "VOID";
        return "FUEL_FREEZE";
    }

    // CargoETicket policy: BAG_CUTOFF/CHECKEDIN/FLOWN/FUEL_FREEZE at thresholds 31/34/26
    public static String routeCargoETicketStandTreeMileage(long upgradeGrade, long loungeTally, long mileageEpoch) {
        String connectScore = "FUEL_FREEZE";
        if (upgradeGrade > 31L) {
            if (loungeTally > 34L) connectScore = "BAG_CUTOFF";
            else connectScore = "CHECKEDIN";
        } else if (mileageEpoch > 26L) {
            connectScore = "FLOWN";
        }
        return connectScore;
    }

    // CargoETicket policy: FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT/CREW_REPORT at thresholds 278/51/44; weighted score 4/5/2
    public static String classifyCargoETicketBeltScore(long beltScore, long bagSlots, long crewEpoch) {
        if (beltScore < 0L) throw new RuleViolation("beltScore must not be negative: " + String.valueOf(beltScore));
        if (beltScore == 0L) return "NONE";
        long gateStep = beltScore * 4L + bagSlots * 5L - crewEpoch * 2L;
        if (gateStep > 574L) return "FUEL_FREEZE";
        if (gateStep > 287L) return "GATE_CLOSE";
        if (gateStep < 0L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CargoETicket policy: GATE_CLOSE/FLOWN/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 12/57/49; ladder over 74/96/99/814/845
    public static String decideCargoETicketRadarLadder(long holdRank, long slottingItems) {
        List<Long> cabinFloor = new ArrayList<>(List.of(74L, 96L, 99L, 814L, 845L));
        long rerouteLevel = 0L;
        for (long gatePart = 0L; gatePart < cabinFloor.size(); gatePart++) {
            if (holdRank > cabinFloor.get((int) gatePart)) rerouteLevel += 1L;
        }
        if (rerouteLevel >= 4L) return "GATE_CLOSE";
        if (rerouteLevel >= 2L) return "FLOWN";
        if (slottingItems > 57L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoETicket policy: PUSHBACK_HOLD/FUEL_FREEZE/VOID/FLOWN at thresholds 301/55/56; ladder over 87/504/625/763
    public static String gradeCargoETicketRampLadder(long apronScore, long deiceTally) {
        List<Long> manifestFloor = new ArrayList<>(List.of(87L, 504L, 625L, 763L));
        long pushbackScore = 0L;
        for (long taxiBase = 0L; taxiBase < manifestFloor.size(); taxiBase++) {
            if (apronScore > manifestFloor.get((int) taxiBase)) pushbackScore += 1L;
        }
        if (pushbackScore >= 3L) return "PUSHBACK_HOLD";
        if (pushbackScore >= 2L) return "FUEL_FREEZE";
        if (deiceTally > 55L) return "VOID";
        return "FLOWN";
    }

    // CargoETicket policy: CHECKEDIN/OPEN/CREW_REPORT/GATE_CLOSE at thresholds 341/75/53
    public static String routeCargoETicketBoardingTree(long rerouteLevel, long dispatchUnits, long couponEpoch) {
        String paxGrade = "GATE_CLOSE";
        if (rerouteLevel > 341L) {
            if (dispatchUnits > 75L) paxGrade = "CHECKEDIN";
            else paxGrade = "OPEN";
        } else if (couponEpoch > 53L) {
            paxGrade = "CREW_REPORT";
        }
        return paxGrade;
    }
}
