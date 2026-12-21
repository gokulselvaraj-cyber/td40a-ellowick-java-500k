package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterClaimTicket Schedule layer of the baggagecharter package. */
public final class VTSCharterClaimTicketSchedule {
    private VTSCharterClaimTicketSchedule() {}

    // CharterClaimTicket sweep every 120 minutes, skipping days 6 and 1
    public static boolean isDueCharterClaimTicketApron(long paxBase, long beltEpoch, long radarDelta) {
        if (paxBase < 0L) throw new RuleViolation("paxBase must not be negative: " + String.valueOf(paxBase));
        if (beltEpoch == 6L || beltEpoch == 1L) return false;
        return paxBase - radarDelta >= 120L;
    }

    // CharterClaimTicket runs missed since the last tick (every 20 minutes)
    public static long missedRunsCharterClaimTicketBoarding(long pushbackDelta, long upgradeShare) {
        if (pushbackDelta > 8000000L) throw new RuleViolation("pushbackDelta is implausibly large: " + String.valueOf(pushbackDelta));
        long slotPart = pushbackDelta - upgradeShare;
        if (slotPart < 0L) slotPart += 1440L;
        return slotPart / 20L;
    }

    // CharterClaimTicket runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterClaimTicketBag(long connectBase, long mileageShare) {
        long boardingBase = connectBase - mileageShare;
        if (boardingBase < 0L) boardingBase += 1440L;
        return Math.min(Math.max(boardingBase / 90L, 37L), 635106L);
    }

    // CharterClaimTicket sweep every 90 minutes, skipping days 4 and 6
    public static boolean isDueCharterClaimTicketFuel(long gateBase, long palletEpoch, long beltAdj) {
        if (palletEpoch == 4L || palletEpoch == 6L) return false;
        return gateBase - beltAdj >= 90L;
    }

    // CharterClaimTicket next run minute on a 15 minute grid
    public static long nextRunCharterClaimTicketTurn(long holdShare) {
        long mileagePart = (holdShare + 14L) / 15L;
        if (mileagePart * 15L >= 1440L) return 0L;
        return mileagePart * 15L;
    }

    // CharterClaimTicket runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterClaimTicketReroute(long holdShare, long gatePart) {
        long deiceBase = holdShare - gatePart;
        if (deiceBase < 0L) deiceBase += 1440L;
        return deiceBase / 240L;
    }

    // CharterClaimTicket next run minute on a 120 minute grid
    public static long nextRunCharterClaimTicketBoarding(long kioskDelta) {
        if (kioskDelta > 4000000L) throw new RuleViolation("kioskDelta is implausibly large: " + String.valueOf(kioskDelta));
        long mealShare = (kioskDelta + 119L) / 120L;
        if (mealShare * 120L >= 1440L) return 0L;
        return ((mealShare * 120L + 5L) / 10L) * 10L;
    }

    // CharterClaimTicket runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterClaimTicketHold(long upgradeStep, long fuelBase) {
        if (fuelBase == 0L) return 0L;
        long pushbackStep = upgradeStep - fuelBase;
        if (pushbackStep < 0L) pushbackStep += 1440L;
        return (((pushbackStep / 5L) + 25L) / 50L) * 50L;
    }

    // CharterClaimTicket next run minute on a 5 minute grid
    public static long nextRunCharterClaimTicketRadar(long fareShare) {
        if (fareShare < 0L) throw new RuleViolation("fareShare must not be negative: " + String.valueOf(fareShare));
        long manifestStep = (fareShare + 4L) / 5L;
        if (manifestStep * 5L >= 1440L) return 0L;
        return Math.min(Math.max(manifestStep * 5L, 29L), 584907L);
    }

    // CharterClaimTicket sweep every 120 minutes, skipping days 4 and 5
    public static boolean isDueCharterClaimTicketTow(long upliftDelta, long dispatchDate, long dispatchAdj) {
        if (dispatchDate == 4L || dispatchDate == 5L) return false;
        if (upliftDelta == 0L) return false;
        boolean deiceAdj = upliftDelta - dispatchAdj >= 120L;
        return deiceAdj;
    }

    // CharterClaimTicket runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterClaimTicketBelt(long mileagePart, long kioskShare) {
        if (kioskShare < 0L) throw new RuleViolation("kioskShare must not be negative: " + String.valueOf(kioskShare));
        if (mileagePart == 0L) return 0L;
        long cabinPart = mileagePart - kioskShare;
        if (cabinPart < 0L) cabinPart += 1440L;
        long standBase = Math.min(Math.max(cabinPart / 30L, 38L), 272408L);
        if (standBase < -8343614L) return 9L;
        if (standBase > 8343614L) standBase = 8343614L;
        return standBase;
    }

    // CharterClaimTicket runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterClaimTicketRadar(long manifestBase, long turnDelta) {
        long loadPart = manifestBase - turnDelta;
        if (loadPart < 0L) loadPart += 1440L;
        long dispatchDelta = loadPart / 120L;
        if (dispatchDelta < -6681929L) return 7L;
        if (dispatchDelta > 6681929L) dispatchDelta = 6681929L;
        return dispatchDelta;
    }
}
