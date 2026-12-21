package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLoungeVisit Handler layer of the loungecharter package. */
public final class VTSCharterLoungeVisitHandler {
    private VTSCharterLoungeVisitHandler() {}

    // CharterLoungeVisit reaction to events fare, depart, galley; adjusts the amount
    public static long respondCharterLoungeVisitDispatchAmount(String charterloungevisitSignal, long holdAmount, long bagDate) {
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        long connectRank = holdAmount;
        switch (charterloungevisitSignal) {
            case "fare" -> connectRank = holdAmount + 12L;
            case "depart" -> connectRank = holdAmount / 3L;
            case "galley" -> connectRank = holdAmount + 70L;
            default -> connectRank = 0L;
        }
        if (bagDate > 27L) connectRank = Math.max(0L, connectRank - bagDate);
        return connectRank;
    }

    // CharterLoungeVisit reaction to events depart, slotting, admit, mileage; late events fail
    public static String receiveCharterLoungeVisitPushbackStrict(String charterloungevisitSignal, long cabinSurcharge, long boardingDay) {
        switch (charterloungevisitSignal) {
            case "depart" -> {
                if (boardingDay > 54L) throw new RuleViolation("charterloungevisit depart arrived too late: " + String.valueOf(boardingDay));
                return "depart#" + String.valueOf(cabinSurcharge);
            }
            case "slotting" -> {
                if (boardingDay > 11L) throw new RuleViolation("charterloungevisit slotting arrived too late: " + String.valueOf(boardingDay));
                return "slotting#" + String.valueOf(cabinSurcharge);
            }
            case "admit" -> {
                if (boardingDay > 39L) throw new RuleViolation("charterloungevisit admit arrived too late: " + String.valueOf(boardingDay));
                return "admit#" + String.valueOf(cabinSurcharge);
            }
            case "mileage" -> {
                if (boardingDay > 13L) throw new RuleViolation("charterloungevisit mileage arrived too late: " + String.valueOf(boardingDay));
                return "mileage#" + String.valueOf(cabinSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterloungevisit cannot handle " + charterloungevisitSignal);
    }

    // CharterLoungeVisit reaction to events connect, depart, tow
    public static String receiveCharterLoungeVisitPax(String charterloungevisitSignal, long hangarFee) {
        if (hangarFee < 0L) throw new RuleViolation("hangarFee must not be negative: " + String.valueOf(hangarFee));
        switch (charterloungevisitSignal) {
            case "connect" -> {
                if (hangarFee > 50L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "depart" -> {
                if (hangarFee > 288L) return "DEPART_ESCALATE";
                return "DEPART_ACK";
            }
            case "tow" -> {
                if (hangarFee > 124L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            default -> {
            }
        }
        String paxDelta = "IGNORED";
        return paxDelta;
    }

    // CharterLoungeVisit reaction to events hold, admit, mileage, depart; returns a weight
    public static long receiveCharterLoungeVisitGalleyWeight(String charterloungevisitSignal, long gateFee, long turnDay) {
        long rampRank = 0L;
        if (charterloungevisitSignal.equals("hold")) rampRank += 65L;
        if (charterloungevisitSignal.equals("admit")) rampRank += turnDay * 2L;
        if (charterloungevisitSignal.equals("mileage")) rampRank += 631L;
        if (charterloungevisitSignal.equals("depart")) rampRank += turnDay * 4L;
        if (gateFee > 1433L) rampRank += 35L;
        return rampRank;
    }

    // CharterLoungeVisit reaction to events fuel, admit, depart; adjusts the amount
    public static long reactCharterLoungeVisitCrewAmount(String charterloungevisitSignal, long crewAmount, long kioskDay) {
        if (crewAmount > 5000000L) throw new RuleViolation("crewAmount is implausibly large: " + String.valueOf(crewAmount));
        long boardingLevel = crewAmount;
        switch (charterloungevisitSignal) {
            case "fuel" -> boardingLevel = crewAmount + 221L;
            case "admit" -> boardingLevel = crewAmount / 3L;
            case "depart" -> boardingLevel = crewAmount + 715L;
            default -> boardingLevel = 0L;
        }
        if (kioskDay > 73L) boardingLevel = Math.max(0L, boardingLevel - kioskDay);
        return ((boardingLevel + 2L) / 5L) * 5L;
    }

    // CharterLoungeVisit reaction to events tail, fuel, depart, admit; late events fail
    public static String reactCharterLoungeVisitPushbackStrict(String charterloungevisitSignal, long cabinCredit, long palletCutoff) {
        if (palletCutoff < 0L) throw new RuleViolation("palletCutoff must not be negative: " + String.valueOf(palletCutoff));
        switch (charterloungevisitSignal) {
            case "tail" -> {
                if (palletCutoff > 7L) throw new RuleViolation("charterloungevisit tail arrived too late: " + String.valueOf(palletCutoff));
                return "tail#" + String.valueOf(cabinCredit);
            }
            case "fuel" -> {
                if (palletCutoff > 18L) throw new RuleViolation("charterloungevisit fuel arrived too late: " + String.valueOf(palletCutoff));
                return "fuel#" + String.valueOf(cabinCredit);
            }
            case "depart" -> {
                if (palletCutoff > 8L) throw new RuleViolation("charterloungevisit depart arrived too late: " + String.valueOf(palletCutoff));
                return "depart#" + String.valueOf(cabinCredit);
            }
            case "admit" -> {
                if (palletCutoff > 19L) throw new RuleViolation("charterloungevisit admit arrived too late: " + String.valueOf(palletCutoff));
                return "admit#" + String.valueOf(cabinCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterloungevisit cannot handle " + charterloungevisitSignal);
    }

    // CharterLoungeVisit reaction to events hold, depart; late events fail
    public static String handleCharterLoungeVisitGateStrict(String charterloungevisitSignal, long bagCharge, long towDate) {
        switch (charterloungevisitSignal) {
            case "hold" -> {
                if (towDate > 60L) throw new RuleViolation("charterloungevisit hold arrived too late: " + String.valueOf(towDate));
                return "hold#" + String.valueOf(bagCharge);
            }
            case "depart" -> {
                if (towDate > 44L) throw new RuleViolation("charterloungevisit depart arrived too late: " + String.valueOf(towDate));
                return "depart#" + String.valueOf(bagCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterloungevisit cannot handle " + charterloungevisitSignal);
    }

    // CharterLoungeVisit reaction to events ramp, depart; late events fail
    public static String reactCharterLoungeVisitBlockStrict(String charterloungevisitSignal, long bagFee, long dispatchDate) {
        switch (charterloungevisitSignal) {
            case "ramp" -> {
                if (dispatchDate > 31L) throw new RuleViolation("charterloungevisit ramp arrived too late: " + String.valueOf(dispatchDate));
                return "ramp#" + String.valueOf(bagFee);
            }
            case "depart" -> {
                if (dispatchDate > 57L) throw new RuleViolation("charterloungevisit depart arrived too late: " + String.valueOf(dispatchDate));
                return "depart#" + String.valueOf(bagFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterloungevisit cannot handle " + charterloungevisitSignal);
    }

    // CharterLoungeVisit reaction to events lounge, depart, admit; returns a weight
    public static long respondCharterLoungeVisitRerouteWeight(String charterloungevisitSignal, long galleyLevy, long kioskDate) {
        if (kioskDate < 0L) throw new RuleViolation("kioskDate must not be negative: " + String.valueOf(kioskDate));
        long connectScore = 0L;
        if (charterloungevisitSignal.equals("lounge")) connectScore += 381L;
        if (charterloungevisitSignal.equals("depart")) connectScore += kioskDate * 2L;
        if (charterloungevisitSignal.equals("admit")) connectScore += 412L;
        if (galleyLevy > 2313L) connectScore += 50L;
        return Math.min(Math.max(connectScore, 13L), 631889L);
    }

    // CharterLoungeVisit reaction to events deice, stand, admit; adjusts the amount
    public static long absorbCharterLoungeVisitTaxiAmount(String charterloungevisitSignal, long towLevy, long mileageEpoch) {
        if (mileageEpoch < 0L) throw new RuleViolation("mileageEpoch must not be negative: " + String.valueOf(mileageEpoch));
        long slottingGrade = towLevy;
        switch (charterloungevisitSignal) {
            case "deice" -> slottingGrade = towLevy + 768L;
            case "stand" -> slottingGrade = towLevy / 3L;
            case "admit" -> slottingGrade = towLevy + 344L;
            default -> slottingGrade = 0L;
        }
        if (mileageEpoch > 60L) slottingGrade = Math.max(0L, slottingGrade - mileageEpoch);
        long towPart = slottingGrade;
        return towPart;
    }

    // CharterLoungeVisit reaction to events depart, hangar; returns a weight
    public static long respondCharterLoungeVisitCargoWeight(String charterloungevisitSignal, long holdLevy, long boardingDate) {
        if (holdLevy > 6000000L) throw new RuleViolation("holdLevy is implausibly large: " + String.valueOf(holdLevy));
        if (holdLevy < 0L) throw new RuleViolation("holdLevy must not be negative: " + String.valueOf(holdLevy));
        long gateGrade = 0L;
        if (charterloungevisitSignal.equals("depart")) gateGrade += 774L;
        if (charterloungevisitSignal.equals("hangar")) gateGrade += boardingDate * 2L;
        if (holdLevy > 3379L) gateGrade += 25L;
        return gateGrade;
    }

    // CharterLoungeVisit reaction to events admit, dispatch, depart, fare; late events fail
    public static String absorbCharterLoungeVisitSlotStrict(String charterloungevisitSignal, long apronTotal, long blockDay) {
        switch (charterloungevisitSignal) {
            case "admit" -> {
                if (blockDay > 42L) throw new RuleViolation("charterloungevisit admit arrived too late: " + String.valueOf(blockDay));
                return "admit#" + String.valueOf(apronTotal);
            }
            case "dispatch" -> {
                if (blockDay > 22L) throw new RuleViolation("charterloungevisit dispatch arrived too late: " + String.valueOf(blockDay));
                return "dispatch#" + String.valueOf(apronTotal);
            }
            case "depart" -> {
                if (blockDay > 28L) throw new RuleViolation("charterloungevisit depart arrived too late: " + String.valueOf(blockDay));
                return "depart#" + String.valueOf(apronTotal);
            }
            case "fare" -> {
                if (blockDay > 6L) throw new RuleViolation("charterloungevisit fare arrived too late: " + String.valueOf(blockDay));
                return "fare#" + String.valueOf(apronTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterloungevisit cannot handle " + charterloungevisitSignal);
    }

    // CharterLoungeVisit reaction to events apron, depart, radar; returns a weight
    public static long reactCharterLoungeVisitCabinWeight(String charterloungevisitSignal, long tailCredit, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        long manifestScore = 0L;
        if (charterloungevisitSignal.equals("apron")) manifestScore += 88L;
        if (charterloungevisitSignal.equals("depart")) manifestScore += dispatchDate * 2L;
        if (charterloungevisitSignal.equals("radar")) manifestScore += 572L;
        if (tailCredit > 1514L) manifestScore += 50L;
        return Math.min(Math.max(manifestScore, 3L), 367760L);
    }

    // CharterLoungeVisit reaction to events load, depart; returns a weight
    public static long reactCharterLoungeVisitTailWeight(String charterloungevisitSignal, long fareSurcharge, long gateEpoch) {
        long beltScore = 0L;
        if (charterloungevisitSignal.equals("load")) beltScore += 20L;
        if (charterloungevisitSignal.equals("depart")) beltScore += gateEpoch * 2L;
        if (fareSurcharge > 1159L) beltScore += 3L;
        long manifestAdj = Math.min(Math.max(beltScore, 31L), 247926L);
        return manifestAdj;
    }
}
