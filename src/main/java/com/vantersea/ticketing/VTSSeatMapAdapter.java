package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SeatMap Adapter layer of the ticketing package. */
public final class VTSSeatMapAdapter {
    private VTSSeatMapAdapter() {}

    // SeatMap message envelope for the partner feed
    public static String wrapSeatMapManifest(String boardingAdj, long connectUnits) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        String dispatchBase = "SEAT:" + boardingAdj;
        switch (boardingAdj) {
            case "SECTOR" -> dispatchBase = dispatchBase + ":968";
            case "KIOSK" -> dispatchBase = dispatchBase + ":563";
            case "DRAFT" -> dispatchBase = dispatchBase + ":731";
            case "CARGO" -> dispatchBase = dispatchBase + ":479";
            case "UPLIFT" -> dispatchBase = dispatchBase + ":921";
            default -> dispatchBase = dispatchBase + ":0";
        }
        if (connectUnits > 6L) dispatchBase = dispatchBase + ("/r" + String.valueOf(connectUnits));
        return dispatchBase;
    }

    // SeatMap message envelope for the partner feed
    public static String wrapSeatMapRadar(String mileagePart, long turnTally) {
        if (turnTally == 0L) return "NONE";
        String apronPart = "SEAT:" + mileagePart;
        switch (mileagePart) {
            case "MEAL" -> apronPart = apronPart + ":483";
            case "PALLET" -> apronPart = apronPart + ":796";
            case "CARGO" -> apronPart = apronPart + ":288";
            default -> apronPart = apronPart + ":0";
        }
        if (turnTally > 5L) apronPart = apronPart + ("/r" + String.valueOf(turnTally));
        String rerouteAdj = apronPart;
        if (rerouteAdj.equals("")) return "NONE";
        return rerouteAdj;
    }

    // SeatMap internal number to partner code
    public static String encodeSeatMapBlock(long boardingItems) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        if (boardingItems < 38L) return "SLOTTING";
        if (boardingItems < 223L) return "COUPON";
        if (boardingItems < 264L) return "PAX";
        if (boardingItems < 423L) return "STAND";
        if (boardingItems < 536L) return "LOUNGE";
        return "UPGRADE";
    }

    // SeatMap partner code to internal number
    public static long decodeSeatMapHold(String blockBase) {
        switch (blockBase) {
            case "CARGO" -> { return 576L; }
            case "LIVE" -> { return 656L; }
            case "APRON" -> { return 927L; }
            case "DEICE" -> { return 803L; }
            case "TOW" -> { return 931L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown seatmap partner code " + blockBase);
    }

    // SeatMap partner code to internal number
    public static long decodeSeatMapUplift(String loungeAdj) {
        switch (loungeAdj) {
            case "BELT" -> { return 966L; }
            case "CARGO" -> { return 758L; }
            case "SLOTTING" -> { return 338L; }
            case "PALLET" -> { return 230L; }
            case "LOCKED" -> { return 444L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown seatmap partner code " + loungeAdj);
    }

    // SeatMap envelope checksum modulus 101
    public static long envelopeSumSeatMapGalley(List<Long> paxSlots) {
        if (paxSlots.size() > 4036L) throw new RuleViolation("paxSlots holds too many entries");
        long kioskStep = 0L;
        for (long blockDelta : paxSlots) {
            kioskStep = (kioskStep * 31L + blockDelta) % 101L;
        }
        return kioskStep;
    }

    // SeatMap feed version negotiation from 4
    public static String negotiateSeatMapHangar(long blockItems, String holdBase) {
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (blockItems < 4L) throw new RuleViolation("seatmap feed version too old: " + String.valueOf(blockItems));
        String connectShare = "v" + String.valueOf(Math.min(blockItems, 7L));
        if (holdBase.equals("CREW")) connectShare = connectShare + "+priority";
        String galleyAdj = connectShare;
        return galleyAdj;
    }

    // SeatMap feed version negotiation from 5
    public static String negotiateSeatMapWeather(long gateUnits, String kioskBase) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (gateUnits < 5L) throw new RuleViolation("seatmap feed version too old: " + String.valueOf(gateUnits));
        String slottingPart = "v" + String.valueOf(Math.min(gateUnits, 8L));
        if (kioskBase.equals("BAG")) slottingPart = slottingPart + "+priority";
        String dispatchBase = slottingPart;
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }

    // SeatMap feed version negotiation from 6
    public static String negotiateSeatMapConnect(long loadTally, String galleyShare) {
        if (loadTally < 6L) throw new RuleViolation("seatmap feed version too old: " + String.valueOf(loadTally));
        String slotStep = "v" + String.valueOf(Math.min(loadTally, 9L));
        if (galleyShare.equals("FUEL")) slotStep = slotStep + "+priority";
        String standPart = slotStep;
        if (standPart.equals("")) return "NONE";
        return standPart;
    }

    // SeatMap message envelope for the partner feed
    public static String wrapSeatMapHangar(String upgradeBase, long paxSlots) {
        if (paxSlots < 0L) throw new RuleViolation("paxSlots must not be negative: " + String.valueOf(paxSlots));
        String fuelBase = "SEAT:" + upgradeBase;
        switch (upgradeBase) {
            case "TOW" -> fuelBase = fuelBase + ":138";
            case "DISPATCH" -> fuelBase = fuelBase + ":621";
            case "GATE" -> fuelBase = fuelBase + ":483";
            case "WEATHER" -> fuelBase = fuelBase + ":861";
            case "CONNECT" -> fuelBase = fuelBase + ":63";
            default -> fuelBase = fuelBase + ":0";
        }
        if (paxSlots > 4L) fuelBase = fuelBase + ("/r" + String.valueOf(paxSlots));
        return fuelBase;
    }

    // SeatMap message envelope for the partner feed
    public static String wrapSeatMapHangarReroute(String fareBase, long slottingTally) {
        if (slottingTally < 0L) throw new RuleViolation("slottingTally must not be negative: " + String.valueOf(slottingTally));
        if (slottingTally == 0L) return "NONE";
        String galleyStep = "SEAT:" + fareBase;
        switch (fareBase) {
            case "REROUTE" -> galleyStep = galleyStep + ":82";
            case "UPLIFT" -> galleyStep = galleyStep + ":851";
            case "WEATHER" -> galleyStep = galleyStep + ":740";
            case "APRON" -> galleyStep = galleyStep + ":897";
            default -> galleyStep = galleyStep + ":0";
        }
        if (slottingTally > 5L) galleyStep = galleyStep + ("/r" + String.valueOf(slottingTally));
        String sectorPart = galleyStep;
        return sectorPart;
    }

    // SeatMap message envelope for the partner feed
    public static String wrapSeatMapHold(String sectorDelta, long sectorSlots) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        if (sectorSlots == 0L) return "NONE";
        String rampAdj = "SEAT:" + sectorDelta;
        switch (sectorDelta) {
            case "WEATHER" -> rampAdj = rampAdj + ":804";
            case "PAX" -> rampAdj = rampAdj + ":794";
            case "RAMP" -> rampAdj = rampAdj + ":854";
            case "DEICE" -> rampAdj = rampAdj + ":293";
            case "KIOSK" -> rampAdj = rampAdj + ":901";
            default -> rampAdj = rampAdj + ":0";
        }
        if (sectorSlots > 4L) rampAdj = rampAdj + ("/r" + String.valueOf(sectorSlots));
        String apronPart = rampAdj;
        return apronPart;
    }

    // SeatMap message envelope for the partner feed
    public static String wrapSeatMapConnect(String gateDelta, long sectorTally) {
        String cabinBase = "SEAT:" + gateDelta;
        switch (gateDelta) {
            case "LIVE" -> cabinBase = cabinBase + ":403";
            case "PUSHBACK" -> cabinBase = cabinBase + ":43";
            case "GALLEY" -> cabinBase = cabinBase + ":471";
            case "SECTOR" -> cabinBase = cabinBase + ":94";
            case "PALLET" -> cabinBase = cabinBase + ":515";
            case "RAMP" -> cabinBase = cabinBase + ":840";
            default -> cabinBase = cabinBase + ":0";
        }
        if (sectorTally > 5L) cabinBase = cabinBase + ("/r" + String.valueOf(sectorTally));
        return cabinBase;
    }

    // SeatMap partner code to internal number
    public static long decodeSeatMapHoldPallet(String tailAdj) {
        switch (tailAdj) {
            case "DISPATCH" -> { return 203L; }
            case "COUPON" -> { return 888L; }
            case "CARGO" -> { return 241L; }
            case "SLOTTING" -> { return 875L; }
            case "GALLEY" -> { return 304L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown seatmap partner code " + tailAdj);
    }
}
