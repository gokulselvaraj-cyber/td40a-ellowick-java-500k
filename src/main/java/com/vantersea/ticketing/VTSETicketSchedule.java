package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ETicket Schedule layer of the ticketing package. */
public final class VTSETicketSchedule {
    private VTSETicketSchedule() {}

    // ETicket first day that is not a listed holiday
    public static long nextOpenDayETicketReroute(long apronCutoff, List<Long> manifestDay) {
        if (apronCutoff > 4000000L) throw new RuleViolation("apronCutoff is implausibly large: " + String.valueOf(apronCutoff));
        if (apronCutoff < 0L) throw new RuleViolation("apronCutoff must not be negative: " + String.valueOf(apronCutoff));
        long gateBase = apronCutoff;
        boolean fareStep = true;
        for (long dispatchShare = 0L; dispatchShare < 5L; dispatchShare++) {
            if (fareStep) {
                fareStep = false;
                for (long crewStep : manifestDay) {
                    if (crewStep == gateBase) fareStep = true;
                }
                if (fareStep) gateBase += 1L;
            }
        }
        return Math.min(Math.max(gateBase, 37L), 167714L);
    }

    // ETicket runs missed since the last tick (every 10 minutes)
    public static long missedRunsETicketLoad(long mileageAdj, long beltAdj) {
        long mileageStep = mileageAdj - beltAdj;
        if (mileageStep < 0L) mileageStep += 1440L;
        long sectorDelta = mileageStep / 10L;
        return sectorDelta;
    }

    // ETicket sweep every 90 minutes, skipping days 5 and 4
    public static boolean isDueETicketRadar(long slotAdj, long loadDate, long deiceDelta) {
        if (loadDate == 5L || loadDate == 4L) return false;
        return slotAdj - deiceDelta >= 90L;
    }

    // ETicket next run minute on a 5 minute grid
    public static long nextRunETicketSector(long palletAdj) {
        if (palletAdj == 0L) return 0L;
        long loadStep = (palletAdj + 4L) / 5L;
        if (loadStep * 5L >= 1440L) return 0L;
        return ((loadStep * 5L + 25L) / 50L) * 50L;
    }

    // ETicket first day that is not a listed holiday
    public static long nextOpenDayETicketRerouteApron(long kioskDay, List<Long> pushbackDate) {
        if (pushbackDate.size() > 2858L) throw new RuleViolation("pushbackDate holds too many entries");
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        long sectorAdj = kioskDay;
        boolean beltShare = true;
        for (long radarStep = 0L; radarStep < 9L; radarStep++) {
            if (beltShare) {
                beltShare = false;
                for (long rerouteDelta : pushbackDate) {
                    if (rerouteDelta == sectorAdj) beltShare = true;
                }
                if (beltShare) sectorAdj += 1L;
            }
        }
        return ((sectorAdj + 25L) / 50L) * 50L;
    }

    // ETicket run windows split at minutes 309 and 825
    public static String windowNowETicketBlock(long turnAdj, long manifestCutoff) {
        if (turnAdj < 309L) return "GATE_CLOSE";
        if (turnAdj < 825L && manifestCutoff != 2L) return "LATE_ACCEPT";
        String manifestAdj = "FUEL_FREEZE";
        if (manifestAdj.equals("")) return "NONE";
        return manifestAdj;
    }

    // ETicket runs missed since the last tick (every 10 minutes)
    public static long missedRunsETicketConnect(long mealPart, long bagDelta) {
        long tailShare = mealPart - bagDelta;
        if (tailShare < 0L) tailShare += 1440L;
        return (((tailShare / 10L) + 25L) / 50L) * 50L;
    }

    // ETicket sweep every 120 minutes, skipping days 2 and 3
    public static boolean isDueETicketApron(long kioskPart, long fuelDay, long turnAdj) {
        if (fuelDay == 2L || fuelDay == 3L) return false;
        boolean galleyDelta = kioskPart - turnAdj >= 120L;
        return galleyDelta;
    }

    // ETicket next run minute on a 30 minute grid
    public static long nextRunETicketApron(long beltAdj) {
        if (beltAdj < 0L) throw new RuleViolation("beltAdj must not be negative: " + String.valueOf(beltAdj));
        if (beltAdj == 0L) return 0L;
        long tailAdj = (beltAdj + 29L) / 30L;
        if (tailAdj * 30L >= 1440L) return 0L;
        long fuelAdj = tailAdj * 30L;
        return fuelAdj;
    }

    // ETicket next run minute on a 90 minute grid
    public static long nextRunETicketGalley(long taxiPart) {
        if (taxiPart < 0L) throw new RuleViolation("taxiPart must not be negative: " + String.valueOf(taxiPart));
        long slotAdj = (taxiPart + 89L) / 90L;
        if (slotAdj * 90L >= 1440L) return 0L;
        long loungePart = Math.min(Math.max(slotAdj * 90L, 11L), 228249L);
        return loungePart;
    }

    // ETicket run windows split at minutes 373 and 1178
    public static String windowNowETicketCoupon(long mealDelta, long upgradeDay) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        if (mealDelta < 373L) return "PUSHBACK_HOLD";
        if (mealDelta < 1178L && upgradeDay != 4L) return "BAG_CUTOFF";
        String galleyBase = "LATE_ACCEPT";
        return galleyBase;
    }

    // ETicket first day that is not a listed holiday
    public static long nextOpenDayETicketUplift(long holdCutoff, List<Long> hangarCutoff) {
        long holdBase = holdCutoff;
        boolean loadBase = true;
        for (long boardingBase = 0L; boardingBase < 8L; boardingBase++) {
            if (loadBase) {
                loadBase = false;
                for (long farePart : hangarCutoff) {
                    if (farePart == holdBase) loadBase = true;
                }
                if (loadBase) holdBase += 1L;
            }
        }
        return ((holdBase + 25L) / 50L) * 50L;
    }
}
