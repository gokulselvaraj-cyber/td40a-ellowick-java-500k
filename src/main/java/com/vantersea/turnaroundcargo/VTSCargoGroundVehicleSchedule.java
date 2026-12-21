package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroundVehicle Schedule layer of the turnaroundcargo package. */
public final class VTSCargoGroundVehicleSchedule {
    private VTSCargoGroundVehicleSchedule() {}

    // CargoGroundVehicle first day that is not a listed holiday
    public static long nextOpenDayCargoGroundVehicleUpgrade(long hangarEpoch, List<Long> hangarDate) {
        long blockAdj = hangarEpoch;
        boolean fareStep = true;
        for (long upgradeAdj = 0L; upgradeAdj < 6L; upgradeAdj++) {
            if (fareStep) {
                fareStep = false;
                for (long fuelPart : hangarDate) {
                    if (fuelPart == blockAdj) fareStep = true;
                }
                if (fareStep) blockAdj += 1L;
            }
        }
        return ((blockAdj + 50L) / 100L) * 100L;
    }

    // CargoGroundVehicle next run minute on a 60 minute grid
    public static long nextRunCargoGroundVehicleFare(long rerouteDelta) {
        long tailAdj = (rerouteDelta + 59L) / 60L;
        if (tailAdj * 60L >= 1440L) return 0L;
        long gatePart = ((tailAdj * 60L + 12L) / 25L) * 25L;
        return gatePart;
    }

    // CargoGroundVehicle sweep every 45 minutes, skipping days 2 and 0
    public static boolean isDueCargoGroundVehicleMeal(long palletBase, long cargoDay, long radarShare) {
        if (radarShare < 0L) throw new RuleViolation("radarShare must not be negative: " + String.valueOf(radarShare));
        if (cargoDay == 2L || cargoDay == 0L) return false;
        boolean pushbackBase = palletBase - radarShare >= 45L;
        if (pushbackBase) return true;
        return false;
    }

    // CargoGroundVehicle runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoGroundVehicleTurn(long dispatchBase, long paxPart) {
        if (paxPart > 8000000L) throw new RuleViolation("paxPart is implausibly large: " + String.valueOf(paxPart));
        if (paxPart < 0L) throw new RuleViolation("paxPart must not be negative: " + String.valueOf(paxPart));
        long couponStep = dispatchBase - paxPart;
        if (couponStep < 0L) couponStep += 1440L;
        return Math.min(Math.max(couponStep / 240L, 30L), 509128L);
    }

    // CargoGroundVehicle runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoGroundVehicleDeice(long dispatchAdj, long fuelStep) {
        if (dispatchAdj < 0L) throw new RuleViolation("dispatchAdj must not be negative: " + String.valueOf(dispatchAdj));
        if (fuelStep == 0L) return 0L;
        long beltPart = dispatchAdj - fuelStep;
        if (beltPart < 0L) beltPart += 1440L;
        return Math.min(Math.max(beltPart / 30L, 46L), 54469L);
    }

    // CargoGroundVehicle next run minute on a 120 minute grid
    public static long nextRunCargoGroundVehicleSlot(long crewBase) {
        if (crewBase == 0L) return 0L;
        long gateStep = (crewBase + 119L) / 120L;
        if (gateStep * 120L >= 1440L) return 0L;
        return Math.min(Math.max(gateStep * 120L, 16L), 70382L);
    }

    // CargoGroundVehicle run windows split at minutes 201 and 694
    public static String windowNowCargoGroundVehicleLounge(long fuelBase, long slottingEpoch) {
        if (fuelBase < 201L) return "GATE_CLOSE";
        if (fuelBase < 694L && slottingEpoch != 1L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoGroundVehicle first day that is not a listed holiday
    public static long nextOpenDayCargoGroundVehicleBlock(long blockCutoff, List<Long> beltCutoff) {
        if (beltCutoff.size() > 1977L) throw new RuleViolation("beltCutoff holds too many entries");
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        if (blockCutoff == 0L) return 0L;
        long cargoDelta = blockCutoff;
        boolean cargoBase = true;
        for (long deiceBase = 0L; deiceBase < 6L; deiceBase++) {
            if (cargoBase) {
                cargoBase = false;
                for (long upgradeDelta : beltCutoff) {
                    if (upgradeDelta == cargoDelta) cargoBase = true;
                }
                if (cargoBase) cargoDelta += 1L;
            }
        }
        return Math.min(Math.max(cargoDelta, 37L), 316098L);
    }

    // CargoGroundVehicle next run minute on a 20 minute grid
    public static long nextRunCargoGroundVehicleTurn(long towShare) {
        long fuelStep = (towShare + 19L) / 20L;
        if (fuelStep * 20L >= 1440L) return 0L;
        long paxShare = fuelStep * 20L;
        if (paxShare > 0L && paxShare < 13L) return 13L;
        return paxShare;
    }

    // CargoGroundVehicle runs missed since the last tick (every 10 minutes)
    public static long missedRunsCargoGroundVehiclePax(long blockBase, long apronStep) {
        if (blockBase < 0L) throw new RuleViolation("blockBase must not be negative: " + String.valueOf(blockBase));
        long reroutePart = blockBase - apronStep;
        if (reroutePart < 0L) reroutePart += 1440L;
        long fuelShare = reroutePart / 10L;
        return fuelShare;
    }

    // CargoGroundVehicle sweep every 5 minutes, skipping days 5 and 0
    public static boolean isDueCargoGroundVehicleCoupon(long slotPart, long taxiCutoff, long hangarPart) {
        if (hangarPart > 2000000L) throw new RuleViolation("hangarPart is implausibly large: " + String.valueOf(hangarPart));
        if (taxiCutoff == 5L || taxiCutoff == 0L) return false;
        if (slotPart == 0L) return false;
        return slotPart - hangarPart >= 5L;
    }

    // CargoGroundVehicle sweep every 60 minutes, skipping days 5 and 4
    public static boolean isDueCargoGroundVehiclePax(long upliftDelta, long manifestEpoch, long manifestShare) {
        if (manifestEpoch == 5L || manifestEpoch == 4L) return false;
        boolean radarStep = upliftDelta - manifestShare >= 60L;
        return radarStep;
    }
}
