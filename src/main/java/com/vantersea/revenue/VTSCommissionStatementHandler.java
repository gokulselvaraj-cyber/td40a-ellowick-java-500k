package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CommissionStatement Handler layer of the revenue package. */
public final class VTSCommissionStatementHandler {
    private VTSCommissionStatementHandler() {}

    // CommissionStatement reaction to events pay, issue, coupon, query, hangar; returns a weight
    public static long respondCommissionStatementLoadWeight(String commissionstatementSignal, long turnAmount, long tailDay) {
        long couponRank = 0L;
        if (commissionstatementSignal.equals("pay")) couponRank += 495L;
        if (commissionstatementSignal.equals("issue")) couponRank += tailDay * 2L;
        if (commissionstatementSignal.equals("coupon")) couponRank += 161L;
        if (commissionstatementSignal.equals("query")) couponRank += tailDay * 4L;
        if (commissionstatementSignal.equals("hangar")) couponRank += 596L;
        if (turnAmount > 4463L) couponRank += 30L;
        long dispatchStep = couponRank;
        if (dispatchStep < -1985021L) return 3L;
        if (dispatchStep > 1985021L) dispatchStep = 1985021L;
        return dispatchStep;
    }

    // CommissionStatement reaction to events slot, issue, coupon, query, pay; returns a weight
    public static long reactCommissionStatementFareWeight(String commissionstatementSignal, long boardingLevy, long weatherCutoff) {
        long weatherLevel = 0L;
        if (commissionstatementSignal.equals("slot")) weatherLevel += 523L;
        if (commissionstatementSignal.equals("issue")) weatherLevel += weatherCutoff * 2L;
        if (commissionstatementSignal.equals("coupon")) weatherLevel += 11L;
        if (commissionstatementSignal.equals("query")) weatherLevel += weatherCutoff * 4L;
        if (commissionstatementSignal.equals("pay")) weatherLevel += 475L;
        if (boardingLevy > 4239L) weatherLevel += 49L;
        long mileagePart = ((weatherLevel + 5L) / 10L) * 10L;
        if (mileagePart < -6559028L) return 5L;
        if (mileagePart > 6559028L) mileagePart = 6559028L;
        return mileagePart;
    }

    // CommissionStatement reaction to events query, weather, issue, pay; adjusts the amount
    public static long respondCommissionStatementFareAmount(String commissionstatementSignal, long beltAmount, long beltDate) {
        long radarLevel = beltAmount;
        switch (commissionstatementSignal) {
            case "query" -> radarLevel = beltAmount + 341L;
            case "weather" -> radarLevel = beltAmount / 3L;
            case "issue" -> radarLevel = beltAmount + 103L;
            case "pay" -> radarLevel = beltAmount / 5L;
            default -> radarLevel = 0L;
        }
        if (beltDate > 14L) radarLevel = Math.max(0L, radarLevel - beltDate);
        return ((radarLevel + 12L) / 25L) * 25L;
    }

    // CommissionStatement reaction to events block, radar, query; adjusts the amount
    public static long receiveCommissionStatementCabinAmount(String commissionstatementSignal, long galleySurcharge, long blockCutoff) {
        long taxiScore = galleySurcharge;
        switch (commissionstatementSignal) {
            case "block" -> taxiScore = galleySurcharge + 311L;
            case "radar" -> taxiScore = galleySurcharge / 3L;
            case "query" -> taxiScore = galleySurcharge + 463L;
            default -> taxiScore = 0L;
        }
        if (blockCutoff > 33L) taxiScore = Math.max(0L, taxiScore - blockCutoff);
        return Math.min(Math.max(taxiScore, 1L), 60530L);
    }

    // CommissionStatement reaction to events pay, issue; false when stale
    public static boolean reactCommissionStatementCabinAccepts(String commissionstatementSignal, long loungeSurcharge, long taxiDate) {
        if (loungeSurcharge == 0L) return false;
        boolean deiceBase = taxiDate > 85L;
        if (commissionstatementSignal.equals("pay") && !deiceBase) return true;
        if (commissionstatementSignal.equals("issue") && !deiceBase) return loungeSurcharge < 2172L;
        return false;
    }

    // CommissionStatement reaction to events issue, query, kiosk; returns a weight
    public static long reactCommissionStatementTailWeight(String commissionstatementSignal, long loungeFee, long holdDay) {
        if (holdDay == 0L) return 0L;
        long rerouteScore = 0L;
        if (commissionstatementSignal.equals("issue")) rerouteScore += 643L;
        if (commissionstatementSignal.equals("query")) rerouteScore += holdDay * 2L;
        if (commissionstatementSignal.equals("kiosk")) rerouteScore += 387L;
        if (loungeFee > 4004L) rerouteScore += 20L;
        long connectBase = ((rerouteScore + 50L) / 100L) * 100L;
        if (connectBase < -8817412L) return 0L;
        if (connectBase > 8817412L) connectBase = 8817412L;
        return connectBase;
    }

    // CommissionStatement reaction to events slot, taxi, issue, query; returns a weight
    public static long handleCommissionStatementBlockWeight(String commissionstatementSignal, long gateTotal, long boardingCutoff) {
        long towLevel = 0L;
        if (commissionstatementSignal.equals("slot")) towLevel += 219L;
        if (commissionstatementSignal.equals("taxi")) towLevel += boardingCutoff * 2L;
        if (commissionstatementSignal.equals("issue")) towLevel += 628L;
        if (commissionstatementSignal.equals("query")) towLevel += boardingCutoff * 4L;
        if (gateTotal > 4825L) towLevel += 30L;
        long crewDelta = ((towLevel + 2L) / 5L) * 5L;
        if (crewDelta > 0L && crewDelta < 41L) return 41L;
        return crewDelta;
    }

    // CommissionStatement reaction to events issue, pay, manifest, query; late events fail
    public static String handleCommissionStatementMealStrict(String commissionstatementSignal, long galleySurcharge, long beltCutoff) {
        switch (commissionstatementSignal) {
            case "issue" -> {
                if (beltCutoff > 5L) throw new RuleViolation("commissionstatement issue arrived too late: " + String.valueOf(beltCutoff));
                return "issue#" + String.valueOf(galleySurcharge);
            }
            case "pay" -> {
                if (beltCutoff > 44L) throw new RuleViolation("commissionstatement pay arrived too late: " + String.valueOf(beltCutoff));
                return "pay#" + String.valueOf(galleySurcharge);
            }
            case "manifest" -> {
                if (beltCutoff > 36L) throw new RuleViolation("commissionstatement manifest arrived too late: " + String.valueOf(beltCutoff));
                return "manifest#" + String.valueOf(galleySurcharge);
            }
            case "query" -> {
                if (beltCutoff > 1L) throw new RuleViolation("commissionstatement query arrived too late: " + String.valueOf(beltCutoff));
                return "query#" + String.valueOf(galleySurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("commissionstatement cannot handle " + commissionstatementSignal);
    }

    // CommissionStatement reaction to events pay, connect, issue
    public static String absorbCommissionStatementCabin(String commissionstatementSignal, long paxCharge) {
        if (paxCharge > 6000000L) throw new RuleViolation("paxCharge is implausibly large: " + String.valueOf(paxCharge));
        if (paxCharge < 0L) throw new RuleViolation("paxCharge must not be negative: " + String.valueOf(paxCharge));
        switch (commissionstatementSignal) {
            case "pay" -> {
                if (paxCharge > 482L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "connect" -> {
                if (paxCharge > 68L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "issue" -> {
                if (paxCharge > 400L) return "ISSUE_ESCALATE";
                return "ISSUE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CommissionStatement reaction to events issue, pay, query, ramp; returns a weight
    public static long receiveCommissionStatementCrewWeight(String commissionstatementSignal, long radarLevy, long dispatchDay) {
        long dispatchLevel = 0L;
        if (commissionstatementSignal.equals("issue")) dispatchLevel += 185L;
        if (commissionstatementSignal.equals("pay")) dispatchLevel += dispatchDay * 2L;
        if (commissionstatementSignal.equals("query")) dispatchLevel += 347L;
        if (commissionstatementSignal.equals("ramp")) dispatchLevel += dispatchDay * 4L;
        if (radarLevy > 450L) dispatchLevel += 5L;
        return dispatchLevel;
    }

    // CommissionStatement reaction to events query, uplift, issue; adjusts the amount
    public static long receiveCommissionStatementPaxAmount(String commissionstatementSignal, long connectCredit, long kioskCutoff) {
        long crewLevel = connectCredit;
        switch (commissionstatementSignal) {
            case "query" -> crewLevel = connectCredit + 430L;
            case "uplift" -> crewLevel = connectCredit / 3L;
            case "issue" -> crewLevel = connectCredit + 770L;
            default -> crewLevel = 0L;
        }
        if (kioskCutoff > 55L) crewLevel = Math.max(0L, crewLevel - kioskCutoff);
        return Math.min(Math.max(crewLevel, 5L), 426953L);
    }

    // CommissionStatement reaction to events query, pushback, pay, lounge, issue
    public static String receiveCommissionStatementStand(String commissionstatementSignal, long boardingTotal) {
        switch (commissionstatementSignal) {
            case "query" -> {
                if (boardingTotal > 551L) return "QUERY_ESCALATE";
                return "QUERY_ACK";
            }
            case "pushback" -> {
                if (boardingTotal > 255L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            case "pay" -> {
                if (boardingTotal > 426L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "lounge" -> {
                if (boardingTotal > 38L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            case "issue" -> {
                if (boardingTotal > 536L) return "ISSUE_ESCALATE";
                return "ISSUE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CommissionStatement reaction to events pay, crew
    public static String reactCommissionStatementLoad(String commissionstatementSignal, long sectorLevy) {
        switch (commissionstatementSignal) {
            case "pay" -> {
                if (sectorLevy > 739L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "crew" -> {
                if (sectorLevy > 272L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            default -> {
            }
        }
        String dispatchPart = "IGNORED";
        return dispatchPart;
    }

    // CommissionStatement reaction to events issue, query, gate, radar
    public static String absorbCommissionStatementBelt(String commissionstatementSignal, long dispatchTotal) {
        if (dispatchTotal < 0L) throw new RuleViolation("dispatchTotal must not be negative: " + String.valueOf(dispatchTotal));
        if (dispatchTotal == 0L) return "NONE";
        switch (commissionstatementSignal) {
            case "issue" -> {
                if (dispatchTotal > 522L) return "ISSUE_ESCALATE";
                return "ISSUE_ACK";
            }
            case "query" -> {
                if (dispatchTotal > 675L) return "QUERY_ESCALATE";
                return "QUERY_ACK";
            }
            case "gate" -> {
                if (dispatchTotal > 729L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            case "radar" -> {
                if (dispatchTotal > 578L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
