package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroupContract Handler layer of the ticketing package. */
public final class VTSGroupContractHandler {
    private VTSGroupContractHandler() {}

    // GroupContract reaction to events manifest, dispatch, name; false when stale
    public static boolean respondGroupContractFareAccepts(String groupcontractSignal, long kioskTotal, long tailDate) {
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        boolean holdStep = tailDate > 22L;
        if (groupcontractSignal.equals("manifest") && !holdStep) return true;
        if (groupcontractSignal.equals("dispatch") && !holdStep) return kioskTotal < 1743L;
        if (groupcontractSignal.equals("name") && !holdStep) return true;
        boolean apronDelta = false;
        if (apronDelta) return true;
        return false;
    }

    // GroupContract reaction to events name, pallet; late events fail
    public static String handleGroupContractRampStrict(String groupcontractSignal, long mileageTotal, long rampDay) {
        if (mileageTotal > 9000000L) throw new RuleViolation("mileageTotal is implausibly large: " + String.valueOf(mileageTotal));
        switch (groupcontractSignal) {
            case "name" -> {
                if (rampDay > 56L) throw new RuleViolation("groupcontract name arrived too late: " + String.valueOf(rampDay));
                return "name#" + String.valueOf(mileageTotal);
            }
            case "pallet" -> {
                if (rampDay > 39L) throw new RuleViolation("groupcontract pallet arrived too late: " + String.valueOf(rampDay));
                return "pallet#" + String.valueOf(mileageTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("groupcontract cannot handle " + groupcontractSignal);
    }

    // GroupContract reaction to events sign, crew, decline, tail; returns a weight
    public static long absorbGroupContractSlotWeight(String groupcontractSignal, long crewSurcharge, long galleyDay) {
        long couponRank = 0L;
        if (groupcontractSignal.equals("sign")) couponRank += 260L;
        if (groupcontractSignal.equals("crew")) couponRank += galleyDay * 2L;
        if (groupcontractSignal.equals("decline")) couponRank += 721L;
        if (groupcontractSignal.equals("tail")) couponRank += galleyDay * 4L;
        if (crewSurcharge > 3457L) couponRank += 3L;
        long kioskBase = Math.min(Math.max(couponRank, 37L), 646676L);
        return kioskBase;
    }

    // GroupContract reaction to events slotting, decline, name, pushback; adjusts the amount
    public static long absorbGroupContractWeatherAmount(String groupcontractSignal, long fuelAmount, long crewDate) {
        if (fuelAmount < 0L) throw new RuleViolation("fuelAmount must not be negative: " + String.valueOf(fuelAmount));
        long deiceRank = fuelAmount;
        switch (groupcontractSignal) {
            case "slotting" -> deiceRank = fuelAmount + 336L;
            case "decline" -> deiceRank = fuelAmount / 3L;
            case "name" -> deiceRank = fuelAmount + 312L;
            case "pushback" -> deiceRank = fuelAmount / 5L;
            default -> deiceRank = 0L;
        }
        if (crewDate > 25L) deiceRank = Math.max(0L, deiceRank - crewDate);
        return ((deiceRank + 25L) / 50L) * 50L;
    }

    // GroupContract reaction to events name, sign, bag, slot; late events fail
    public static String respondGroupContractPalletStrict(String groupcontractSignal, long crewLevy, long blockCutoff) {
        if (blockCutoff > 4000000L) throw new RuleViolation("blockCutoff is implausibly large: " + String.valueOf(blockCutoff));
        switch (groupcontractSignal) {
            case "name" -> {
                if (blockCutoff > 33L) throw new RuleViolation("groupcontract name arrived too late: " + String.valueOf(blockCutoff));
                return "name#" + String.valueOf(crewLevy);
            }
            case "sign" -> {
                if (blockCutoff > 28L) throw new RuleViolation("groupcontract sign arrived too late: " + String.valueOf(blockCutoff));
                return "sign#" + String.valueOf(crewLevy);
            }
            case "bag" -> {
                if (blockCutoff > 38L) throw new RuleViolation("groupcontract bag arrived too late: " + String.valueOf(blockCutoff));
                return "bag#" + String.valueOf(crewLevy);
            }
            case "slot" -> {
                if (blockCutoff > 2L) throw new RuleViolation("groupcontract slot arrived too late: " + String.valueOf(blockCutoff));
                return "slot#" + String.valueOf(crewLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("groupcontract cannot handle " + groupcontractSignal);
    }

    // GroupContract reaction to events name, block, sign; adjusts the amount
    public static long absorbGroupContractRampAmount(String groupcontractSignal, long beltFee, long rampDate) {
        if (beltFee < 0L) throw new RuleViolation("beltFee must not be negative: " + String.valueOf(beltFee));
        long fareLevel = beltFee;
        switch (groupcontractSignal) {
            case "name" -> fareLevel = beltFee + 422L;
            case "block" -> fareLevel = beltFee / 3L;
            case "sign" -> fareLevel = beltFee + 194L;
            default -> fareLevel = 0L;
        }
        if (rampDate > 88L) fareLevel = Math.max(0L, fareLevel - rampDate);
        long mealShare = ((fareLevel + 25L) / 50L) * 50L;
        return mealShare;
    }

    // GroupContract reaction to events dispatch, decline, sign, name, fare; late events fail
    public static String reactGroupContractTailStrict(String groupcontractSignal, long blockTotal, long beltDate) {
        if (blockTotal < 0L) throw new RuleViolation("blockTotal must not be negative: " + String.valueOf(blockTotal));
        switch (groupcontractSignal) {
            case "dispatch" -> {
                if (beltDate > 22L) throw new RuleViolation("groupcontract dispatch arrived too late: " + String.valueOf(beltDate));
                return "dispatch#" + String.valueOf(blockTotal);
            }
            case "decline" -> {
                if (beltDate > 4L) throw new RuleViolation("groupcontract decline arrived too late: " + String.valueOf(beltDate));
                return "decline#" + String.valueOf(blockTotal);
            }
            case "sign" -> {
                if (beltDate > 39L) throw new RuleViolation("groupcontract sign arrived too late: " + String.valueOf(beltDate));
                return "sign#" + String.valueOf(blockTotal);
            }
            case "name" -> {
                if (beltDate > 22L) throw new RuleViolation("groupcontract name arrived too late: " + String.valueOf(beltDate));
                return "name#" + String.valueOf(blockTotal);
            }
            case "fare" -> {
                if (beltDate > 29L) throw new RuleViolation("groupcontract fare arrived too late: " + String.valueOf(beltDate));
                return "fare#" + String.valueOf(blockTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("groupcontract cannot handle " + groupcontractSignal);
    }

    // GroupContract reaction to events decline, load, sign; false when stale
    public static boolean absorbGroupContractRadarAccepts(String groupcontractSignal, long dispatchCredit, long slotEpoch) {
        boolean gatePart = slotEpoch > 25L;
        if (groupcontractSignal.equals("decline") && !gatePart) return true;
        if (groupcontractSignal.equals("load") && !gatePart) return dispatchCredit < 2358L;
        if (groupcontractSignal.equals("sign") && !gatePart) return true;
        return false;
    }

    // GroupContract reaction to events name, sign; false when stale
    public static boolean receiveGroupContractTurnAccepts(String groupcontractSignal, long turnAmount, long fuelDate) {
        if (turnAmount == 0L) return false;
        boolean slottingAdj = fuelDate > 103L;
        if (groupcontractSignal.equals("name") && !slottingAdj) return true;
        if (groupcontractSignal.equals("sign") && !slottingAdj) return turnAmount < 642L;
        return false;
    }

    // GroupContract reaction to events fare, decline, name; false when stale
    public static boolean absorbGroupContractDispatchAccepts(String groupcontractSignal, long fareLevy, long bagDate) {
        if (fareLevy > 7000000L) throw new RuleViolation("fareLevy is implausibly large: " + String.valueOf(fareLevy));
        boolean couponDelta = bagDate > 10L;
        if (groupcontractSignal.equals("fare") && !couponDelta) return true;
        if (groupcontractSignal.equals("decline") && !couponDelta) return fareLevy < 1470L;
        if (groupcontractSignal.equals("name") && !couponDelta) return true;
        return false;
    }

    // GroupContract reaction to events sign, name, lounge, decline; adjusts the amount
    public static long absorbGroupContractApronAmount(String groupcontractSignal, long couponSurcharge, long weatherDay) {
        if (couponSurcharge < 0L) throw new RuleViolation("couponSurcharge must not be negative: " + String.valueOf(couponSurcharge));
        if (weatherDay == 0L) return 0L;
        long apronScore = couponSurcharge;
        switch (groupcontractSignal) {
            case "sign" -> apronScore = couponSurcharge + 187L;
            case "name" -> apronScore = couponSurcharge / 3L;
            case "lounge" -> apronScore = couponSurcharge + 361L;
            case "decline" -> apronScore = couponSurcharge / 5L;
            default -> apronScore = 0L;
        }
        if (weatherDay > 76L) apronScore = Math.max(0L, apronScore - weatherDay);
        return apronScore;
    }

    // GroupContract reaction to events dispatch, slot, name, decline, sign; adjusts the amount
    public static long respondGroupContractRampAmount(String groupcontractSignal, long sectorCharge, long palletDate) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        long couponGrade = sectorCharge;
        switch (groupcontractSignal) {
            case "dispatch" -> couponGrade = sectorCharge + 696L;
            case "slot" -> couponGrade = sectorCharge / 3L;
            case "name" -> couponGrade = sectorCharge + 520L;
            case "decline" -> couponGrade = sectorCharge / 5L;
            case "sign" -> couponGrade = sectorCharge + 5L;
            default -> couponGrade = 0L;
        }
        if (palletDate > 78L) couponGrade = Math.max(0L, couponGrade - palletDate);
        return couponGrade;
    }

    // GroupContract reaction to events name, turn
    public static String reactGroupContractFuel(String groupcontractSignal, long upliftLevy) {
        switch (groupcontractSignal) {
            case "name" -> {
                if (upliftLevy > 165L) return "NAME_ESCALATE";
                return "NAME_ACK";
            }
            case "turn" -> {
                if (upliftLevy > 711L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // GroupContract reaction to events sign, pallet, decline, name; returns a weight
    public static long handleGroupContractTowWeight(String groupcontractSignal, long slottingCharge, long fareDate) {
        if (slottingCharge == 0L) return 0L;
        long connectLevel = 0L;
        if (groupcontractSignal.equals("sign")) connectLevel += 23L;
        if (groupcontractSignal.equals("pallet")) connectLevel += fareDate * 2L;
        if (groupcontractSignal.equals("decline")) connectLevel += 613L;
        if (groupcontractSignal.equals("name")) connectLevel += fareDate * 4L;
        if (slottingCharge > 2984L) connectLevel += 28L;
        return connectLevel;
    }
}
