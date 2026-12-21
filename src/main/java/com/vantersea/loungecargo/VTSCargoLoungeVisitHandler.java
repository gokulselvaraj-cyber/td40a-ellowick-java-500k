package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLoungeVisit Handler layer of the loungecargo package. */
public final class VTSCargoLoungeVisitHandler {
    private VTSCargoLoungeVisitHandler() {}

    // CargoLoungeVisit reaction to events tow, admit, depart
    public static String handleCargoLoungeVisitFuel(String cargoloungevisitSignal, long kioskLevy) {
        switch (cargoloungevisitSignal) {
            case "tow" -> {
                if (kioskLevy > 218L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "admit" -> {
                if (kioskLevy > 76L) return "ADMIT_ESCALATE";
                return "ADMIT_ACK";
            }
            case "depart" -> {
                if (kioskLevy > 292L) return "DEPART_ESCALATE";
                return "DEPART_ACK";
            }
            default -> {
            }
        }
        String towBase = "IGNORED";
        return towBase;
    }

    // CargoLoungeVisit reaction to events slot, admit; late events fail
    public static String absorbCargoLoungeVisitBagStrict(String cargoloungevisitSignal, long holdLevy, long deiceDate) {
        if (holdLevy < 0L) throw new RuleViolation("holdLevy must not be negative: " + String.valueOf(holdLevy));
        switch (cargoloungevisitSignal) {
            case "slot" -> {
                if (deiceDate > 30L) throw new RuleViolation("cargoloungevisit slot arrived too late: " + String.valueOf(deiceDate));
                return "slot#" + String.valueOf(holdLevy);
            }
            case "admit" -> {
                if (deiceDate > 38L) throw new RuleViolation("cargoloungevisit admit arrived too late: " + String.valueOf(deiceDate));
                return "admit#" + String.valueOf(holdLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoloungevisit cannot handle " + cargoloungevisitSignal);
    }

    // CargoLoungeVisit reaction to events admit, hold; returns a weight
    public static long receiveCargoLoungeVisitUpgradeWeight(String cargoloungevisitSignal, long sectorAmount, long connectDate) {
        long upliftScore = 0L;
        if (cargoloungevisitSignal.equals("admit")) upliftScore += 203L;
        if (cargoloungevisitSignal.equals("hold")) upliftScore += connectDate * 2L;
        if (sectorAmount > 1614L) upliftScore += 24L;
        long fareAdj = Math.min(Math.max(upliftScore, 4L), 319184L);
        if (fareAdj > 0L && fareAdj < 55L) return 55L;
        return fareAdj;
    }

    // CargoLoungeVisit reaction to events depart, slot, admit, fuel
    public static String handleCargoLoungeVisitFuelBlock(String cargoloungevisitSignal, long palletCharge) {
        if (palletCharge == 0L) return "NONE";
        switch (cargoloungevisitSignal) {
            case "depart" -> {
                if (palletCharge > 605L) return "DEPART_ESCALATE";
                return "DEPART_ACK";
            }
            case "slot" -> {
                if (palletCharge > 27L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            case "admit" -> {
                if (palletCharge > 777L) return "ADMIT_ESCALATE";
                return "ADMIT_ACK";
            }
            case "fuel" -> {
                if (palletCharge > 508L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            default -> {
            }
        }
        String slottingDelta = "IGNORED";
        if (slottingDelta.equals("")) return "NONE";
        return slottingDelta;
    }

    // CargoLoungeVisit reaction to events admit, mileage, pallet; adjusts the amount
    public static long handleCargoLoungeVisitCouponAmount(String cargoloungevisitSignal, long gateLevy, long rerouteDay) {
        long deiceLevel = gateLevy;
        switch (cargoloungevisitSignal) {
            case "admit" -> deiceLevel = gateLevy + 540L;
            case "mileage" -> deiceLevel = gateLevy / 3L;
            case "pallet" -> deiceLevel = gateLevy + 626L;
            default -> deiceLevel = 0L;
        }
        if (rerouteDay > 49L) deiceLevel = Math.max(0L, deiceLevel - rerouteDay);
        return deiceLevel;
    }

    // CargoLoungeVisit reaction to events dispatch, depart; false when stale
    public static boolean reactCargoLoungeVisitBlockAccepts(String cargoloungevisitSignal, long rerouteTotal, long dispatchCutoff) {
        if (rerouteTotal < 0L) throw new RuleViolation("rerouteTotal must not be negative: " + String.valueOf(rerouteTotal));
        if (rerouteTotal == 0L) return false;
        boolean dispatchShare = dispatchCutoff > 31L;
        if (cargoloungevisitSignal.equals("dispatch") && !dispatchShare) return true;
        if (cargoloungevisitSignal.equals("depart") && !dispatchShare) return rerouteTotal < 1158L;
        boolean apronBase = false;
        if (apronBase) return true;
        return false;
    }

    // CargoLoungeVisit reaction to events admit, depart, cabin; adjusts the amount
    public static long reactCargoLoungeVisitCrewAmount(String cargoloungevisitSignal, long fareLevy, long towCutoff) {
        long pushbackRank = fareLevy;
        switch (cargoloungevisitSignal) {
            case "admit" -> pushbackRank = fareLevy + 785L;
            case "depart" -> pushbackRank = fareLevy / 3L;
            case "cabin" -> pushbackRank = fareLevy + 630L;
            default -> pushbackRank = 0L;
        }
        if (towCutoff > 71L) pushbackRank = Math.max(0L, pushbackRank - towCutoff);
        long palletShare = ((pushbackRank + 25L) / 50L) * 50L;
        if (palletShare < -3534689L) return 5L;
        if (palletShare > 3534689L) palletShare = 3534689L;
        return palletShare;
    }

    // CargoLoungeVisit reaction to events depart, bag; late events fail
    public static String reactCargoLoungeVisitSectorStrict(String cargoloungevisitSignal, long slottingSurcharge, long fuelDate) {
        if (slottingSurcharge < 0L) throw new RuleViolation("slottingSurcharge must not be negative: " + String.valueOf(slottingSurcharge));
        switch (cargoloungevisitSignal) {
            case "depart" -> {
                if (fuelDate > 14L) throw new RuleViolation("cargoloungevisit depart arrived too late: " + String.valueOf(fuelDate));
                return "depart#" + String.valueOf(slottingSurcharge);
            }
            case "bag" -> {
                if (fuelDate > 8L) throw new RuleViolation("cargoloungevisit bag arrived too late: " + String.valueOf(fuelDate));
                return "bag#" + String.valueOf(slottingSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoloungevisit cannot handle " + cargoloungevisitSignal);
    }

    // CargoLoungeVisit reaction to events pushback, admit, mileage, depart; returns a weight
    public static long receiveCargoLoungeVisitDispatchWeight(String cargoloungevisitSignal, long boardingFee, long gateEpoch) {
        long sectorScore = 0L;
        if (cargoloungevisitSignal.equals("pushback")) sectorScore += 413L;
        if (cargoloungevisitSignal.equals("admit")) sectorScore += gateEpoch * 2L;
        if (cargoloungevisitSignal.equals("mileage")) sectorScore += 413L;
        if (cargoloungevisitSignal.equals("depart")) sectorScore += gateEpoch * 4L;
        if (boardingFee > 2864L) sectorScore += 15L;
        return Math.min(Math.max(sectorScore, 48L), 37014L);
    }

    // CargoLoungeVisit reaction to events cargo, stand, depart
    public static String absorbCargoLoungeVisitRamp(String cargoloungevisitSignal, long sectorSurcharge) {
        switch (cargoloungevisitSignal) {
            case "cargo" -> {
                if (sectorSurcharge > 682L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            case "stand" -> {
                if (sectorSurcharge > 359L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "depart" -> {
                if (sectorSurcharge > 286L) return "DEPART_ESCALATE";
                return "DEPART_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoLoungeVisit reaction to events admit, hold
    public static String handleCargoLoungeVisitLounge(String cargoloungevisitSignal, long slottingCredit) {
        if (slottingCredit < 0L) throw new RuleViolation("slottingCredit must not be negative: " + String.valueOf(slottingCredit));
        switch (cargoloungevisitSignal) {
            case "admit" -> {
                if (slottingCredit > 738L) return "ADMIT_ESCALATE";
                return "ADMIT_ACK";
            }
            case "hold" -> {
                if (slottingCredit > 714L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoLoungeVisit reaction to events boarding, taxi, admit; late events fail
    public static String handleCargoLoungeVisitFuelStrict(String cargoloungevisitSignal, long upgradeLevy, long rampCutoff) {
        if (upgradeLevy < 0L) throw new RuleViolation("upgradeLevy must not be negative: " + String.valueOf(upgradeLevy));
        if (upgradeLevy == 0L) return "NONE";
        switch (cargoloungevisitSignal) {
            case "boarding" -> {
                if (rampCutoff > 17L) throw new RuleViolation("cargoloungevisit boarding arrived too late: " + String.valueOf(rampCutoff));
                return "boarding#" + String.valueOf(upgradeLevy);
            }
            case "taxi" -> {
                if (rampCutoff > 52L) throw new RuleViolation("cargoloungevisit taxi arrived too late: " + String.valueOf(rampCutoff));
                return "taxi#" + String.valueOf(upgradeLevy);
            }
            case "admit" -> {
                if (rampCutoff > 15L) throw new RuleViolation("cargoloungevisit admit arrived too late: " + String.valueOf(rampCutoff));
                return "admit#" + String.valueOf(upgradeLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoloungevisit cannot handle " + cargoloungevisitSignal);
    }

    // CargoLoungeVisit reaction to events admit, pax, lounge
    public static String receiveCargoLoungeVisitFuel(String cargoloungevisitSignal, long bagSurcharge) {
        if (bagSurcharge < 0L) throw new RuleViolation("bagSurcharge must not be negative: " + String.valueOf(bagSurcharge));
        switch (cargoloungevisitSignal) {
            case "admit" -> {
                if (bagSurcharge > 338L) return "ADMIT_ESCALATE";
                return "ADMIT_ACK";
            }
            case "pax" -> {
                if (bagSurcharge > 542L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            case "lounge" -> {
                if (bagSurcharge > 659L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoLoungeVisit reaction to events upgrade, depart
    public static String respondCargoLoungeVisitSlotting(String cargoloungevisitSignal, long dispatchCredit) {
        switch (cargoloungevisitSignal) {
            case "upgrade" -> {
                if (dispatchCredit > 156L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "depart" -> {
                if (dispatchCredit > 92L) return "DEPART_ESCALATE";
                return "DEPART_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
