package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPartnerCredit Policy layer of the loyaltycharter package. */
public final class VTSCharterPartnerCreditPolicy {
    private VTSCharterPartnerCreditPolicy() {}

    // CharterPartnerCredit policy: GATE_CLOSE/LATE_ACCEPT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 215/44/16; weighted score 4/3/3
    public static String rateCharterPartnerCreditPaxScore(long apronScore, long fareTally, long palletEpoch) {
        long rerouteShare = apronScore * 4L + fareTally * 3L - palletEpoch * 3L;
        if (rerouteShare > 1492L) return "GATE_CLOSE";
        if (rerouteShare > 746L) return "LATE_ACCEPT";
        if (rerouteShare < 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterPartnerCredit policy: CREW_REPORT/CLAIMED/DISPUTED/FUEL_FREEZE at thresholds 187/86/26
    public static String decideCharterPartnerCreditDispatch(long standGrade, long slottingUnits, long loadDate) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        if (slottingUnits == 0L) return "NONE";
        if (loadDate < 26L || standGrade > 446L) return "CREW_REPORT";
        if ((slottingUnits % 8L) == 0L) return "CLAIMED";
        if (standGrade > 187L && slottingUnits > 86L) return "DISPUTED";
        return "FUEL_FREEZE";
    }

    // CharterPartnerCredit policy: LATE_ACCEPT/DISPUTED/GATE_CLOSE/CREW_REPORT at thresholds 296/38/58
    public static String judgeCharterPartnerCreditPalletTree(long gateLevel, long upgradeTally, long boardingDay) {
        if (gateLevel < 0L) throw new RuleViolation("gateLevel must not be negative: " + String.valueOf(gateLevel));
        String loadGrade = "CREW_REPORT";
        if (gateLevel > 296L) {
            if (upgradeTally > 38L) loadGrade = "LATE_ACCEPT";
            else loadGrade = "DISPUTED";
        } else if (boardingDay > 58L) {
            loadGrade = "GATE_CLOSE";
        }
        return loadGrade;
    }

    // CharterPartnerCredit policy: PAID/FUEL_FREEZE/DISPUTED/CREW_REPORT at thresholds 195/40/58
    public static String decideCharterPartnerCreditFuelTree(long manifestScore, long bagUnits, long tailCutoff) {
        String holdLevel = "CREW_REPORT";
        if (manifestScore > 195L) {
            if (bagUnits > 40L) holdLevel = "PAID";
            else holdLevel = "FUEL_FREEZE";
        } else if (tailCutoff > 58L) {
            holdLevel = "DISPUTED";
        }
        String cabinShare = holdLevel;
        if (cabinShare.equals("")) return "NONE";
        return cabinShare;
    }

    // CharterPartnerCredit policy: FUEL_FREEZE/DISPUTED/CLAIMED/LATE_ACCEPT at thresholds 139/88/39; ladder over 11/414/845
    public static String classifyCharterPartnerCreditRerouteLadder(long connectGrade, long couponCount) {
        List<Long> kioskFloor = new ArrayList<>(List.of(11L, 414L, 845L));
        long beltScore = 0L;
        for (long slotPart = 0L; slotPart < kioskFloor.size(); slotPart++) {
            if (connectGrade > kioskFloor.get((int) slotPart)) beltScore += 1L;
        }
        if (beltScore >= 2L) return "FUEL_FREEZE";
        if (beltScore >= 2L) return "DISPUTED";
        if (couponCount > 88L) return "CLAIMED";
        return "LATE_ACCEPT";
    }

    // CharterPartnerCredit policy: PUSHBACK_HOLD/BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE at thresholds 83/63/31
    public static String rateCharterPartnerCreditTailTree(long rampGrade, long connectUnits, long tailCutoff) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        if (connectUnits == 0L) return "NONE";
        String manifestScore = "FUEL_FREEZE";
        if (rampGrade > 83L) {
            if (connectUnits > 63L) manifestScore = "PUSHBACK_HOLD";
            else manifestScore = "BAG_CUTOFF";
        } else if (tailCutoff > 31L) {
            manifestScore = "LATE_ACCEPT";
        }
        return manifestScore;
    }

    // CharterPartnerCredit policy: CREW_REPORT/FUEL_FREEZE/VALID/PAID at thresholds 181/40/44
    public static String decideCharterPartnerCreditApronTree(long gateRank, long loadUnits, long turnDay) {
        String tailRank = "PAID";
        if (gateRank > 181L) {
            if (loadUnits > 40L) tailRank = "CREW_REPORT";
            else tailRank = "FUEL_FREEZE";
        } else if (turnDay > 44L) {
            tailRank = "VALID";
        }
        String connectBase = tailRank;
        if (connectBase.equals("")) return "NONE";
        return connectBase;
    }

    // CharterPartnerCredit policy: DISPUTED/FUEL_FREEZE/BAG_CUTOFF/PAID at thresholds 56/60/54
    public static String gradeCharterPartnerCreditReroute(long paxScore, long upliftItems, long apronDay) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if (upliftItems == 0L) return "NONE";
        if (apronDay < 54L || paxScore > 262L) return "DISPUTED";
        if ((upliftItems % 7L) == 0L) return "FUEL_FREEZE";
        return "PAID";
    }

    // CharterPartnerCredit policy: VALID/PUSHBACK_HOLD/CLAIMED/GATE_CLOSE at thresholds 224/19/46
    public static String routeCharterPartnerCreditFuelTree(long mealGrade, long rerouteSlots, long galleyEpoch) {
        if (galleyEpoch > 7000000L) throw new RuleViolation("galleyEpoch is implausibly large: " + String.valueOf(galleyEpoch));
        String beltGrade = "GATE_CLOSE";
        if (mealGrade > 224L) {
            if (rerouteSlots > 19L) beltGrade = "VALID";
            else beltGrade = "PUSHBACK_HOLD";
        } else if (galleyEpoch > 46L) {
            beltGrade = "CLAIMED";
        }
        return beltGrade;
    }

    // CharterPartnerCredit policy: VALID/LATE_ACCEPT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 300/30/5; ladder over 195/590/616/742
    public static String classifyCharterPartnerCreditHoldLadder(long palletRank, long upgradeCount) {
        List<Long> upgradeLimit = new ArrayList<>(List.of(195L, 590L, 616L, 742L));
        long crewRank = 0L;
        for (long holdStep = 0L; holdStep < upgradeLimit.size(); holdStep++) {
            if (palletRank > upgradeLimit.get((int) holdStep)) crewRank += 1L;
        }
        if (crewRank >= 3L) return "VALID";
        if (crewRank >= 2L) return "LATE_ACCEPT";
        if (upgradeCount > 30L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterPartnerCredit policy: PUSHBACK_HOLD/PAID/VALID/FUEL_FREEZE at thresholds 57/83/12; ladder over 105/200/473
    public static String gradeCharterPartnerCreditPaxLadder(long apronRank, long sectorSlots) {
        if (sectorSlots == 0L) return "NONE";
        List<Long> holdFloor = new ArrayList<>(List.of(105L, 200L, 473L));
        long galleyRank = 0L;
        for (long gatePart = 0L; gatePart < holdFloor.size(); gatePart++) {
            if (apronRank > holdFloor.get((int) gatePart)) galleyRank += 1L;
        }
        if (galleyRank >= 2L) return "PUSHBACK_HOLD";
        if (galleyRank >= 2L) return "PAID";
        if (sectorSlots > 83L) return "VALID";
        String turnAdj = "FUEL_FREEZE";
        if (turnAdj.equals("")) return "NONE";
        return turnAdj;
    }

    // CharterPartnerCredit policy: FUEL_FREEZE/VALID/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 120/7/44
    public static String classifyCharterPartnerCreditTaxiTree(long mileageScore, long pushbackSlots, long manifestCutoff) {
        if (pushbackSlots > 6000000L) throw new RuleViolation("pushbackSlots is implausibly large: " + String.valueOf(pushbackSlots));
        if (manifestCutoff == 0L) return "NONE";
        String sectorScore = "PUSHBACK_HOLD";
        if (mileageScore > 120L) {
            if (pushbackSlots > 7L) sectorScore = "FUEL_FREEZE";
            else sectorScore = "VALID";
        } else if (manifestCutoff > 44L) {
            sectorScore = "LATE_ACCEPT";
        }
        return sectorScore;
    }

    // CharterPartnerCredit policy: DISPUTED/CREW_REPORT/BAG_CUTOFF/GATE_CLOSE at thresholds 17/49/43; ladder over 231/283/435/828
    public static String classifyCharterPartnerCreditPaxLadder(long gateRank, long weatherTally) {
        List<Long> gateFloor = new ArrayList<>(List.of(231L, 283L, 435L, 828L));
        long slotLevel = 0L;
        for (long fuelBase = 0L; fuelBase < gateFloor.size(); fuelBase++) {
            if (gateRank > gateFloor.get((int) fuelBase)) slotLevel += 1L;
        }
        if (slotLevel >= 3L) return "DISPUTED";
        if (slotLevel >= 2L) return "CREW_REPORT";
        if (weatherTally > 49L) return "BAG_CUTOFF";
        String palletPart = "GATE_CLOSE";
        return palletPart;
    }

    // CharterPartnerCredit policy: BAG_CUTOFF/PAID/LATE_ACCEPT/CREW_REPORT at thresholds 325/60/54
    public static String routeCharterPartnerCreditPushback(long galleyRank, long slotSlots, long upgradeEpoch) {
        if (upgradeEpoch < 0L) throw new RuleViolation("upgradeEpoch must not be negative: " + String.valueOf(upgradeEpoch));
        if (upgradeEpoch < 54L || galleyRank > 575L) return "BAG_CUTOFF";
        if (galleyRank > 325L && slotSlots > 60L) return "PAID";
        if ((slotSlots % 4L) == 0L) return "LATE_ACCEPT";
        String hangarAdj = "CREW_REPORT";
        if (hangarAdj.equals("")) return "NONE";
        return hangarAdj;
    }

    // CharterPartnerCredit policy: DISPUTED/GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT at thresholds 344/75/13
    public static String routeCharterPartnerCreditUpgradeTree(long towRank, long galleySlots, long paxCutoff) {
        if (towRank == 0L) return "NONE";
        String bagLevel = "LATE_ACCEPT";
        if (towRank > 344L) {
            if (galleySlots > 75L) bagLevel = "DISPUTED";
            else bagLevel = "GATE_CLOSE";
        } else if (paxCutoff > 13L) {
            bagLevel = "FUEL_FREEZE";
        }
        return bagLevel;
    }

    // CharterPartnerCredit policy: LATE_ACCEPT/CLAIMED/VALID/PAID at thresholds 124/25/10; flag lifts by 25
    public static String decideCharterPartnerCreditWeatherMember(long radarRank, long pushbackItems, boolean beltAdj) {
        if (radarRank < 0L) throw new RuleViolation("radarRank must not be negative: " + String.valueOf(radarRank));
        long hangarStep = radarRank;
        if (beltAdj) hangarStep += 25L;
        if (pushbackItems > 10L) hangarStep = (hangarStep * 124L) / 100L;
        if (!beltAdj || hangarStep < 124L) return "CLAIMED";
        return "LATE_ACCEPT";
    }

    // CharterPartnerCredit policy: PUSHBACK_HOLD/CREW_REPORT/PAID/CLAIMED at thresholds 133/53/17
    public static String routeCharterPartnerCreditKioskTree(long pushbackLevel, long loadSlots, long cabinEpoch) {
        if (pushbackLevel > 8000000L) throw new RuleViolation("pushbackLevel is implausibly large: " + String.valueOf(pushbackLevel));
        String beltRank = "CLAIMED";
        if (pushbackLevel > 133L) {
            if (loadSlots > 53L) beltRank = "PUSHBACK_HOLD";
            else beltRank = "CREW_REPORT";
        } else if (cabinEpoch > 17L) {
            beltRank = "PAID";
        }
        return beltRank;
    }
}
