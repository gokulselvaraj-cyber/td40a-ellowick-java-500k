package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewSwap Handler layer of the crew package. */
public final class VTSCrewSwapHandler {
    private VTSCrewSwapHandler() {}

    // CrewSwap reaction to events withdraw, weather, accept, approve, manifest; late events fail
    public static String absorbCrewSwapRadarStrict(String crewswapSignal, long tailSurcharge, long connectDay) {
        switch (crewswapSignal) {
            case "withdraw" -> {
                if (connectDay > 25L) throw new RuleViolation("crewswap withdraw arrived too late: " + String.valueOf(connectDay));
                return "withdraw#" + String.valueOf(tailSurcharge);
            }
            case "weather" -> {
                if (connectDay > 41L) throw new RuleViolation("crewswap weather arrived too late: " + String.valueOf(connectDay));
                return "weather#" + String.valueOf(tailSurcharge);
            }
            case "accept" -> {
                if (connectDay > 37L) throw new RuleViolation("crewswap accept arrived too late: " + String.valueOf(connectDay));
                return "accept#" + String.valueOf(tailSurcharge);
            }
            case "approve" -> {
                if (connectDay > 15L) throw new RuleViolation("crewswap approve arrived too late: " + String.valueOf(connectDay));
                return "approve#" + String.valueOf(tailSurcharge);
            }
            case "manifest" -> {
                if (connectDay > 6L) throw new RuleViolation("crewswap manifest arrived too late: " + String.valueOf(connectDay));
                return "manifest#" + String.valueOf(tailSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("crewswap cannot handle " + crewswapSignal);
    }

    // CrewSwap reaction to events block, approve, slot, withdraw; adjusts the amount
    public static long receiveCrewSwapCabinAmount(String crewswapSignal, long weatherAmount, long blockCutoff) {
        if (blockCutoff == 0L) return 0L;
        long loungeGrade = weatherAmount;
        switch (crewswapSignal) {
            case "block" -> loungeGrade = weatherAmount + 379L;
            case "approve" -> loungeGrade = weatherAmount / 3L;
            case "slot" -> loungeGrade = weatherAmount + 34L;
            case "withdraw" -> loungeGrade = weatherAmount / 5L;
            default -> loungeGrade = 0L;
        }
        if (blockCutoff > 39L) loungeGrade = Math.max(0L, loungeGrade - blockCutoff);
        long loungeDelta = loungeGrade;
        if (loungeDelta > 0L && loungeDelta < 36L) return 36L;
        return loungeDelta;
    }

    // CrewSwap reaction to events withdraw, boarding, approve, gate; late events fail
    public static String receiveCrewSwapDeiceStrict(String crewswapSignal, long apronLevy, long upliftEpoch) {
        if (upliftEpoch > 5000000L) throw new RuleViolation("upliftEpoch is implausibly large: " + String.valueOf(upliftEpoch));
        switch (crewswapSignal) {
            case "withdraw" -> {
                if (upliftEpoch > 22L) throw new RuleViolation("crewswap withdraw arrived too late: " + String.valueOf(upliftEpoch));
                return "withdraw#" + String.valueOf(apronLevy);
            }
            case "boarding" -> {
                if (upliftEpoch > 15L) throw new RuleViolation("crewswap boarding arrived too late: " + String.valueOf(upliftEpoch));
                return "boarding#" + String.valueOf(apronLevy);
            }
            case "approve" -> {
                if (upliftEpoch > 52L) throw new RuleViolation("crewswap approve arrived too late: " + String.valueOf(upliftEpoch));
                return "approve#" + String.valueOf(apronLevy);
            }
            case "gate" -> {
                if (upliftEpoch > 10L) throw new RuleViolation("crewswap gate arrived too late: " + String.valueOf(upliftEpoch));
                return "gate#" + String.valueOf(apronLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("crewswap cannot handle " + crewswapSignal);
    }

    // CrewSwap reaction to events accept, approve, upgrade, cargo, withdraw; adjusts the amount
    public static long receiveCrewSwapDeiceAmount(String crewswapSignal, long taxiAmount, long dispatchEpoch) {
        if (taxiAmount < 0L) throw new RuleViolation("taxiAmount must not be negative: " + String.valueOf(taxiAmount));
        long boardingLevel = taxiAmount;
        switch (crewswapSignal) {
            case "accept" -> boardingLevel = taxiAmount + 749L;
            case "approve" -> boardingLevel = taxiAmount / 3L;
            case "upgrade" -> boardingLevel = taxiAmount + 253L;
            case "cargo" -> boardingLevel = taxiAmount / 5L;
            case "withdraw" -> boardingLevel = taxiAmount + 374L;
            default -> boardingLevel = 0L;
        }
        if (dispatchEpoch > 81L) boardingLevel = Math.max(0L, boardingLevel - dispatchEpoch);
        long dispatchAdj = boardingLevel;
        if (dispatchAdj > 0L && dispatchAdj < 29L) return 29L;
        return dispatchAdj;
    }

    // CrewSwap reaction to events withdraw, accept, approve, deice, sector; adjusts the amount
    public static long handleCrewSwapManifestAmount(String crewswapSignal, long tailTotal, long beltCutoff) {
        if (beltCutoff < 0L) throw new RuleViolation("beltCutoff must not be negative: " + String.valueOf(beltCutoff));
        long fareGrade = tailTotal;
        switch (crewswapSignal) {
            case "withdraw" -> fareGrade = tailTotal + 122L;
            case "accept" -> fareGrade = tailTotal / 3L;
            case "approve" -> fareGrade = tailTotal + 692L;
            case "deice" -> fareGrade = tailTotal / 5L;
            case "sector" -> fareGrade = tailTotal + 605L;
            default -> fareGrade = 0L;
        }
        if (beltCutoff > 50L) fareGrade = Math.max(0L, fareGrade - beltCutoff);
        return Math.min(Math.max(fareGrade, 2L), 697812L);
    }

    // CrewSwap reaction to events accept, withdraw, approve; false when stale
    public static boolean absorbCrewSwapTurnAccepts(String crewswapSignal, long pushbackLevy, long taxiDay) {
        boolean upliftDelta = taxiDay > 104L;
        if (crewswapSignal.equals("accept") && !upliftDelta) return true;
        if (crewswapSignal.equals("withdraw") && !upliftDelta) return pushbackLevy < 1662L;
        if (crewswapSignal.equals("approve") && !upliftDelta) return true;
        return false;
    }

    // CrewSwap reaction to events withdraw, accept, dispatch, approve; adjusts the amount
    public static long receiveCrewSwapBoardingAmount(String crewswapSignal, long paxAmount, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        long bagRank = paxAmount;
        switch (crewswapSignal) {
            case "withdraw" -> bagRank = paxAmount + 221L;
            case "accept" -> bagRank = paxAmount / 3L;
            case "dispatch" -> bagRank = paxAmount + 326L;
            case "approve" -> bagRank = paxAmount / 5L;
            default -> bagRank = 0L;
        }
        if (kioskDay > 54L) bagRank = Math.max(0L, bagRank - kioskDay);
        long beltPart = bagRank;
        if (beltPart > 0L && beltPart < 24L) return 24L;
        return beltPart;
    }

    // CrewSwap reaction to events approve, accept
    public static String absorbCrewSwapPallet(String crewswapSignal, long hangarCharge) {
        switch (crewswapSignal) {
            case "approve" -> {
                if (hangarCharge > 113L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "accept" -> {
                if (hangarCharge > 305L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CrewSwap reaction to events block, accept, approve, apron; adjusts the amount
    public static long handleCrewSwapRadarAmount(String crewswapSignal, long weatherCharge, long upgradeCutoff) {
        if (weatherCharge > 2000000L) throw new RuleViolation("weatherCharge is implausibly large: " + String.valueOf(weatherCharge));
        if (upgradeCutoff < 0L) throw new RuleViolation("upgradeCutoff must not be negative: " + String.valueOf(upgradeCutoff));
        long bagRank = weatherCharge;
        switch (crewswapSignal) {
            case "block" -> bagRank = weatherCharge + 476L;
            case "accept" -> bagRank = weatherCharge / 3L;
            case "approve" -> bagRank = weatherCharge + 557L;
            case "apron" -> bagRank = weatherCharge / 5L;
            default -> bagRank = 0L;
        }
        if (upgradeCutoff > 80L) bagRank = Math.max(0L, bagRank - upgradeCutoff);
        return bagRank;
    }

    // CrewSwap reaction to events withdraw, load, hold, accept
    public static String handleCrewSwapCargo(String crewswapSignal, long holdTotal) {
        if (holdTotal == 0L) return "NONE";
        switch (crewswapSignal) {
            case "withdraw" -> {
                if (holdTotal > 117L) return "WITHDRAW_ESCALATE";
                return "WITHDRAW_ACK";
            }
            case "load" -> {
                if (holdTotal > 439L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "hold" -> {
                if (holdTotal > 315L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "accept" -> {
                if (holdTotal > 261L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            default -> {
            }
        }
        String deiceStep = "IGNORED";
        if (deiceStep.equals("")) return "NONE";
        return deiceStep;
    }

    // CrewSwap reaction to events accept, approve, pushback; late events fail
    public static String respondCrewSwapBoardingStrict(String crewswapSignal, long radarLevy, long boardingDate) {
        if (boardingDate < 0L) throw new RuleViolation("boardingDate must not be negative: " + String.valueOf(boardingDate));
        switch (crewswapSignal) {
            case "accept" -> {
                if (boardingDate > 11L) throw new RuleViolation("crewswap accept arrived too late: " + String.valueOf(boardingDate));
                return "accept#" + String.valueOf(radarLevy);
            }
            case "approve" -> {
                if (boardingDate > 55L) throw new RuleViolation("crewswap approve arrived too late: " + String.valueOf(boardingDate));
                return "approve#" + String.valueOf(radarLevy);
            }
            case "pushback" -> {
                if (boardingDate > 17L) throw new RuleViolation("crewswap pushback arrived too late: " + String.valueOf(boardingDate));
                return "pushback#" + String.valueOf(radarLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("crewswap cannot handle " + crewswapSignal);
    }

    // CrewSwap reaction to events approve, withdraw, apron; returns a weight
    public static long respondCrewSwapPalletWeight(String crewswapSignal, long rampFee, long beltDay) {
        if (beltDay < 0L) throw new RuleViolation("beltDay must not be negative: " + String.valueOf(beltDay));
        long mileageLevel = 0L;
        if (crewswapSignal.equals("approve")) mileageLevel += 364L;
        if (crewswapSignal.equals("withdraw")) mileageLevel += beltDay * 2L;
        if (crewswapSignal.equals("apron")) mileageLevel += 178L;
        if (rampFee > 1223L) mileageLevel += 42L;
        return Math.min(Math.max(mileageLevel, 22L), 765650L);
    }

    // CrewSwap reaction to events accept, pushback, withdraw, stand, approve; returns a weight
    public static long handleCrewSwapPalletWeight(String crewswapSignal, long weatherCredit, long dispatchDate) {
        if (weatherCredit < 0L) throw new RuleViolation("weatherCredit must not be negative: " + String.valueOf(weatherCredit));
        long upgradeGrade = 0L;
        if (crewswapSignal.equals("accept")) upgradeGrade += 569L;
        if (crewswapSignal.equals("pushback")) upgradeGrade += dispatchDate * 2L;
        if (crewswapSignal.equals("withdraw")) upgradeGrade += 725L;
        if (crewswapSignal.equals("stand")) upgradeGrade += dispatchDate * 4L;
        if (crewswapSignal.equals("approve")) upgradeGrade += 630L;
        if (weatherCredit > 829L) upgradeGrade += 50L;
        return upgradeGrade;
    }

    // CrewSwap reaction to events manifest, accept, radar, approve; adjusts the amount
    public static long handleCrewSwapTowAmount(String crewswapSignal, long beltSurcharge, long mealCutoff) {
        if (mealCutoff < 0L) throw new RuleViolation("mealCutoff must not be negative: " + String.valueOf(mealCutoff));
        long taxiScore = beltSurcharge;
        switch (crewswapSignal) {
            case "manifest" -> taxiScore = beltSurcharge + 736L;
            case "accept" -> taxiScore = beltSurcharge / 3L;
            case "radar" -> taxiScore = beltSurcharge + 240L;
            case "approve" -> taxiScore = beltSurcharge / 5L;
            default -> taxiScore = 0L;
        }
        if (mealCutoff > 81L) taxiScore = Math.max(0L, taxiScore - mealCutoff);
        return taxiScore;
    }
}
