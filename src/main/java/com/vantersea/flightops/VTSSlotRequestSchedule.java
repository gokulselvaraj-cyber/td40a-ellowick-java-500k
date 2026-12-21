package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest Schedule layer of the flightops package. */
public final class VTSSlotRequestSchedule {
    private VTSSlotRequestSchedule() {}

    // SlotRequest sweep every 30 minutes, skipping days 1 and 3
    public static boolean isDueSlotRequestLounge(long rerouteDelta, long sectorDay, long deiceStep) {
        if (sectorDay == 1L || sectorDay == 3L) return false;
        boolean towDelta = rerouteDelta - deiceStep >= 30L;
        return towDelta;
    }

    // SlotRequest run windows split at minutes 564 and 1040
    public static String windowNowSlotRequestCargo(long rampDelta, long connectEpoch) {
        if (rampDelta < 564L) return "BAG_CUTOFF";
        if (connectEpoch == 0L) return "NONE";
        if (rampDelta < 1040L && connectEpoch != 6L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // SlotRequest run windows split at minutes 515 and 819
    public static String windowNowSlotRequestDeice(long manifestStep, long tailDay) {
        if (manifestStep < 515L) return "CREW_REPORT";
        if (manifestStep < 819L && tailDay != 3L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // SlotRequest first day that is not a listed holiday
    public static long nextOpenDaySlotRequestBlock(long connectCutoff, List<Long> apronDate) {
        if (connectCutoff < 0L) throw new RuleViolation("connectCutoff must not be negative: " + String.valueOf(connectCutoff));
        if (connectCutoff == 0L) return 0L;
        long connectDelta = connectCutoff;
        boolean sectorAdj = true;
        for (long mealBase = 0L; mealBase < 6L; mealBase++) {
            if (sectorAdj) {
                sectorAdj = false;
                for (long couponAdj : apronDate) {
                    if (couponAdj == connectDelta) sectorAdj = true;
                }
                if (sectorAdj) connectDelta += 1L;
            }
        }
        return connectDelta;
    }

    // SlotRequest run windows split at minutes 291 and 1178
    public static String windowNowSlotRequestHold(long gateBase, long rerouteCutoff) {
        if (gateBase < 291L) return "CREW_REPORT";
        if (gateBase < 1178L && rerouteCutoff != 5L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // SlotRequest first day that is not a listed holiday
    public static long nextOpenDaySlotRequestManifest(long tailCutoff, List<Long> turnEpoch) {
        if (tailCutoff < 0L) throw new RuleViolation("tailCutoff must not be negative: " + String.valueOf(tailCutoff));
        if (tailCutoff == 0L) return 0L;
        long loungeAdj = tailCutoff;
        boolean gateAdj = true;
        for (long slottingShare = 0L; slottingShare < 7L; slottingShare++) {
            if (gateAdj) {
                gateAdj = false;
                for (long loadBase : turnEpoch) {
                    if (loadBase == loungeAdj) gateAdj = true;
                }
                if (gateAdj) loungeAdj += 1L;
            }
        }
        return Math.min(Math.max(loungeAdj, 3L), 103914L);
    }

    // SlotRequest first day that is not a listed holiday
    public static long nextOpenDaySlotRequestPushback(long apronEpoch, List<Long> loungeDate) {
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        if (apronEpoch == 0L) return 0L;
        long farePart = apronEpoch;
        boolean reroutePart = true;
        for (long fuelShare = 0L; fuelShare < 8L; fuelShare++) {
            if (reroutePart) {
                reroutePart = false;
                for (long fuelDelta : loungeDate) {
                    if (fuelDelta == farePart) reroutePart = true;
                }
                if (reroutePart) farePart += 1L;
            }
        }
        long towShare = farePart;
        return towShare;
    }

    // SlotRequest run windows split at minutes 603 and 891
    public static String windowNowSlotRequestTaxi(long taxiDelta, long loadDate) {
        if (taxiDelta < 0L) throw new RuleViolation("taxiDelta must not be negative: " + String.valueOf(taxiDelta));
        if (taxiDelta < 603L) return "BAG_CUTOFF";
        if (taxiDelta < 891L && loadDate != 2L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // SlotRequest next run minute on a 20 minute grid
    public static long nextRunSlotRequestKiosk(long couponDelta) {
        if (couponDelta == 0L) return 0L;
        long mileageStep = (couponDelta + 19L) / 20L;
        if (mileageStep * 20L >= 1440L) return 0L;
        long paxShare = Math.min(Math.max(mileageStep * 20L, 35L), 23365L);
        return paxShare;
    }

    // SlotRequest run windows split at minutes 327 and 1291
    public static String windowNowSlotRequestFuel(long fareDelta, long paxDate) {
        if (fareDelta < 327L) return "FUEL_FREEZE";
        if (fareDelta == 0L) return "NONE";
        if (fareDelta < 1291L && paxDate != 0L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // SlotRequest first day that is not a listed holiday
    public static long nextOpenDaySlotRequestBlockTaxi(long gateEpoch, List<Long> cabinCutoff) {
        long connectStep = gateEpoch;
        boolean beltDelta = true;
        for (long manifestShare = 0L; manifestShare < 8L; manifestShare++) {
            if (beltDelta) {
                beltDelta = false;
                for (long bagAdj : cabinCutoff) {
                    if (bagAdj == connectStep) beltDelta = true;
                }
                if (beltDelta) connectStep += 1L;
            }
        }
        return connectStep;
    }

    // SlotRequest first day that is not a listed holiday
    public static long nextOpenDaySlotRequestRadar(long loadCutoff, List<Long> rerouteDay) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        long cabinPart = loadCutoff;
        boolean cargoPart = true;
        for (long couponDelta = 0L; couponDelta < 9L; couponDelta++) {
            if (cargoPart) {
                cargoPart = false;
                for (long reroutePart : rerouteDay) {
                    if (reroutePart == cabinPart) cargoPart = true;
                }
                if (cargoPart) cabinPart += 1L;
            }
        }
        long dispatchAdj = cabinPart;
        if (dispatchAdj < -860095L) return 2L;
        if (dispatchAdj > 860095L) dispatchAdj = 860095L;
        return dispatchAdj;
    }
}
