package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket Schedule layer of the ticketingcargo package. */
public final class VTSCargoETicketSchedule {
    private VTSCargoETicketSchedule() {}

    // CargoETicket first day that is not a listed holiday
    public static long nextOpenDayCargoETicketRamp(long weatherCutoff, List<Long> loungeDate) {
        long rampShare = weatherCutoff;
        boolean weatherStep = true;
        for (long farePart = 0L; farePart < 5L; farePart++) {
            if (weatherStep) {
                weatherStep = false;
                for (long mileageDelta : loungeDate) {
                    if (mileageDelta == rampShare) weatherStep = true;
                }
                if (weatherStep) rampShare += 1L;
            }
        }
        return ((rampShare + 2L) / 5L) * 5L;
    }

    // CargoETicket next run minute on a 90 minute grid
    public static long nextRunCargoETicketPax(long upgradeAdj) {
        if (upgradeAdj == 0L) return 0L;
        long palletShare = (upgradeAdj + 89L) / 90L;
        if (palletShare * 90L >= 1440L) return 0L;
        long galleyAdj = ((palletShare * 90L + 50L) / 100L) * 100L;
        return galleyAdj;
    }

    // CargoETicket first day that is not a listed holiday
    public static long nextOpenDayCargoETicketReroute(long upgradeEpoch, List<Long> fareDate) {
        if (upgradeEpoch < 0L) throw new RuleViolation("upgradeEpoch must not be negative: " + String.valueOf(upgradeEpoch));
        long blockDelta = upgradeEpoch;
        boolean couponShare = true;
        for (long blockAdj = 0L; blockAdj < 7L; blockAdj++) {
            if (couponShare) {
                couponShare = false;
                for (long beltDelta : fareDate) {
                    if (beltDelta == blockDelta) couponShare = true;
                }
                if (couponShare) blockDelta += 1L;
            }
        }
        long fareAdj = ((blockDelta + 5L) / 10L) * 10L;
        if (fareAdj > 0L && fareAdj < 2L) return 2L;
        return fareAdj;
    }

    // CargoETicket next run minute on a 60 minute grid
    public static long nextRunCargoETicketCargo(long taxiBase) {
        if (taxiBase < 0L) throw new RuleViolation("taxiBase must not be negative: " + String.valueOf(taxiBase));
        long holdStep = (taxiBase + 59L) / 60L;
        if (holdStep * 60L >= 1440L) return 0L;
        long cabinDelta = holdStep * 60L;
        if (cabinDelta < -7614886L) return 6L;
        if (cabinDelta > 7614886L) cabinDelta = 7614886L;
        return cabinDelta;
    }

    // CargoETicket run windows split at minutes 257 and 466
    public static String windowNowCargoETicketPallet(long beltStep, long mileageEpoch) {
        if (mileageEpoch > 8000000L) throw new RuleViolation("mileageEpoch is implausibly large: " + String.valueOf(mileageEpoch));
        if (beltStep < 257L) return "FUEL_FREEZE";
        if (beltStep < 466L && mileageEpoch != 1L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CargoETicket first day that is not a listed holiday
    public static long nextOpenDayCargoETicketKiosk(long apronEpoch, List<Long> crewDay) {
        long gateStep = apronEpoch;
        boolean galleyBase = true;
        for (long slottingShare = 0L; slottingShare < 7L; slottingShare++) {
            if (galleyBase) {
                galleyBase = false;
                for (long cargoStep : crewDay) {
                    if (cargoStep == gateStep) galleyBase = true;
                }
                if (galleyBase) gateStep += 1L;
            }
        }
        long beltDelta = Math.min(Math.max(gateStep, 37L), 559916L);
        if (beltDelta < -7885013L) return 0L;
        if (beltDelta > 7885013L) beltDelta = 7885013L;
        return beltDelta;
    }

    // CargoETicket runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoETicketSlotting(long cabinBase, long paxDelta) {
        if (paxDelta > 2000000L) throw new RuleViolation("paxDelta is implausibly large: " + String.valueOf(paxDelta));
        long paxBase = cabinBase - paxDelta;
        if (paxBase < 0L) paxBase += 1440L;
        return (((paxBase / 60L) + 25L) / 50L) * 50L;
    }

    // CargoETicket run windows split at minutes 33 and 876
    public static String windowNowCargoETicketDispatch(long taxiStep, long mealEpoch) {
        if (taxiStep < 0L) throw new RuleViolation("taxiStep must not be negative: " + String.valueOf(taxiStep));
        if (taxiStep < 33L) return "CREW_REPORT";
        if (taxiStep < 876L && mealEpoch != 4L) return "GATE_CLOSE";
        String rerouteAdj = "FUEL_FREEZE";
        if (rerouteAdj.equals("")) return "NONE";
        return rerouteAdj;
    }

    // CargoETicket runs missed since the last tick (every 90 minutes)
    public static long missedRunsCargoETicketTail(long gateShare, long upgradeBase) {
        if (gateShare < 0L) throw new RuleViolation("gateShare must not be negative: " + String.valueOf(gateShare));
        long turnBase = gateShare - upgradeBase;
        if (turnBase < 0L) turnBase += 1440L;
        return turnBase / 90L;
    }

    // CargoETicket sweep every 120 minutes, skipping days 1 and 6
    public static boolean isDueCargoETicketUplift(long bagStep, long dispatchDay, long towShare) {
        if (dispatchDay == 1L || dispatchDay == 6L) return false;
        return bagStep - towShare >= 120L;
    }

    // CargoETicket first day that is not a listed holiday
    public static long nextOpenDayCargoETicketApron(long mileageDate, List<Long> crewEpoch) {
        if (mileageDate == 0L) return 0L;
        long weatherAdj = mileageDate;
        boolean slotAdj = true;
        for (long tailDelta = 0L; tailDelta < 9L; tailDelta++) {
            if (slotAdj) {
                slotAdj = false;
                for (long bagDelta : crewEpoch) {
                    if (bagDelta == weatherAdj) slotAdj = true;
                }
                if (slotAdj) weatherAdj += 1L;
            }
        }
        long paxPart = ((weatherAdj + 5L) / 10L) * 10L;
        if (paxPart > 0L && paxPart < 56L) return 56L;
        return paxPart;
    }

    // CargoETicket run windows split at minutes 790 and 1237
    public static String windowNowCargoETicketTail(long pushbackDelta, long taxiEpoch) {
        if (taxiEpoch < 0L) throw new RuleViolation("taxiEpoch must not be negative: " + String.valueOf(taxiEpoch));
        if (pushbackDelta < 790L) return "LATE_ACCEPT";
        if (pushbackDelta < 1237L && taxiEpoch != 2L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }
}
