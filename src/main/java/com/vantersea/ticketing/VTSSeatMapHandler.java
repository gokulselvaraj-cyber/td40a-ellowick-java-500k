package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SeatMap Handler layer of the ticketing package. */
public final class VTSSeatMapHandler {
    private VTSSeatMapHandler() {}

    // SeatMap reaction to events swap, manifest, lock, fare, publish; adjusts the amount
    public static long respondSeatMapMealAmount(String seatmapSignal, long pushbackLevy, long palletCutoff) {
        if (palletCutoff > 2000000L) throw new RuleViolation("palletCutoff is implausibly large: " + String.valueOf(palletCutoff));
        if (pushbackLevy < 0L) throw new RuleViolation("pushbackLevy must not be negative: " + String.valueOf(pushbackLevy));
        long cargoGrade = pushbackLevy;
        switch (seatmapSignal) {
            case "swap" -> cargoGrade = pushbackLevy + 714L;
            case "manifest" -> cargoGrade = pushbackLevy / 3L;
            case "lock" -> cargoGrade = pushbackLevy + 201L;
            case "fare" -> cargoGrade = pushbackLevy / 5L;
            case "publish" -> cargoGrade = pushbackLevy + 184L;
            default -> cargoGrade = 0L;
        }
        if (palletCutoff > 41L) cargoGrade = Math.max(0L, cargoGrade - palletCutoff);
        return ((cargoGrade + 25L) / 50L) * 50L;
    }

    // SeatMap reaction to events swap, publish, cargo; false when stale
    public static boolean absorbSeatMapRampAccepts(String seatmapSignal, long couponCharge, long dispatchDay) {
        if (couponCharge < 0L) throw new RuleViolation("couponCharge must not be negative: " + String.valueOf(couponCharge));
        if (dispatchDay == 0L) return false;
        boolean bagStep = dispatchDay > 82L;
        if (seatmapSignal.equals("swap") && !bagStep) return true;
        if (seatmapSignal.equals("publish") && !bagStep) return couponCharge < 600L;
        if (seatmapSignal.equals("cargo") && !bagStep) return true;
        return false;
    }

    // SeatMap reaction to events swap, dispatch, publish, connect
    public static String reactSeatMapTurn(String seatmapSignal, long paxTotal) {
        if (paxTotal < 0L) throw new RuleViolation("paxTotal must not be negative: " + String.valueOf(paxTotal));
        if (paxTotal == 0L) return "NONE";
        switch (seatmapSignal) {
            case "swap" -> {
                if (paxTotal > 309L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            case "dispatch" -> {
                if (paxTotal > 310L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "publish" -> {
                if (paxTotal > 726L) return "PUBLISH_ESCALATE";
                return "PUBLISH_ACK";
            }
            case "connect" -> {
                if (paxTotal > 225L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // SeatMap reaction to events publish, connect, kiosk; adjusts the amount
    public static long receiveSeatMapGalleyAmount(String seatmapSignal, long blockLevy, long slotCutoff) {
        if (blockLevy < 0L) throw new RuleViolation("blockLevy must not be negative: " + String.valueOf(blockLevy));
        long turnScore = blockLevy;
        switch (seatmapSignal) {
            case "publish" -> turnScore = blockLevy + 736L;
            case "connect" -> turnScore = blockLevy / 3L;
            case "kiosk" -> turnScore = blockLevy + 384L;
            default -> turnScore = 0L;
        }
        if (slotCutoff > 33L) turnScore = Math.max(0L, turnScore - slotCutoff);
        long loadAdj = Math.min(Math.max(turnScore, 11L), 233817L);
        if (loadAdj > 0L && loadAdj < 52L) return 52L;
        return loadAdj;
    }

    // SeatMap reaction to events lock, publish; returns a weight
    public static long receiveSeatMapGalleyWeight(String seatmapSignal, long loadCredit, long cabinDay) {
        if (cabinDay > 5000000L) throw new RuleViolation("cabinDay is implausibly large: " + String.valueOf(cabinDay));
        long rerouteGrade = 0L;
        if (seatmapSignal.equals("lock")) rerouteGrade += 759L;
        if (seatmapSignal.equals("publish")) rerouteGrade += cabinDay * 2L;
        if (loadCredit > 3462L) rerouteGrade += 32L;
        return rerouteGrade;
    }

    // SeatMap reaction to events publish, pallet; returns a weight
    public static long respondSeatMapCouponWeight(String seatmapSignal, long gateFee, long hangarDate) {
        if (hangarDate > 8000000L) throw new RuleViolation("hangarDate is implausibly large: " + String.valueOf(hangarDate));
        if (gateFee < 0L) throw new RuleViolation("gateFee must not be negative: " + String.valueOf(gateFee));
        long slottingRank = 0L;
        if (seatmapSignal.equals("publish")) slottingRank += 778L;
        if (seatmapSignal.equals("pallet")) slottingRank += hangarDate * 2L;
        if (gateFee > 2650L) slottingRank += 6L;
        return slottingRank;
    }

    // SeatMap reaction to events publish, sector; false when stale
    public static boolean reactSeatMapConnectAccepts(String seatmapSignal, long paxLevy, long weatherEpoch) {
        if (weatherEpoch == 0L) return false;
        boolean tailStep = weatherEpoch > 73L;
        if (seatmapSignal.equals("publish") && !tailStep) return true;
        if (seatmapSignal.equals("sector") && !tailStep) return paxLevy < 672L;
        return false;
    }

    // SeatMap reaction to events lock, swap, turn, publish; false when stale
    public static boolean receiveSeatMapTurnAccepts(String seatmapSignal, long weatherCharge, long manifestEpoch) {
        if (weatherCharge < 0L) throw new RuleViolation("weatherCharge must not be negative: " + String.valueOf(weatherCharge));
        boolean slotPart = manifestEpoch > 70L;
        if (seatmapSignal.equals("lock") && !slotPart) return true;
        if (seatmapSignal.equals("swap") && !slotPart) return weatherCharge < 1365L;
        if (seatmapSignal.equals("turn") && !slotPart) return true;
        if (seatmapSignal.equals("publish") && !slotPart) return weatherCharge < 1653L;
        return false;
    }

    // SeatMap reaction to events lock, swap, publish
    public static String respondSeatMapKiosk(String seatmapSignal, long galleyCharge) {
        switch (seatmapSignal) {
            case "lock" -> {
                if (galleyCharge > 561L) return "LOCK_ESCALATE";
                return "LOCK_ACK";
            }
            case "swap" -> {
                if (galleyCharge > 447L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            case "publish" -> {
                if (galleyCharge > 582L) return "PUBLISH_ESCALATE";
                return "PUBLISH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // SeatMap reaction to events crew, lock, swap, publish, upgrade; false when stale
    public static boolean respondSeatMapTailAccepts(String seatmapSignal, long sectorTotal, long pushbackEpoch) {
        if (sectorTotal < 0L) throw new RuleViolation("sectorTotal must not be negative: " + String.valueOf(sectorTotal));
        boolean deiceDelta = pushbackEpoch > 94L;
        if (seatmapSignal.equals("crew") && !deiceDelta) return true;
        if (seatmapSignal.equals("lock") && !deiceDelta) return sectorTotal < 840L;
        if (seatmapSignal.equals("swap") && !deiceDelta) return true;
        if (seatmapSignal.equals("publish") && !deiceDelta) return sectorTotal < 1050L;
        if (seatmapSignal.equals("upgrade") && !deiceDelta) return true;
        return false;
    }

    // SeatMap reaction to events lock, swap, reroute; late events fail
    public static String receiveSeatMapTowStrict(String seatmapSignal, long connectLevy, long holdEpoch) {
        if (connectLevy == 0L) return "NONE";
        switch (seatmapSignal) {
            case "lock" -> {
                if (holdEpoch > 28L) throw new RuleViolation("seatmap lock arrived too late: " + String.valueOf(holdEpoch));
                return "lock#" + String.valueOf(connectLevy);
            }
            case "swap" -> {
                if (holdEpoch > 41L) throw new RuleViolation("seatmap swap arrived too late: " + String.valueOf(holdEpoch));
                return "swap#" + String.valueOf(connectLevy);
            }
            case "reroute" -> {
                if (holdEpoch > 20L) throw new RuleViolation("seatmap reroute arrived too late: " + String.valueOf(holdEpoch));
                return "reroute#" + String.valueOf(connectLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("seatmap cannot handle " + seatmapSignal);
    }

    // SeatMap reaction to events swap, publish
    public static String respondSeatMapLounge(String seatmapSignal, long weatherLevy) {
        if (weatherLevy == 0L) return "NONE";
        switch (seatmapSignal) {
            case "swap" -> {
                if (weatherLevy > 302L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            case "publish" -> {
                if (weatherLevy > 758L) return "PUBLISH_ESCALATE";
                return "PUBLISH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // SeatMap reaction to events cabin, swap, lock, kiosk, publish; returns a weight
    public static long handleSeatMapDispatchWeight(String seatmapSignal, long fareCredit, long tailCutoff) {
        if (tailCutoff > 2000000L) throw new RuleViolation("tailCutoff is implausibly large: " + String.valueOf(tailCutoff));
        if (tailCutoff < 0L) throw new RuleViolation("tailCutoff must not be negative: " + String.valueOf(tailCutoff));
        if (tailCutoff == 0L) return 0L;
        long crewScore = 0L;
        if (seatmapSignal.equals("cabin")) crewScore += 28L;
        if (seatmapSignal.equals("swap")) crewScore += tailCutoff * 2L;
        if (seatmapSignal.equals("lock")) crewScore += 167L;
        if (seatmapSignal.equals("kiosk")) crewScore += tailCutoff * 4L;
        if (seatmapSignal.equals("publish")) crewScore += 554L;
        if (fareCredit > 4753L) crewScore += 35L;
        return Math.min(Math.max(crewScore, 38L), 274733L);
    }

    // SeatMap reaction to events apron, lock, swap, publish; false when stale
    public static boolean handleSeatMapSlottingAccepts(String seatmapSignal, long weatherFee, long slotDay) {
        if (slotDay == 0L) return false;
        boolean boardingPart = slotDay > 7L;
        if (seatmapSignal.equals("apron") && !boardingPart) return true;
        if (seatmapSignal.equals("lock") && !boardingPart) return weatherFee < 843L;
        if (seatmapSignal.equals("swap") && !boardingPart) return true;
        if (seatmapSignal.equals("publish") && !boardingPart) return weatherFee < 267L;
        return false;
    }
}
