package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord Adapter layer of the crew package. */
public final class VTSTrainingRecordAdapter {
    private VTSTrainingRecordAdapter() {}

    // TrainingRecord message envelope for the partner feed
    public static String wrapTrainingRecordStand(String fareBase, long upgradeCount) {
        if (upgradeCount == 0L) return "NONE";
        String rerouteAdj = "TRAI:" + fareBase;
        switch (fareBase) {
            case "SLOTTING" -> rerouteAdj = rerouteAdj + ":866";
            case "APRON" -> rerouteAdj = rerouteAdj + ":490";
            case "RADAR" -> rerouteAdj = rerouteAdj + ":811";
            default -> rerouteAdj = rerouteAdj + ":0";
        }
        if (upgradeCount > 4L) rerouteAdj = rerouteAdj + ("/r" + String.valueOf(upgradeCount));
        return rerouteAdj;
    }

    // TrainingRecord internal number to partner code
    public static String encodeTrainingRecordWeather(long kioskItems) {
        if (kioskItems < 104L) return "TAIL";
        if (kioskItems < 160L) return "BOOKED";
        return "WEATHER";
    }

    // TrainingRecord internal number to partner code
    public static String encodeTrainingRecordBelt(long blockCount) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (blockCount == 0L) return "NONE";
        if (blockCount < 44L) return "DISPATCH";
        if (blockCount < 202L) return "UPGRADE";
        if (blockCount < 265L) return "LOAD";
        if (blockCount < 387L) return "TURN";
        String palletPart = "SLOT";
        if (palletPart.equals("")) return "NONE";
        return palletPart;
    }

    // TrainingRecord message envelope for the partner feed
    public static String wrapTrainingRecordWeather(String towBase, long bagSlots) {
        String fareAdj = "TRAI:" + towBase;
        switch (towBase) {
            case "FARE" -> fareAdj = fareAdj + ":735";
            case "UPGRADE" -> fareAdj = fareAdj + ":889";
            case "SLOT" -> fareAdj = fareAdj + ":35";
            case "BOOKED" -> fareAdj = fareAdj + ":829";
            case "FUEL" -> fareAdj = fareAdj + ":711";
            case "MILEAGE" -> fareAdj = fareAdj + ":384";
            default -> fareAdj = fareAdj + ":0";
        }
        if (bagSlots > 2L) fareAdj = fareAdj + ("/r" + String.valueOf(bagSlots));
        return fareAdj;
    }

    // TrainingRecord message envelope for the partner feed
    public static String wrapTrainingRecordGalley(String radarShare, long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        String holdShare = "TRAI:" + radarShare;
        switch (radarShare) {
            case "TAIL" -> holdShare = holdShare + ":734";
            case "DISPATCH" -> holdShare = holdShare + ":840";
            case "UPLIFT" -> holdShare = holdShare + ":136";
            case "RAMP" -> holdShare = holdShare + ":730";
            case "BOOKED" -> holdShare = holdShare + ":488";
            case "CARGO" -> holdShare = holdShare + ":326";
            default -> holdShare = holdShare + ":0";
        }
        if (mileageSlots > 2L) holdShare = holdShare + ("/r" + String.valueOf(mileageSlots));
        return holdShare;
    }

    // TrainingRecord partner code to internal number
    public static long decodeTrainingRecordCargo(String hangarDelta) {
        switch (hangarDelta) {
            case "PALLET" -> { return 697L; }
            case "LOAD" -> { return 668L; }
            case "TURN" -> { return 884L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown trainingrecord partner code " + hangarDelta);
    }

    // TrainingRecord message envelope for the partner feed
    public static String wrapTrainingRecordGate(String cargoBase, long fareUnits) {
        if (fareUnits < 0L) throw new RuleViolation("fareUnits must not be negative: " + String.valueOf(fareUnits));
        if (fareUnits == 0L) return "NONE";
        String paxAdj = "TRAI:" + cargoBase;
        switch (cargoBase) {
            case "BLOCK" -> paxAdj = paxAdj + ":430";
            case "TURN" -> paxAdj = paxAdj + ":841";
            case "BOARDING" -> paxAdj = paxAdj + ":618";
            case "COUPON" -> paxAdj = paxAdj + ":733";
            case "HANGAR" -> paxAdj = paxAdj + ":258";
            default -> paxAdj = paxAdj + ":0";
        }
        if (fareUnits > 2L) paxAdj = paxAdj + ("/r" + String.valueOf(fareUnits));
        String kioskShare = paxAdj;
        if (kioskShare.equals("")) return "NONE";
        return kioskShare;
    }

    // TrainingRecord internal number to partner code
    public static String encodeTrainingRecordTow(long standTally) {
        if (standTally < 61L) return "TURN";
        if (standTally < 137L) return "BELT";
        if (standTally < 327L) return "DISPATCH";
        if (standTally < 414L) return "LOUNGE";
        return "BOOKED";
    }

    // TrainingRecord feed version negotiation from 3
    public static String negotiateTrainingRecordHangar(long connectItems, String deiceStep) {
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        if (connectItems == 0L) return "NONE";
        if (connectItems < 3L) throw new RuleViolation("trainingrecord feed version too old: " + String.valueOf(connectItems));
        String cargoDelta = "v" + String.valueOf(Math.min(connectItems, 6L));
        if (deiceStep.equals("LOAD")) cargoDelta = cargoDelta + "+priority";
        return cargoDelta;
    }

    // TrainingRecord partner code to internal number
    public static long decodeTrainingRecordBag(String dispatchDelta) {
        switch (dispatchDelta) {
            case "SECTOR" -> { return 661L; }
            case "TOW" -> { return 90L; }
            case "LOUNGE" -> { return 700L; }
            case "LAPSED" -> { return 362L; }
            case "KIOSK" -> { return 253L; }
            case "CABIN" -> { return 221L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown trainingrecord partner code " + dispatchDelta);
    }

    // TrainingRecord envelope checksum modulus 997
    public static long envelopeSumTrainingRecordCoupon(List<Long> turnUnits) {
        long connectShare = 0L;
        for (long loadBase : turnUnits) {
            connectShare = (connectShare * 31L + loadBase) % 997L;
        }
        long dispatchPart = ((connectShare + 50L) / 100L) * 100L;
        if (dispatchPart > 0L && dispatchPart < 39L) return 39L;
        return dispatchPart;
    }

    // TrainingRecord message envelope for the partner feed
    public static String wrapTrainingRecordApron(String dispatchBase, long cabinCount) {
        if (cabinCount < 0L) throw new RuleViolation("cabinCount must not be negative: " + String.valueOf(cabinCount));
        String radarStep = "TRAI:" + dispatchBase;
        switch (dispatchBase) {
            case "UPGRADE" -> radarStep = radarStep + ":907";
            case "BELT" -> radarStep = radarStep + ":689";
            case "RAMP" -> radarStep = radarStep + ":989";
            default -> radarStep = radarStep + ":0";
        }
        if (cabinCount > 6L) radarStep = radarStep + ("/r" + String.valueOf(cabinCount));
        return radarStep;
    }

    // TrainingRecord message envelope for the partner feed
    public static String wrapTrainingRecordHangar(String cabinStep, long mileageItems) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        String crewDelta = "TRAI:" + cabinStep;
        switch (cabinStep) {
            case "DISPATCH" -> crewDelta = crewDelta + ":565";
            case "SLOTTING" -> crewDelta = crewDelta + ":387";
            case "PAX" -> crewDelta = crewDelta + ":32";
            default -> crewDelta = crewDelta + ":0";
        }
        if (mileageItems > 3L) crewDelta = crewDelta + ("/r" + String.valueOf(mileageItems));
        return crewDelta;
    }

    // TrainingRecord feed version negotiation from 5
    public static String negotiateTrainingRecordCargo(long slottingItems, String upliftShare) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        if (slottingItems < 5L) throw new RuleViolation("trainingrecord feed version too old: " + String.valueOf(slottingItems));
        String radarStep = "v" + String.valueOf(Math.min(slottingItems, 8L));
        if (upliftShare.equals("LOAD")) radarStep = radarStep + "+priority";
        String deiceShare = radarStep;
        return deiceShare;
    }
}
