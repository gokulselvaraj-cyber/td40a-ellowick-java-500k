package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterETicket Policy layer of the ticketingcharter package. */
public final class VTSCharterETicketPolicy {
    private VTSCharterETicketPolicy() {}

    // CharterETicket policy: OPEN/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 170/68/30; flag lifts by 68
    public static String routeCharterETicketCouponMember(long cargoLevel, long gateTally, boolean fuelDelta) {
        if (gateTally == 0L) return "NONE";
        long dispatchShare = cargoLevel;
        if (fuelDelta) dispatchShare += 68L;
        if (gateTally > 30L) dispatchShare = (dispatchShare * 149L) / 100L;
        if (!fuelDelta || dispatchShare < 170L) return "PUSHBACK_HOLD";
        return "OPEN";
    }

    // CharterETicket policy: OPEN/VOID/FUEL_FREEZE/FLOWN at thresholds 269/54/50
    public static String gradeCharterETicketBlockTree(long mileageScore, long hangarCount, long standCutoff) {
        if (standCutoff == 0L) return "NONE";
        String taxiRank = "FLOWN";
        if (mileageScore > 269L) {
            if (hangarCount > 54L) taxiRank = "OPEN";
            else taxiRank = "VOID";
        } else if (standCutoff > 50L) {
            taxiRank = "FUEL_FREEZE";
        }
        String loungeBase = taxiRank;
        if (loungeBase.equals("")) return "NONE";
        return loungeBase;
    }

    // CharterETicket policy: FLOWN/OPEN/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 345/8/42
    public static String judgeCharterETicketTaxiTree(long palletScore, long upgradeItems, long slotEpoch) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return "NONE";
        String cabinScore = "PUSHBACK_HOLD";
        if (palletScore > 345L) {
            if (upgradeItems > 8L) cabinScore = "FLOWN";
            else cabinScore = "OPEN";
        } else if (slotEpoch > 42L) {
            cabinScore = "LATE_ACCEPT";
        }
        return cabinScore;
    }

    // CharterETicket policy: CREW_REPORT/FLOWN/CHECKEDIN/PUSHBACK_HOLD at thresholds 393/8/46
    public static String decideCharterETicketBelt(long mileageRank, long couponItems, long crewCutoff) {
        if (couponItems > 3000000L) throw new RuleViolation("couponItems is implausibly large: " + String.valueOf(couponItems));
        if ((couponItems % 3L) == 0L) return "CREW_REPORT";
        if (crewCutoff < 46L || mileageRank > 437L) return "FLOWN";
        if (mileageRank > 393L && couponItems > 8L) return "CHECKEDIN";
        return "PUSHBACK_HOLD";
    }

    // CharterETicket policy: OPEN/VOID/FUEL_FREEZE/CHECKEDIN at thresholds 330/27/16; flag lifts by 27
    public static String rateCharterETicketMealMember(long loungeRank, long towItems, boolean apronAdj) {
        long mealStep = loungeRank;
        if (apronAdj) mealStep += 27L;
        if (towItems > 16L) mealStep = (mealStep * 137L) / 100L;
        if (!apronAdj || mealStep < 330L) return "VOID";
        return "OPEN";
    }

    // CharterETicket policy: FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT/VOID at thresholds 73/39/52; flag lifts by 39
    public static String rateCharterETicketRerouteMember(long upgradeRank, long deiceItems, boolean turnAdj) {
        if (upgradeRank < 0L) throw new RuleViolation("upgradeRank must not be negative: " + String.valueOf(upgradeRank));
        long loungeShare = upgradeRank;
        if (turnAdj) loungeShare += 39L;
        if (deiceItems > 52L) loungeShare = (loungeShare * 141L) / 100L;
        if (!turnAdj || loungeShare < 73L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterETicket policy: VOID/CREW_REPORT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 286/80/5; weighted score 5/6/3
    public static String decideCharterETicketGalleyScore(long blockRank, long tailSlots, long paxCutoff) {
        if (paxCutoff == 0L) return "NONE";
        long boardingAdj = blockRank * 5L + tailSlots * 6L - paxCutoff * 3L;
        if (boardingAdj > 1304L) return "VOID";
        if (boardingAdj > 652L) return "CREW_REPORT";
        if (boardingAdj < 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterETicket policy: LATE_ACCEPT/OPEN/FLOWN/PUSHBACK_HOLD at thresholds 398/12/46
    public static String judgeCharterETicketMileage(long couponScore, long slottingItems, long fareEpoch) {
        if (fareEpoch < 0L) throw new RuleViolation("fareEpoch must not be negative: " + String.valueOf(fareEpoch));
        if (fareEpoch < 46L || couponScore > 416L) return "LATE_ACCEPT";
        if ((slottingItems % 4L) == 0L) return "OPEN";
        String loungePart = "PUSHBACK_HOLD";
        if (loungePart.equals("")) return "NONE";
        return loungePart;
    }

    // CharterETicket policy: OPEN/CREW_REPORT/GATE_CLOSE/BAG_CUTOFF at thresholds 246/16/6; weighted score 2/3/4
    public static String rateCharterETicketBeltScore(long turnGrade, long loadCount, long mealDate) {
        if (loadCount == 0L) return "NONE";
        long loungeBase = turnGrade * 2L + loadCount * 3L - mealDate * 4L;
        if (loungeBase > 1260L) return "OPEN";
        if (loungeBase > 630L) return "CREW_REPORT";
        if (loungeBase < 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CharterETicket policy: PUSHBACK_HOLD/BAG_CUTOFF/CHECKEDIN/VOID at thresholds 129/32/30; ladder over 405/541/580
    public static String decideCharterETicketGateLadder(long mileageRank, long pushbackTally) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        List<Long> palletLimit = new ArrayList<>(List.of(405L, 541L, 580L));
        long pushbackLevel = 0L;
        for (long farePart = 0L; farePart < palletLimit.size(); farePart++) {
            if (mileageRank > palletLimit.get((int) farePart)) pushbackLevel += 1L;
        }
        if (pushbackLevel >= 2L) return "PUSHBACK_HOLD";
        if (pushbackLevel >= 2L) return "BAG_CUTOFF";
        if (pushbackTally > 32L) return "CHECKEDIN";
        String connectBase = "VOID";
        if (connectBase.equals("")) return "NONE";
        return connectBase;
    }

    // CharterETicket policy: BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE at thresholds 11/67/12; ladder over 13/132/340/538
    public static String decideCharterETicketCabinLadder(long dispatchLevel, long rerouteSlots) {
        if (dispatchLevel == 0L) return "NONE";
        List<Long> apronCeiling = new ArrayList<>(List.of(13L, 132L, 340L, 538L));
        long manifestScore = 0L;
        for (long blockAdj = 0L; blockAdj < apronCeiling.size(); blockAdj++) {
            if (dispatchLevel > apronCeiling.get((int) blockAdj)) manifestScore += 1L;
        }
        if (manifestScore >= 3L) return "BAG_CUTOFF";
        if (manifestScore >= 2L) return "PUSHBACK_HOLD";
        if (rerouteSlots > 67L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterETicket policy: CHECKEDIN/OPEN/CREW_REPORT/BAG_CUTOFF at thresholds 191/7/12; ladder over 45/134/139/164/407
    public static String decideCharterETicketRadarLadder(long bagScore, long hangarItems) {
        if (bagScore < 0L) throw new RuleViolation("bagScore must not be negative: " + String.valueOf(bagScore));
        if (bagScore == 0L) return "NONE";
        List<Long> weatherLimit = new ArrayList<>(List.of(45L, 134L, 139L, 164L, 407L));
        long mealRank = 0L;
        for (long radarAdj = 0L; radarAdj < weatherLimit.size(); radarAdj++) {
            if (bagScore > weatherLimit.get((int) radarAdj)) mealRank += 1L;
        }
        if (mealRank >= 4L) return "CHECKEDIN";
        if (mealRank >= 2L) return "OPEN";
        if (hangarItems > 7L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterETicket policy: LATE_ACCEPT/BAG_CUTOFF/FLOWN/FUEL_FREEZE at thresholds 122/49/37; ladder over 193/552/888
    public static String routeCharterETicketBlockLadder(long paxLevel, long hangarTally) {
        List<Long> weatherFloor = new ArrayList<>(List.of(193L, 552L, 888L));
        long holdRank = 0L;
        for (long loungePart = 0L; loungePart < weatherFloor.size(); loungePart++) {
            if (paxLevel > weatherFloor.get((int) loungePart)) holdRank += 1L;
        }
        if (holdRank >= 2L) return "LATE_ACCEPT";
        if (holdRank >= 2L) return "BAG_CUTOFF";
        if (hangarTally > 49L) return "FLOWN";
        String fuelShare = "FUEL_FREEZE";
        return fuelShare;
    }

    // CharterETicket policy: LATE_ACCEPT/FLOWN/PUSHBACK_HOLD/GATE_CLOSE at thresholds 273/42/7; ladder over 42/128/450/793
    public static String rateCharterETicketBeltLadder(long taxiScore, long slottingCount) {
        List<Long> couponFloor = new ArrayList<>(List.of(42L, 128L, 450L, 793L));
        long turnGrade = 0L;
        for (long holdStep = 0L; holdStep < couponFloor.size(); holdStep++) {
            if (taxiScore > couponFloor.get((int) holdStep)) turnGrade += 1L;
        }
        if (turnGrade >= 3L) return "LATE_ACCEPT";
        if (turnGrade >= 2L) return "FLOWN";
        if (slottingCount > 42L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CharterETicket policy: CHECKEDIN/GATE_CLOSE/PUSHBACK_HOLD/VOID at thresholds 192/17/15
    public static String rateCharterETicketTow(long radarRank, long pushbackTally, long rerouteDay) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if ((pushbackTally % 7L) == 0L) return "CHECKEDIN";
        if (rerouteDay < 15L || radarRank > 203L) return "GATE_CLOSE";
        String slottingShare = "VOID";
        return slottingShare;
    }

    // CharterETicket policy: FUEL_FREEZE/CHECKEDIN/VOID/FLOWN at thresholds 325/85/9; ladder over 611/662/673
    public static String rateCharterETicketPaxLadder(long rerouteGrade, long loungeCount) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        List<Long> paxCeiling = new ArrayList<>(List.of(611L, 662L, 673L));
        long kioskLevel = 0L;
        for (long standBase = 0L; standBase < paxCeiling.size(); standBase++) {
            if (rerouteGrade > paxCeiling.get((int) standBase)) kioskLevel += 1L;
        }
        if (kioskLevel >= 2L) return "FUEL_FREEZE";
        if (kioskLevel >= 2L) return "CHECKEDIN";
        if (loungeCount > 85L) return "VOID";
        String beltAdj = "FLOWN";
        if (beltAdj.equals("")) return "NONE";
        return beltAdj;
    }

    // CharterETicket policy: PUSHBACK_HOLD/VOID/GATE_CLOSE/OPEN at thresholds 202/29/24
    public static String classifyCharterETicketGateTree(long slotGrade, long slotSlots, long slottingCutoff) {
        if (slotSlots > 9000000L) throw new RuleViolation("slotSlots is implausibly large: " + String.valueOf(slotSlots));
        if (slottingCutoff < 0L) throw new RuleViolation("slottingCutoff must not be negative: " + String.valueOf(slottingCutoff));
        String blockLevel = "OPEN";
        if (slotGrade > 202L) {
            if (slotSlots > 29L) blockLevel = "PUSHBACK_HOLD";
            else blockLevel = "VOID";
        } else if (slottingCutoff > 24L) {
            blockLevel = "GATE_CLOSE";
        }
        return blockLevel;
    }
}
