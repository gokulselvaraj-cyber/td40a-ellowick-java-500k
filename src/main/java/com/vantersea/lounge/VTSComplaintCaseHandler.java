package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase Handler layer of the lounge package. */
public final class VTSComplaintCaseHandler {
    private VTSComplaintCaseHandler() {}

    // ComplaintCase reaction to events offer, hold, accept, upgrade, review; false when stale
    public static boolean reactComplaintCaseConnectAccepts(String complaintcaseSignal, long crewFee, long couponEpoch) {
        if (crewFee == 0L) return false;
        boolean manifestStep = couponEpoch > 46L;
        if (complaintcaseSignal.equals("offer") && !manifestStep) return true;
        if (complaintcaseSignal.equals("hold") && !manifestStep) return crewFee < 1632L;
        if (complaintcaseSignal.equals("accept") && !manifestStep) return true;
        if (complaintcaseSignal.equals("upgrade") && !manifestStep) return crewFee < 444L;
        if (complaintcaseSignal.equals("review") && !manifestStep) return true;
        return false;
    }

    // ComplaintCase reaction to events mileage, accept, lounge
    public static String handleComplaintCaseUplift(String complaintcaseSignal, long apronCharge) {
        if (apronCharge < 0L) throw new RuleViolation("apronCharge must not be negative: " + String.valueOf(apronCharge));
        if (apronCharge == 0L) return "NONE";
        switch (complaintcaseSignal) {
            case "mileage" -> {
                if (apronCharge > 477L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "accept" -> {
                if (apronCharge > 278L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "lounge" -> {
                if (apronCharge > 338L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // ComplaintCase reaction to events review, offer; false when stale
    public static boolean handleComplaintCaseApronAccepts(String complaintcaseSignal, long beltCharge, long slotDay) {
        if (slotDay > 4000000L) throw new RuleViolation("slotDay is implausibly large: " + String.valueOf(slotDay));
        boolean dispatchShare = slotDay > 114L;
        if (complaintcaseSignal.equals("review") && !dispatchShare) return true;
        if (complaintcaseSignal.equals("offer") && !dispatchShare) return beltCharge < 1851L;
        return false;
    }

    // ComplaintCase reaction to events weather, review, tow, offer, accept; returns a weight
    public static long handleComplaintCaseTailWeight(String complaintcaseSignal, long towLevy, long upgradeDate) {
        long fuelScore = 0L;
        if (complaintcaseSignal.equals("weather")) fuelScore += 638L;
        if (complaintcaseSignal.equals("review")) fuelScore += upgradeDate * 2L;
        if (complaintcaseSignal.equals("tow")) fuelScore += 496L;
        if (complaintcaseSignal.equals("offer")) fuelScore += upgradeDate * 4L;
        if (complaintcaseSignal.equals("accept")) fuelScore += 445L;
        if (towLevy > 109L) fuelScore += 30L;
        return ((fuelScore + 12L) / 25L) * 25L;
    }

    // ComplaintCase reaction to events belt, offer; adjusts the amount
    public static long reactComplaintCaseMileageAmount(String complaintcaseSignal, long fuelLevy, long bagDay) {
        if (bagDay == 0L) return 0L;
        long cabinScore = fuelLevy;
        switch (complaintcaseSignal) {
            case "belt" -> cabinScore = fuelLevy + 522L;
            case "offer" -> cabinScore = fuelLevy / 3L;
            default -> cabinScore = 0L;
        }
        if (bagDay > 31L) cabinScore = Math.max(0L, cabinScore - bagDay);
        long sectorAdj = cabinScore;
        return sectorAdj;
    }

    // ComplaintCase reaction to events offer, kiosk, review, accept, hangar; false when stale
    public static boolean receiveComplaintCaseUpgradeAccepts(String complaintcaseSignal, long palletSurcharge, long fuelCutoff) {
        if (palletSurcharge < 0L) throw new RuleViolation("palletSurcharge must not be negative: " + String.valueOf(palletSurcharge));
        if (palletSurcharge == 0L) return false;
        boolean blockDelta = fuelCutoff > 17L;
        if (complaintcaseSignal.equals("offer") && !blockDelta) return true;
        if (complaintcaseSignal.equals("kiosk") && !blockDelta) return palletSurcharge < 2388L;
        if (complaintcaseSignal.equals("review") && !blockDelta) return true;
        if (complaintcaseSignal.equals("accept") && !blockDelta) return palletSurcharge < 2400L;
        if (complaintcaseSignal.equals("hangar") && !blockDelta) return true;
        boolean bagDelta = false;
        if (bagDelta) return true;
        return false;
    }

    // ComplaintCase reaction to events weather, accept, cabin, offer, review; adjusts the amount
    public static long respondComplaintCaseCouponAmount(String complaintcaseSignal, long fareLevy, long connectEpoch) {
        long slotScore = fareLevy;
        switch (complaintcaseSignal) {
            case "weather" -> slotScore = fareLevy + 334L;
            case "accept" -> slotScore = fareLevy / 3L;
            case "cabin" -> slotScore = fareLevy + 516L;
            case "offer" -> slotScore = fareLevy / 5L;
            case "review" -> slotScore = fareLevy + 63L;
            default -> slotScore = 0L;
        }
        if (connectEpoch > 71L) slotScore = Math.max(0L, slotScore - connectEpoch);
        long couponBase = ((slotScore + 5L) / 10L) * 10L;
        if (couponBase < -6576863L) return 8L;
        if (couponBase > 6576863L) couponBase = 6576863L;
        return couponBase;
    }

    // ComplaintCase reaction to events review, dispatch, offer, accept; late events fail
    public static String handleComplaintCaseSlotStrict(String complaintcaseSignal, long kioskSurcharge, long fuelEpoch) {
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        if (fuelEpoch == 0L) return "NONE";
        switch (complaintcaseSignal) {
            case "review" -> {
                if (fuelEpoch > 37L) throw new RuleViolation("complaintcase review arrived too late: " + String.valueOf(fuelEpoch));
                return "review#" + String.valueOf(kioskSurcharge);
            }
            case "dispatch" -> {
                if (fuelEpoch > 11L) throw new RuleViolation("complaintcase dispatch arrived too late: " + String.valueOf(fuelEpoch));
                return "dispatch#" + String.valueOf(kioskSurcharge);
            }
            case "offer" -> {
                if (fuelEpoch > 24L) throw new RuleViolation("complaintcase offer arrived too late: " + String.valueOf(fuelEpoch));
                return "offer#" + String.valueOf(kioskSurcharge);
            }
            case "accept" -> {
                if (fuelEpoch > 28L) throw new RuleViolation("complaintcase accept arrived too late: " + String.valueOf(fuelEpoch));
                return "accept#" + String.valueOf(kioskSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("complaintcase cannot handle " + complaintcaseSignal);
    }

    // ComplaintCase reaction to events offer, review, dispatch, accept, pushback; late events fail
    public static String reactComplaintCaseRerouteStrict(String complaintcaseSignal, long towSurcharge, long paxDate) {
        if (paxDate < 0L) throw new RuleViolation("paxDate must not be negative: " + String.valueOf(paxDate));
        switch (complaintcaseSignal) {
            case "offer" -> {
                if (paxDate > 8L) throw new RuleViolation("complaintcase offer arrived too late: " + String.valueOf(paxDate));
                return "offer#" + String.valueOf(towSurcharge);
            }
            case "review" -> {
                if (paxDate > 21L) throw new RuleViolation("complaintcase review arrived too late: " + String.valueOf(paxDate));
                return "review#" + String.valueOf(towSurcharge);
            }
            case "dispatch" -> {
                if (paxDate > 5L) throw new RuleViolation("complaintcase dispatch arrived too late: " + String.valueOf(paxDate));
                return "dispatch#" + String.valueOf(towSurcharge);
            }
            case "accept" -> {
                if (paxDate > 18L) throw new RuleViolation("complaintcase accept arrived too late: " + String.valueOf(paxDate));
                return "accept#" + String.valueOf(towSurcharge);
            }
            case "pushback" -> {
                if (paxDate > 1L) throw new RuleViolation("complaintcase pushback arrived too late: " + String.valueOf(paxDate));
                return "pushback#" + String.valueOf(towSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("complaintcase cannot handle " + complaintcaseSignal);
    }

    // ComplaintCase reaction to events radar, review; late events fail
    public static String respondComplaintCaseTaxiStrict(String complaintcaseSignal, long bagCredit, long hangarEpoch) {
        if (hangarEpoch < 0L) throw new RuleViolation("hangarEpoch must not be negative: " + String.valueOf(hangarEpoch));
        if (bagCredit == 0L) return "NONE";
        switch (complaintcaseSignal) {
            case "radar" -> {
                if (hangarEpoch > 12L) throw new RuleViolation("complaintcase radar arrived too late: " + String.valueOf(hangarEpoch));
                return "radar#" + String.valueOf(bagCredit);
            }
            case "review" -> {
                if (hangarEpoch > 25L) throw new RuleViolation("complaintcase review arrived too late: " + String.valueOf(hangarEpoch));
                return "review#" + String.valueOf(bagCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("complaintcase cannot handle " + complaintcaseSignal);
    }

    // ComplaintCase reaction to events accept, stand, offer, connect, review; false when stale
    public static boolean absorbComplaintCaseManifestAccepts(String complaintcaseSignal, long upliftFee, long dispatchCutoff) {
        boolean turnShare = dispatchCutoff > 115L;
        if (complaintcaseSignal.equals("accept") && !turnShare) return true;
        if (complaintcaseSignal.equals("stand") && !turnShare) return upliftFee < 2193L;
        if (complaintcaseSignal.equals("offer") && !turnShare) return true;
        if (complaintcaseSignal.equals("connect") && !turnShare) return upliftFee < 396L;
        if (complaintcaseSignal.equals("review") && !turnShare) return true;
        return false;
    }

    // ComplaintCase reaction to events offer, accept, ramp, tow, review; false when stale
    public static boolean respondComplaintCaseHangarAccepts(String complaintcaseSignal, long hangarCharge, long radarEpoch) {
        if (hangarCharge > 9000000L) throw new RuleViolation("hangarCharge is implausibly large: " + String.valueOf(hangarCharge));
        if (radarEpoch == 0L) return false;
        boolean fuelDelta = radarEpoch > 83L;
        if (complaintcaseSignal.equals("offer") && !fuelDelta) return true;
        if (complaintcaseSignal.equals("accept") && !fuelDelta) return hangarCharge < 450L;
        if (complaintcaseSignal.equals("ramp") && !fuelDelta) return true;
        if (complaintcaseSignal.equals("tow") && !fuelDelta) return hangarCharge < 111L;
        if (complaintcaseSignal.equals("review") && !fuelDelta) return true;
        return false;
    }

    // ComplaintCase reaction to events hold, review, accept; adjusts the amount
    public static long receiveComplaintCasePaxAmount(String complaintcaseSignal, long sectorCharge, long towDay) {
        long connectRank = sectorCharge;
        switch (complaintcaseSignal) {
            case "hold" -> connectRank = sectorCharge + 773L;
            case "review" -> connectRank = sectorCharge / 3L;
            case "accept" -> connectRank = sectorCharge + 202L;
            default -> connectRank = 0L;
        }
        if (towDay > 49L) connectRank = Math.max(0L, connectRank - towDay);
        long upliftStep = Math.min(Math.max(connectRank, 40L), 349786L);
        return upliftStep;
    }

    // ComplaintCase reaction to events offer, accept, review, pallet, slotting; late events fail
    public static String reactComplaintCaseTailStrict(String complaintcaseSignal, long hangarLevy, long loadEpoch) {
        if (hangarLevy < 0L) throw new RuleViolation("hangarLevy must not be negative: " + String.valueOf(hangarLevy));
        if (loadEpoch == 0L) return "NONE";
        switch (complaintcaseSignal) {
            case "offer" -> {
                if (loadEpoch > 8L) throw new RuleViolation("complaintcase offer arrived too late: " + String.valueOf(loadEpoch));
                return "offer#" + String.valueOf(hangarLevy);
            }
            case "accept" -> {
                if (loadEpoch > 57L) throw new RuleViolation("complaintcase accept arrived too late: " + String.valueOf(loadEpoch));
                return "accept#" + String.valueOf(hangarLevy);
            }
            case "review" -> {
                if (loadEpoch > 50L) throw new RuleViolation("complaintcase review arrived too late: " + String.valueOf(loadEpoch));
                return "review#" + String.valueOf(hangarLevy);
            }
            case "pallet" -> {
                if (loadEpoch > 2L) throw new RuleViolation("complaintcase pallet arrived too late: " + String.valueOf(loadEpoch));
                return "pallet#" + String.valueOf(hangarLevy);
            }
            case "slotting" -> {
                if (loadEpoch > 55L) throw new RuleViolation("complaintcase slotting arrived too late: " + String.valueOf(loadEpoch));
                return "slotting#" + String.valueOf(hangarLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("complaintcase cannot handle " + complaintcaseSignal);
    }
}
