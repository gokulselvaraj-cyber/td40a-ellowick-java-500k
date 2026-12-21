package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** HangarSlot Handler layer of the maintenance package. */
public final class VTSHangarSlotHandler {
    private VTSHangarSlotHandler() {}

    // HangarSlot reaction to events occupy, allot, vacate, stand, radar; false when stale
    public static boolean handleHangarSlotPaxAccepts(String hangarslotSignal, long dispatchTotal, long upgradeDay) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        if (upgradeDay == 0L) return false;
        boolean slottingAdj = upgradeDay > 87L;
        if (hangarslotSignal.equals("occupy") && !slottingAdj) return true;
        if (hangarslotSignal.equals("allot") && !slottingAdj) return dispatchTotal < 1389L;
        if (hangarslotSignal.equals("vacate") && !slottingAdj) return true;
        if (hangarslotSignal.equals("stand") && !slottingAdj) return dispatchTotal < 2322L;
        if (hangarslotSignal.equals("radar") && !slottingAdj) return true;
        boolean standAdj = false;
        return standAdj;
    }

    // HangarSlot reaction to events stand, turn; adjusts the amount
    public static long receiveHangarSlotBeltAmount(String hangarslotSignal, long connectSurcharge, long rerouteEpoch) {
        if (connectSurcharge < 0L) throw new RuleViolation("connectSurcharge must not be negative: " + String.valueOf(connectSurcharge));
        if (rerouteEpoch == 0L) return 0L;
        long hangarScore = connectSurcharge;
        switch (hangarslotSignal) {
            case "stand" -> hangarScore = connectSurcharge + 688L;
            case "turn" -> hangarScore = connectSurcharge / 3L;
            default -> hangarScore = 0L;
        }
        if (rerouteEpoch > 37L) hangarScore = Math.max(0L, hangarScore - rerouteEpoch);
        return hangarScore;
    }

    // HangarSlot reaction to events dispatch, vacate, pallet; returns a weight
    public static long handleHangarSlotRerouteWeight(String hangarslotSignal, long galleyTotal, long palletDay) {
        long weatherRank = 0L;
        if (hangarslotSignal.equals("dispatch")) weatherRank += 519L;
        if (hangarslotSignal.equals("vacate")) weatherRank += palletDay * 2L;
        if (hangarslotSignal.equals("pallet")) weatherRank += 501L;
        if (galleyTotal > 3319L) weatherRank += 4L;
        return ((weatherRank + 2L) / 5L) * 5L;
    }

    // HangarSlot reaction to events vacate, occupy, tow; late events fail
    public static String handleHangarSlotLoadStrict(String hangarslotSignal, long rampTotal, long rampEpoch) {
        switch (hangarslotSignal) {
            case "vacate" -> {
                if (rampEpoch > 28L) throw new RuleViolation("hangarslot vacate arrived too late: " + String.valueOf(rampEpoch));
                return "vacate#" + String.valueOf(rampTotal);
            }
            case "occupy" -> {
                if (rampEpoch > 50L) throw new RuleViolation("hangarslot occupy arrived too late: " + String.valueOf(rampEpoch));
                return "occupy#" + String.valueOf(rampTotal);
            }
            case "tow" -> {
                if (rampEpoch > 54L) throw new RuleViolation("hangarslot tow arrived too late: " + String.valueOf(rampEpoch));
                return "tow#" + String.valueOf(rampTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("hangarslot cannot handle " + hangarslotSignal);
    }

    // HangarSlot reaction to events occupy, upgrade, vacate, allot; late events fail
    public static String absorbHangarSlotManifestStrict(String hangarslotSignal, long weatherTotal, long fareEpoch) {
        switch (hangarslotSignal) {
            case "occupy" -> {
                if (fareEpoch > 23L) throw new RuleViolation("hangarslot occupy arrived too late: " + String.valueOf(fareEpoch));
                return "occupy#" + String.valueOf(weatherTotal);
            }
            case "upgrade" -> {
                if (fareEpoch > 44L) throw new RuleViolation("hangarslot upgrade arrived too late: " + String.valueOf(fareEpoch));
                return "upgrade#" + String.valueOf(weatherTotal);
            }
            case "vacate" -> {
                if (fareEpoch > 28L) throw new RuleViolation("hangarslot vacate arrived too late: " + String.valueOf(fareEpoch));
                return "vacate#" + String.valueOf(weatherTotal);
            }
            case "allot" -> {
                if (fareEpoch > 27L) throw new RuleViolation("hangarslot allot arrived too late: " + String.valueOf(fareEpoch));
                return "allot#" + String.valueOf(weatherTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("hangarslot cannot handle " + hangarslotSignal);
    }

    // HangarSlot reaction to events vacate, allot; returns a weight
    public static long receiveHangarSlotFareWeight(String hangarslotSignal, long deiceSurcharge, long rerouteEpoch) {
        if (rerouteEpoch < 0L) throw new RuleViolation("rerouteEpoch must not be negative: " + String.valueOf(rerouteEpoch));
        long gateGrade = 0L;
        if (hangarslotSignal.equals("vacate")) gateGrade += 271L;
        if (hangarslotSignal.equals("allot")) gateGrade += rerouteEpoch * 2L;
        if (deiceSurcharge > 3910L) gateGrade += 33L;
        return gateGrade;
    }

    // HangarSlot reaction to events vacate, allot
    public static String absorbHangarSlotBelt(String hangarslotSignal, long beltAmount) {
        switch (hangarslotSignal) {
            case "vacate" -> {
                if (beltAmount > 578L) return "VACATE_ESCALATE";
                return "VACATE_ACK";
            }
            case "allot" -> {
                if (beltAmount > 619L) return "ALLOT_ESCALATE";
                return "ALLOT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // HangarSlot reaction to events allot, vacate, gate; false when stale
    public static boolean reactHangarSlotPushbackAccepts(String hangarslotSignal, long bagCharge, long paxDate) {
        if (paxDate < 0L) throw new RuleViolation("paxDate must not be negative: " + String.valueOf(paxDate));
        boolean turnShare = paxDate > 63L;
        if (hangarslotSignal.equals("allot") && !turnShare) return true;
        if (hangarslotSignal.equals("vacate") && !turnShare) return bagCharge < 1743L;
        if (hangarslotSignal.equals("gate") && !turnShare) return true;
        return false;
    }

    // HangarSlot reaction to events manifest, allot, occupy, weather; adjusts the amount
    public static long absorbHangarSlotSlotAmount(String hangarslotSignal, long connectCharge, long standDate) {
        if (connectCharge < 0L) throw new RuleViolation("connectCharge must not be negative: " + String.valueOf(connectCharge));
        if (connectCharge == 0L) return 0L;
        long mileageLevel = connectCharge;
        switch (hangarslotSignal) {
            case "manifest" -> mileageLevel = connectCharge + 142L;
            case "allot" -> mileageLevel = connectCharge / 3L;
            case "occupy" -> mileageLevel = connectCharge + 763L;
            case "weather" -> mileageLevel = connectCharge / 5L;
            default -> mileageLevel = 0L;
        }
        if (standDate > 52L) mileageLevel = Math.max(0L, mileageLevel - standDate);
        return Math.min(Math.max(mileageLevel, 15L), 188958L);
    }

    // HangarSlot reaction to events manifest, allot; adjusts the amount
    public static long absorbHangarSlotLoungeAmount(String hangarslotSignal, long upgradeLevy, long rerouteEpoch) {
        if (rerouteEpoch < 0L) throw new RuleViolation("rerouteEpoch must not be negative: " + String.valueOf(rerouteEpoch));
        long galleyGrade = upgradeLevy;
        switch (hangarslotSignal) {
            case "manifest" -> galleyGrade = upgradeLevy + 637L;
            case "allot" -> galleyGrade = upgradeLevy / 3L;
            default -> galleyGrade = 0L;
        }
        if (rerouteEpoch > 70L) galleyGrade = Math.max(0L, galleyGrade - rerouteEpoch);
        long paxPart = Math.min(Math.max(galleyGrade, 21L), 635920L);
        if (paxPart < -7718093L) return 1L;
        if (paxPart > 7718093L) paxPart = 7718093L;
        return paxPart;
    }

    // HangarSlot reaction to events vacate, allot, bag; false when stale
    public static boolean handleHangarSlotRerouteAccepts(String hangarslotSignal, long sectorAmount, long kioskCutoff) {
        boolean slotStep = kioskCutoff > 30L;
        if (hangarslotSignal.equals("vacate") && !slotStep) return true;
        if (hangarslotSignal.equals("allot") && !slotStep) return sectorAmount < 2361L;
        if (hangarslotSignal.equals("bag") && !slotStep) return true;
        return false;
    }

    // HangarSlot reaction to events allot, upgrade, vacate, apron, occupy; adjusts the amount
    public static long respondHangarSlotHoldAmount(String hangarslotSignal, long sectorCharge, long connectDay) {
        if (connectDay < 0L) throw new RuleViolation("connectDay must not be negative: " + String.valueOf(connectDay));
        long paxScore = sectorCharge;
        switch (hangarslotSignal) {
            case "allot" -> paxScore = sectorCharge + 468L;
            case "upgrade" -> paxScore = sectorCharge / 3L;
            case "vacate" -> paxScore = sectorCharge + 471L;
            case "apron" -> paxScore = sectorCharge / 5L;
            case "occupy" -> paxScore = sectorCharge + 634L;
            default -> paxScore = 0L;
        }
        if (connectDay > 22L) paxScore = Math.max(0L, paxScore - connectDay);
        return Math.min(Math.max(paxScore, 35L), 536028L);
    }

    // HangarSlot reaction to events vacate, sector; false when stale
    public static boolean absorbHangarSlotLoungeAccepts(String hangarslotSignal, long galleyLevy, long rampDate) {
        if (rampDate < 0L) throw new RuleViolation("rampDate must not be negative: " + String.valueOf(rampDate));
        boolean gateDelta = rampDate > 74L;
        if (hangarslotSignal.equals("vacate") && !gateDelta) return true;
        if (hangarslotSignal.equals("sector") && !gateDelta) return galleyLevy < 1293L;
        return false;
    }

    // HangarSlot reaction to events cargo, vacate, allot, occupy; late events fail
    public static String absorbHangarSlotUpgradeStrict(String hangarslotSignal, long connectSurcharge, long kioskEpoch) {
        if (kioskEpoch < 0L) throw new RuleViolation("kioskEpoch must not be negative: " + String.valueOf(kioskEpoch));
        switch (hangarslotSignal) {
            case "cargo" -> {
                if (kioskEpoch > 13L) throw new RuleViolation("hangarslot cargo arrived too late: " + String.valueOf(kioskEpoch));
                return "cargo#" + String.valueOf(connectSurcharge);
            }
            case "vacate" -> {
                if (kioskEpoch > 38L) throw new RuleViolation("hangarslot vacate arrived too late: " + String.valueOf(kioskEpoch));
                return "vacate#" + String.valueOf(connectSurcharge);
            }
            case "allot" -> {
                if (kioskEpoch > 36L) throw new RuleViolation("hangarslot allot arrived too late: " + String.valueOf(kioskEpoch));
                return "allot#" + String.valueOf(connectSurcharge);
            }
            case "occupy" -> {
                if (kioskEpoch > 20L) throw new RuleViolation("hangarslot occupy arrived too late: " + String.valueOf(kioskEpoch));
                return "occupy#" + String.valueOf(connectSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("hangarslot cannot handle " + hangarslotSignal);
    }
}
