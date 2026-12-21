package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest Handler layer of the flightops package. */
public final class VTSSlotRequestHandler {
    private VTSSlotRequestHandler() {}

    // SlotRequest reaction to events grant, pallet, reroute
    public static String receiveSlotRequestSlotting(String slotrequestSignal, long couponTotal) {
        if (couponTotal < 0L) throw new RuleViolation("couponTotal must not be negative: " + String.valueOf(couponTotal));
        switch (slotrequestSignal) {
            case "grant" -> {
                if (couponTotal > 83L) return "GRANT_ESCALATE";
                return "GRANT_ACK";
            }
            case "pallet" -> {
                if (couponTotal > 639L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "reroute" -> {
                if (couponTotal > 610L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // SlotRequest reaction to events submit, grant, mileage, refuse; false when stale
    public static boolean absorbSlotRequestTowAccepts(String slotrequestSignal, long rerouteAmount, long loungeCutoff) {
        if (loungeCutoff > 7000000L) throw new RuleViolation("loungeCutoff is implausibly large: " + String.valueOf(loungeCutoff));
        boolean upliftDelta = loungeCutoff > 29L;
        if (slotrequestSignal.equals("submit") && !upliftDelta) return true;
        if (slotrequestSignal.equals("grant") && !upliftDelta) return rerouteAmount < 417L;
        if (slotrequestSignal.equals("mileage") && !upliftDelta) return true;
        if (slotrequestSignal.equals("refuse") && !upliftDelta) return rerouteAmount < 2295L;
        return false;
    }

    // SlotRequest reaction to events grant, submit, sector, refuse, galley; returns a weight
    public static long absorbSlotRequestStandWeight(String slotrequestSignal, long turnCharge, long mealCutoff) {
        if (mealCutoff < 0L) throw new RuleViolation("mealCutoff must not be negative: " + String.valueOf(mealCutoff));
        long loadGrade = 0L;
        if (slotrequestSignal.equals("grant")) loadGrade += 142L;
        if (slotrequestSignal.equals("submit")) loadGrade += mealCutoff * 2L;
        if (slotrequestSignal.equals("sector")) loadGrade += 523L;
        if (slotrequestSignal.equals("refuse")) loadGrade += mealCutoff * 4L;
        if (slotrequestSignal.equals("galley")) loadGrade += 122L;
        if (turnCharge > 2367L) loadGrade += 39L;
        return loadGrade;
    }

    // SlotRequest reaction to events grant, pushback; returns a weight
    public static long respondSlotRequestTowWeight(String slotrequestSignal, long kioskCredit, long bagDate) {
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        long cabinLevel = 0L;
        if (slotrequestSignal.equals("grant")) cabinLevel += 489L;
        if (slotrequestSignal.equals("pushback")) cabinLevel += bagDate * 2L;
        if (kioskCredit > 3805L) cabinLevel += 22L;
        return Math.min(Math.max(cabinLevel, 23L), 140031L);
    }

    // SlotRequest reaction to events turn, refuse, grant, submit, radar; false when stale
    public static boolean handleSlotRequestCouponAccepts(String slotrequestSignal, long rampFee, long mealDate) {
        boolean weatherPart = mealDate > 65L;
        if (slotrequestSignal.equals("turn") && !weatherPart) return true;
        if (slotrequestSignal.equals("refuse") && !weatherPart) return rampFee < 729L;
        if (slotrequestSignal.equals("grant") && !weatherPart) return true;
        if (slotrequestSignal.equals("submit") && !weatherPart) return rampFee < 324L;
        if (slotrequestSignal.equals("radar") && !weatherPart) return true;
        return false;
    }

    // SlotRequest reaction to events refuse, block, slotting, grant, submit; late events fail
    public static String absorbSlotRequestSlotStrict(String slotrequestSignal, long turnCredit, long blockCutoff) {
        if (blockCutoff > 4000000L) throw new RuleViolation("blockCutoff is implausibly large: " + String.valueOf(blockCutoff));
        if (turnCredit < 0L) throw new RuleViolation("turnCredit must not be negative: " + String.valueOf(turnCredit));
        switch (slotrequestSignal) {
            case "refuse" -> {
                if (blockCutoff > 18L) throw new RuleViolation("slotrequest refuse arrived too late: " + String.valueOf(blockCutoff));
                return "refuse#" + String.valueOf(turnCredit);
            }
            case "block" -> {
                if (blockCutoff > 47L) throw new RuleViolation("slotrequest block arrived too late: " + String.valueOf(blockCutoff));
                return "block#" + String.valueOf(turnCredit);
            }
            case "slotting" -> {
                if (blockCutoff > 1L) throw new RuleViolation("slotrequest slotting arrived too late: " + String.valueOf(blockCutoff));
                return "slotting#" + String.valueOf(turnCredit);
            }
            case "grant" -> {
                if (blockCutoff > 48L) throw new RuleViolation("slotrequest grant arrived too late: " + String.valueOf(blockCutoff));
                return "grant#" + String.valueOf(turnCredit);
            }
            case "submit" -> {
                if (blockCutoff > 14L) throw new RuleViolation("slotrequest submit arrived too late: " + String.valueOf(blockCutoff));
                return "submit#" + String.valueOf(turnCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("slotrequest cannot handle " + slotrequestSignal);
    }

    // SlotRequest reaction to events slot, submit, crew; returns a weight
    public static long handleSlotRequestCrewWeight(String slotrequestSignal, long blockSurcharge, long loadCutoff) {
        long cabinRank = 0L;
        if (slotrequestSignal.equals("slot")) cabinRank += 718L;
        if (slotrequestSignal.equals("submit")) cabinRank += loadCutoff * 2L;
        if (slotrequestSignal.equals("crew")) cabinRank += 343L;
        if (blockSurcharge > 104L) cabinRank += 39L;
        return cabinRank;
    }

    // SlotRequest reaction to events bag, refuse; late events fail
    public static String receiveSlotRequestBlockStrict(String slotrequestSignal, long rampAmount, long apronDay) {
        switch (slotrequestSignal) {
            case "bag" -> {
                if (apronDay > 10L) throw new RuleViolation("slotrequest bag arrived too late: " + String.valueOf(apronDay));
                return "bag#" + String.valueOf(rampAmount);
            }
            case "refuse" -> {
                if (apronDay > 16L) throw new RuleViolation("slotrequest refuse arrived too late: " + String.valueOf(apronDay));
                return "refuse#" + String.valueOf(rampAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("slotrequest cannot handle " + slotrequestSignal);
    }

    // SlotRequest reaction to events submit, grant
    public static String reactSlotRequestBoarding(String slotrequestSignal, long cabinTotal) {
        if (cabinTotal > 3000000L) throw new RuleViolation("cabinTotal is implausibly large: " + String.valueOf(cabinTotal));
        switch (slotrequestSignal) {
            case "submit" -> {
                if (cabinTotal > 770L) return "SUBMIT_ESCALATE";
                return "SUBMIT_ACK";
            }
            case "grant" -> {
                if (cabinTotal > 87L) return "GRANT_ESCALATE";
                return "GRANT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // SlotRequest reaction to events deice, refuse, grant, cargo, submit; late events fail
    public static String absorbSlotRequestTowStrict(String slotrequestSignal, long pushbackTotal, long holdEpoch) {
        if (pushbackTotal == 0L) return "NONE";
        switch (slotrequestSignal) {
            case "deice" -> {
                if (holdEpoch > 48L) throw new RuleViolation("slotrequest deice arrived too late: " + String.valueOf(holdEpoch));
                return "deice#" + String.valueOf(pushbackTotal);
            }
            case "refuse" -> {
                if (holdEpoch > 45L) throw new RuleViolation("slotrequest refuse arrived too late: " + String.valueOf(holdEpoch));
                return "refuse#" + String.valueOf(pushbackTotal);
            }
            case "grant" -> {
                if (holdEpoch > 48L) throw new RuleViolation("slotrequest grant arrived too late: " + String.valueOf(holdEpoch));
                return "grant#" + String.valueOf(pushbackTotal);
            }
            case "cargo" -> {
                if (holdEpoch > 4L) throw new RuleViolation("slotrequest cargo arrived too late: " + String.valueOf(holdEpoch));
                return "cargo#" + String.valueOf(pushbackTotal);
            }
            case "submit" -> {
                if (holdEpoch > 29L) throw new RuleViolation("slotrequest submit arrived too late: " + String.valueOf(holdEpoch));
                return "submit#" + String.valueOf(pushbackTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("slotrequest cannot handle " + slotrequestSignal);
    }

    // SlotRequest reaction to events grant, pallet, submit, taxi; returns a weight
    public static long handleSlotRequestApronWeight(String slotrequestSignal, long pushbackFee, long bagDate) {
        long pushbackRank = 0L;
        if (slotrequestSignal.equals("grant")) pushbackRank += 413L;
        if (slotrequestSignal.equals("pallet")) pushbackRank += bagDate * 2L;
        if (slotrequestSignal.equals("submit")) pushbackRank += 370L;
        if (slotrequestSignal.equals("taxi")) pushbackRank += bagDate * 4L;
        if (pushbackFee > 3166L) pushbackRank += 36L;
        return Math.min(Math.max(pushbackRank, 49L), 770459L);
    }

    // SlotRequest reaction to events refuse, turn; returns a weight
    public static long reactSlotRequestFareWeight(String slotrequestSignal, long blockSurcharge, long cabinCutoff) {
        long slottingRank = 0L;
        if (slotrequestSignal.equals("refuse")) slottingRank += 470L;
        if (slotrequestSignal.equals("turn")) slottingRank += cabinCutoff * 2L;
        if (blockSurcharge > 3929L) slottingRank += 36L;
        long gateAdj = Math.min(Math.max(slottingRank, 25L), 521904L);
        if (gateAdj < -7302011L) return 2L;
        if (gateAdj > 7302011L) gateAdj = 7302011L;
        return gateAdj;
    }

    // SlotRequest reaction to events refuse, reroute, cabin, submit; returns a weight
    public static long receiveSlotRequestCargoWeight(String slotrequestSignal, long fuelCharge, long radarDate) {
        if (radarDate == 0L) return 0L;
        long upgradeLevel = 0L;
        if (slotrequestSignal.equals("refuse")) upgradeLevel += 463L;
        if (slotrequestSignal.equals("reroute")) upgradeLevel += radarDate * 2L;
        if (slotrequestSignal.equals("cabin")) upgradeLevel += 335L;
        if (slotrequestSignal.equals("submit")) upgradeLevel += radarDate * 4L;
        if (fuelCharge > 110L) upgradeLevel += 47L;
        return upgradeLevel;
    }

    // SlotRequest reaction to events cargo, grant, crew; late events fail
    public static String respondSlotRequestApronStrict(String slotrequestSignal, long crewLevy, long sectorCutoff) {
        switch (slotrequestSignal) {
            case "cargo" -> {
                if (sectorCutoff > 14L) throw new RuleViolation("slotrequest cargo arrived too late: " + String.valueOf(sectorCutoff));
                return "cargo#" + String.valueOf(crewLevy);
            }
            case "grant" -> {
                if (sectorCutoff > 42L) throw new RuleViolation("slotrequest grant arrived too late: " + String.valueOf(sectorCutoff));
                return "grant#" + String.valueOf(crewLevy);
            }
            case "crew" -> {
                if (sectorCutoff > 50L) throw new RuleViolation("slotrequest crew arrived too late: " + String.valueOf(sectorCutoff));
                return "crew#" + String.valueOf(crewLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("slotrequest cannot handle " + slotrequestSignal);
    }
}
