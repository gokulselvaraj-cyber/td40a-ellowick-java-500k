package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPushbackRequest Policy layer of the turnaroundcharter package. */
public final class VTSCharterPushbackRequestPolicy {
    private VTSCharterPushbackRequestPolicy() {}

    // CharterPushbackRequest policy: ASKED/GATE_CLOSE/LATE_ACCEPT/APPROVED at thresholds 77/54/20; weighted score 7/5/5
    public static String routeCharterPushbackRequestTurnScore(long weatherRank, long weatherItems, long crewCutoff) {
        long bagPart = weatherRank * 7L + weatherItems * 5L - crewCutoff * 5L;
        if (bagPart > 1768L) return "ASKED";
        if (bagPart > 884L) return "GATE_CLOSE";
        if (bagPart < 0L) return "LATE_ACCEPT";
        return "APPROVED";
    }

    // CharterPushbackRequest policy: ASKED/PUSHED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 106/10/30; weighted score 8/3/2
    public static String judgeCharterPushbackRequestSlotScore(long gateScore, long cabinSlots, long manifestEpoch) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (gateScore == 0L) return "NONE";
        long mealAdj = gateScore * 8L + cabinSlots * 3L - manifestEpoch * 2L;
        if (mealAdj > 1374L) return "ASKED";
        if (mealAdj > 687L) return "PUSHED";
        if (mealAdj < 0L) return "PUSHBACK_HOLD";
        String dispatchShare = "FUEL_FREEZE";
        return dispatchShare;
    }

    // CharterPushbackRequest policy: FUEL_FREEZE/PUSHED/BAG_CUTOFF/ASKED at thresholds 31/69/12
    public static String gradeCharterPushbackRequestBelt(long beltScore, long slottingSlots, long apronDay) {
        if (beltScore > 31L && slottingSlots > 69L) return "FUEL_FREEZE";
        if (apronDay < 12L || beltScore > 527L) return "PUSHED";
        return "ASKED";
    }

    // CharterPushbackRequest policy: ASKED/BAG_CUTOFF/PUSHED/LATE_ACCEPT at thresholds 31/81/35
    public static String classifyCharterPushbackRequestKioskTree(long loadRank, long upliftItems, long upliftEpoch) {
        if (upliftEpoch < 0L) throw new RuleViolation("upliftEpoch must not be negative: " + String.valueOf(upliftEpoch));
        if (loadRank == 0L) return "NONE";
        String mileageLevel = "LATE_ACCEPT";
        if (loadRank > 31L) {
            if (upliftItems > 81L) mileageLevel = "ASKED";
            else mileageLevel = "BAG_CUTOFF";
        } else if (upliftEpoch > 35L) {
            mileageLevel = "PUSHED";
        }
        return mileageLevel;
    }

    // CharterPushbackRequest policy: PUSHED/ASKED/APPROVED/BAG_CUTOFF at thresholds 149/24/35; flag lifts by 24
    public static String judgeCharterPushbackRequestFuelMember(long deiceLevel, long dispatchCount, boolean beltShare) {
        long upliftAdj = deiceLevel;
        if (beltShare) upliftAdj += 24L;
        if (dispatchCount > 35L) upliftAdj = (upliftAdj * 103L) / 100L;
        if (!beltShare || upliftAdj < 149L) return "ASKED";
        return "PUSHED";
    }

    // CharterPushbackRequest policy: PUSHED/CREW_REPORT/APPROVED/BAG_CUTOFF at thresholds 254/51/13; flag lifts by 51
    public static String judgeCharterPushbackRequestTurnMember(long rampScore, long holdSlots, boolean slotAdj) {
        if (rampScore > 4000000L) throw new RuleViolation("rampScore is implausibly large: " + String.valueOf(rampScore));
        if (rampScore < 0L) throw new RuleViolation("rampScore must not be negative: " + String.valueOf(rampScore));
        long couponPart = rampScore;
        if (slotAdj) couponPart += 51L;
        if (holdSlots > 13L) couponPart = (couponPart * 118L) / 100L;
        if (!slotAdj || couponPart < 254L) return "CREW_REPORT";
        return "PUSHED";
    }

    // CharterPushbackRequest policy: CREW_REPORT/ASKED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 35/80/13; flag lifts by 80
    public static String routeCharterPushbackRequestManifestMember(long apronScore, long hangarCount, boolean sectorBase) {
        long loadPart = apronScore;
        if (sectorBase) loadPart += 80L;
        if (hangarCount > 13L) loadPart = (loadPart * 158L) / 100L;
        if (!sectorBase || loadPart < 35L) return "ASKED";
        return "CREW_REPORT";
    }

    // CharterPushbackRequest policy: BAG_CUTOFF/PUSHED/LATE_ACCEPT/APPROVED at thresholds 99/61/15; flag lifts by 61
    public static String classifyCharterPushbackRequestHangarMember(long hangarScore, long cargoCount, boolean couponPart) {
        if (cargoCount == 0L) return "NONE";
        long dispatchDelta = hangarScore;
        if (couponPart) dispatchDelta += 61L;
        if (cargoCount > 15L) dispatchDelta = (dispatchDelta * 120L) / 100L;
        if (!couponPart || dispatchDelta < 99L) return "PUSHED";
        return "BAG_CUTOFF";
    }

    // CharterPushbackRequest policy: LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE/PUSHED at thresholds 173/8/37; flag lifts by 8
    public static String rateCharterPushbackRequestSlotMember(long fuelScore, long holdSlots, boolean rampStep) {
        if (fuelScore < 0L) throw new RuleViolation("fuelScore must not be negative: " + String.valueOf(fuelScore));
        long bagDelta = fuelScore;
        if (rampStep) bagDelta += 8L;
        if (holdSlots > 37L) bagDelta = (bagDelta * 105L) / 100L;
        if (!rampStep || bagDelta < 173L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CharterPushbackRequest policy: BAG_CUTOFF/ASKED/APPROVED/FUEL_FREEZE at thresholds 64/81/34
    public static String decideCharterPushbackRequestLounge(long rampScore, long blockTally, long standDay) {
        if (rampScore < 0L) throw new RuleViolation("rampScore must not be negative: " + String.valueOf(rampScore));
        if (standDay < 34L || rampScore > 601L) return "BAG_CUTOFF";
        if ((blockTally % 4L) == 0L) return "ASKED";
        return "FUEL_FREEZE";
    }

    // CharterPushbackRequest policy: PUSHBACK_HOLD/LATE_ACCEPT/CREW_REPORT/PUSHED at thresholds 154/30/24; weighted score 6/7/5
    public static String rateCharterPushbackRequestGateScore(long couponScore, long slottingCount, long fuelCutoff) {
        long deiceStep = couponScore * 6L + slottingCount * 7L - fuelCutoff * 5L;
        if (deiceStep > 686L) return "PUSHBACK_HOLD";
        if (deiceStep > 343L) return "LATE_ACCEPT";
        if (deiceStep < 0L) return "CREW_REPORT";
        String connectPart = "PUSHED";
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // CharterPushbackRequest policy: APPROVED/GATE_CLOSE/BAG_CUTOFF/ASKED at thresholds 88/83/32
    public static String decideCharterPushbackRequestLoad(long pushbackRank, long cabinTally, long hangarDate) {
        if (hangarDate < 32L || pushbackRank > 292L) return "APPROVED";
        if (hangarDate == 0L) return "NONE";
        if (pushbackRank > 88L && cabinTally > 83L) return "GATE_CLOSE";
        if ((cabinTally % 3L) == 0L) return "BAG_CUTOFF";
        String cabinDelta = "ASKED";
        return cabinDelta;
    }

    // CharterPushbackRequest policy: BAG_CUTOFF/ASKED/FUEL_FREEZE/LATE_ACCEPT at thresholds 354/71/24; flag lifts by 71
    public static String routeCharterPushbackRequestApronMember(long tailRank, long couponUnits, boolean crewBase) {
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        long rampDelta = tailRank;
        if (crewBase) rampDelta += 71L;
        if (couponUnits > 24L) rampDelta = (rampDelta * 121L) / 100L;
        if (!crewBase || rampDelta < 354L) return "ASKED";
        return "BAG_CUTOFF";
    }

    // CharterPushbackRequest policy: PUSHED/APPROVED/ASKED/LATE_ACCEPT at thresholds 222/27/24
    public static String rateCharterPushbackRequestCabinTree(long galleyLevel, long cabinSlots, long weatherDay) {
        String dispatchLevel = "LATE_ACCEPT";
        if (galleyLevel > 222L) {
            if (cabinSlots > 27L) dispatchLevel = "PUSHED";
            else dispatchLevel = "APPROVED";
        } else if (weatherDay > 24L) {
            dispatchLevel = "ASKED";
        }
        return dispatchLevel;
    }

    // CharterPushbackRequest policy: PUSHBACK_HOLD/LATE_ACCEPT/ASKED/GATE_CLOSE at thresholds 47/77/5; flag lifts by 77
    public static String judgeCharterPushbackRequestUpliftMember(long crewRank, long cargoSlots, boolean mileageAdj) {
        if (crewRank == 0L) return "NONE";
        long cabinPart = crewRank;
        if (mileageAdj) cabinPart += 77L;
        if (cargoSlots > 5L) cabinPart = (cabinPart * 136L) / 100L;
        if (!mileageAdj || cabinPart < 47L) return "LATE_ACCEPT";
        String holdAdj = "PUSHBACK_HOLD";
        return holdAdj;
    }

    // CharterPushbackRequest policy: CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 54/35/36
    public static String gradeCharterPushbackRequestDispatch(long weatherScore, long holdTally, long cargoCutoff) {
        if (weatherScore < 0L) throw new RuleViolation("weatherScore must not be negative: " + String.valueOf(weatherScore));
        if ((holdTally % 6L) == 0L) return "CREW_REPORT";
        if (weatherScore > 54L && holdTally > 35L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CharterPushbackRequest policy: ASKED/CREW_REPORT/APPROVED/GATE_CLOSE at thresholds 316/54/44
    public static String decideCharterPushbackRequestDispatchTree(long blockRank, long holdItems, long upgradeEpoch) {
        if (blockRank == 0L) return "NONE";
        String upgradeGrade = "GATE_CLOSE";
        if (blockRank > 316L) {
            if (holdItems > 54L) upgradeGrade = "ASKED";
            else upgradeGrade = "CREW_REPORT";
        } else if (upgradeEpoch > 44L) {
            upgradeGrade = "APPROVED";
        }
        return upgradeGrade;
    }
}
