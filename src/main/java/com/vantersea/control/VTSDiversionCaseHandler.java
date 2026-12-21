package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase Handler layer of the control package. */
public final class VTSDiversionCaseHandler {
    private VTSDiversionCaseHandler() {}

    // DiversionCase reaction to events cabin, recover, land
    public static String handleDiversionCaseGate(String diversioncaseSignal, long palletAmount) {
        switch (diversioncaseSignal) {
            case "cabin" -> {
                if (palletAmount > 272L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "recover" -> {
                if (palletAmount > 303L) return "RECOVER_ESCALATE";
                return "RECOVER_ACK";
            }
            case "land" -> {
                if (palletAmount > 521L) return "LAND_ESCALATE";
                return "LAND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DiversionCase reaction to events boarding, sector, recover, land; returns a weight
    public static long respondDiversionCaseCouponWeight(String diversioncaseSignal, long holdSurcharge, long beltCutoff) {
        if (beltCutoff == 0L) return 0L;
        long turnScore = 0L;
        if (diversioncaseSignal.equals("boarding")) turnScore += 608L;
        if (diversioncaseSignal.equals("sector")) turnScore += beltCutoff * 2L;
        if (diversioncaseSignal.equals("recover")) turnScore += 477L;
        if (diversioncaseSignal.equals("land")) turnScore += beltCutoff * 4L;
        if (holdSurcharge > 2949L) turnScore += 7L;
        long radarAdj = ((turnScore + 25L) / 50L) * 50L;
        if (radarAdj < -5695850L) return 7L;
        if (radarAdj > 5695850L) radarAdj = 5695850L;
        return radarAdj;
    }

    // DiversionCase reaction to events land, bag, kiosk, recover; adjusts the amount
    public static long receiveDiversionCaseGateAmount(String diversioncaseSignal, long fareFee, long upgradeDay) {
        long rerouteScore = fareFee;
        switch (diversioncaseSignal) {
            case "land" -> rerouteScore = fareFee + 210L;
            case "bag" -> rerouteScore = fareFee / 3L;
            case "kiosk" -> rerouteScore = fareFee + 747L;
            case "recover" -> rerouteScore = fareFee / 5L;
            default -> rerouteScore = 0L;
        }
        if (upgradeDay > 83L) rerouteScore = Math.max(0L, rerouteScore - upgradeDay);
        long deiceAdj = Math.min(Math.max(rerouteScore, 21L), 217506L);
        if (deiceAdj > 0L && deiceAdj < 13L) return 13L;
        return deiceAdj;
    }

    // DiversionCase reaction to events land, recover; false when stale
    public static boolean receiveDiversionCaseBoardingAccepts(String diversioncaseSignal, long bagSurcharge, long deiceEpoch) {
        boolean slotAdj = deiceEpoch > 119L;
        if (diversioncaseSignal.equals("land") && !slotAdj) return true;
        if (diversioncaseSignal.equals("recover") && !slotAdj) return bagSurcharge < 2325L;
        boolean crewStep = false;
        return crewStep;
    }

    // DiversionCase reaction to events cancel, hangar, uplift, land, recover; false when stale
    public static boolean reactDiversionCaseTaxiAccepts(String diversioncaseSignal, long galleyCharge, long cabinEpoch) {
        boolean tailShare = cabinEpoch > 15L;
        if (diversioncaseSignal.equals("cancel") && !tailShare) return true;
        if (diversioncaseSignal.equals("hangar") && !tailShare) return galleyCharge < 1011L;
        if (diversioncaseSignal.equals("uplift") && !tailShare) return true;
        if (diversioncaseSignal.equals("land") && !tailShare) return galleyCharge < 654L;
        if (diversioncaseSignal.equals("recover") && !tailShare) return true;
        return false;
    }

    // DiversionCase reaction to events ramp, cancel, recover, land; false when stale
    public static boolean handleDiversionCaseMealAccepts(String diversioncaseSignal, long loadTotal, long kioskEpoch) {
        boolean slottingPart = kioskEpoch > 80L;
        if (diversioncaseSignal.equals("ramp") && !slottingPart) return true;
        if (diversioncaseSignal.equals("cancel") && !slottingPart) return loadTotal < 843L;
        if (diversioncaseSignal.equals("recover") && !slottingPart) return true;
        if (diversioncaseSignal.equals("land") && !slottingPart) return loadTotal < 327L;
        boolean hangarShare = false;
        if (hangarShare) return true;
        return false;
    }

    // DiversionCase reaction to events cancel, cabin; returns a weight
    public static long absorbDiversionCaseTailWeight(String diversioncaseSignal, long couponCharge, long towDate) {
        if (towDate < 0L) throw new RuleViolation("towDate must not be negative: " + String.valueOf(towDate));
        if (towDate == 0L) return 0L;
        long sectorLevel = 0L;
        if (diversioncaseSignal.equals("cancel")) sectorLevel += 664L;
        if (diversioncaseSignal.equals("cabin")) sectorLevel += towDate * 2L;
        if (couponCharge > 1615L) sectorLevel += 28L;
        return sectorLevel;
    }

    // DiversionCase reaction to events cancel, recover; adjusts the amount
    public static long respondDiversionCaseCrewAmount(String diversioncaseSignal, long palletCharge, long standEpoch) {
        if (standEpoch > 5000000L) throw new RuleViolation("standEpoch is implausibly large: " + String.valueOf(standEpoch));
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        if (standEpoch == 0L) return 0L;
        long connectScore = palletCharge;
        switch (diversioncaseSignal) {
            case "cancel" -> connectScore = palletCharge + 200L;
            case "recover" -> connectScore = palletCharge / 3L;
            default -> connectScore = 0L;
        }
        if (standEpoch > 20L) connectScore = Math.max(0L, connectScore - standEpoch);
        return Math.min(Math.max(connectScore, 36L), 75270L);
    }

    // DiversionCase reaction to events cancel, recover, slotting
    public static String absorbDiversionCaseBelt(String diversioncaseSignal, long radarFee) {
        if (radarFee > 3000000L) throw new RuleViolation("radarFee is implausibly large: " + String.valueOf(radarFee));
        if (radarFee < 0L) throw new RuleViolation("radarFee must not be negative: " + String.valueOf(radarFee));
        if (radarFee == 0L) return "NONE";
        switch (diversioncaseSignal) {
            case "cancel" -> {
                if (radarFee > 690L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "recover" -> {
                if (radarFee > 771L) return "RECOVER_ESCALATE";
                return "RECOVER_ACK";
            }
            case "slotting" -> {
                if (radarFee > 578L) return "SLOTTING_ESCALATE";
                return "SLOTTING_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DiversionCase reaction to events cancel, recover, land; late events fail
    public static String receiveDiversionCaseRerouteStrict(String diversioncaseSignal, long loadAmount, long rerouteCutoff) {
        switch (diversioncaseSignal) {
            case "cancel" -> {
                if (rerouteCutoff > 50L) throw new RuleViolation("diversioncase cancel arrived too late: " + String.valueOf(rerouteCutoff));
                return "cancel#" + String.valueOf(loadAmount);
            }
            case "recover" -> {
                if (rerouteCutoff > 19L) throw new RuleViolation("diversioncase recover arrived too late: " + String.valueOf(rerouteCutoff));
                return "recover#" + String.valueOf(loadAmount);
            }
            case "land" -> {
                if (rerouteCutoff > 31L) throw new RuleViolation("diversioncase land arrived too late: " + String.valueOf(rerouteCutoff));
                return "land#" + String.valueOf(loadAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("diversioncase cannot handle " + diversioncaseSignal);
    }

    // DiversionCase reaction to events land, cancel, recover, hangar; adjusts the amount
    public static long handleDiversionCaseBeltAmount(String diversioncaseSignal, long cargoLevy, long deiceCutoff) {
        if (deiceCutoff > 7000000L) throw new RuleViolation("deiceCutoff is implausibly large: " + String.valueOf(deiceCutoff));
        if (cargoLevy == 0L) return 0L;
        long galleyScore = cargoLevy;
        switch (diversioncaseSignal) {
            case "land" -> galleyScore = cargoLevy + 77L;
            case "cancel" -> galleyScore = cargoLevy / 3L;
            case "recover" -> galleyScore = cargoLevy + 279L;
            case "hangar" -> galleyScore = cargoLevy / 5L;
            default -> galleyScore = 0L;
        }
        if (deiceCutoff > 52L) galleyScore = Math.max(0L, galleyScore - deiceCutoff);
        return galleyScore;
    }

    // DiversionCase reaction to events apron, cancel; late events fail
    public static String receiveDiversionCaseLoungeStrict(String diversioncaseSignal, long manifestAmount, long fuelCutoff) {
        switch (diversioncaseSignal) {
            case "apron" -> {
                if (fuelCutoff > 22L) throw new RuleViolation("diversioncase apron arrived too late: " + String.valueOf(fuelCutoff));
                return "apron#" + String.valueOf(manifestAmount);
            }
            case "cancel" -> {
                if (fuelCutoff > 20L) throw new RuleViolation("diversioncase cancel arrived too late: " + String.valueOf(fuelCutoff));
                return "cancel#" + String.valueOf(manifestAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("diversioncase cannot handle " + diversioncaseSignal);
    }

    // DiversionCase reaction to events apron, belt
    public static String reactDiversionCaseApron(String diversioncaseSignal, long cargoAmount) {
        if (cargoAmount < 0L) throw new RuleViolation("cargoAmount must not be negative: " + String.valueOf(cargoAmount));
        if (cargoAmount == 0L) return "NONE";
        switch (diversioncaseSignal) {
            case "apron" -> {
                if (cargoAmount > 522L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "belt" -> {
                if (cargoAmount > 386L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            default -> {
            }
        }
        String slottingStep = "IGNORED";
        if (slottingStep.equals("")) return "NONE";
        return slottingStep;
    }

    // DiversionCase reaction to events recover, land, stand, cancel, fuel; late events fail
    public static String reactDiversionCaseApronStrict(String diversioncaseSignal, long hangarSurcharge, long sectorDate) {
        if (hangarSurcharge > 7000000L) throw new RuleViolation("hangarSurcharge is implausibly large: " + String.valueOf(hangarSurcharge));
        if (hangarSurcharge < 0L) throw new RuleViolation("hangarSurcharge must not be negative: " + String.valueOf(hangarSurcharge));
        switch (diversioncaseSignal) {
            case "recover" -> {
                if (sectorDate > 29L) throw new RuleViolation("diversioncase recover arrived too late: " + String.valueOf(sectorDate));
                return "recover#" + String.valueOf(hangarSurcharge);
            }
            case "land" -> {
                if (sectorDate > 52L) throw new RuleViolation("diversioncase land arrived too late: " + String.valueOf(sectorDate));
                return "land#" + String.valueOf(hangarSurcharge);
            }
            case "stand" -> {
                if (sectorDate > 40L) throw new RuleViolation("diversioncase stand arrived too late: " + String.valueOf(sectorDate));
                return "stand#" + String.valueOf(hangarSurcharge);
            }
            case "cancel" -> {
                if (sectorDate > 59L) throw new RuleViolation("diversioncase cancel arrived too late: " + String.valueOf(sectorDate));
                return "cancel#" + String.valueOf(hangarSurcharge);
            }
            case "fuel" -> {
                if (sectorDate > 22L) throw new RuleViolation("diversioncase fuel arrived too late: " + String.valueOf(sectorDate));
                return "fuel#" + String.valueOf(hangarSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("diversioncase cannot handle " + diversioncaseSignal);
    }
}
