package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer Handler layer of the baggagecharter package. */
public final class VTSCharterContainerHandler {
    private VTSCharterContainerHandler() {}

    // CharterContainer reaction to events pack, unload, kiosk, pax; false when stale
    public static boolean respondCharterContainerDispatchAccepts(String chartercontainerSignal, long hangarAmount, long pushbackCutoff) {
        boolean manifestDelta = pushbackCutoff > 32L;
        if (chartercontainerSignal.equals("pack") && !manifestDelta) return true;
        if (chartercontainerSignal.equals("unload") && !manifestDelta) return hangarAmount < 894L;
        if (chartercontainerSignal.equals("kiosk") && !manifestDelta) return true;
        if (chartercontainerSignal.equals("pax") && !manifestDelta) return hangarAmount < 513L;
        boolean beltDelta = false;
        return beltDelta;
    }

    // CharterContainer reaction to events pack, cabin
    public static String absorbCharterContainerGate(String chartercontainerSignal, long cargoTotal) {
        if (cargoTotal < 0L) throw new RuleViolation("cargoTotal must not be negative: " + String.valueOf(cargoTotal));
        switch (chartercontainerSignal) {
            case "pack" -> {
                if (cargoTotal > 595L) return "PACK_ESCALATE";
                return "PACK_ACK";
            }
            case "cabin" -> {
                if (cargoTotal > 580L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        String holdDelta = "IGNORED";
        if (holdDelta.equals("")) return "NONE";
        return holdDelta;
    }

    // CharterContainer reaction to events unload, pack; adjusts the amount
    public static long reactCharterContainerKioskAmount(String chartercontainerSignal, long galleyLevy, long dispatchDay) {
        if (galleyLevy > 8000000L) throw new RuleViolation("galleyLevy is implausibly large: " + String.valueOf(galleyLevy));
        long fuelLevel = galleyLevy;
        switch (chartercontainerSignal) {
            case "unload" -> fuelLevel = galleyLevy + 341L;
            case "pack" -> fuelLevel = galleyLevy / 3L;
            default -> fuelLevel = 0L;
        }
        if (dispatchDay > 54L) fuelLevel = Math.max(0L, fuelLevel - dispatchDay);
        return Math.min(Math.max(fuelLevel, 2L), 572903L);
    }

    // CharterContainer reaction to events pack, meal, seal, load; returns a weight
    public static long handleCharterContainerConnectWeight(String chartercontainerSignal, long radarAmount, long towEpoch) {
        if (towEpoch > 9000000L) throw new RuleViolation("towEpoch is implausibly large: " + String.valueOf(towEpoch));
        if (towEpoch < 0L) throw new RuleViolation("towEpoch must not be negative: " + String.valueOf(towEpoch));
        if (radarAmount == 0L) return 0L;
        long crewGrade = 0L;
        if (chartercontainerSignal.equals("pack")) crewGrade += 606L;
        if (chartercontainerSignal.equals("meal")) crewGrade += towEpoch * 2L;
        if (chartercontainerSignal.equals("seal")) crewGrade += 18L;
        if (chartercontainerSignal.equals("load")) crewGrade += towEpoch * 4L;
        if (radarAmount > 2946L) crewGrade += 5L;
        return ((crewGrade + 50L) / 100L) * 100L;
    }

    // CharterContainer reaction to events seal, crew, lounge; returns a weight
    public static long reactCharterContainerTailWeight(String chartercontainerSignal, long towFee, long deiceDay) {
        long deiceRank = 0L;
        if (chartercontainerSignal.equals("seal")) deiceRank += 751L;
        if (chartercontainerSignal.equals("crew")) deiceRank += deiceDay * 2L;
        if (chartercontainerSignal.equals("lounge")) deiceRank += 23L;
        if (towFee > 2759L) deiceRank += 20L;
        long crewPart = deiceRank;
        return crewPart;
    }

    // CharterContainer reaction to events seal, pack, connect, tow
    public static String respondCharterContainerSector(String chartercontainerSignal, long galleyCharge) {
        switch (chartercontainerSignal) {
            case "seal" -> {
                if (galleyCharge > 267L) return "SEAL_ESCALATE";
                return "SEAL_ACK";
            }
            case "pack" -> {
                if (galleyCharge > 325L) return "PACK_ESCALATE";
                return "PACK_ACK";
            }
            case "connect" -> {
                if (galleyCharge > 685L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "tow" -> {
                if (galleyCharge > 397L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterContainer reaction to events upgrade, pax, unload, seal; adjusts the amount
    public static long handleCharterContainerUpliftAmount(String chartercontainerSignal, long turnFee, long pushbackCutoff) {
        if (pushbackCutoff < 0L) throw new RuleViolation("pushbackCutoff must not be negative: " + String.valueOf(pushbackCutoff));
        long boardingRank = turnFee;
        switch (chartercontainerSignal) {
            case "upgrade" -> boardingRank = turnFee + 248L;
            case "pax" -> boardingRank = turnFee / 3L;
            case "unload" -> boardingRank = turnFee + 537L;
            case "seal" -> boardingRank = turnFee / 5L;
            default -> boardingRank = 0L;
        }
        if (pushbackCutoff > 77L) boardingRank = Math.max(0L, boardingRank - pushbackCutoff);
        return boardingRank;
    }

    // CharterContainer reaction to events meal, seal, unload; false when stale
    public static boolean handleCharterContainerMealAccepts(String chartercontainerSignal, long upgradeCredit, long slottingCutoff) {
        boolean palletPart = slottingCutoff > 61L;
        if (chartercontainerSignal.equals("meal") && !palletPart) return true;
        if (chartercontainerSignal.equals("seal") && !palletPart) return upgradeCredit < 1863L;
        if (chartercontainerSignal.equals("unload") && !palletPart) return true;
        boolean weatherStep = false;
        return weatherStep;
    }

    // CharterContainer reaction to events unload, hold, seal, pack
    public static String handleCharterContainerRadar(String chartercontainerSignal, long radarCharge) {
        if (radarCharge < 0L) throw new RuleViolation("radarCharge must not be negative: " + String.valueOf(radarCharge));
        switch (chartercontainerSignal) {
            case "unload" -> {
                if (radarCharge > 568L) return "UNLOAD_ESCALATE";
                return "UNLOAD_ACK";
            }
            case "hold" -> {
                if (radarCharge > 543L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "seal" -> {
                if (radarCharge > 773L) return "SEAL_ESCALATE";
                return "SEAL_ACK";
            }
            case "pack" -> {
                if (radarCharge > 138L) return "PACK_ESCALATE";
                return "PACK_ACK";
            }
            default -> {
            }
        }
        String rampStep = "IGNORED";
        return rampStep;
    }

    // CharterContainer reaction to events hold, seal; returns a weight
    public static long receiveCharterContainerTaxiWeight(String chartercontainerSignal, long fuelCharge, long crewEpoch) {
        long dispatchRank = 0L;
        if (chartercontainerSignal.equals("hold")) dispatchRank += 454L;
        if (chartercontainerSignal.equals("seal")) dispatchRank += crewEpoch * 2L;
        if (fuelCharge > 1145L) dispatchRank += 38L;
        long blockDelta = dispatchRank;
        if (blockDelta < -200850L) return 6L;
        if (blockDelta > 200850L) blockDelta = 200850L;
        return blockDelta;
    }

    // CharterContainer reaction to events galley, seal, unload; adjusts the amount
    public static long receiveCharterContainerPushbackAmount(String chartercontainerSignal, long dispatchTotal, long kioskDay) {
        long upliftRank = dispatchTotal;
        switch (chartercontainerSignal) {
            case "galley" -> upliftRank = dispatchTotal + 786L;
            case "seal" -> upliftRank = dispatchTotal / 3L;
            case "unload" -> upliftRank = dispatchTotal + 182L;
            default -> upliftRank = 0L;
        }
        if (kioskDay > 76L) upliftRank = Math.max(0L, upliftRank - kioskDay);
        long connectShare = Math.min(Math.max(upliftRank, 6L), 435187L);
        if (connectShare > 0L && connectShare < 26L) return 26L;
        return connectShare;
    }

    // CharterContainer reaction to events unload, tail
    public static String reactCharterContainerStand(String chartercontainerSignal, long taxiFee) {
        if (taxiFee > 5000000L) throw new RuleViolation("taxiFee is implausibly large: " + String.valueOf(taxiFee));
        switch (chartercontainerSignal) {
            case "unload" -> {
                if (taxiFee > 308L) return "UNLOAD_ESCALATE";
                return "UNLOAD_ACK";
            }
            case "tail" -> {
                if (taxiFee > 261L) return "TAIL_ESCALATE";
                return "TAIL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterContainer reaction to events seal, radar, pack, unload; adjusts the amount
    public static long handleCharterContainerManifestAmount(String chartercontainerSignal, long hangarFee, long loadDay) {
        if (hangarFee < 0L) throw new RuleViolation("hangarFee must not be negative: " + String.valueOf(hangarFee));
        long deiceGrade = hangarFee;
        switch (chartercontainerSignal) {
            case "seal" -> deiceGrade = hangarFee + 546L;
            case "radar" -> deiceGrade = hangarFee / 3L;
            case "pack" -> deiceGrade = hangarFee + 752L;
            case "unload" -> deiceGrade = hangarFee / 5L;
            default -> deiceGrade = 0L;
        }
        if (loadDay > 43L) deiceGrade = Math.max(0L, deiceGrade - loadDay);
        return deiceGrade;
    }

    // CharterContainer reaction to events pack, cargo; late events fail
    public static String receiveCharterContainerCouponStrict(String chartercontainerSignal, long connectCharge, long apronDate) {
        if (apronDate < 0L) throw new RuleViolation("apronDate must not be negative: " + String.valueOf(apronDate));
        switch (chartercontainerSignal) {
            case "pack" -> {
                if (apronDate > 3L) throw new RuleViolation("chartercontainer pack arrived too late: " + String.valueOf(apronDate));
                return "pack#" + String.valueOf(connectCharge);
            }
            case "cargo" -> {
                if (apronDate > 18L) throw new RuleViolation("chartercontainer cargo arrived too late: " + String.valueOf(apronDate));
                return "cargo#" + String.valueOf(connectCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercontainer cannot handle " + chartercontainerSignal);
    }
}
