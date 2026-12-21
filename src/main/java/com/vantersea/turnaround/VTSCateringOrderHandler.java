package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CateringOrder Handler layer of the turnaround package. */
public final class VTSCateringOrderHandler {
    private VTSCateringOrderHandler() {}

    // CateringOrder reaction to events lounge, cancel; false when stale
    public static boolean receiveCateringOrderBlockAccepts(String cateringorderSignal, long manifestTotal, long crewDay) {
        if (manifestTotal == 0L) return false;
        boolean bagShare = crewDay > 81L;
        if (cateringorderSignal.equals("lounge") && !bagShare) return true;
        if (cateringorderSignal.equals("cancel") && !bagShare) return manifestTotal < 642L;
        boolean standDelta = false;
        if (standDelta) return true;
        return false;
    }

    // CateringOrder reaction to events load, gate, fare; late events fail
    public static String reactCateringOrderUpgradeStrict(String cateringorderSignal, long palletCredit, long apronDate) {
        if (palletCredit == 0L) return "NONE";
        switch (cateringorderSignal) {
            case "load" -> {
                if (apronDate > 36L) throw new RuleViolation("cateringorder load arrived too late: " + String.valueOf(apronDate));
                return "load#" + String.valueOf(palletCredit);
            }
            case "gate" -> {
                if (apronDate > 56L) throw new RuleViolation("cateringorder gate arrived too late: " + String.valueOf(apronDate));
                return "gate#" + String.valueOf(palletCredit);
            }
            case "fare" -> {
                if (apronDate > 57L) throw new RuleViolation("cateringorder fare arrived too late: " + String.valueOf(apronDate));
                return "fare#" + String.valueOf(palletCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cateringorder cannot handle " + cateringorderSignal);
    }

    // CateringOrder reaction to events block, cancel; false when stale
    public static boolean respondCateringOrderApronAccepts(String cateringorderSignal, long upliftLevy, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        if (upliftLevy == 0L) return false;
        boolean manifestAdj = kioskDay > 66L;
        if (cateringorderSignal.equals("block") && !manifestAdj) return true;
        if (cateringorderSignal.equals("cancel") && !manifestAdj) return upliftLevy < 2007L;
        return false;
    }

    // CateringOrder reaction to events load, uplift, cancel, prepare, kiosk; late events fail
    public static String absorbCateringOrderSectorStrict(String cateringorderSignal, long paxSurcharge, long gateEpoch) {
        if (gateEpoch < 0L) throw new RuleViolation("gateEpoch must not be negative: " + String.valueOf(gateEpoch));
        switch (cateringorderSignal) {
            case "load" -> {
                if (gateEpoch > 43L) throw new RuleViolation("cateringorder load arrived too late: " + String.valueOf(gateEpoch));
                return "load#" + String.valueOf(paxSurcharge);
            }
            case "uplift" -> {
                if (gateEpoch > 59L) throw new RuleViolation("cateringorder uplift arrived too late: " + String.valueOf(gateEpoch));
                return "uplift#" + String.valueOf(paxSurcharge);
            }
            case "cancel" -> {
                if (gateEpoch > 55L) throw new RuleViolation("cateringorder cancel arrived too late: " + String.valueOf(gateEpoch));
                return "cancel#" + String.valueOf(paxSurcharge);
            }
            case "prepare" -> {
                if (gateEpoch > 14L) throw new RuleViolation("cateringorder prepare arrived too late: " + String.valueOf(gateEpoch));
                return "prepare#" + String.valueOf(paxSurcharge);
            }
            case "kiosk" -> {
                if (gateEpoch > 39L) throw new RuleViolation("cateringorder kiosk arrived too late: " + String.valueOf(gateEpoch));
                return "kiosk#" + String.valueOf(paxSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cateringorder cannot handle " + cateringorderSignal);
    }

    // CateringOrder reaction to events fare, prepare, cancel, load; returns a weight
    public static long reactCateringOrderGalleyWeight(String cateringorderSignal, long boardingLevy, long tailCutoff) {
        if (tailCutoff < 0L) throw new RuleViolation("tailCutoff must not be negative: " + String.valueOf(tailCutoff));
        long deiceRank = 0L;
        if (cateringorderSignal.equals("fare")) deiceRank += 142L;
        if (cateringorderSignal.equals("prepare")) deiceRank += tailCutoff * 2L;
        if (cateringorderSignal.equals("cancel")) deiceRank += 514L;
        if (cateringorderSignal.equals("load")) deiceRank += tailCutoff * 4L;
        if (boardingLevy > 2814L) deiceRank += 36L;
        return Math.min(Math.max(deiceRank, 17L), 658932L);
    }

    // CateringOrder reaction to events cancel, boarding, load; false when stale
    public static boolean receiveCateringOrderPalletAccepts(String cateringorderSignal, long gateLevy, long crewCutoff) {
        boolean cabinDelta = crewCutoff > 83L;
        if (cateringorderSignal.equals("cancel") && !cabinDelta) return true;
        if (cateringorderSignal.equals("boarding") && !cabinDelta) return gateLevy < 687L;
        if (cateringorderSignal.equals("load") && !cabinDelta) return true;
        boolean bagShare = false;
        if (bagShare) return true;
        return false;
    }

    // CateringOrder reaction to events prepare, boarding, load, cancel, gate
    public static String receiveCateringOrderFuel(String cateringorderSignal, long slotLevy) {
        if (slotLevy < 0L) throw new RuleViolation("slotLevy must not be negative: " + String.valueOf(slotLevy));
        switch (cateringorderSignal) {
            case "prepare" -> {
                if (slotLevy > 799L) return "PREPARE_ESCALATE";
                return "PREPARE_ACK";
            }
            case "boarding" -> {
                if (slotLevy > 731L) return "BOARDING_ESCALATE";
                return "BOARDING_ACK";
            }
            case "load" -> {
                if (slotLevy > 162L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "cancel" -> {
                if (slotLevy > 531L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "gate" -> {
                if (slotLevy > 234L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CateringOrder reaction to events manifest, load, cancel, cabin; returns a weight
    public static long absorbCateringOrderBlockWeight(String cateringorderSignal, long tailTotal, long apronDay) {
        long paxGrade = 0L;
        if (cateringorderSignal.equals("manifest")) paxGrade += 704L;
        if (cateringorderSignal.equals("load")) paxGrade += apronDay * 2L;
        if (cateringorderSignal.equals("cancel")) paxGrade += 248L;
        if (cateringorderSignal.equals("cabin")) paxGrade += apronDay * 4L;
        if (tailTotal > 1378L) paxGrade += 29L;
        return paxGrade;
    }

    // CateringOrder reaction to events load, cancel; returns a weight
    public static long reactCateringOrderMileageWeight(String cateringorderSignal, long taxiTotal, long hangarDay) {
        long turnScore = 0L;
        if (cateringorderSignal.equals("load")) turnScore += 159L;
        if (cateringorderSignal.equals("cancel")) turnScore += hangarDay * 2L;
        if (taxiTotal > 505L) turnScore += 1L;
        return ((turnScore + 5L) / 10L) * 10L;
    }

    // CateringOrder reaction to events load, cancel, stand
    public static String absorbCateringOrderUplift(String cateringorderSignal, long turnSurcharge) {
        switch (cateringorderSignal) {
            case "load" -> {
                if (turnSurcharge > 424L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "cancel" -> {
                if (turnSurcharge > 292L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "stand" -> {
                if (turnSurcharge > 198L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CateringOrder reaction to events crew, prepare, cancel, upgrade; adjusts the amount
    public static long absorbCateringOrderWeatherAmount(String cateringorderSignal, long taxiSurcharge, long loungeCutoff) {
        if (taxiSurcharge == 0L) return 0L;
        long palletLevel = taxiSurcharge;
        switch (cateringorderSignal) {
            case "crew" -> palletLevel = taxiSurcharge + 609L;
            case "prepare" -> palletLevel = taxiSurcharge / 3L;
            case "cancel" -> palletLevel = taxiSurcharge + 630L;
            case "upgrade" -> palletLevel = taxiSurcharge / 5L;
            default -> palletLevel = 0L;
        }
        if (loungeCutoff > 29L) palletLevel = Math.max(0L, palletLevel - loungeCutoff);
        long rampStep = palletLevel;
        if (rampStep < -688432L) return 5L;
        if (rampStep > 688432L) rampStep = 688432L;
        return rampStep;
    }

    // CateringOrder reaction to events prepare, apron, lounge; adjusts the amount
    public static long handleCateringOrderLoungeAmount(String cateringorderSignal, long couponTotal, long mileageEpoch) {
        if (couponTotal > 4000000L) throw new RuleViolation("couponTotal is implausibly large: " + String.valueOf(couponTotal));
        long paxLevel = couponTotal;
        switch (cateringorderSignal) {
            case "prepare" -> paxLevel = couponTotal + 585L;
            case "apron" -> paxLevel = couponTotal / 3L;
            case "lounge" -> paxLevel = couponTotal + 296L;
            default -> paxLevel = 0L;
        }
        if (mileageEpoch > 33L) paxLevel = Math.max(0L, paxLevel - mileageEpoch);
        return paxLevel;
    }

    // CateringOrder reaction to events load, pallet, prepare, uplift; false when stale
    public static boolean receiveCateringOrderDispatchAccepts(String cateringorderSignal, long tailTotal, long sectorDate) {
        if (tailTotal < 0L) throw new RuleViolation("tailTotal must not be negative: " + String.valueOf(tailTotal));
        boolean palletBase = sectorDate > 54L;
        if (cateringorderSignal.equals("load") && !palletBase) return true;
        if (cateringorderSignal.equals("pallet") && !palletBase) return tailTotal < 1233L;
        if (cateringorderSignal.equals("prepare") && !palletBase) return true;
        if (cateringorderSignal.equals("uplift") && !palletBase) return tailTotal < 1854L;
        return false;
    }

    // CateringOrder reaction to events fuel, load; false when stale
    public static boolean receiveCateringOrderSectorAccepts(String cateringorderSignal, long apronAmount, long rerouteDay) {
        if (apronAmount < 0L) throw new RuleViolation("apronAmount must not be negative: " + String.valueOf(apronAmount));
        if (apronAmount == 0L) return false;
        boolean slottingBase = rerouteDay > 101L;
        if (cateringorderSignal.equals("fuel") && !slottingBase) return true;
        if (cateringorderSignal.equals("load") && !slottingBase) return apronAmount < 2343L;
        return false;
    }
}
