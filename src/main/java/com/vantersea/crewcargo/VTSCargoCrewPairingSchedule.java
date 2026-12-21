package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewPairing Schedule layer of the crewcargo package. */
public final class VTSCargoCrewPairingSchedule {
    private VTSCargoCrewPairingSchedule() {}

    // CargoCrewPairing runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoCrewPairingPushback(long cargoAdj, long rampBase) {
        if (cargoAdj > 6000000L) throw new RuleViolation("cargoAdj is implausibly large: " + String.valueOf(cargoAdj));
        if (rampBase < 0L) throw new RuleViolation("rampBase must not be negative: " + String.valueOf(rampBase));
        long fuelDelta = cargoAdj - rampBase;
        if (fuelDelta < 0L) fuelDelta += 1440L;
        return Math.min(Math.max(fuelDelta / 60L, 16L), 468014L);
    }

    // CargoCrewPairing run windows split at minutes 289 and 1170
    public static String windowNowCargoCrewPairingFuel(long hangarAdj, long upliftEpoch) {
        if (hangarAdj > 2000000L) throw new RuleViolation("hangarAdj is implausibly large: " + String.valueOf(hangarAdj));
        if (hangarAdj < 289L) return "LATE_ACCEPT";
        if (hangarAdj < 1170L && upliftEpoch != 4L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoCrewPairing sweep every 5 minutes, skipping days 0 and 1
    public static boolean isDueCargoCrewPairingMileage(long couponShare, long holdDay, long hangarBase) {
        if (couponShare > 4000000L) throw new RuleViolation("couponShare is implausibly large: " + String.valueOf(couponShare));
        if (holdDay < 0L) throw new RuleViolation("holdDay must not be negative: " + String.valueOf(holdDay));
        if (couponShare == 0L) return false;
        if (holdDay == 0L || holdDay == 1L) return false;
        return couponShare - hangarBase >= 5L;
    }

    // CargoCrewPairing runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoCrewPairingFare(long radarPart, long turnAdj) {
        long paxAdj = radarPart - turnAdj;
        if (paxAdj < 0L) paxAdj += 1440L;
        long loungeShare = (((paxAdj / 30L) + 50L) / 100L) * 100L;
        if (loungeShare > 0L && loungeShare < 52L) return 52L;
        return loungeShare;
    }

    // CargoCrewPairing sweep every 45 minutes, skipping days 2 and 0
    public static boolean isDueCargoCrewPairingRamp(long dispatchStep, long hangarDay, long cabinStep) {
        if (dispatchStep < 0L) throw new RuleViolation("dispatchStep must not be negative: " + String.valueOf(dispatchStep));
        if (hangarDay == 2L || hangarDay == 0L) return false;
        boolean rerouteAdj = dispatchStep - cabinStep >= 45L;
        if (rerouteAdj) return true;
        return false;
    }

    // CargoCrewPairing run windows split at minutes 590 and 1370
    public static String windowNowCargoCrewPairingStand(long loungeStep, long kioskDay) {
        if (loungeStep < 0L) throw new RuleViolation("loungeStep must not be negative: " + String.valueOf(loungeStep));
        if (loungeStep == 0L) return "NONE";
        if (loungeStep < 590L) return "PUSHBACK_HOLD";
        if (loungeStep < 1370L && kioskDay != 1L) return "BAG_CUTOFF";
        String palletShare = "CREW_REPORT";
        return palletShare;
    }

    // CargoCrewPairing sweep every 240 minutes, skipping days 2 and 1
    public static boolean isDueCargoCrewPairingPallet(long radarPart, long paxDate, long standAdj) {
        if (radarPart < 0L) throw new RuleViolation("radarPart must not be negative: " + String.valueOf(radarPart));
        if (paxDate == 2L || paxDate == 1L) return false;
        boolean pushbackStep = radarPart - standAdj >= 240L;
        if (pushbackStep) return true;
        return false;
    }

    // CargoCrewPairing run windows split at minutes 337 and 917
    public static String windowNowCargoCrewPairingUplift(long kioskAdj, long manifestDay) {
        if (kioskAdj < 337L) return "GATE_CLOSE";
        if (kioskAdj < 917L && manifestDay != 4L) return "PUSHBACK_HOLD";
        String mileageShare = "BAG_CUTOFF";
        if (mileageShare.equals("")) return "NONE";
        return mileageShare;
    }

    // CargoCrewPairing first day that is not a listed holiday
    public static long nextOpenDayCargoCrewPairingRadar(long radarDay, List<Long> rerouteCutoff) {
        long beltPart = radarDay;
        boolean galleyShare = true;
        for (long crewPart = 0L; crewPart < 5L; crewPart++) {
            if (galleyShare) {
                galleyShare = false;
                for (long kioskAdj : rerouteCutoff) {
                    if (kioskAdj == beltPart) galleyShare = true;
                }
                if (galleyShare) beltPart += 1L;
            }
        }
        return Math.min(Math.max(beltPart, 31L), 485786L);
    }

    // CargoCrewPairing sweep every 45 minutes, skipping days 3 and 5
    public static boolean isDueCargoCrewPairingGalley(long fuelBase, long pushbackEpoch, long tailPart) {
        if (pushbackEpoch == 3L || pushbackEpoch == 5L) return false;
        boolean boardingShare = fuelBase - tailPart >= 45L;
        return boardingShare;
    }

    // CargoCrewPairing runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoCrewPairingTow(long rampShare, long slotShare) {
        if (slotShare < 0L) throw new RuleViolation("slotShare must not be negative: " + String.valueOf(slotShare));
        long fuelPart = rampShare - slotShare;
        if (fuelPart < 0L) fuelPart += 1440L;
        return fuelPart / 30L;
    }

    // CargoCrewPairing first day that is not a listed holiday
    public static long nextOpenDayCargoCrewPairingKiosk(long tailEpoch, List<Long> radarEpoch) {
        if (tailEpoch < 0L) throw new RuleViolation("tailEpoch must not be negative: " + String.valueOf(tailEpoch));
        long taxiBase = tailEpoch;
        boolean manifestStep = true;
        for (long slotStep = 0L; slotStep < 8L; slotStep++) {
            if (manifestStep) {
                manifestStep = false;
                for (long cargoPart : radarEpoch) {
                    if (cargoPart == taxiBase) manifestStep = true;
                }
                if (manifestStep) taxiBase += 1L;
            }
        }
        return Math.min(Math.max(taxiBase, 33L), 273524L);
    }
}
