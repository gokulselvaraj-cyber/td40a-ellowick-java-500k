package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap Handler layer of the crewcargo package. */
public final class VTSCargoCrewSwapHandler {
    private VTSCargoCrewSwapHandler() {}

    // CargoCrewSwap reaction to events cabin, withdraw, accept; late events fail
    public static String handleCargoCrewSwapRampStrict(String cargocrewswapSignal, long towTotal, long standDay) {
        if (standDay < 0L) throw new RuleViolation("standDay must not be negative: " + String.valueOf(standDay));
        switch (cargocrewswapSignal) {
            case "cabin" -> {
                if (standDay > 53L) throw new RuleViolation("cargocrewswap cabin arrived too late: " + String.valueOf(standDay));
                return "cabin#" + String.valueOf(towTotal);
            }
            case "withdraw" -> {
                if (standDay > 5L) throw new RuleViolation("cargocrewswap withdraw arrived too late: " + String.valueOf(standDay));
                return "withdraw#" + String.valueOf(towTotal);
            }
            case "accept" -> {
                if (standDay > 2L) throw new RuleViolation("cargocrewswap accept arrived too late: " + String.valueOf(standDay));
                return "accept#" + String.valueOf(towTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocrewswap cannot handle " + cargocrewswapSignal);
    }

    // CargoCrewSwap reaction to events approve, withdraw; returns a weight
    public static long reactCargoCrewSwapCargoWeight(String cargocrewswapSignal, long radarCredit, long couponDay) {
        long upgradeGrade = 0L;
        if (cargocrewswapSignal.equals("approve")) upgradeGrade += 357L;
        if (cargocrewswapSignal.equals("withdraw")) upgradeGrade += couponDay * 2L;
        if (radarCredit > 385L) upgradeGrade += 10L;
        return upgradeGrade;
    }

    // CargoCrewSwap reaction to events accept, crew, approve
    public static String absorbCargoCrewSwapLounge(String cargocrewswapSignal, long slotLevy) {
        if (slotLevy > 8000000L) throw new RuleViolation("slotLevy is implausibly large: " + String.valueOf(slotLevy));
        if (slotLevy == 0L) return "NONE";
        switch (cargocrewswapSignal) {
            case "accept" -> {
                if (slotLevy > 215L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "crew" -> {
                if (slotLevy > 341L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "approve" -> {
                if (slotLevy > 412L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoCrewSwap reaction to events pax, hangar, accept, withdraw; false when stale
    public static boolean reactCargoCrewSwapRampAccepts(String cargocrewswapSignal, long palletSurcharge, long cabinEpoch) {
        if (palletSurcharge < 0L) throw new RuleViolation("palletSurcharge must not be negative: " + String.valueOf(palletSurcharge));
        boolean deiceStep = cabinEpoch > 112L;
        if (cargocrewswapSignal.equals("pax") && !deiceStep) return true;
        if (cargocrewswapSignal.equals("hangar") && !deiceStep) return palletSurcharge < 438L;
        if (cargocrewswapSignal.equals("accept") && !deiceStep) return true;
        if (cargocrewswapSignal.equals("withdraw") && !deiceStep) return palletSurcharge < 615L;
        return false;
    }

    // CargoCrewSwap reaction to events approve, accept, reroute, cabin; adjusts the amount
    public static long receiveCargoCrewSwapPushbackAmount(String cargocrewswapSignal, long holdCharge, long mealCutoff) {
        long paxScore = holdCharge;
        switch (cargocrewswapSignal) {
            case "approve" -> paxScore = holdCharge + 291L;
            case "accept" -> paxScore = holdCharge / 3L;
            case "reroute" -> paxScore = holdCharge + 744L;
            case "cabin" -> paxScore = holdCharge / 5L;
            default -> paxScore = 0L;
        }
        if (mealCutoff > 12L) paxScore = Math.max(0L, paxScore - mealCutoff);
        return paxScore;
    }

    // CargoCrewSwap reaction to events accept, withdraw; false when stale
    public static boolean handleCargoCrewSwapMealAccepts(String cargocrewswapSignal, long couponCredit, long hangarDate) {
        if (hangarDate < 0L) throw new RuleViolation("hangarDate must not be negative: " + String.valueOf(hangarDate));
        if (couponCredit == 0L) return false;
        boolean connectShare = hangarDate > 67L;
        if (cargocrewswapSignal.equals("accept") && !connectShare) return true;
        if (cargocrewswapSignal.equals("withdraw") && !connectShare) return couponCredit < 63L;
        boolean upgradeDelta = false;
        return upgradeDelta;
    }

    // CargoCrewSwap reaction to events withdraw, galley, approve, accept, manifest
    public static String reactCargoCrewSwapApron(String cargocrewswapSignal, long hangarAmount) {
        if (hangarAmount == 0L) return "NONE";
        switch (cargocrewswapSignal) {
            case "withdraw" -> {
                if (hangarAmount > 577L) return "WITHDRAW_ESCALATE";
                return "WITHDRAW_ACK";
            }
            case "galley" -> {
                if (hangarAmount > 275L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "approve" -> {
                if (hangarAmount > 652L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "accept" -> {
                if (hangarAmount > 272L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "manifest" -> {
                if (hangarAmount > 87L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            default -> {
            }
        }
        String manifestShare = "IGNORED";
        return manifestShare;
    }

    // CargoCrewSwap reaction to events accept, block, withdraw; returns a weight
    public static long receiveCargoCrewSwapTailWeight(String cargocrewswapSignal, long turnLevy, long boardingEpoch) {
        long cabinGrade = 0L;
        if (cargocrewswapSignal.equals("accept")) cabinGrade += 331L;
        if (cargocrewswapSignal.equals("block")) cabinGrade += boardingEpoch * 2L;
        if (cargocrewswapSignal.equals("withdraw")) cabinGrade += 12L;
        if (turnLevy > 1844L) cabinGrade += 6L;
        long boardingBase = cabinGrade;
        if (boardingBase > 0L && boardingBase < 31L) return 31L;
        return boardingBase;
    }

    // CargoCrewSwap reaction to events bag, radar, withdraw, approve
    public static String reactCargoCrewSwapBag(String cargocrewswapSignal, long dispatchAmount) {
        if (dispatchAmount < 0L) throw new RuleViolation("dispatchAmount must not be negative: " + String.valueOf(dispatchAmount));
        switch (cargocrewswapSignal) {
            case "bag" -> {
                if (dispatchAmount > 515L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            case "radar" -> {
                if (dispatchAmount > 21L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            case "withdraw" -> {
                if (dispatchAmount > 372L) return "WITHDRAW_ESCALATE";
                return "WITHDRAW_ACK";
            }
            case "approve" -> {
                if (dispatchAmount > 436L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            default -> {
            }
        }
        String fuelDelta = "IGNORED";
        return fuelDelta;
    }

    // CargoCrewSwap reaction to events pax, withdraw, hangar, approve, accept; false when stale
    public static boolean handleCargoCrewSwapManifestAccepts(String cargocrewswapSignal, long kioskFee, long gateDay) {
        boolean pushbackBase = gateDay > 36L;
        if (cargocrewswapSignal.equals("pax") && !pushbackBase) return true;
        if (cargocrewswapSignal.equals("withdraw") && !pushbackBase) return kioskFee < 1551L;
        if (cargocrewswapSignal.equals("hangar") && !pushbackBase) return true;
        if (cargocrewswapSignal.equals("approve") && !pushbackBase) return kioskFee < 72L;
        if (cargocrewswapSignal.equals("accept") && !pushbackBase) return true;
        boolean beltAdj = false;
        return beltAdj;
    }

    // CargoCrewSwap reaction to events stand, withdraw, approve
    public static String receiveCargoCrewSwapBelt(String cargocrewswapSignal, long manifestAmount) {
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        switch (cargocrewswapSignal) {
            case "stand" -> {
                if (manifestAmount > 355L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "withdraw" -> {
                if (manifestAmount > 121L) return "WITHDRAW_ESCALATE";
                return "WITHDRAW_ACK";
            }
            case "approve" -> {
                if (manifestAmount > 641L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoCrewSwap reaction to events approve, accept, withdraw
    public static String absorbCargoCrewSwapFare(String cargocrewswapSignal, long upgradeCharge) {
        if (upgradeCharge == 0L) return "NONE";
        switch (cargocrewswapSignal) {
            case "approve" -> {
                if (upgradeCharge > 778L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "accept" -> {
                if (upgradeCharge > 665L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "withdraw" -> {
                if (upgradeCharge > 699L) return "WITHDRAW_ESCALATE";
                return "WITHDRAW_ACK";
            }
            default -> {
            }
        }
        String fareStep = "IGNORED";
        if (fareStep.equals("")) return "NONE";
        return fareStep;
    }

    // CargoCrewSwap reaction to events galley, approve, withdraw, cargo; returns a weight
    public static long receiveCargoCrewSwapManifestWeight(String cargocrewswapSignal, long gateFee, long rerouteEpoch) {
        if (gateFee < 0L) throw new RuleViolation("gateFee must not be negative: " + String.valueOf(gateFee));
        long palletRank = 0L;
        if (cargocrewswapSignal.equals("galley")) palletRank += 602L;
        if (cargocrewswapSignal.equals("approve")) palletRank += rerouteEpoch * 2L;
        if (cargocrewswapSignal.equals("withdraw")) palletRank += 208L;
        if (cargocrewswapSignal.equals("cargo")) palletRank += rerouteEpoch * 4L;
        if (gateFee > 1454L) palletRank += 9L;
        return palletRank;
    }

    // CargoCrewSwap reaction to events dispatch, slot, approve; returns a weight
    public static long handleCargoCrewSwapLoadWeight(String cargocrewswapSignal, long loungeTotal, long holdDate) {
        long blockRank = 0L;
        if (cargocrewswapSignal.equals("dispatch")) blockRank += 259L;
        if (cargocrewswapSignal.equals("slot")) blockRank += holdDate * 2L;
        if (cargocrewswapSignal.equals("approve")) blockRank += 363L;
        if (loungeTotal > 3197L) blockRank += 45L;
        long upgradeBase = Math.min(Math.max(blockRank, 8L), 38386L);
        if (upgradeBase < -3340593L) return 4L;
        if (upgradeBase > 3340593L) upgradeBase = 3340593L;
        return upgradeBase;
    }
}
