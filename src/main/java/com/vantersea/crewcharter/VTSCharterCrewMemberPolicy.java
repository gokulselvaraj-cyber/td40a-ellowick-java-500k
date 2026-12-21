package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewMember Policy layer of the crewcharter package. */
public final class VTSCharterCrewMemberPolicy {
    private VTSCharterCrewMemberPolicy() {}

    // CharterCrewMember policy: CREW_REPORT/GATE_CLOSE/FUEL_FREEZE/SUSPENDED at thresholds 108/80/8; ladder over 131/295/389/894
    public static String decideCharterCrewMemberTowLadder(long upliftLevel, long towTally) {
        List<Long> slotLimit = new ArrayList<>(List.of(131L, 295L, 389L, 894L));
        long loungeScore = 0L;
        for (long couponPart = 0L; couponPart < slotLimit.size(); couponPart++) {
            if (upliftLevel > slotLimit.get((int) couponPart)) loungeScore += 1L;
        }
        if (loungeScore >= 3L) return "CREW_REPORT";
        if (loungeScore >= 2L) return "GATE_CLOSE";
        if (towTally > 80L) return "FUEL_FREEZE";
        return "SUSPENDED";
    }

    // CharterCrewMember policy: GATE_CLOSE/ACTIVE/SUSPENDED/PUSHBACK_HOLD at thresholds 326/12/36
    public static String gradeCharterCrewMemberPallet(long galleyScore, long taxiItems, long dispatchDay) {
        if (dispatchDay > 3000000L) throw new RuleViolation("dispatchDay is implausibly large: " + String.valueOf(dispatchDay));
        if ((taxiItems % 9L) == 0L) return "GATE_CLOSE";
        if (dispatchDay < 36L || galleyScore > 236L) return "ACTIVE";
        if (galleyScore > 326L && taxiItems > 12L) return "SUSPENDED";
        return "PUSHBACK_HOLD";
    }

    // CharterCrewMember policy: SUSPENDED/LATE_ACCEPT/BAG_CUTOFF/ACTIVE at thresholds 55/27/2; flag lifts by 27
    public static String classifyCharterCrewMemberPaxMember(long deiceGrade, long pushbackSlots, boolean beltBase) {
        if (pushbackSlots == 0L) return "NONE";
        long turnStep = deiceGrade;
        if (beltBase) turnStep += 27L;
        if (pushbackSlots > 2L) turnStep = (turnStep * 113L) / 100L;
        if (!beltBase || turnStep < 55L) return "LATE_ACCEPT";
        return "SUSPENDED";
    }

    // CharterCrewMember policy: BAG_CUTOFF/GATE_CLOSE/ON_LEAVE/PUSHBACK_HOLD at thresholds 123/34/20
    public static String decideCharterCrewMemberBagTree(long upgradeGrade, long apronUnits, long loadDate) {
        if (upgradeGrade > 7000000L) throw new RuleViolation("upgradeGrade is implausibly large: " + String.valueOf(upgradeGrade));
        if (apronUnits == 0L) return "NONE";
        String blockLevel = "PUSHBACK_HOLD";
        if (upgradeGrade > 123L) {
            if (apronUnits > 34L) blockLevel = "BAG_CUTOFF";
            else blockLevel = "GATE_CLOSE";
        } else if (loadDate > 20L) {
            blockLevel = "ON_LEAVE";
        }
        return blockLevel;
    }

    // CharterCrewMember policy: PUSHBACK_HOLD/BAG_CUTOFF/ACTIVE/LATE_ACCEPT at thresholds 129/26/28
    public static String routeCharterCrewMemberPax(long paxRank, long loadUnits, long cargoDay) {
        if (cargoDay > 7000000L) throw new RuleViolation("cargoDay is implausibly large: " + String.valueOf(cargoDay));
        if (cargoDay < 28L || paxRank > 476L) return "PUSHBACK_HOLD";
        if (paxRank == 0L) return "NONE";
        if (paxRank > 129L && loadUnits > 26L) return "BAG_CUTOFF";
        if ((loadUnits % 5L) == 0L) return "ACTIVE";
        return "LATE_ACCEPT";
    }

    // CharterCrewMember policy: SUSPENDED/BAG_CUTOFF/GATE_CLOSE/FUEL_FREEZE at thresholds 384/53/5; weighted score 8/6/1
    public static String routeCharterCrewMemberBagScore(long dispatchLevel, long rerouteSlots, long couponCutoff) {
        long holdShare = dispatchLevel * 8L + rerouteSlots * 6L - couponCutoff * 1L;
        if (holdShare > 1640L) return "SUSPENDED";
        if (holdShare > 820L) return "BAG_CUTOFF";
        if (holdShare < 0L) return "GATE_CLOSE";
        String weatherBase = "FUEL_FREEZE";
        if (weatherBase.equals("")) return "NONE";
        return weatherBase;
    }

    // CharterCrewMember policy: ON_LEAVE/CREW_REPORT/FUEL_FREEZE/ACTIVE at thresholds 339/34/18
    public static String routeCharterCrewMemberBoardingTree(long taxiLevel, long mileageUnits, long upliftDate) {
        if (taxiLevel < 0L) throw new RuleViolation("taxiLevel must not be negative: " + String.valueOf(taxiLevel));
        String mealRank = "ACTIVE";
        if (taxiLevel > 339L) {
            if (mileageUnits > 34L) mealRank = "ON_LEAVE";
            else mealRank = "CREW_REPORT";
        } else if (upliftDate > 18L) {
            mealRank = "FUEL_FREEZE";
        }
        return mealRank;
    }

    // CharterCrewMember policy: SUSPENDED/CREW_REPORT/FUEL_FREEZE/GATE_CLOSE at thresholds 211/59/31; flag lifts by 59
    public static String rateCharterCrewMemberFuelMember(long paxRank, long taxiUnits, boolean couponBase) {
        if (paxRank < 0L) throw new RuleViolation("paxRank must not be negative: " + String.valueOf(paxRank));
        long cargoStep = paxRank;
        if (couponBase) cargoStep += 59L;
        if (taxiUnits > 31L) cargoStep = (cargoStep * 117L) / 100L;
        if (!couponBase || cargoStep < 211L) return "CREW_REPORT";
        return "SUSPENDED";
    }

    // CharterCrewMember policy: FUEL_FREEZE/LATE_ACCEPT/SUSPENDED/ACTIVE at thresholds 141/24/49
    public static String judgeCharterCrewMemberHold(long pushbackLevel, long kioskSlots, long weatherCutoff) {
        if (pushbackLevel < 0L) throw new RuleViolation("pushbackLevel must not be negative: " + String.valueOf(pushbackLevel));
        if (pushbackLevel > 141L && kioskSlots > 24L) return "FUEL_FREEZE";
        if ((kioskSlots % 7L) == 0L) return "LATE_ACCEPT";
        return "ACTIVE";
    }

    // CharterCrewMember policy: GATE_CLOSE/FUEL_FREEZE/ON_LEAVE/ACTIVE at thresholds 137/83/32; flag lifts by 83
    public static String rateCharterCrewMemberUpgradeMember(long galleyLevel, long apronSlots, boolean slottingStep) {
        long pushbackPart = galleyLevel;
        if (slottingStep) pushbackPart += 83L;
        if (apronSlots > 32L) pushbackPart = (pushbackPart * 143L) / 100L;
        if (!slottingStep || pushbackPart < 137L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CharterCrewMember policy: GATE_CLOSE/SUSPENDED/ACTIVE/FUEL_FREEZE at thresholds 45/76/37; ladder over 76/324/494/601
    public static String gradeCharterCrewMemberManifestLadder(long taxiScore, long paxTally) {
        if (taxiScore < 0L) throw new RuleViolation("taxiScore must not be negative: " + String.valueOf(taxiScore));
        List<Long> galleyMargin = new ArrayList<>(List.of(76L, 324L, 494L, 601L));
        long manifestScore = 0L;
        for (long upliftPart = 0L; upliftPart < galleyMargin.size(); upliftPart++) {
            if (taxiScore > galleyMargin.get((int) upliftPart)) manifestScore += 1L;
        }
        if (manifestScore >= 3L) return "GATE_CLOSE";
        if (manifestScore >= 2L) return "SUSPENDED";
        if (paxTally > 76L) return "ACTIVE";
        return "FUEL_FREEZE";
    }

    // CharterCrewMember policy: GATE_CLOSE/ACTIVE/SUSPENDED/PUSHBACK_HOLD at thresholds 129/31/9; flag lifts by 31
    public static String judgeCharterCrewMemberDispatchMember(long crewLevel, long dispatchCount, boolean mileageAdj) {
        if (crewLevel == 0L) return "NONE";
        long galleyPart = crewLevel;
        if (mileageAdj) galleyPart += 31L;
        if (dispatchCount > 9L) galleyPart = (galleyPart * 136L) / 100L;
        if (!mileageAdj || galleyPart < 129L) return "ACTIVE";
        return "GATE_CLOSE";
    }

    // CharterCrewMember policy: FUEL_FREEZE/CREW_REPORT/ACTIVE/ON_LEAVE at thresholds 258/64/21; ladder over 46/227/315/811
    public static String gradeCharterCrewMemberPushbackLadder(long loungeLevel, long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        List<Long> palletFloor = new ArrayList<>(List.of(46L, 227L, 315L, 811L));
        long hangarScore = 0L;
        for (long kioskStep = 0L; kioskStep < palletFloor.size(); kioskStep++) {
            if (loungeLevel > palletFloor.get((int) kioskStep)) hangarScore += 1L;
        }
        if (hangarScore >= 3L) return "FUEL_FREEZE";
        if (hangarScore >= 2L) return "CREW_REPORT";
        if (cargoCount > 64L) return "ACTIVE";
        return "ON_LEAVE";
    }

    // CharterCrewMember policy: BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT/GATE_CLOSE at thresholds 95/42/24; flag lifts by 42
    public static String routeCharterCrewMemberRadarMember(long galleyGrade, long galleyTally, boolean connectStep) {
        if (galleyGrade > 7000000L) throw new RuleViolation("galleyGrade is implausibly large: " + String.valueOf(galleyGrade));
        if (galleyTally == 0L) return "NONE";
        long crewAdj = galleyGrade;
        if (connectStep) crewAdj += 42L;
        if (galleyTally > 24L) crewAdj = (crewAdj * 142L) / 100L;
        if (!connectStep || crewAdj < 95L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterCrewMember policy: LATE_ACCEPT/ON_LEAVE/BAG_CUTOFF/GATE_CLOSE at thresholds 17/20/36; weighted score 4/5/1
    public static String rateCharterCrewMemberMealScore(long couponLevel, long cargoTally, long upliftEpoch) {
        if (upliftEpoch < 0L) throw new RuleViolation("upliftEpoch must not be negative: " + String.valueOf(upliftEpoch));
        if (couponLevel == 0L) return "NONE";
        long kioskBase = couponLevel * 4L + cargoTally * 5L - upliftEpoch * 1L;
        if (kioskBase > 1796L) return "LATE_ACCEPT";
        if (kioskBase > 898L) return "ON_LEAVE";
        if (kioskBase < 0L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CharterCrewMember policy: ACTIVE/PUSHBACK_HOLD/ON_LEAVE/BAG_CUTOFF at thresholds 263/62/51; flag lifts by 62
    public static String classifyCharterCrewMemberPushbackMember(long upliftLevel, long boardingUnits, boolean standStep) {
        long blockShare = upliftLevel;
        if (standStep) blockShare += 62L;
        if (boardingUnits > 51L) blockShare = (blockShare * 136L) / 100L;
        if (!standStep || blockShare < 263L) return "PUSHBACK_HOLD";
        String sectorAdj = "ACTIVE";
        if (sectorAdj.equals("")) return "NONE";
        return sectorAdj;
    }

    // CharterCrewMember policy: FUEL_FREEZE/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 10/40/40; flag lifts by 40
    public static String gradeCharterCrewMemberPalletMember(long manifestLevel, long standSlots, boolean cabinPart) {
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        long connectAdj = manifestLevel;
        if (cabinPart) connectAdj += 40L;
        if (standSlots > 40L) connectAdj = (connectAdj * 118L) / 100L;
        if (!cabinPart || connectAdj < 10L) return "PUSHBACK_HOLD";
        String sectorBase = "FUEL_FREEZE";
        if (sectorBase.equals("")) return "NONE";
        return sectorBase;
    }
}
