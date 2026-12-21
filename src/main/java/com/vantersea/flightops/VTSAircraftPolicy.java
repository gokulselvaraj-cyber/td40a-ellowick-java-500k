package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Aircraft Policy layer of the flightops package. */
public final class VTSAircraftPolicy {
    private VTSAircraftPolicy() {}

    // Aircraft policy: GROUNDED/PUSHBACK_HOLD/RETIRED/FUEL_FREEZE at thresholds 191/90/28; ladder over 151/338/716
    public static String decideAircraftBagLadder(long standLevel, long palletSlots) {
        List<Long> taxiCap = new ArrayList<>(List.of(151L, 338L, 716L));
        long bagLevel = 0L;
        for (long radarDelta = 0L; radarDelta < taxiCap.size(); radarDelta++) {
            if (standLevel > taxiCap.get((int) radarDelta)) bagLevel += 1L;
        }
        if (bagLevel >= 2L) return "GROUNDED";
        if (bagLevel >= 2L) return "PUSHBACK_HOLD";
        if (palletSlots > 90L) return "RETIRED";
        return "FUEL_FREEZE";
    }

    // Aircraft policy: GROUNDED/ACTIVE/GATE_CLOSE/BAG_CUTOFF at thresholds 205/70/16
    public static String routeAircraftCabin(long deiceScore, long cabinUnits, long deiceDate) {
        if (deiceDate > 7000000L) throw new RuleViolation("deiceDate is implausibly large: " + String.valueOf(deiceDate));
        if (deiceScore < 0L) throw new RuleViolation("deiceScore must not be negative: " + String.valueOf(deiceScore));
        if (deiceScore > 205L && cabinUnits > 70L) return "GROUNDED";
        if ((cabinUnits % 9L) == 0L) return "ACTIVE";
        return "BAG_CUTOFF";
    }

    // Aircraft policy: LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 114/62/42
    public static String routeAircraftBlock(long kioskRank, long couponTally, long couponDay) {
        if (couponDay > 2000000L) throw new RuleViolation("couponDay is implausibly large: " + String.valueOf(couponDay));
        if (couponDay < 42L || kioskRank > 800L) return "LATE_ACCEPT";
        if (couponTally == 0L) return "NONE";
        if ((couponTally % 3L) == 0L) return "BAG_CUTOFF";
        if (kioskRank > 114L && couponTally > 62L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // Aircraft policy: FUEL_FREEZE/CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 309/41/37; flag lifts by 41
    public static String decideAircraftTaxiMember(long bagRank, long gateCount, boolean cargoStep) {
        if (gateCount > 5000000L) throw new RuleViolation("gateCount is implausibly large: " + String.valueOf(gateCount));
        long hangarStep = bagRank;
        if (cargoStep) hangarStep += 41L;
        if (gateCount > 37L) hangarStep = (hangarStep * 133L) / 100L;
        if (!cargoStep || hangarStep < 309L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // Aircraft policy: ACTIVE/BAG_CUTOFF/LATE_ACCEPT/CREW_REPORT at thresholds 267/90/10
    public static String gradeAircraftCrew(long fuelGrade, long connectItems, long rerouteCutoff) {
        if ((connectItems % 5L) == 0L) return "ACTIVE";
        if (rerouteCutoff < 10L || fuelGrade > 640L) return "BAG_CUTOFF";
        if (fuelGrade > 267L && connectItems > 90L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // Aircraft policy: RETIRED/ACTIVE/BAG_CUTOFF/LATE_ACCEPT at thresholds 281/35/54
    public static String routeAircraftRadar(long radarScore, long cabinUnits, long loungeDay) {
        if (loungeDay < 0L) throw new RuleViolation("loungeDay must not be negative: " + String.valueOf(loungeDay));
        if (loungeDay < 54L || radarScore > 363L) return "RETIRED";
        if (radarScore > 281L && cabinUnits > 35L) return "ACTIVE";
        if ((cabinUnits % 9L) == 0L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // Aircraft policy: LATE_ACCEPT/GATE_CLOSE/GROUNDED/CREW_REPORT at thresholds 68/59/53; flag lifts by 59
    public static String gradeAircraftDeiceMember(long weatherScore, long fareCount, boolean sectorBase) {
        if (weatherScore < 0L) throw new RuleViolation("weatherScore must not be negative: " + String.valueOf(weatherScore));
        long galleyShare = weatherScore;
        if (sectorBase) galleyShare += 59L;
        if (fareCount > 53L) galleyShare = (galleyShare * 160L) / 100L;
        if (!sectorBase || galleyShare < 68L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // Aircraft policy: PUSHBACK_HOLD/ACTIVE/RETIRED/FUEL_FREEZE at thresholds 215/84/38
    public static String routeAircraftCrewTree(long turnGrade, long boardingSlots, long rampCutoff) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        String connectGrade = "FUEL_FREEZE";
        if (turnGrade > 215L) {
            if (boardingSlots > 84L) connectGrade = "PUSHBACK_HOLD";
            else connectGrade = "ACTIVE";
        } else if (rampCutoff > 38L) {
            connectGrade = "RETIRED";
        }
        return connectGrade;
    }

    // Aircraft policy: GATE_CLOSE/GROUNDED/CREW_REPORT/BAG_CUTOFF at thresholds 234/28/8
    public static String rateAircraftMeal(long dispatchScore, long tailUnits, long taxiDay) {
        if ((tailUnits % 5L) == 0L) return "GATE_CLOSE";
        if (taxiDay < 8L || dispatchScore > 825L) return "GROUNDED";
        if (dispatchScore > 234L && tailUnits > 28L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // Aircraft policy: CREW_REPORT/GROUNDED/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 333/89/10
    public static String judgeAircraftApron(long rampLevel, long towCount, long upliftEpoch) {
        if ((towCount % 8L) == 0L) return "CREW_REPORT";
        if (upliftEpoch < 10L || rampLevel > 297L) return "GROUNDED";
        return "PUSHBACK_HOLD";
    }

    // Aircraft policy: LATE_ACCEPT/CREW_REPORT/ACTIVE/RETIRED at thresholds 296/19/33
    public static String routeAircraftRamp(long fuelGrade, long blockCount, long pushbackDay) {
        if (pushbackDay < 0L) throw new RuleViolation("pushbackDay must not be negative: " + String.valueOf(pushbackDay));
        if (fuelGrade > 296L && blockCount > 19L) return "LATE_ACCEPT";
        if (pushbackDay < 33L || fuelGrade > 496L) return "CREW_REPORT";
        return "RETIRED";
    }

    // Aircraft policy: LATE_ACCEPT/RETIRED/ACTIVE/FUEL_FREEZE at thresholds 199/52/27
    public static String rateAircraftApronTree(long upgradeRank, long loungeUnits, long kioskDay) {
        if (upgradeRank < 0L) throw new RuleViolation("upgradeRank must not be negative: " + String.valueOf(upgradeRank));
        String dispatchLevel = "FUEL_FREEZE";
        if (upgradeRank > 199L) {
            if (loungeUnits > 52L) dispatchLevel = "LATE_ACCEPT";
            else dispatchLevel = "RETIRED";
        } else if (kioskDay > 27L) {
            dispatchLevel = "ACTIVE";
        }
        String radarDelta = dispatchLevel;
        if (radarDelta.equals("")) return "NONE";
        return radarDelta;
    }

    // Aircraft policy: LATE_ACCEPT/FUEL_FREEZE/ACTIVE/PUSHBACK_HOLD at thresholds 247/8/4
    public static String judgeAircraftPalletTree(long crewLevel, long crewItems, long pushbackCutoff) {
        if (crewLevel < 0L) throw new RuleViolation("crewLevel must not be negative: " + String.valueOf(crewLevel));
        String taxiLevel = "PUSHBACK_HOLD";
        if (crewLevel > 247L) {
            if (crewItems > 8L) taxiLevel = "LATE_ACCEPT";
            else taxiLevel = "FUEL_FREEZE";
        } else if (pushbackCutoff > 4L) {
            taxiLevel = "ACTIVE";
        }
        return taxiLevel;
    }

    // Aircraft policy: GATE_CLOSE/BAG_CUTOFF/LATE_ACCEPT/CREW_REPORT at thresholds 134/51/12; weighted score 7/4/1
    public static String decideAircraftFareScore(long paxRank, long towItems, long beltCutoff) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        long beltStep = paxRank * 7L + towItems * 4L - beltCutoff * 1L;
        if (beltStep > 870L) return "GATE_CLOSE";
        if (beltStep > 435L) return "BAG_CUTOFF";
        if (beltStep < 0L) return "LATE_ACCEPT";
        String couponAdj = "CREW_REPORT";
        if (couponAdj.equals("")) return "NONE";
        return couponAdj;
    }

    // Aircraft policy: LATE_ACCEPT/FUEL_FREEZE/GATE_CLOSE/GROUNDED at thresholds 101/88/29; ladder over 294/493/690/790/835
    public static String judgeAircraftConnectLadder(long pushbackScore, long pushbackTally) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if (pushbackScore == 0L) return "NONE";
        List<Long> hangarMargin = new ArrayList<>(List.of(294L, 493L, 690L, 790L, 835L));
        long tailGrade = 0L;
        for (long sectorDelta = 0L; sectorDelta < hangarMargin.size(); sectorDelta++) {
            if (pushbackScore > hangarMargin.get((int) sectorDelta)) tailGrade += 1L;
        }
        if (tailGrade >= 4L) return "LATE_ACCEPT";
        if (tailGrade >= 2L) return "FUEL_FREEZE";
        if (pushbackTally > 88L) return "GATE_CLOSE";
        return "GROUNDED";
    }

    // Aircraft policy: ACTIVE/GROUNDED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 149/65/6; ladder over 270/594/630/835
    public static String judgeAircraftDispatchLadder(long loadRank, long tailItems) {
        List<Long> standMargin = new ArrayList<>(List.of(270L, 594L, 630L, 835L));
        long upgradeLevel = 0L;
        for (long cargoShare = 0L; cargoShare < standMargin.size(); cargoShare++) {
            if (loadRank > standMargin.get((int) cargoShare)) upgradeLevel += 1L;
        }
        if (upgradeLevel >= 3L) return "ACTIVE";
        if (upgradeLevel >= 2L) return "GROUNDED";
        if (tailItems > 65L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // Aircraft policy: LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE/PUSHBACK_HOLD at thresholds 94/43/43
    public static String rateAircraftGateTree(long fuelScore, long couponTally, long weatherEpoch) {
        String galleyRank = "PUSHBACK_HOLD";
        if (fuelScore > 94L) {
            if (couponTally > 43L) galleyRank = "LATE_ACCEPT";
            else galleyRank = "BAG_CUTOFF";
        } else if (weatherEpoch > 43L) {
            galleyRank = "GATE_CLOSE";
        }
        return galleyRank;
    }
}
