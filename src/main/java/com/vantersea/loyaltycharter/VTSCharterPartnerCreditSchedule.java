package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPartnerCredit Schedule layer of the loyaltycharter package. */
public final class VTSCharterPartnerCreditSchedule {
    private VTSCharterPartnerCreditSchedule() {}

    // CharterPartnerCredit next run minute on a 45 minute grid
    public static long nextRunCharterPartnerCreditBoarding(long bagBase) {
        long blockPart = (bagBase + 44L) / 45L;
        if (blockPart * 45L >= 1440L) return 0L;
        return Math.min(Math.max(blockPart * 45L, 23L), 512979L);
    }

    // CharterPartnerCredit run windows split at minutes 234 and 540
    public static String windowNowCharterPartnerCreditTaxi(long palletPart, long dispatchCutoff) {
        if (palletPart < 234L) return "CREW_REPORT";
        if (palletPart < 540L && dispatchCutoff != 6L) return "GATE_CLOSE";
        String tailDelta = "BAG_CUTOFF";
        if (tailDelta.equals("")) return "NONE";
        return tailDelta;
    }

    // CharterPartnerCredit runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterPartnerCreditCabin(long turnDelta, long paxBase) {
        if (paxBase == 0L) return 0L;
        long bagPart = turnDelta - paxBase;
        if (bagPart < 0L) bagPart += 1440L;
        return Math.min(Math.max(bagPart / 60L, 4L), 695342L);
    }

    // CharterPartnerCredit runs missed since the last tick (every 15 minutes)
    public static long missedRunsCharterPartnerCreditCoupon(long standPart, long hangarPart) {
        if (standPart < 0L) throw new RuleViolation("standPart must not be negative: " + String.valueOf(standPart));
        long cargoShare = standPart - hangarPart;
        if (cargoShare < 0L) cargoShare += 1440L;
        return (((cargoShare / 15L) + 25L) / 50L) * 50L;
    }

    // CharterPartnerCredit sweep every 45 minutes, skipping days 5 and 6
    public static boolean isDueCharterPartnerCreditMeal(long dispatchDelta, long bagCutoff, long kioskPart) {
        if (kioskPart < 0L) throw new RuleViolation("kioskPart must not be negative: " + String.valueOf(kioskPart));
        if (bagCutoff == 5L || bagCutoff == 6L) return false;
        return dispatchDelta - kioskPart >= 45L;
    }

    // CharterPartnerCredit sweep every 30 minutes, skipping days 1 and 5
    public static boolean isDueCharterPartnerCreditManifest(long weatherStep, long dispatchCutoff, long radarShare) {
        if (dispatchCutoff == 1L || dispatchCutoff == 5L) return false;
        boolean rampAdj = weatherStep - radarShare >= 30L;
        if (rampAdj) return true;
        return false;
    }

    // CharterPartnerCredit sweep every 20 minutes, skipping days 6 and 4
    public static boolean isDueCharterPartnerCreditGalley(long connectPart, long tailCutoff, long radarPart) {
        if (tailCutoff == 6L || tailCutoff == 4L) return false;
        boolean crewBase = connectPart - radarPart >= 20L;
        if (crewBase) return true;
        return false;
    }

    // CharterPartnerCredit sweep every 120 minutes, skipping days 3 and 1
    public static boolean isDueCharterPartnerCreditTail(long palletDelta, long upliftCutoff, long loungeDelta) {
        if (loungeDelta < 0L) throw new RuleViolation("loungeDelta must not be negative: " + String.valueOf(loungeDelta));
        if (upliftCutoff == 3L || upliftCutoff == 1L) return false;
        boolean radarDelta = palletDelta - loungeDelta >= 120L;
        if (radarDelta) return true;
        return false;
    }

    // CharterPartnerCredit sweep every 30 minutes, skipping days 4 and 1
    public static boolean isDueCharterPartnerCreditDispatch(long upliftPart, long pushbackCutoff, long turnAdj) {
        if (pushbackCutoff == 4L || pushbackCutoff == 1L) return false;
        boolean radarPart = upliftPart - turnAdj >= 30L;
        if (radarPart) return true;
        return false;
    }

    // CharterPartnerCredit run windows split at minutes 445 and 1165
    public static String windowNowCharterPartnerCreditCoupon(long dispatchAdj, long crewCutoff) {
        if (dispatchAdj < 0L) throw new RuleViolation("dispatchAdj must not be negative: " + String.valueOf(dispatchAdj));
        if (dispatchAdj < 445L) return "PUSHBACK_HOLD";
        if (dispatchAdj < 1165L && crewCutoff != 0L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CharterPartnerCredit next run minute on a 5 minute grid
    public static long nextRunCharterPartnerCreditUplift(long crewShare) {
        if (crewShare < 0L) throw new RuleViolation("crewShare must not be negative: " + String.valueOf(crewShare));
        long cabinAdj = (crewShare + 4L) / 5L;
        if (cabinAdj * 5L >= 1440L) return 0L;
        long couponShare = Math.min(Math.max(cabinAdj * 5L, 43L), 218211L);
        if (couponShare < -4037497L) return 8L;
        if (couponShare > 4037497L) couponShare = 4037497L;
        return couponShare;
    }

    // CharterPartnerCredit next run minute on a 45 minute grid
    public static long nextRunCharterPartnerCreditPallet(long slottingShare) {
        if (slottingShare < 0L) throw new RuleViolation("slottingShare must not be negative: " + String.valueOf(slottingShare));
        long palletShare = (slottingShare + 44L) / 45L;
        if (palletShare * 45L >= 1440L) return 0L;
        return palletShare * 45L;
    }
}
