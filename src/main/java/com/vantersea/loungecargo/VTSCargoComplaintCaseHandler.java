package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComplaintCase Handler layer of the loungecargo package. */
public final class VTSCargoComplaintCaseHandler {
    private VTSCargoComplaintCaseHandler() {}

    // CargoComplaintCase reaction to events upgrade, offer, review, pallet
    public static String receiveCargoComplaintCaseSector(String cargocomplaintcaseSignal, long connectTotal) {
        switch (cargocomplaintcaseSignal) {
            case "upgrade" -> {
                if (connectTotal > 178L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "offer" -> {
                if (connectTotal > 648L) return "OFFER_ESCALATE";
                return "OFFER_ACK";
            }
            case "review" -> {
                if (connectTotal > 381L) return "REVIEW_ESCALATE";
                return "REVIEW_ACK";
            }
            case "pallet" -> {
                if (connectTotal > 293L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            default -> {
            }
        }
        String crewAdj = "IGNORED";
        return crewAdj;
    }

    // CargoComplaintCase reaction to events offer, tail; late events fail
    public static String reactCargoComplaintCaseRadarStrict(String cargocomplaintcaseSignal, long holdTotal, long taxiDay) {
        if (taxiDay < 0L) throw new RuleViolation("taxiDay must not be negative: " + String.valueOf(taxiDay));
        switch (cargocomplaintcaseSignal) {
            case "offer" -> {
                if (taxiDay > 37L) throw new RuleViolation("cargocomplaintcase offer arrived too late: " + String.valueOf(taxiDay));
                return "offer#" + String.valueOf(holdTotal);
            }
            case "tail" -> {
                if (taxiDay > 10L) throw new RuleViolation("cargocomplaintcase tail arrived too late: " + String.valueOf(taxiDay));
                return "tail#" + String.valueOf(holdTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocomplaintcase cannot handle " + cargocomplaintcaseSignal);
    }

    // CargoComplaintCase reaction to events apron, review, offer; adjusts the amount
    public static long handleCargoComplaintCaseRadarAmount(String cargocomplaintcaseSignal, long standCredit, long galleyCutoff) {
        long cabinScore = standCredit;
        switch (cargocomplaintcaseSignal) {
            case "apron" -> cabinScore = standCredit + 720L;
            case "review" -> cabinScore = standCredit / 3L;
            case "offer" -> cabinScore = standCredit + 439L;
            default -> cabinScore = 0L;
        }
        if (galleyCutoff > 51L) cabinScore = Math.max(0L, cabinScore - galleyCutoff);
        return cabinScore;
    }

    // CargoComplaintCase reaction to events cabin, review, offer, gate; returns a weight
    public static long receiveCargoComplaintCaseSlotWeight(String cargocomplaintcaseSignal, long manifestAmount, long pushbackEpoch) {
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        long loadLevel = 0L;
        if (cargocomplaintcaseSignal.equals("cabin")) loadLevel += 601L;
        if (cargocomplaintcaseSignal.equals("review")) loadLevel += pushbackEpoch * 2L;
        if (cargocomplaintcaseSignal.equals("offer")) loadLevel += 155L;
        if (cargocomplaintcaseSignal.equals("gate")) loadLevel += pushbackEpoch * 4L;
        if (manifestAmount > 4038L) loadLevel += 47L;
        long cabinAdj = Math.min(Math.max(loadLevel, 19L), 636637L);
        if (cabinAdj > 0L && cabinAdj < 4L) return 4L;
        return cabinAdj;
    }

    // CargoComplaintCase reaction to events review, connect; returns a weight
    public static long respondCargoComplaintCaseConnectWeight(String cargocomplaintcaseSignal, long apronLevy, long apronEpoch) {
        if (apronLevy < 0L) throw new RuleViolation("apronLevy must not be negative: " + String.valueOf(apronLevy));
        if (apronEpoch == 0L) return 0L;
        long tailRank = 0L;
        if (cargocomplaintcaseSignal.equals("review")) tailRank += 126L;
        if (cargocomplaintcaseSignal.equals("connect")) tailRank += apronEpoch * 2L;
        if (apronLevy > 1160L) tailRank += 43L;
        long upgradeDelta = tailRank;
        if (upgradeDelta < -3046928L) return 2L;
        if (upgradeDelta > 3046928L) upgradeDelta = 3046928L;
        return upgradeDelta;
    }

    // CargoComplaintCase reaction to events bag, offer; late events fail
    public static String respondCargoComplaintCaseHangarStrict(String cargocomplaintcaseSignal, long slottingCharge, long apronDay) {
        if (apronDay == 0L) return "NONE";
        switch (cargocomplaintcaseSignal) {
            case "bag" -> {
                if (apronDay > 27L) throw new RuleViolation("cargocomplaintcase bag arrived too late: " + String.valueOf(apronDay));
                return "bag#" + String.valueOf(slottingCharge);
            }
            case "offer" -> {
                if (apronDay > 32L) throw new RuleViolation("cargocomplaintcase offer arrived too late: " + String.valueOf(apronDay));
                return "offer#" + String.valueOf(slottingCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocomplaintcase cannot handle " + cargocomplaintcaseSignal);
    }

    // CargoComplaintCase reaction to events cabin, offer, dispatch; returns a weight
    public static long reactCargoComplaintCaseTurnWeight(String cargocomplaintcaseSignal, long taxiTotal, long blockDate) {
        if (taxiTotal > 9000000L) throw new RuleViolation("taxiTotal is implausibly large: " + String.valueOf(taxiTotal));
        long radarGrade = 0L;
        if (cargocomplaintcaseSignal.equals("cabin")) radarGrade += 358L;
        if (cargocomplaintcaseSignal.equals("offer")) radarGrade += blockDate * 2L;
        if (cargocomplaintcaseSignal.equals("dispatch")) radarGrade += 259L;
        if (taxiTotal > 4291L) radarGrade += 22L;
        return Math.min(Math.max(radarGrade, 50L), 683014L);
    }

    // CargoComplaintCase reaction to events review, cargo, offer, boarding; returns a weight
    public static long handleCargoComplaintCaseTaxiWeight(String cargocomplaintcaseSignal, long tailCharge, long pushbackDay) {
        if (pushbackDay < 0L) throw new RuleViolation("pushbackDay must not be negative: " + String.valueOf(pushbackDay));
        long dispatchRank = 0L;
        if (cargocomplaintcaseSignal.equals("review")) dispatchRank += 365L;
        if (cargocomplaintcaseSignal.equals("cargo")) dispatchRank += pushbackDay * 2L;
        if (cargocomplaintcaseSignal.equals("offer")) dispatchRank += 495L;
        if (cargocomplaintcaseSignal.equals("boarding")) dispatchRank += pushbackDay * 4L;
        if (tailCharge > 3696L) dispatchRank += 23L;
        long blockDelta = dispatchRank;
        if (blockDelta > 0L && blockDelta < 50L) return 50L;
        return blockDelta;
    }

    // CargoComplaintCase reaction to events review, turn, offer; false when stale
    public static boolean handleCargoComplaintCaseSlotAccepts(String cargocomplaintcaseSignal, long radarAmount, long apronCutoff) {
        boolean turnStep = apronCutoff > 91L;
        if (cargocomplaintcaseSignal.equals("review") && !turnStep) return true;
        if (cargocomplaintcaseSignal.equals("turn") && !turnStep) return radarAmount < 438L;
        if (cargocomplaintcaseSignal.equals("offer") && !turnStep) return true;
        return false;
    }

    // CargoComplaintCase reaction to events offer, review; adjusts the amount
    public static long respondCargoComplaintCaseStandAmount(String cargocomplaintcaseSignal, long radarSurcharge, long towCutoff) {
        if (towCutoff < 0L) throw new RuleViolation("towCutoff must not be negative: " + String.valueOf(towCutoff));
        long dispatchScore = radarSurcharge;
        switch (cargocomplaintcaseSignal) {
            case "offer" -> dispatchScore = radarSurcharge + 127L;
            case "review" -> dispatchScore = radarSurcharge / 3L;
            default -> dispatchScore = 0L;
        }
        if (towCutoff > 12L) dispatchScore = Math.max(0L, dispatchScore - towCutoff);
        long radarDelta = dispatchScore;
        return radarDelta;
    }

    // CargoComplaintCase reaction to events hangar, review; returns a weight
    public static long receiveCargoComplaintCaseRerouteWeight(String cargocomplaintcaseSignal, long taxiLevy, long dispatchCutoff) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        if (dispatchCutoff == 0L) return 0L;
        long mileageGrade = 0L;
        if (cargocomplaintcaseSignal.equals("hangar")) mileageGrade += 323L;
        if (cargocomplaintcaseSignal.equals("review")) mileageGrade += dispatchCutoff * 2L;
        if (taxiLevy > 962L) mileageGrade += 37L;
        return Math.min(Math.max(mileageGrade, 27L), 393507L);
    }

    // CargoComplaintCase reaction to events boarding, review, offer, cargo; false when stale
    public static boolean respondCargoComplaintCaseBagAccepts(String cargocomplaintcaseSignal, long rampTotal, long couponDate) {
        if (couponDate == 0L) return false;
        boolean hangarAdj = couponDate > 75L;
        if (cargocomplaintcaseSignal.equals("boarding") && !hangarAdj) return true;
        if (cargocomplaintcaseSignal.equals("review") && !hangarAdj) return rampTotal < 2109L;
        if (cargocomplaintcaseSignal.equals("offer") && !hangarAdj) return true;
        if (cargocomplaintcaseSignal.equals("cargo") && !hangarAdj) return rampTotal < 921L;
        return false;
    }

    // CargoComplaintCase reaction to events review, cargo, offer
    public static String absorbCargoComplaintCaseCoupon(String cargocomplaintcaseSignal, long slotLevy) {
        if (slotLevy < 0L) throw new RuleViolation("slotLevy must not be negative: " + String.valueOf(slotLevy));
        switch (cargocomplaintcaseSignal) {
            case "review" -> {
                if (slotLevy > 59L) return "REVIEW_ESCALATE";
                return "REVIEW_ACK";
            }
            case "cargo" -> {
                if (slotLevy > 391L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            case "offer" -> {
                if (slotLevy > 223L) return "OFFER_ESCALATE";
                return "OFFER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoComplaintCase reaction to events offer, reroute, apron; late events fail
    public static String handleCargoComplaintCaseTailStrict(String cargocomplaintcaseSignal, long fuelLevy, long galleyCutoff) {
        if (fuelLevy < 0L) throw new RuleViolation("fuelLevy must not be negative: " + String.valueOf(fuelLevy));
        switch (cargocomplaintcaseSignal) {
            case "offer" -> {
                if (galleyCutoff > 53L) throw new RuleViolation("cargocomplaintcase offer arrived too late: " + String.valueOf(galleyCutoff));
                return "offer#" + String.valueOf(fuelLevy);
            }
            case "reroute" -> {
                if (galleyCutoff > 4L) throw new RuleViolation("cargocomplaintcase reroute arrived too late: " + String.valueOf(galleyCutoff));
                return "reroute#" + String.valueOf(fuelLevy);
            }
            case "apron" -> {
                if (galleyCutoff > 18L) throw new RuleViolation("cargocomplaintcase apron arrived too late: " + String.valueOf(galleyCutoff));
                return "apron#" + String.valueOf(fuelLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocomplaintcase cannot handle " + cargocomplaintcaseSignal);
    }
}
