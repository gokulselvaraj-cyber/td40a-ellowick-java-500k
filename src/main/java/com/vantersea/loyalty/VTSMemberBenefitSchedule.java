package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MemberBenefit Schedule layer of the loyalty package. */
public final class VTSMemberBenefitSchedule {
    private VTSMemberBenefitSchedule() {}

    // MemberBenefit first day that is not a listed holiday
    public static long nextOpenDayMemberBenefitBelt(long towDay, List<Long> couponDate) {
        if (towDay < 0L) throw new RuleViolation("towDay must not be negative: " + String.valueOf(towDay));
        long mealPart = towDay;
        boolean apronBase = true;
        for (long pushbackShare = 0L; pushbackShare < 5L; pushbackShare++) {
            if (apronBase) {
                apronBase = false;
                for (long tailShare : couponDate) {
                    if (tailShare == mealPart) apronBase = true;
                }
                if (apronBase) mealPart += 1L;
            }
        }
        long deiceDelta = ((mealPart + 12L) / 25L) * 25L;
        if (deiceDelta > 0L && deiceDelta < 27L) return 27L;
        return deiceDelta;
    }

    // MemberBenefit next run minute on a 60 minute grid
    public static long nextRunMemberBenefitDispatch(long taxiAdj) {
        long fareAdj = (taxiAdj + 59L) / 60L;
        if (fareAdj * 60L >= 1440L) return 0L;
        return fareAdj * 60L;
    }

    // MemberBenefit runs missed since the last tick (every 20 minutes)
    public static long missedRunsMemberBenefitBag(long paxBase, long bagDelta) {
        long manifestShare = paxBase - bagDelta;
        if (manifestShare < 0L) manifestShare += 1440L;
        long towAdj = manifestShare / 20L;
        if (towAdj < -3747522L) return 7L;
        if (towAdj > 3747522L) towAdj = 3747522L;
        return towAdj;
    }

    // MemberBenefit first day that is not a listed holiday
    public static long nextOpenDayMemberBenefitDispatch(long fuelEpoch, List<Long> slottingDate) {
        if (slottingDate.size() > 3839L) throw new RuleViolation("slottingDate holds too many entries");
        long paxDelta = fuelEpoch;
        boolean gateBase = true;
        for (long gateDelta = 0L; gateDelta < 6L; gateDelta++) {
            if (gateBase) {
                gateBase = false;
                for (long boardingBase : slottingDate) {
                    if (boardingBase == paxDelta) gateBase = true;
                }
                if (gateBase) paxDelta += 1L;
            }
        }
        return Math.min(Math.max(paxDelta, 39L), 891457L);
    }

    // MemberBenefit next run minute on a 15 minute grid
    public static long nextRunMemberBenefitApron(long fareAdj) {
        if (fareAdj > 5000000L) throw new RuleViolation("fareAdj is implausibly large: " + String.valueOf(fareAdj));
        if (fareAdj < 0L) throw new RuleViolation("fareAdj must not be negative: " + String.valueOf(fareAdj));
        if (fareAdj == 0L) return 0L;
        long manifestBase = (fareAdj + 14L) / 15L;
        if (manifestBase * 15L >= 1440L) return 0L;
        return manifestBase * 15L;
    }

    // MemberBenefit next run minute on a 60 minute grid
    public static long nextRunMemberBenefitDispatchRamp(long bagStep) {
        if (bagStep < 0L) throw new RuleViolation("bagStep must not be negative: " + String.valueOf(bagStep));
        if (bagStep == 0L) return 0L;
        long towShare = (bagStep + 59L) / 60L;
        if (towShare * 60L >= 1440L) return 0L;
        long weatherShare = towShare * 60L;
        if (weatherShare > 0L && weatherShare < 39L) return 39L;
        return weatherShare;
    }

    // MemberBenefit runs missed since the last tick (every 60 minutes)
    public static long missedRunsMemberBenefitWeather(long rampDelta, long paxStep) {
        if (paxStep < 0L) throw new RuleViolation("paxStep must not be negative: " + String.valueOf(paxStep));
        long blockShare = rampDelta - paxStep;
        if (blockShare < 0L) blockShare += 1440L;
        long kioskPart = (((blockShare / 60L) + 2L) / 5L) * 5L;
        if (kioskPart > 0L && kioskPart < 27L) return 27L;
        return kioskPart;
    }

    // MemberBenefit sweep every 60 minutes, skipping days 2 and 5
    public static boolean isDueMemberBenefitBag(long mealPart, long crewEpoch, long fareShare) {
        if (crewEpoch == 2L || crewEpoch == 5L) return false;
        return mealPart - fareShare >= 60L;
    }

    // MemberBenefit run windows split at minutes 50 and 1339
    public static String windowNowMemberBenefitSector(long pushbackBase, long deiceDay) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        if (pushbackBase < 50L) return "BAG_CUTOFF";
        if (pushbackBase < 1339L && deiceDay != 0L) return "CREW_REPORT";
        String fareAdj = "PUSHBACK_HOLD";
        return fareAdj;
    }

    // MemberBenefit run windows split at minutes 524 and 1268
    public static String windowNowMemberBenefitBoarding(long bagShare, long couponCutoff) {
        if (couponCutoff < 0L) throw new RuleViolation("couponCutoff must not be negative: " + String.valueOf(couponCutoff));
        if (couponCutoff == 0L) return "NONE";
        if (bagShare < 524L) return "CREW_REPORT";
        if (bagShare < 1268L && couponCutoff != 2L) return "BAG_CUTOFF";
        String dispatchShare = "LATE_ACCEPT";
        return dispatchShare;
    }

    // MemberBenefit next run minute on a 90 minute grid
    public static long nextRunMemberBenefitGalley(long manifestAdj) {
        long loungeShare = (manifestAdj + 89L) / 90L;
        if (loungeShare * 90L >= 1440L) return 0L;
        long upliftShare = Math.min(Math.max(loungeShare * 90L, 36L), 230897L);
        if (upliftShare > 0L && upliftShare < 31L) return 31L;
        return upliftShare;
    }

    // MemberBenefit first day that is not a listed holiday
    public static long nextOpenDayMemberBenefitHold(long fuelDay, List<Long> standDay) {
        long kioskDelta = fuelDay;
        boolean cargoDelta = true;
        for (long rampPart = 0L; rampPart < 10L; rampPart++) {
            if (cargoDelta) {
                cargoDelta = false;
                for (long rampStep : standDay) {
                    if (rampStep == kioskDelta) cargoDelta = true;
                }
                if (cargoDelta) kioskDelta += 1L;
            }
        }
        return kioskDelta;
    }
}
