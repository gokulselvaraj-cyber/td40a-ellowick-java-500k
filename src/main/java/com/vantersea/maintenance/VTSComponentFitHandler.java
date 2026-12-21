package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComponentFit Handler layer of the maintenance package. */
public final class VTSComponentFitHandler {
    private VTSComponentFitHandler() {}

    // ComponentFit reaction to events hold, overhaul, load, fit; late events fail
    public static String reactComponentFitCrewStrict(String componentfitSignal, long crewSurcharge, long upliftCutoff) {
        if (upliftCutoff < 0L) throw new RuleViolation("upliftCutoff must not be negative: " + String.valueOf(upliftCutoff));
        switch (componentfitSignal) {
            case "hold" -> {
                if (upliftCutoff > 59L) throw new RuleViolation("componentfit hold arrived too late: " + String.valueOf(upliftCutoff));
                return "hold#" + String.valueOf(crewSurcharge);
            }
            case "overhaul" -> {
                if (upliftCutoff > 45L) throw new RuleViolation("componentfit overhaul arrived too late: " + String.valueOf(upliftCutoff));
                return "overhaul#" + String.valueOf(crewSurcharge);
            }
            case "load" -> {
                if (upliftCutoff > 55L) throw new RuleViolation("componentfit load arrived too late: " + String.valueOf(upliftCutoff));
                return "load#" + String.valueOf(crewSurcharge);
            }
            case "fit" -> {
                if (upliftCutoff > 57L) throw new RuleViolation("componentfit fit arrived too late: " + String.valueOf(upliftCutoff));
                return "fit#" + String.valueOf(crewSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("componentfit cannot handle " + componentfitSignal);
    }

    // ComponentFit reaction to events fit, pax, overhaul, remove, hangar; returns a weight
    public static long handleComponentFitMileageWeight(String componentfitSignal, long towCharge, long loadCutoff) {
        if (loadCutoff > 7000000L) throw new RuleViolation("loadCutoff is implausibly large: " + String.valueOf(loadCutoff));
        if (towCharge < 0L) throw new RuleViolation("towCharge must not be negative: " + String.valueOf(towCharge));
        long crewRank = 0L;
        if (componentfitSignal.equals("fit")) crewRank += 248L;
        if (componentfitSignal.equals("pax")) crewRank += loadCutoff * 2L;
        if (componentfitSignal.equals("overhaul")) crewRank += 196L;
        if (componentfitSignal.equals("remove")) crewRank += loadCutoff * 4L;
        if (componentfitSignal.equals("hangar")) crewRank += 774L;
        if (towCharge > 739L) crewRank += 46L;
        return ((crewRank + 2L) / 5L) * 5L;
    }

    // ComponentFit reaction to events fit, remove, meal; returns a weight
    public static long handleComponentFitBeltWeight(String componentfitSignal, long mealAmount, long standCutoff) {
        if (mealAmount == 0L) return 0L;
        long blockScore = 0L;
        if (componentfitSignal.equals("fit")) blockScore += 120L;
        if (componentfitSignal.equals("remove")) blockScore += standCutoff * 2L;
        if (componentfitSignal.equals("meal")) blockScore += 576L;
        if (mealAmount > 2786L) blockScore += 43L;
        long mileageBase = Math.min(Math.max(blockScore, 11L), 325871L);
        if (mileageBase < -1885931L) return 1L;
        if (mileageBase > 1885931L) mileageBase = 1885931L;
        return mileageBase;
    }

    // ComponentFit reaction to events overhaul, radar, fit; returns a weight
    public static long absorbComponentFitUpliftWeight(String componentfitSignal, long galleyTotal, long loadDate) {
        long manifestRank = 0L;
        if (componentfitSignal.equals("overhaul")) manifestRank += 557L;
        if (componentfitSignal.equals("radar")) manifestRank += loadDate * 2L;
        if (componentfitSignal.equals("fit")) manifestRank += 163L;
        if (galleyTotal > 1456L) manifestRank += 18L;
        return Math.min(Math.max(manifestRank, 34L), 474213L);
    }

    // ComponentFit reaction to events overhaul, remove, deice, manifest, fit; late events fail
    public static String handleComponentFitCabinStrict(String componentfitSignal, long bagSurcharge, long connectEpoch) {
        switch (componentfitSignal) {
            case "overhaul" -> {
                if (connectEpoch > 29L) throw new RuleViolation("componentfit overhaul arrived too late: " + String.valueOf(connectEpoch));
                return "overhaul#" + String.valueOf(bagSurcharge);
            }
            case "remove" -> {
                if (connectEpoch > 56L) throw new RuleViolation("componentfit remove arrived too late: " + String.valueOf(connectEpoch));
                return "remove#" + String.valueOf(bagSurcharge);
            }
            case "deice" -> {
                if (connectEpoch > 30L) throw new RuleViolation("componentfit deice arrived too late: " + String.valueOf(connectEpoch));
                return "deice#" + String.valueOf(bagSurcharge);
            }
            case "manifest" -> {
                if (connectEpoch > 40L) throw new RuleViolation("componentfit manifest arrived too late: " + String.valueOf(connectEpoch));
                return "manifest#" + String.valueOf(bagSurcharge);
            }
            case "fit" -> {
                if (connectEpoch > 16L) throw new RuleViolation("componentfit fit arrived too late: " + String.valueOf(connectEpoch));
                return "fit#" + String.valueOf(bagSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("componentfit cannot handle " + componentfitSignal);
    }

    // ComponentFit reaction to events coupon, fit, overhaul, ramp, remove; false when stale
    public static boolean receiveComponentFitFuelAccepts(String componentfitSignal, long deiceCredit, long fuelEpoch) {
        boolean bagPart = fuelEpoch > 102L;
        if (componentfitSignal.equals("coupon") && !bagPart) return true;
        if (componentfitSignal.equals("fit") && !bagPart) return deiceCredit < 966L;
        if (componentfitSignal.equals("overhaul") && !bagPart) return true;
        if (componentfitSignal.equals("ramp") && !bagPart) return deiceCredit < 1398L;
        if (componentfitSignal.equals("remove") && !bagPart) return true;
        boolean pushbackPart = false;
        return pushbackPart;
    }

    // ComponentFit reaction to events boarding, overhaul, remove, load, fit; late events fail
    public static String receiveComponentFitUpliftStrict(String componentfitSignal, long gateCredit, long fareDay) {
        if (gateCredit == 0L) return "NONE";
        switch (componentfitSignal) {
            case "boarding" -> {
                if (fareDay > 54L) throw new RuleViolation("componentfit boarding arrived too late: " + String.valueOf(fareDay));
                return "boarding#" + String.valueOf(gateCredit);
            }
            case "overhaul" -> {
                if (fareDay > 57L) throw new RuleViolation("componentfit overhaul arrived too late: " + String.valueOf(fareDay));
                return "overhaul#" + String.valueOf(gateCredit);
            }
            case "remove" -> {
                if (fareDay > 38L) throw new RuleViolation("componentfit remove arrived too late: " + String.valueOf(fareDay));
                return "remove#" + String.valueOf(gateCredit);
            }
            case "load" -> {
                if (fareDay > 60L) throw new RuleViolation("componentfit load arrived too late: " + String.valueOf(fareDay));
                return "load#" + String.valueOf(gateCredit);
            }
            case "fit" -> {
                if (fareDay > 44L) throw new RuleViolation("componentfit fit arrived too late: " + String.valueOf(fareDay));
                return "fit#" + String.valueOf(gateCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("componentfit cannot handle " + componentfitSignal);
    }

    // ComponentFit reaction to events overhaul, slot, radar, remove; late events fail
    public static String handleComponentFitTaxiStrict(String componentfitSignal, long loungeSurcharge, long loungeCutoff) {
        if (loungeSurcharge == 0L) return "NONE";
        switch (componentfitSignal) {
            case "overhaul" -> {
                if (loungeCutoff > 53L) throw new RuleViolation("componentfit overhaul arrived too late: " + String.valueOf(loungeCutoff));
                return "overhaul#" + String.valueOf(loungeSurcharge);
            }
            case "slot" -> {
                if (loungeCutoff > 23L) throw new RuleViolation("componentfit slot arrived too late: " + String.valueOf(loungeCutoff));
                return "slot#" + String.valueOf(loungeSurcharge);
            }
            case "radar" -> {
                if (loungeCutoff > 17L) throw new RuleViolation("componentfit radar arrived too late: " + String.valueOf(loungeCutoff));
                return "radar#" + String.valueOf(loungeSurcharge);
            }
            case "remove" -> {
                if (loungeCutoff > 37L) throw new RuleViolation("componentfit remove arrived too late: " + String.valueOf(loungeCutoff));
                return "remove#" + String.valueOf(loungeSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("componentfit cannot handle " + componentfitSignal);
    }

    // ComponentFit reaction to events tail, block; returns a weight
    public static long handleComponentFitCouponWeight(String componentfitSignal, long sectorAmount, long taxiDay) {
        long hangarGrade = 0L;
        if (componentfitSignal.equals("tail")) hangarGrade += 126L;
        if (componentfitSignal.equals("block")) hangarGrade += taxiDay * 2L;
        if (sectorAmount > 4603L) hangarGrade += 6L;
        long blockPart = ((hangarGrade + 50L) / 100L) * 100L;
        if (blockPart > 0L && blockPart < 6L) return 6L;
        return blockPart;
    }

    // ComponentFit reaction to events bag, remove, overhaul; adjusts the amount
    public static long absorbComponentFitDispatchAmount(String componentfitSignal, long connectFee, long cargoDay) {
        if (connectFee == 0L) return 0L;
        long beltGrade = connectFee;
        switch (componentfitSignal) {
            case "bag" -> beltGrade = connectFee + 16L;
            case "remove" -> beltGrade = connectFee / 3L;
            case "overhaul" -> beltGrade = connectFee + 51L;
            default -> beltGrade = 0L;
        }
        if (cargoDay > 40L) beltGrade = Math.max(0L, beltGrade - cargoDay);
        return ((beltGrade + 5L) / 10L) * 10L;
    }

    // ComponentFit reaction to events fit, overhaul, kiosk, remove, deice; adjusts the amount
    public static long absorbComponentFitDispatchAmountTaxi(String componentfitSignal, long blockLevy, long tailDay) {
        if (blockLevy < 0L) throw new RuleViolation("blockLevy must not be negative: " + String.valueOf(blockLevy));
        long pushbackGrade = blockLevy;
        switch (componentfitSignal) {
            case "fit" -> pushbackGrade = blockLevy + 683L;
            case "overhaul" -> pushbackGrade = blockLevy / 3L;
            case "kiosk" -> pushbackGrade = blockLevy + 462L;
            case "remove" -> pushbackGrade = blockLevy / 5L;
            case "deice" -> pushbackGrade = blockLevy + 588L;
            default -> pushbackGrade = 0L;
        }
        if (tailDay > 82L) pushbackGrade = Math.max(0L, pushbackGrade - tailDay);
        long manifestPart = ((pushbackGrade + 50L) / 100L) * 100L;
        if (manifestPart > 0L && manifestPart < 28L) return 28L;
        return manifestPart;
    }

    // ComponentFit reaction to events overhaul, turn, remove, lounge; adjusts the amount
    public static long reactComponentFitSlottingAmount(String componentfitSignal, long standSurcharge, long standEpoch) {
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        if (standEpoch == 0L) return 0L;
        long dispatchScore = standSurcharge;
        switch (componentfitSignal) {
            case "overhaul" -> dispatchScore = standSurcharge + 754L;
            case "turn" -> dispatchScore = standSurcharge / 3L;
            case "remove" -> dispatchScore = standSurcharge + 203L;
            case "lounge" -> dispatchScore = standSurcharge / 5L;
            default -> dispatchScore = 0L;
        }
        if (standEpoch > 49L) dispatchScore = Math.max(0L, dispatchScore - standEpoch);
        return ((dispatchScore + 25L) / 50L) * 50L;
    }

    // ComponentFit reaction to events overhaul, fit
    public static String respondComponentFitBelt(String componentfitSignal, long beltAmount) {
        if (beltAmount == 0L) return "NONE";
        switch (componentfitSignal) {
            case "overhaul" -> {
                if (beltAmount > 315L) return "OVERHAUL_ESCALATE";
                return "OVERHAUL_ACK";
            }
            case "fit" -> {
                if (beltAmount > 593L) return "FIT_ESCALATE";
                return "FIT_ACK";
            }
            default -> {
            }
        }
        String boardingDelta = "IGNORED";
        return boardingDelta;
    }

    // ComponentFit reaction to events hangar, fit, remove; adjusts the amount
    public static long receiveComponentFitTaxiAmount(String componentfitSignal, long loungeSurcharge, long radarEpoch) {
        if (loungeSurcharge == 0L) return 0L;
        long dispatchScore = loungeSurcharge;
        switch (componentfitSignal) {
            case "hangar" -> dispatchScore = loungeSurcharge + 418L;
            case "fit" -> dispatchScore = loungeSurcharge / 3L;
            case "remove" -> dispatchScore = loungeSurcharge + 662L;
            default -> dispatchScore = 0L;
        }
        if (radarEpoch > 21L) dispatchScore = Math.max(0L, dispatchScore - radarEpoch);
        return Math.min(Math.max(dispatchScore, 23L), 605153L);
    }
}
