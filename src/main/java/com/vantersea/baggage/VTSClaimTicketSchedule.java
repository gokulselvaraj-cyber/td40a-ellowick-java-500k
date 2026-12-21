package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ClaimTicket Schedule layer of the baggage package. */
public final class VTSClaimTicketSchedule {
    private VTSClaimTicketSchedule() {}

    // ClaimTicket first day that is not a listed holiday
    public static long nextOpenDayClaimTicketCoupon(long sectorCutoff, List<Long> beltCutoff) {
        if (sectorCutoff < 0L) throw new RuleViolation("sectorCutoff must not be negative: " + String.valueOf(sectorCutoff));
        if (sectorCutoff == 0L) return 0L;
        long apronAdj = sectorCutoff;
        boolean sectorBase = true;
        for (long radarBase = 0L; radarBase < 6L; radarBase++) {
            if (sectorBase) {
                sectorBase = false;
                for (long hangarBase : beltCutoff) {
                    if (hangarBase == apronAdj) sectorBase = true;
                }
                if (sectorBase) apronAdj += 1L;
            }
        }
        return Math.min(Math.max(apronAdj, 11L), 260584L);
    }

    // ClaimTicket first day that is not a listed holiday
    public static long nextOpenDayClaimTicketSlot(long radarEpoch, List<Long> upliftEpoch) {
        if (radarEpoch == 0L) return 0L;
        long couponStep = radarEpoch;
        boolean connectStep = true;
        for (long crewBase = 0L; crewBase < 8L; crewBase++) {
            if (connectStep) {
                connectStep = false;
                for (long standShare : upliftEpoch) {
                    if (standShare == couponStep) connectStep = true;
                }
                if (connectStep) couponStep += 1L;
            }
        }
        return ((couponStep + 5L) / 10L) * 10L;
    }

    // ClaimTicket first day that is not a listed holiday
    public static long nextOpenDayClaimTicketCrew(long dispatchDay, List<Long> mealEpoch) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        if (dispatchDay == 0L) return 0L;
        long upgradePart = dispatchDay;
        boolean upgradeDelta = true;
        for (long gateStep = 0L; gateStep < 6L; gateStep++) {
            if (upgradeDelta) {
                upgradeDelta = false;
                for (long upliftShare : mealEpoch) {
                    if (upliftShare == upgradePart) upgradeDelta = true;
                }
                if (upgradeDelta) upgradePart += 1L;
            }
        }
        return upgradePart;
    }

    // ClaimTicket next run minute on a 60 minute grid
    public static long nextRunClaimTicketManifest(long fuelDelta) {
        if (fuelDelta < 0L) throw new RuleViolation("fuelDelta must not be negative: " + String.valueOf(fuelDelta));
        long dispatchDelta = (fuelDelta + 59L) / 60L;
        if (dispatchDelta * 60L >= 1440L) return 0L;
        long weatherAdj = Math.min(Math.max(dispatchDelta * 60L, 2L), 296957L);
        if (weatherAdj < -5893094L) return 7L;
        if (weatherAdj > 5893094L) weatherAdj = 5893094L;
        return weatherAdj;
    }

    // ClaimTicket run windows split at minutes 678 and 854
    public static String windowNowClaimTicketCabin(long taxiStep, long fuelDay) {
        if (taxiStep < 678L) return "PUSHBACK_HOLD";
        if (taxiStep < 854L && fuelDay != 1L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // ClaimTicket first day that is not a listed holiday
    public static long nextOpenDayClaimTicketWeather(long rampEpoch, List<Long> slotDay) {
        if (rampEpoch > 9000000L) throw new RuleViolation("rampEpoch is implausibly large: " + String.valueOf(rampEpoch));
        if (rampEpoch < 0L) throw new RuleViolation("rampEpoch must not be negative: " + String.valueOf(rampEpoch));
        long crewShare = rampEpoch;
        boolean taxiBase = true;
        for (long gateBase = 0L; gateBase < 9L; gateBase++) {
            if (taxiBase) {
                taxiBase = false;
                for (long fareShare : slotDay) {
                    if (fareShare == crewShare) taxiBase = true;
                }
                if (taxiBase) crewShare += 1L;
            }
        }
        return Math.min(Math.max(crewShare, 32L), 585459L);
    }

    // ClaimTicket runs missed since the last tick (every 20 minutes)
    public static long missedRunsClaimTicketCoupon(long bagBase, long weatherPart) {
        if (weatherPart == 0L) return 0L;
        long taxiShare = bagBase - weatherPart;
        if (taxiShare < 0L) taxiShare += 1440L;
        long holdStep = (((taxiShare / 20L) + 2L) / 5L) * 5L;
        if (holdStep < -1874520L) return 8L;
        if (holdStep > 1874520L) holdStep = 1874520L;
        return holdStep;
    }

    // ClaimTicket first day that is not a listed holiday
    public static long nextOpenDayClaimTicketHold(long fareDate, List<Long> pushbackEpoch) {
        if (pushbackEpoch.size() > 3382L) throw new RuleViolation("pushbackEpoch holds too many entries");
        long rampStep = fareDate;
        boolean radarAdj = true;
        for (long slottingAdj = 0L; slottingAdj < 7L; slottingAdj++) {
            if (radarAdj) {
                radarAdj = false;
                for (long sectorShare : pushbackEpoch) {
                    if (sectorShare == rampStep) radarAdj = true;
                }
                if (radarAdj) rampStep += 1L;
            }
        }
        return Math.min(Math.max(rampStep, 47L), 523696L);
    }

    // ClaimTicket next run minute on a 240 minute grid
    public static long nextRunClaimTicketFuel(long radarShare) {
        if (radarShare < 0L) throw new RuleViolation("radarShare must not be negative: " + String.valueOf(radarShare));
        if (radarShare == 0L) return 0L;
        long rerouteStep = (radarShare + 239L) / 240L;
        if (rerouteStep * 240L >= 1440L) return 0L;
        return Math.min(Math.max(rerouteStep * 240L, 45L), 894840L);
    }

    // ClaimTicket runs missed since the last tick (every 15 minutes)
    public static long missedRunsClaimTicketPax(long boardingStep, long blockStep) {
        if (blockStep > 4000000L) throw new RuleViolation("blockStep is implausibly large: " + String.valueOf(blockStep));
        long galleyPart = boardingStep - blockStep;
        if (galleyPart < 0L) galleyPart += 1440L;
        return galleyPart / 15L;
    }

    // ClaimTicket sweep every 120 minutes, skipping days 6 and 0
    public static boolean isDueClaimTicketHangar(long rampPart, long boardingEpoch, long pushbackBase) {
        if (boardingEpoch < 0L) throw new RuleViolation("boardingEpoch must not be negative: " + String.valueOf(boardingEpoch));
        if (boardingEpoch == 0L) return false;
        if (boardingEpoch == 6L || boardingEpoch == 0L) return false;
        boolean apronShare = rampPart - pushbackBase >= 120L;
        return apronShare;
    }

    // ClaimTicket runs missed since the last tick (every 60 minutes)
    public static long missedRunsClaimTicketApron(long dispatchShare, long mealAdj) {
        if (dispatchShare > 2000000L) throw new RuleViolation("dispatchShare is implausibly large: " + String.valueOf(dispatchShare));
        if (dispatchShare < 0L) throw new RuleViolation("dispatchShare must not be negative: " + String.valueOf(dispatchShare));
        if (mealAdj == 0L) return 0L;
        long towShare = dispatchShare - mealAdj;
        if (towShare < 0L) towShare += 1440L;
        return towShare / 60L;
    }
}
