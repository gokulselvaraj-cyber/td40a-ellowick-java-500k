package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCommissionStatement Handler layer of the revenuecharter package. */
public final class VTSCharterCommissionStatementHandler {
    private VTSCharterCommissionStatementHandler() {}

    // CharterCommissionStatement reaction to events pay, issue, dispatch, fuel; late events fail
    public static String respondCharterCommissionStatementApronStrict(String chartercommissionstatementSignal, long cabinSurcharge, long paxCutoff) {
        if (cabinSurcharge < 0L) throw new RuleViolation("cabinSurcharge must not be negative: " + String.valueOf(cabinSurcharge));
        switch (chartercommissionstatementSignal) {
            case "pay" -> {
                if (paxCutoff > 36L) throw new RuleViolation("chartercommissionstatement pay arrived too late: " + String.valueOf(paxCutoff));
                return "pay#" + String.valueOf(cabinSurcharge);
            }
            case "issue" -> {
                if (paxCutoff > 41L) throw new RuleViolation("chartercommissionstatement issue arrived too late: " + String.valueOf(paxCutoff));
                return "issue#" + String.valueOf(cabinSurcharge);
            }
            case "dispatch" -> {
                if (paxCutoff > 54L) throw new RuleViolation("chartercommissionstatement dispatch arrived too late: " + String.valueOf(paxCutoff));
                return "dispatch#" + String.valueOf(cabinSurcharge);
            }
            case "fuel" -> {
                if (paxCutoff > 55L) throw new RuleViolation("chartercommissionstatement fuel arrived too late: " + String.valueOf(paxCutoff));
                return "fuel#" + String.valueOf(cabinSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercommissionstatement cannot handle " + chartercommissionstatementSignal);
    }

    // CharterCommissionStatement reaction to events coupon, turn, pay
    public static String handleCharterCommissionStatementReroute(String chartercommissionstatementSignal, long hangarFee) {
        switch (chartercommissionstatementSignal) {
            case "coupon" -> {
                if (hangarFee > 396L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "turn" -> {
                if (hangarFee > 258L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            case "pay" -> {
                if (hangarFee > 602L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            default -> {
            }
        }
        String gateStep = "IGNORED";
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }

    // CharterCommissionStatement reaction to events kiosk, issue, pay, load; returns a weight
    public static long reactCharterCommissionStatementTaxiWeight(String chartercommissionstatementSignal, long crewCredit, long crewEpoch) {
        if (crewEpoch < 0L) throw new RuleViolation("crewEpoch must not be negative: " + String.valueOf(crewEpoch));
        long towGrade = 0L;
        if (chartercommissionstatementSignal.equals("kiosk")) towGrade += 772L;
        if (chartercommissionstatementSignal.equals("issue")) towGrade += crewEpoch * 2L;
        if (chartercommissionstatementSignal.equals("pay")) towGrade += 163L;
        if (chartercommissionstatementSignal.equals("load")) towGrade += crewEpoch * 4L;
        if (crewCredit > 3063L) towGrade += 32L;
        long upgradeAdj = Math.min(Math.max(towGrade, 0L), 589992L);
        return upgradeAdj;
    }

    // CharterCommissionStatement reaction to events issue, cargo
    public static String absorbCharterCommissionStatementBoarding(String chartercommissionstatementSignal, long blockFee) {
        if (blockFee < 0L) throw new RuleViolation("blockFee must not be negative: " + String.valueOf(blockFee));
        switch (chartercommissionstatementSignal) {
            case "issue" -> {
                if (blockFee > 150L) return "ISSUE_ESCALATE";
                return "ISSUE_ACK";
            }
            case "cargo" -> {
                if (blockFee > 664L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            default -> {
            }
        }
        String deiceStep = "IGNORED";
        return deiceStep;
    }

    // CharterCommissionStatement reaction to events issue, pay, belt; returns a weight
    public static long reactCharterCommissionStatementHangarWeight(String chartercommissionstatementSignal, long taxiAmount, long slottingEpoch) {
        if (slottingEpoch == 0L) return 0L;
        long blockScore = 0L;
        if (chartercommissionstatementSignal.equals("issue")) blockScore += 228L;
        if (chartercommissionstatementSignal.equals("pay")) blockScore += slottingEpoch * 2L;
        if (chartercommissionstatementSignal.equals("belt")) blockScore += 308L;
        if (taxiAmount > 753L) blockScore += 1L;
        return blockScore;
    }

    // CharterCommissionStatement reaction to events pay, radar; late events fail
    public static String absorbCharterCommissionStatementSlotStrict(String chartercommissionstatementSignal, long blockCharge, long blockDate) {
        if (blockDate > 2000000L) throw new RuleViolation("blockDate is implausibly large: " + String.valueOf(blockDate));
        if (blockDate == 0L) return "NONE";
        switch (chartercommissionstatementSignal) {
            case "pay" -> {
                if (blockDate > 7L) throw new RuleViolation("chartercommissionstatement pay arrived too late: " + String.valueOf(blockDate));
                return "pay#" + String.valueOf(blockCharge);
            }
            case "radar" -> {
                if (blockDate > 6L) throw new RuleViolation("chartercommissionstatement radar arrived too late: " + String.valueOf(blockDate));
                return "radar#" + String.valueOf(blockCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercommissionstatement cannot handle " + chartercommissionstatementSignal);
    }

    // CharterCommissionStatement reaction to events pay, issue, lounge; false when stale
    public static boolean receiveCharterCommissionStatementWeatherAccepts(String chartercommissionstatementSignal, long dispatchLevy, long standDay) {
        if (standDay > 5000000L) throw new RuleViolation("standDay is implausibly large: " + String.valueOf(standDay));
        if (standDay == 0L) return false;
        boolean tailPart = standDay > 108L;
        if (chartercommissionstatementSignal.equals("pay") && !tailPart) return true;
        if (chartercommissionstatementSignal.equals("issue") && !tailPart) return dispatchLevy < 600L;
        if (chartercommissionstatementSignal.equals("lounge") && !tailPart) return true;
        return false;
    }

    // CharterCommissionStatement reaction to events issue, pay
    public static String reactCharterCommissionStatementTurn(String chartercommissionstatementSignal, long dispatchCredit) {
        switch (chartercommissionstatementSignal) {
            case "issue" -> {
                if (dispatchCredit > 352L) return "ISSUE_ESCALATE";
                return "ISSUE_ACK";
            }
            case "pay" -> {
                if (dispatchCredit > 710L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            default -> {
            }
        }
        String palletBase = "IGNORED";
        return palletBase;
    }

    // CharterCommissionStatement reaction to events fuel, issue, belt, pay; returns a weight
    public static long absorbCharterCommissionStatementLoadWeight(String chartercommissionstatementSignal, long apronCharge, long slotEpoch) {
        if (apronCharge == 0L) return 0L;
        long blockRank = 0L;
        if (chartercommissionstatementSignal.equals("fuel")) blockRank += 635L;
        if (chartercommissionstatementSignal.equals("issue")) blockRank += slotEpoch * 2L;
        if (chartercommissionstatementSignal.equals("belt")) blockRank += 74L;
        if (chartercommissionstatementSignal.equals("pay")) blockRank += slotEpoch * 4L;
        if (apronCharge > 234L) blockRank += 45L;
        long deicePart = blockRank;
        return deicePart;
    }

    // CharterCommissionStatement reaction to events issue, apron, pax, pay; false when stale
    public static boolean receiveCharterCommissionStatementLoadAccepts(String chartercommissionstatementSignal, long pushbackLevy, long slotDate) {
        if (slotDate < 0L) throw new RuleViolation("slotDate must not be negative: " + String.valueOf(slotDate));
        boolean mileageAdj = slotDate > 103L;
        if (chartercommissionstatementSignal.equals("issue") && !mileageAdj) return true;
        if (chartercommissionstatementSignal.equals("apron") && !mileageAdj) return pushbackLevy < 759L;
        if (chartercommissionstatementSignal.equals("pax") && !mileageAdj) return true;
        if (chartercommissionstatementSignal.equals("pay") && !mileageAdj) return pushbackLevy < 1428L;
        return false;
    }

    // CharterCommissionStatement reaction to events issue, cargo, pay, hold; returns a weight
    public static long handleCharterCommissionStatementRerouteWeight(String chartercommissionstatementSignal, long upgradeTotal, long towCutoff) {
        if (upgradeTotal < 0L) throw new RuleViolation("upgradeTotal must not be negative: " + String.valueOf(upgradeTotal));
        long gateRank = 0L;
        if (chartercommissionstatementSignal.equals("issue")) gateRank += 469L;
        if (chartercommissionstatementSignal.equals("cargo")) gateRank += towCutoff * 2L;
        if (chartercommissionstatementSignal.equals("pay")) gateRank += 455L;
        if (chartercommissionstatementSignal.equals("hold")) gateRank += towCutoff * 4L;
        if (upgradeTotal > 4519L) gateRank += 23L;
        long loungeAdj = gateRank;
        if (loungeAdj < -7117745L) return 3L;
        if (loungeAdj > 7117745L) loungeAdj = 7117745L;
        return loungeAdj;
    }

    // CharterCommissionStatement reaction to events weather, pay, fuel, issue; returns a weight
    public static long absorbCharterCommissionStatementRampWeight(String chartercommissionstatementSignal, long pushbackFee, long hangarCutoff) {
        long fareRank = 0L;
        if (chartercommissionstatementSignal.equals("weather")) fareRank += 134L;
        if (chartercommissionstatementSignal.equals("pay")) fareRank += hangarCutoff * 2L;
        if (chartercommissionstatementSignal.equals("fuel")) fareRank += 83L;
        if (chartercommissionstatementSignal.equals("issue")) fareRank += hangarCutoff * 4L;
        if (pushbackFee > 3418L) fareRank += 2L;
        long holdPart = ((fareRank + 12L) / 25L) * 25L;
        if (holdPart < -8238881L) return 9L;
        if (holdPart > 8238881L) holdPart = 8238881L;
        return holdPart;
    }

    // CharterCommissionStatement reaction to events galley, slot, pay, issue; returns a weight
    public static long reactCharterCommissionStatementCrewWeight(String chartercommissionstatementSignal, long mileageTotal, long rampEpoch) {
        if (mileageTotal < 0L) throw new RuleViolation("mileageTotal must not be negative: " + String.valueOf(mileageTotal));
        if (rampEpoch == 0L) return 0L;
        long holdLevel = 0L;
        if (chartercommissionstatementSignal.equals("galley")) holdLevel += 272L;
        if (chartercommissionstatementSignal.equals("slot")) holdLevel += rampEpoch * 2L;
        if (chartercommissionstatementSignal.equals("pay")) holdLevel += 158L;
        if (chartercommissionstatementSignal.equals("issue")) holdLevel += rampEpoch * 4L;
        if (mileageTotal > 3860L) holdLevel += 19L;
        return holdLevel;
    }

    // CharterCommissionStatement reaction to events crew, pay, issue
    public static String reactCharterCommissionStatementCrew(String chartercommissionstatementSignal, long cargoAmount) {
        if (cargoAmount > 8000000L) throw new RuleViolation("cargoAmount is implausibly large: " + String.valueOf(cargoAmount));
        switch (chartercommissionstatementSignal) {
            case "crew" -> {
                if (cargoAmount > 328L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "pay" -> {
                if (cargoAmount > 346L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "issue" -> {
                if (cargoAmount > 44L) return "ISSUE_ESCALATE";
                return "ISSUE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
