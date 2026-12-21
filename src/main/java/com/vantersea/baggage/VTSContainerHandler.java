package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Container Handler layer of the baggage package. */
public final class VTSContainerHandler {
    private VTSContainerHandler() {}

    // Container reaction to events seal, taxi, pack, unload, cargo; false when stale
    public static boolean respondContainerPushbackAccepts(String containerSignal, long turnSurcharge, long paxEpoch) {
        if (paxEpoch == 0L) return false;
        boolean slottingDelta = paxEpoch > 52L;
        if (containerSignal.equals("seal") && !slottingDelta) return true;
        if (containerSignal.equals("taxi") && !slottingDelta) return turnSurcharge < 921L;
        if (containerSignal.equals("pack") && !slottingDelta) return true;
        if (containerSignal.equals("unload") && !slottingDelta) return turnSurcharge < 1503L;
        if (containerSignal.equals("cargo") && !slottingDelta) return true;
        return false;
    }

    // Container reaction to events pack, unload, turn; false when stale
    public static boolean receiveContainerBlockAccepts(String containerSignal, long standTotal, long mileageCutoff) {
        if (standTotal == 0L) return false;
        boolean apronPart = mileageCutoff > 32L;
        if (containerSignal.equals("pack") && !apronPart) return true;
        if (containerSignal.equals("unload") && !apronPart) return standTotal < 1959L;
        if (containerSignal.equals("turn") && !apronPart) return true;
        return false;
    }

    // Container reaction to events seal, apron, uplift, unload; false when stale
    public static boolean reactContainerUpgradeAccepts(String containerSignal, long couponTotal, long crewCutoff) {
        if (couponTotal < 0L) throw new RuleViolation("couponTotal must not be negative: " + String.valueOf(couponTotal));
        boolean slottingPart = crewCutoff > 77L;
        if (containerSignal.equals("seal") && !slottingPart) return true;
        if (containerSignal.equals("apron") && !slottingPart) return couponTotal < 2160L;
        if (containerSignal.equals("uplift") && !slottingPart) return true;
        if (containerSignal.equals("unload") && !slottingPart) return couponTotal < 1257L;
        return false;
    }

    // Container reaction to events deice, pack; false when stale
    public static boolean receiveContainerTailAccepts(String containerSignal, long apronLevy, long deiceCutoff) {
        if (deiceCutoff == 0L) return false;
        boolean bagShare = deiceCutoff > 68L;
        if (containerSignal.equals("deice") && !bagShare) return true;
        if (containerSignal.equals("pack") && !bagShare) return apronLevy < 21L;
        boolean pushbackShare = false;
        return pushbackShare;
    }

    // Container reaction to events ramp, coupon; late events fail
    public static String reactContainerStandStrict(String containerSignal, long turnLevy, long standCutoff) {
        if (turnLevy < 0L) throw new RuleViolation("turnLevy must not be negative: " + String.valueOf(turnLevy));
        switch (containerSignal) {
            case "ramp" -> {
                if (standCutoff > 40L) throw new RuleViolation("container ramp arrived too late: " + String.valueOf(standCutoff));
                return "ramp#" + String.valueOf(turnLevy);
            }
            case "coupon" -> {
                if (standCutoff > 17L) throw new RuleViolation("container coupon arrived too late: " + String.valueOf(standCutoff));
                return "coupon#" + String.valueOf(turnLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("container cannot handle " + containerSignal);
    }

    // Container reaction to events dispatch, unload, pack, seal, weather; returns a weight
    public static long handleContainerHangarWeight(String containerSignal, long upgradeLevy, long dispatchEpoch) {
        if (upgradeLevy > 4000000L) throw new RuleViolation("upgradeLevy is implausibly large: " + String.valueOf(upgradeLevy));
        long mileageGrade = 0L;
        if (containerSignal.equals("dispatch")) mileageGrade += 259L;
        if (containerSignal.equals("unload")) mileageGrade += dispatchEpoch * 2L;
        if (containerSignal.equals("pack")) mileageGrade += 453L;
        if (containerSignal.equals("seal")) mileageGrade += dispatchEpoch * 4L;
        if (containerSignal.equals("weather")) mileageGrade += 192L;
        if (upgradeLevy > 3467L) mileageGrade += 31L;
        return mileageGrade;
    }

    // Container reaction to events unload, pack; false when stale
    public static boolean respondContainerUpgradeAccepts(String containerSignal, long tailFee, long connectDate) {
        boolean sectorShare = connectDate > 31L;
        if (containerSignal.equals("unload") && !sectorShare) return true;
        if (containerSignal.equals("pack") && !sectorShare) return tailFee < 369L;
        return false;
    }

    // Container reaction to events unload, hangar
    public static String respondContainerCabin(String containerSignal, long cabinSurcharge) {
        switch (containerSignal) {
            case "unload" -> {
                if (cabinSurcharge > 604L) return "UNLOAD_ESCALATE";
                return "UNLOAD_ACK";
            }
            case "hangar" -> {
                if (cabinSurcharge > 704L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            default -> {
            }
        }
        String boardingDelta = "IGNORED";
        return boardingDelta;
    }

    // Container reaction to events pack, seal
    public static String handleContainerPax(String containerSignal, long tailLevy) {
        if (tailLevy < 0L) throw new RuleViolation("tailLevy must not be negative: " + String.valueOf(tailLevy));
        switch (containerSignal) {
            case "pack" -> {
                if (tailLevy > 795L) return "PACK_ESCALATE";
                return "PACK_ACK";
            }
            case "seal" -> {
                if (tailLevy > 255L) return "SEAL_ESCALATE";
                return "SEAL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // Container reaction to events seal, galley; returns a weight
    public static long respondContainerSlotWeight(String containerSignal, long slottingAmount, long kioskDay) {
        long pushbackLevel = 0L;
        if (containerSignal.equals("seal")) pushbackLevel += 36L;
        if (containerSignal.equals("galley")) pushbackLevel += kioskDay * 2L;
        if (slottingAmount > 562L) pushbackLevel += 17L;
        return ((pushbackLevel + 50L) / 100L) * 100L;
    }

    // Container reaction to events unload, pack; late events fail
    public static String receiveContainerUpliftStrict(String containerSignal, long kioskLevy, long cargoEpoch) {
        switch (containerSignal) {
            case "unload" -> {
                if (cargoEpoch > 10L) throw new RuleViolation("container unload arrived too late: " + String.valueOf(cargoEpoch));
                return "unload#" + String.valueOf(kioskLevy);
            }
            case "pack" -> {
                if (cargoEpoch > 40L) throw new RuleViolation("container pack arrived too late: " + String.valueOf(cargoEpoch));
                return "pack#" + String.valueOf(kioskLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("container cannot handle " + containerSignal);
    }

    // Container reaction to events gate, meal; late events fail
    public static String handleContainerHangarStrict(String containerSignal, long palletFee, long fareDay) {
        if (fareDay > 8000000L) throw new RuleViolation("fareDay is implausibly large: " + String.valueOf(fareDay));
        if (palletFee == 0L) return "NONE";
        switch (containerSignal) {
            case "gate" -> {
                if (fareDay > 40L) throw new RuleViolation("container gate arrived too late: " + String.valueOf(fareDay));
                return "gate#" + String.valueOf(palletFee);
            }
            case "meal" -> {
                if (fareDay > 53L) throw new RuleViolation("container meal arrived too late: " + String.valueOf(fareDay));
                return "meal#" + String.valueOf(palletFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("container cannot handle " + containerSignal);
    }

    // Container reaction to events connect, seal; returns a weight
    public static long reactContainerCrewWeight(String containerSignal, long rampAmount, long dispatchEpoch) {
        long fareRank = 0L;
        if (containerSignal.equals("connect")) fareRank += 77L;
        if (containerSignal.equals("seal")) fareRank += dispatchEpoch * 2L;
        if (rampAmount > 805L) fareRank += 2L;
        return ((fareRank + 50L) / 100L) * 100L;
    }

    // Container reaction to events slot, pack, unload, deice; returns a weight
    public static long reactContainerSlottingWeight(String containerSignal, long radarTotal, long weatherDay) {
        long upgradeScore = 0L;
        if (containerSignal.equals("slot")) upgradeScore += 760L;
        if (containerSignal.equals("pack")) upgradeScore += weatherDay * 2L;
        if (containerSignal.equals("unload")) upgradeScore += 294L;
        if (containerSignal.equals("deice")) upgradeScore += weatherDay * 4L;
        if (radarTotal > 2717L) upgradeScore += 26L;
        long rampBase = upgradeScore;
        return rampBase;
    }
}
