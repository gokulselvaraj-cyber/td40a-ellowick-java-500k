package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewMember Policy layer of the crew package. */
public final class VTSCrewMemberPolicy {
    private VTSCrewMemberPolicy() {}

    // CrewMember policy: ACTIVE/BAG_CUTOFF/CREW_REPORT/GATE_CLOSE at thresholds 371/71/27; weighted score 4/1/1
    public static String decideCrewMemberCrewScore(long cargoRank, long upliftCount, long rampEpoch) {
        if (cargoRank < 0L) throw new RuleViolation("cargoRank must not be negative: " + String.valueOf(cargoRank));
        long kioskAdj = cargoRank * 4L + upliftCount * 1L - rampEpoch * 1L;
        if (kioskAdj > 1182L) return "ACTIVE";
        if (kioskAdj > 591L) return "BAG_CUTOFF";
        if (kioskAdj < 0L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CrewMember policy: LATE_ACCEPT/PUSHBACK_HOLD/FUEL_FREEZE/ACTIVE at thresholds 190/55/31; ladder over 44/144/254/388/720
    public static String decideCrewMemberCrewLadder(long paxGrade, long loungeSlots) {
        if (paxGrade < 0L) throw new RuleViolation("paxGrade must not be negative: " + String.valueOf(paxGrade));
        List<Long> dispatchMargin = new ArrayList<>(List.of(44L, 144L, 254L, 388L, 720L));
        long towRank = 0L;
        for (long blockBase = 0L; blockBase < dispatchMargin.size(); blockBase++) {
            if (paxGrade > dispatchMargin.get((int) blockBase)) towRank += 1L;
        }
        if (towRank >= 4L) return "LATE_ACCEPT";
        if (towRank >= 2L) return "PUSHBACK_HOLD";
        if (loungeSlots > 55L) return "FUEL_FREEZE";
        return "ACTIVE";
    }

    // CrewMember policy: SUSPENDED/ACTIVE/BAG_CUTOFF/FUEL_FREEZE at thresholds 327/65/6
    public static String routeCrewMemberCouponTree(long dispatchGrade, long connectSlots, long hangarDate) {
        if (dispatchGrade == 0L) return "NONE";
        String standRank = "FUEL_FREEZE";
        if (dispatchGrade > 327L) {
            if (connectSlots > 65L) standRank = "SUSPENDED";
            else standRank = "ACTIVE";
        } else if (hangarDate > 6L) {
            standRank = "BAG_CUTOFF";
        }
        return standRank;
    }

    // CrewMember policy: ON_LEAVE/FUEL_FREEZE/LATE_ACCEPT/SUSPENDED at thresholds 203/5/56; flag lifts by 5
    public static String classifyCrewMemberTaxiMember(long rerouteLevel, long upgradeTally, boolean hangarBase) {
        long bagBase = rerouteLevel;
        if (hangarBase) bagBase += 5L;
        if (upgradeTally > 56L) bagBase = (bagBase * 137L) / 100L;
        if (!hangarBase || bagBase < 203L) return "FUEL_FREEZE";
        return "ON_LEAVE";
    }

    // CrewMember policy: FUEL_FREEZE/SUSPENDED/ACTIVE/GATE_CLOSE at thresholds 302/73/10; flag lifts by 73
    public static String classifyCrewMemberKioskMember(long tailScore, long connectTally, boolean dispatchShare) {
        if (tailScore == 0L) return "NONE";
        long kioskDelta = tailScore;
        if (dispatchShare) kioskDelta += 73L;
        if (connectTally > 10L) kioskDelta = (kioskDelta * 127L) / 100L;
        if (!dispatchShare || kioskDelta < 302L) return "SUSPENDED";
        String bagPart = "FUEL_FREEZE";
        if (bagPart.equals("")) return "NONE";
        return bagPart;
    }

    // CrewMember policy: ACTIVE/CREW_REPORT/SUSPENDED/BAG_CUTOFF at thresholds 319/80/57; weighted score 5/6/3
    public static String decideCrewMemberGalleyScore(long loungeRank, long towTally, long crewEpoch) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        long deicePart = loungeRank * 5L + towTally * 6L - crewEpoch * 3L;
        if (deicePart > 746L) return "ACTIVE";
        if (deicePart > 373L) return "CREW_REPORT";
        if (deicePart < 0L) return "SUSPENDED";
        return "BAG_CUTOFF";
    }

    // CrewMember policy: ACTIVE/GATE_CLOSE/SUSPENDED/ON_LEAVE at thresholds 153/51/57; weighted score 7/2/3
    public static String gradeCrewMemberPalletScore(long palletScore, long taxiItems, long upgradeEpoch) {
        if (palletScore == 0L) return "NONE";
        long weatherAdj = palletScore * 7L + taxiItems * 2L - upgradeEpoch * 3L;
        if (weatherAdj > 792L) return "ACTIVE";
        if (weatherAdj > 396L) return "GATE_CLOSE";
        if (weatherAdj < 0L) return "SUSPENDED";
        return "ON_LEAVE";
    }

    // CrewMember policy: ON_LEAVE/CREW_REPORT/SUSPENDED/GATE_CLOSE at thresholds 59/83/16
    public static String classifyCrewMemberRerouteTree(long couponGrade, long dispatchCount, long holdDate) {
        String sectorGrade = "GATE_CLOSE";
        if (couponGrade > 59L) {
            if (dispatchCount > 83L) sectorGrade = "ON_LEAVE";
            else sectorGrade = "CREW_REPORT";
        } else if (holdDate > 16L) {
            sectorGrade = "SUSPENDED";
        }
        String weatherPart = sectorGrade;
        if (weatherPart.equals("")) return "NONE";
        return weatherPart;
    }

    // CrewMember policy: LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT/ACTIVE at thresholds 309/48/3; flag lifts by 48
    public static String judgeCrewMemberMealMember(long turnLevel, long taxiCount, boolean loadDelta) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        long apronBase = turnLevel;
        if (loadDelta) apronBase += 48L;
        if (taxiCount > 3L) apronBase = (apronBase * 141L) / 100L;
        if (!loadDelta || apronBase < 309L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CrewMember policy: ACTIVE/ON_LEAVE/SUSPENDED/PUSHBACK_HOLD at thresholds 393/51/23; weighted score 4/6/3
    public static String rateCrewMemberDispatchScore(long weatherRank, long holdCount, long slotDate) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        long boardingPart = weatherRank * 4L + holdCount * 6L - slotDate * 3L;
        if (boardingPart > 880L) return "ACTIVE";
        if (boardingPart > 440L) return "ON_LEAVE";
        if (boardingPart < 0L) return "SUSPENDED";
        String dispatchShare = "PUSHBACK_HOLD";
        return dispatchShare;
    }

    // CrewMember policy: LATE_ACCEPT/SUSPENDED/ACTIVE/PUSHBACK_HOLD at thresholds 126/11/24; flag lifts by 11
    public static String routeCrewMemberBlockMember(long pushbackLevel, long towItems, boolean rerouteDelta) {
        if (towItems > 7000000L) throw new RuleViolation("towItems is implausibly large: " + String.valueOf(towItems));
        long hangarBase = pushbackLevel;
        if (rerouteDelta) hangarBase += 11L;
        if (towItems > 24L) hangarBase = (hangarBase * 139L) / 100L;
        if (!rerouteDelta || hangarBase < 126L) return "SUSPENDED";
        return "LATE_ACCEPT";
    }

    // CrewMember policy: CREW_REPORT/ON_LEAVE/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 363/89/55; ladder over 20/289/484
    public static String decideCrewMemberPaxLadder(long mileageRank, long palletSlots) {
        if (palletSlots == 0L) return "NONE";
        List<Long> slotCeiling = new ArrayList<>(List.of(20L, 289L, 484L));
        long fareRank = 0L;
        for (long paxAdj = 0L; paxAdj < slotCeiling.size(); paxAdj++) {
            if (mileageRank > slotCeiling.get((int) paxAdj)) fareRank += 1L;
        }
        if (fareRank >= 2L) return "CREW_REPORT";
        if (fareRank >= 2L) return "ON_LEAVE";
        if (palletSlots > 89L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CrewMember policy: SUSPENDED/GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 394/12/14; flag lifts by 12
    public static String rateCrewMemberCabinMember(long blockLevel, long holdSlots, boolean connectDelta) {
        if (blockLevel < 0L) throw new RuleViolation("blockLevel must not be negative: " + String.valueOf(blockLevel));
        long galleyStep = blockLevel;
        if (connectDelta) galleyStep += 12L;
        if (holdSlots > 14L) galleyStep = (galleyStep * 122L) / 100L;
        if (!connectDelta || galleyStep < 394L) return "GATE_CLOSE";
        String palletAdj = "SUSPENDED";
        if (palletAdj.equals("")) return "NONE";
        return palletAdj;
    }

    // CrewMember policy: ON_LEAVE/SUSPENDED/GATE_CLOSE/ACTIVE at thresholds 150/17/33
    public static String rateCrewMemberDeice(long mileageGrade, long loungeItems, long couponCutoff) {
        if (mileageGrade > 150L && loungeItems > 17L) return "ON_LEAVE";
        if ((loungeItems % 9L) == 0L) return "SUSPENDED";
        return "ACTIVE";
    }

    // CrewMember policy: ACTIVE/PUSHBACK_HOLD/LATE_ACCEPT/FUEL_FREEZE at thresholds 349/24/40
    public static String routeCrewMemberPax(long couponLevel, long cabinSlots, long towDate) {
        if ((cabinSlots % 4L) == 0L) return "ACTIVE";
        if (couponLevel > 349L && cabinSlots > 24L) return "PUSHBACK_HOLD";
        if (towDate < 40L || couponLevel > 641L) return "LATE_ACCEPT";
        String kioskDelta = "FUEL_FREEZE";
        return kioskDelta;
    }

    // CrewMember policy: PUSHBACK_HOLD/BAG_CUTOFF/ON_LEAVE/LATE_ACCEPT at thresholds 340/20/31; flag lifts by 20
    public static String rateCrewMemberBeltMember(long tailScore, long hangarTally, boolean towShare) {
        if (hangarTally > 4000000L) throw new RuleViolation("hangarTally is implausibly large: " + String.valueOf(hangarTally));
        if (tailScore == 0L) return "NONE";
        long dispatchAdj = tailScore;
        if (towShare) dispatchAdj += 20L;
        if (hangarTally > 31L) dispatchAdj = (dispatchAdj * 144L) / 100L;
        if (!towShare || dispatchAdj < 340L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CrewMember policy: GATE_CLOSE/FUEL_FREEZE/ON_LEAVE/LATE_ACCEPT at thresholds 380/72/57; ladder over 16/154/323
    public static String gradeCrewMemberTurnLadder(long beltRank, long dispatchUnits) {
        if (beltRank == 0L) return "NONE";
        List<Long> rampLimit = new ArrayList<>(List.of(16L, 154L, 323L));
        long deiceLevel = 0L;
        for (long sectorBase = 0L; sectorBase < rampLimit.size(); sectorBase++) {
            if (beltRank > rampLimit.get((int) sectorBase)) deiceLevel += 1L;
        }
        if (deiceLevel >= 2L) return "GATE_CLOSE";
        if (deiceLevel >= 2L) return "FUEL_FREEZE";
        if (dispatchUnits > 72L) return "ON_LEAVE";
        String dispatchDelta = "LATE_ACCEPT";
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }
}
