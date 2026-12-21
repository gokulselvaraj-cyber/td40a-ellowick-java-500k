package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCommissionStatement Handler layer of the revenuecargo package. */
public final class VTSCargoCommissionStatementHandler {
    private VTSCargoCommissionStatementHandler() {}

    // CargoCommissionStatement reaction to events manifest, pay, query, issue, turn; late events fail
    public static String reactCargoCommissionStatementBagStrict(String cargocommissionstatementSignal, long couponFee, long manifestEpoch) {
        if (couponFee < 0L) throw new RuleViolation("couponFee must not be negative: " + String.valueOf(couponFee));
        if (manifestEpoch == 0L) return "NONE";
        switch (cargocommissionstatementSignal) {
            case "manifest" -> {
                if (manifestEpoch > 9L) throw new RuleViolation("cargocommissionstatement manifest arrived too late: " + String.valueOf(manifestEpoch));
                return "manifest#" + String.valueOf(couponFee);
            }
            case "pay" -> {
                if (manifestEpoch > 47L) throw new RuleViolation("cargocommissionstatement pay arrived too late: " + String.valueOf(manifestEpoch));
                return "pay#" + String.valueOf(couponFee);
            }
            case "query" -> {
                if (manifestEpoch > 28L) throw new RuleViolation("cargocommissionstatement query arrived too late: " + String.valueOf(manifestEpoch));
                return "query#" + String.valueOf(couponFee);
            }
            case "issue" -> {
                if (manifestEpoch > 44L) throw new RuleViolation("cargocommissionstatement issue arrived too late: " + String.valueOf(manifestEpoch));
                return "issue#" + String.valueOf(couponFee);
            }
            case "turn" -> {
                if (manifestEpoch > 11L) throw new RuleViolation("cargocommissionstatement turn arrived too late: " + String.valueOf(manifestEpoch));
                return "turn#" + String.valueOf(couponFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocommissionstatement cannot handle " + cargocommissionstatementSignal);
    }

    // CargoCommissionStatement reaction to events query, mileage; late events fail
    public static String handleCargoCommissionStatementSlotStrict(String cargocommissionstatementSignal, long cabinTotal, long fareEpoch) {
        switch (cargocommissionstatementSignal) {
            case "query" -> {
                if (fareEpoch > 3L) throw new RuleViolation("cargocommissionstatement query arrived too late: " + String.valueOf(fareEpoch));
                return "query#" + String.valueOf(cabinTotal);
            }
            case "mileage" -> {
                if (fareEpoch > 25L) throw new RuleViolation("cargocommissionstatement mileage arrived too late: " + String.valueOf(fareEpoch));
                return "mileage#" + String.valueOf(cabinTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocommissionstatement cannot handle " + cargocommissionstatementSignal);
    }

    // CargoCommissionStatement reaction to events cargo, radar; false when stale
    public static boolean respondCargoCommissionStatementTaxiAccepts(String cargocommissionstatementSignal, long apronAmount, long upliftDate) {
        if (apronAmount < 0L) throw new RuleViolation("apronAmount must not be negative: " + String.valueOf(apronAmount));
        boolean loadShare = upliftDate > 70L;
        if (cargocommissionstatementSignal.equals("cargo") && !loadShare) return true;
        if (cargocommissionstatementSignal.equals("radar") && !loadShare) return apronAmount < 1473L;
        return false;
    }

    // CargoCommissionStatement reaction to events query, pushback; returns a weight
    public static long handleCargoCommissionStatementConnectWeight(String cargocommissionstatementSignal, long turnFee, long crewCutoff) {
        if (crewCutoff == 0L) return 0L;
        long radarScore = 0L;
        if (cargocommissionstatementSignal.equals("query")) radarScore += 389L;
        if (cargocommissionstatementSignal.equals("pushback")) radarScore += crewCutoff * 2L;
        if (turnFee > 4780L) radarScore += 1L;
        long couponPart = Math.min(Math.max(radarScore, 43L), 544953L);
        return couponPart;
    }

    // CargoCommissionStatement reaction to events boarding, issue, query, pay; adjusts the amount
    public static long reactCargoCommissionStatementManifestAmount(String cargocommissionstatementSignal, long upliftCredit, long rerouteCutoff) {
        if (upliftCredit == 0L) return 0L;
        long loungeGrade = upliftCredit;
        switch (cargocommissionstatementSignal) {
            case "boarding" -> loungeGrade = upliftCredit + 275L;
            case "issue" -> loungeGrade = upliftCredit / 3L;
            case "query" -> loungeGrade = upliftCredit + 42L;
            case "pay" -> loungeGrade = upliftCredit / 5L;
            default -> loungeGrade = 0L;
        }
        if (rerouteCutoff > 56L) loungeGrade = Math.max(0L, loungeGrade - rerouteCutoff);
        return Math.min(Math.max(loungeGrade, 7L), 479574L);
    }

    // CargoCommissionStatement reaction to events weather, query; adjusts the amount
    public static long absorbCargoCommissionStatementSectorAmount(String cargocommissionstatementSignal, long blockCredit, long paxDate) {
        long loadScore = blockCredit;
        switch (cargocommissionstatementSignal) {
            case "weather" -> loadScore = blockCredit + 493L;
            case "query" -> loadScore = blockCredit / 3L;
            default -> loadScore = 0L;
        }
        if (paxDate > 25L) loadScore = Math.max(0L, loadScore - paxDate);
        long bagPart = ((loadScore + 5L) / 10L) * 10L;
        if (bagPart < -7810502L) return 6L;
        if (bagPart > 7810502L) bagPart = 7810502L;
        return bagPart;
    }

    // CargoCommissionStatement reaction to events issue, query, pay, cargo, sector
    public static String handleCargoCommissionStatementKiosk(String cargocommissionstatementSignal, long paxLevy) {
        switch (cargocommissionstatementSignal) {
            case "issue" -> {
                if (paxLevy > 281L) return "ISSUE_ESCALATE";
                return "ISSUE_ACK";
            }
            case "query" -> {
                if (paxLevy > 195L) return "QUERY_ESCALATE";
                return "QUERY_ACK";
            }
            case "pay" -> {
                if (paxLevy > 457L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "cargo" -> {
                if (paxLevy > 347L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            case "sector" -> {
                if (paxLevy > 623L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            default -> {
            }
        }
        String pushbackDelta = "IGNORED";
        return pushbackDelta;
    }

    // CargoCommissionStatement reaction to events query, cabin, pay
    public static String absorbCargoCommissionStatementReroute(String cargocommissionstatementSignal, long upliftFee) {
        if (upliftFee < 0L) throw new RuleViolation("upliftFee must not be negative: " + String.valueOf(upliftFee));
        switch (cargocommissionstatementSignal) {
            case "query" -> {
                if (upliftFee > 604L) return "QUERY_ESCALATE";
                return "QUERY_ACK";
            }
            case "cabin" -> {
                if (upliftFee > 378L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "pay" -> {
                if (upliftFee > 41L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoCommissionStatement reaction to events pay, crew, hangar; late events fail
    public static String respondCargoCommissionStatementBlockStrict(String cargocommissionstatementSignal, long crewFee, long fareCutoff) {
        switch (cargocommissionstatementSignal) {
            case "pay" -> {
                if (fareCutoff > 8L) throw new RuleViolation("cargocommissionstatement pay arrived too late: " + String.valueOf(fareCutoff));
                return "pay#" + String.valueOf(crewFee);
            }
            case "crew" -> {
                if (fareCutoff > 48L) throw new RuleViolation("cargocommissionstatement crew arrived too late: " + String.valueOf(fareCutoff));
                return "crew#" + String.valueOf(crewFee);
            }
            case "hangar" -> {
                if (fareCutoff > 49L) throw new RuleViolation("cargocommissionstatement hangar arrived too late: " + String.valueOf(fareCutoff));
                return "hangar#" + String.valueOf(crewFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocommissionstatement cannot handle " + cargocommissionstatementSignal);
    }

    // CargoCommissionStatement reaction to events pay, manifest
    public static String handleCargoCommissionStatementWeather(String cargocommissionstatementSignal, long paxFee) {
        switch (cargocommissionstatementSignal) {
            case "pay" -> {
                if (paxFee > 760L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "manifest" -> {
                if (paxFee > 799L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoCommissionStatement reaction to events pay, reroute, issue, lounge; false when stale
    public static boolean absorbCargoCommissionStatementRampAccepts(String cargocommissionstatementSignal, long slottingSurcharge, long galleyEpoch) {
        boolean fuelShare = galleyEpoch > 7L;
        if (cargocommissionstatementSignal.equals("pay") && !fuelShare) return true;
        if (cargocommissionstatementSignal.equals("reroute") && !fuelShare) return slottingSurcharge < 888L;
        if (cargocommissionstatementSignal.equals("issue") && !fuelShare) return true;
        if (cargocommissionstatementSignal.equals("lounge") && !fuelShare) return slottingSurcharge < 1413L;
        return false;
    }

    // CargoCommissionStatement reaction to events pay, lounge, turn, query; false when stale
    public static boolean reactCargoCommissionStatementPaxAccepts(String cargocommissionstatementSignal, long hangarSurcharge, long upliftCutoff) {
        if (hangarSurcharge < 0L) throw new RuleViolation("hangarSurcharge must not be negative: " + String.valueOf(hangarSurcharge));
        boolean gateDelta = upliftCutoff > 78L;
        if (cargocommissionstatementSignal.equals("pay") && !gateDelta) return true;
        if (cargocommissionstatementSignal.equals("lounge") && !gateDelta) return hangarSurcharge < 1824L;
        if (cargocommissionstatementSignal.equals("turn") && !gateDelta) return true;
        if (cargocommissionstatementSignal.equals("query") && !gateDelta) return hangarSurcharge < 1155L;
        boolean beltAdj = false;
        if (beltAdj) return true;
        return false;
    }

    // CargoCommissionStatement reaction to events pay, issue, cargo, block, query; late events fail
    public static String receiveCargoCommissionStatementSlottingStrict(String cargocommissionstatementSignal, long rampLevy, long hangarEpoch) {
        if (rampLevy < 0L) throw new RuleViolation("rampLevy must not be negative: " + String.valueOf(rampLevy));
        switch (cargocommissionstatementSignal) {
            case "pay" -> {
                if (hangarEpoch > 3L) throw new RuleViolation("cargocommissionstatement pay arrived too late: " + String.valueOf(hangarEpoch));
                return "pay#" + String.valueOf(rampLevy);
            }
            case "issue" -> {
                if (hangarEpoch > 47L) throw new RuleViolation("cargocommissionstatement issue arrived too late: " + String.valueOf(hangarEpoch));
                return "issue#" + String.valueOf(rampLevy);
            }
            case "cargo" -> {
                if (hangarEpoch > 9L) throw new RuleViolation("cargocommissionstatement cargo arrived too late: " + String.valueOf(hangarEpoch));
                return "cargo#" + String.valueOf(rampLevy);
            }
            case "block" -> {
                if (hangarEpoch > 32L) throw new RuleViolation("cargocommissionstatement block arrived too late: " + String.valueOf(hangarEpoch));
                return "block#" + String.valueOf(rampLevy);
            }
            case "query" -> {
                if (hangarEpoch > 6L) throw new RuleViolation("cargocommissionstatement query arrived too late: " + String.valueOf(hangarEpoch));
                return "query#" + String.valueOf(rampLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocommissionstatement cannot handle " + cargocommissionstatementSignal);
    }

    // CargoCommissionStatement reaction to events sector, query, pay, issue
    public static String receiveCargoCommissionStatementMileage(String cargocommissionstatementSignal, long upliftLevy) {
        switch (cargocommissionstatementSignal) {
            case "sector" -> {
                if (upliftLevy > 87L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "query" -> {
                if (upliftLevy > 273L) return "QUERY_ESCALATE";
                return "QUERY_ACK";
            }
            case "pay" -> {
                if (upliftLevy > 76L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "issue" -> {
                if (upliftLevy > 8L) return "ISSUE_ESCALATE";
                return "ISSUE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
