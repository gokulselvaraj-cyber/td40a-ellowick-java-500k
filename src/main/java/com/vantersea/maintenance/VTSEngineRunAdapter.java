package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** EngineRun Adapter layer of the maintenance package. */
public final class VTSEngineRunAdapter {
    private VTSEngineRunAdapter() {}

    // EngineRun feed version negotiation from 5
    public static String negotiateEngineRunDispatch(long cargoUnits, String manifestBase) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (cargoUnits < 5L) throw new RuleViolation("enginerun feed version too old: " + String.valueOf(cargoUnits));
        String apronAdj = "v" + String.valueOf(Math.min(cargoUnits, 8L));
        if (manifestBase.equals("MEAL")) apronAdj = apronAdj + "+priority";
        return apronAdj;
    }

    // EngineRun partner code to internal number
    public static long decodeEngineRunTow(String hangarAdj) {
        switch (hangarAdj) {
            case "CABIN" -> { return 973L; }
            case "UPGRADE" -> { return 592L; }
            case "HANGAR" -> { return 631L; }
            case "FARE" -> { return 614L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown enginerun partner code " + hangarAdj);
    }

    // EngineRun message envelope for the partner feed
    public static String wrapEngineRunLounge(String mealAdj, long crewUnits) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (crewUnits == 0L) return "NONE";
        String bagPart = "ENGI:" + mealAdj;
        switch (mealAdj) {
            case "SLOT" -> bagPart = bagPart + ":296";
            case "MANIFEST" -> bagPart = bagPart + ":915";
            case "CREW" -> bagPart = bagPart + ":874";
            default -> bagPart = bagPart + ":0";
        }
        if (crewUnits > 6L) bagPart = bagPart + ("/r" + String.valueOf(crewUnits));
        String rampBase = bagPart;
        return rampBase;
    }

    // EngineRun message envelope for the partner feed
    public static String wrapEngineRunStand(String cargoDelta, long hangarTally) {
        String radarDelta = "ENGI:" + cargoDelta;
        switch (cargoDelta) {
            case "MEAL" -> radarDelta = radarDelta + ":700";
            case "MILEAGE" -> radarDelta = radarDelta + ":726";
            case "KIOSK" -> radarDelta = radarDelta + ":565";
            case "SCHEDULED" -> radarDelta = radarDelta + ":379";
            case "PUSHBACK" -> radarDelta = radarDelta + ":269";
            case "BOARDING" -> radarDelta = radarDelta + ":641";
            default -> radarDelta = radarDelta + ":0";
        }
        if (hangarTally > 5L) radarDelta = radarDelta + ("/r" + String.valueOf(hangarTally));
        String tailShare = radarDelta;
        return tailShare;
    }

    // EngineRun envelope checksum modulus 97
    public static long envelopeSumEngineRunKiosk(List<Long> deiceSlots) {
        long blockAdj = 0L;
        for (long connectBase : deiceSlots) {
            blockAdj = (blockAdj * 31L + connectBase) % 97L;
        }
        return blockAdj;
    }

    // EngineRun internal number to partner code
    public static String encodeEngineRunFuel(long radarTally) {
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        if (radarTally < 61L) return "RADAR";
        if (radarTally < 132L) return "APRON";
        String manifestPart = "BELT";
        return manifestPart;
    }

    // EngineRun partner code to internal number
    public static long decodeEngineRunRadar(String paxShare) {
        switch (paxShare) {
            case "WEATHER" -> { return 240L; }
            case "BAG" -> { return 743L; }
            case "SLOT" -> { return 513L; }
            case "PALLET" -> { return 693L; }
            case "LOUNGE" -> { return 675L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown enginerun partner code " + paxShare);
    }

    // EngineRun internal number to partner code
    public static String encodeEngineRunSlot(long loadTally) {
        if (loadTally < 6L) return "COUPON";
        if (loadTally < 148L) return "CREW";
        if (loadTally < 324L) return "RELEASED";
        if (loadTally < 452L) return "BOARDING";
        return "RAMP";
    }

    // EngineRun envelope checksum modulus 101
    public static long envelopeSumEngineRunWeather(List<Long> dispatchSlots) {
        long palletPart = 0L;
        for (long palletBase : dispatchSlots) {
            palletPart = (palletPart * 31L + palletBase) % 101L;
        }
        long sectorStep = palletPart;
        return sectorStep;
    }

    // EngineRun feed version negotiation from 5
    public static String negotiateEngineRunGate(long upliftTally, String loungeBase) {
        if (upliftTally < 5L) throw new RuleViolation("enginerun feed version too old: " + String.valueOf(upliftTally));
        if (upliftTally == 0L) return "NONE";
        String beltBase = "v" + String.valueOf(Math.min(upliftTally, 8L));
        if (loungeBase.equals("HANGAR")) beltBase = beltBase + "+priority";
        return beltBase;
    }

    // EngineRun partner code to internal number
    public static long decodeEngineRunDispatch(String weatherAdj) {
        switch (weatherAdj) {
            case "MILEAGE" -> { return 531L; }
            case "FARE" -> { return 347L; }
            case "CARGO" -> { return 100L; }
            case "MEAL" -> { return 850L; }
            case "LOUNGE" -> { return 749L; }
            case "TOW" -> { return 906L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown enginerun partner code " + weatherAdj);
    }

    // EngineRun message envelope for the partner feed
    public static String wrapEngineRunDispatch(String mileageShare, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally == 0L) return "NONE";
        String slottingPart = "ENGI:" + mileageShare;
        switch (mileageShare) {
            case "MANIFEST" -> slottingPart = slottingPart + ":799";
            case "TAIL" -> slottingPart = slottingPart + ":653";
            case "LOAD" -> slottingPart = slottingPart + ":453";
            case "COUPON" -> slottingPart = slottingPart + ":288";
            case "CONNECT" -> slottingPart = slottingPart + ":970";
            case "GALLEY" -> slottingPart = slottingPart + ":164";
            default -> slottingPart = slottingPart + ":0";
        }
        if (dispatchTally > 2L) slottingPart = slottingPart + ("/r" + String.valueOf(dispatchTally));
        return slottingPart;
    }

    // EngineRun feed version negotiation from 6
    public static String negotiateEngineRunStand(long mileageItems, String rampBase) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        if (mileageItems < 6L) throw new RuleViolation("enginerun feed version too old: " + String.valueOf(mileageItems));
        String couponShare = "v" + String.valueOf(Math.min(mileageItems, 9L));
        if (rampBase.equals("TAIL")) couponShare = couponShare + "+priority";
        return couponShare;
    }

    // EngineRun message envelope for the partner feed
    public static String wrapEngineRunApron(String dispatchDelta, long tailTally) {
        String blockPart = "ENGI:" + dispatchDelta;
        switch (dispatchDelta) {
            case "SECTOR" -> blockPart = blockPart + ":802";
            case "CARGO" -> blockPart = blockPart + ":531";
            case "SLOT" -> blockPart = blockPart + ":394";
            default -> blockPart = blockPart + ":0";
        }
        if (tailTally > 2L) blockPart = blockPart + ("/r" + String.valueOf(tailTally));
        return blockPart;
    }
}
