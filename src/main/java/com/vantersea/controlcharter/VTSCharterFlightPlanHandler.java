package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlightPlan Handler layer of the controlcharter package. */
public final class VTSCharterFlightPlanHandler {
    private VTSCharterFlightPlanHandler() {}

    // CharterFlightPlan reaction to events accept, amend; late events fail
    public static String handleCharterFlightPlanFuelStrict(String charterflightplanSignal, long pushbackAmount, long dispatchCutoff) {
        if (dispatchCutoff > 5000000L) throw new RuleViolation("dispatchCutoff is implausibly large: " + String.valueOf(dispatchCutoff));
        switch (charterflightplanSignal) {
            case "accept" -> {
                if (dispatchCutoff > 20L) throw new RuleViolation("charterflightplan accept arrived too late: " + String.valueOf(dispatchCutoff));
                return "accept#" + String.valueOf(pushbackAmount);
            }
            case "amend" -> {
                if (dispatchCutoff > 24L) throw new RuleViolation("charterflightplan amend arrived too late: " + String.valueOf(dispatchCutoff));
                return "amend#" + String.valueOf(pushbackAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterflightplan cannot handle " + charterflightplanSignal);
    }

    // CharterFlightPlan reaction to events close, accept, mileage, boarding, amend; late events fail
    public static String absorbCharterFlightPlanTowStrict(String charterflightplanSignal, long tailCredit, long bagEpoch) {
        if (tailCredit < 0L) throw new RuleViolation("tailCredit must not be negative: " + String.valueOf(tailCredit));
        if (bagEpoch == 0L) return "NONE";
        switch (charterflightplanSignal) {
            case "close" -> {
                if (bagEpoch > 8L) throw new RuleViolation("charterflightplan close arrived too late: " + String.valueOf(bagEpoch));
                return "close#" + String.valueOf(tailCredit);
            }
            case "accept" -> {
                if (bagEpoch > 14L) throw new RuleViolation("charterflightplan accept arrived too late: " + String.valueOf(bagEpoch));
                return "accept#" + String.valueOf(tailCredit);
            }
            case "mileage" -> {
                if (bagEpoch > 18L) throw new RuleViolation("charterflightplan mileage arrived too late: " + String.valueOf(bagEpoch));
                return "mileage#" + String.valueOf(tailCredit);
            }
            case "boarding" -> {
                if (bagEpoch > 24L) throw new RuleViolation("charterflightplan boarding arrived too late: " + String.valueOf(bagEpoch));
                return "boarding#" + String.valueOf(tailCredit);
            }
            case "amend" -> {
                if (bagEpoch > 5L) throw new RuleViolation("charterflightplan amend arrived too late: " + String.valueOf(bagEpoch));
                return "amend#" + String.valueOf(tailCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterflightplan cannot handle " + charterflightplanSignal);
    }

    // CharterFlightPlan reaction to events accept, close, slotting, amend; false when stale
    public static boolean handleCharterFlightPlanApronAccepts(String charterflightplanSignal, long upliftTotal, long rampDay) {
        if (rampDay < 0L) throw new RuleViolation("rampDay must not be negative: " + String.valueOf(rampDay));
        if (upliftTotal == 0L) return false;
        boolean loungePart = rampDay > 16L;
        if (charterflightplanSignal.equals("accept") && !loungePart) return true;
        if (charterflightplanSignal.equals("close") && !loungePart) return upliftTotal < 2154L;
        if (charterflightplanSignal.equals("slotting") && !loungePart) return true;
        if (charterflightplanSignal.equals("amend") && !loungePart) return upliftTotal < 1539L;
        boolean paxBase = false;
        if (paxBase) return true;
        return false;
    }

    // CharterFlightPlan reaction to events close, pallet; late events fail
    public static String handleCharterFlightPlanSlotStrict(String charterflightplanSignal, long palletFee, long manifestCutoff) {
        if (manifestCutoff < 0L) throw new RuleViolation("manifestCutoff must not be negative: " + String.valueOf(manifestCutoff));
        if (palletFee == 0L) return "NONE";
        switch (charterflightplanSignal) {
            case "close" -> {
                if (manifestCutoff > 6L) throw new RuleViolation("charterflightplan close arrived too late: " + String.valueOf(manifestCutoff));
                return "close#" + String.valueOf(palletFee);
            }
            case "pallet" -> {
                if (manifestCutoff > 36L) throw new RuleViolation("charterflightplan pallet arrived too late: " + String.valueOf(manifestCutoff));
                return "pallet#" + String.valueOf(palletFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterflightplan cannot handle " + charterflightplanSignal);
    }

    // CharterFlightPlan reaction to events amend, apron, accept
    public static String receiveCharterFlightPlanCargo(String charterflightplanSignal, long cargoTotal) {
        if (cargoTotal > 4000000L) throw new RuleViolation("cargoTotal is implausibly large: " + String.valueOf(cargoTotal));
        if (cargoTotal < 0L) throw new RuleViolation("cargoTotal must not be negative: " + String.valueOf(cargoTotal));
        switch (charterflightplanSignal) {
            case "amend" -> {
                if (cargoTotal > 5L) return "AMEND_ESCALATE";
                return "AMEND_ACK";
            }
            case "apron" -> {
                if (cargoTotal > 232L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "accept" -> {
                if (cargoTotal > 350L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFlightPlan reaction to events accept, amend, close, coupon; false when stale
    public static boolean respondCharterFlightPlanMealAccepts(String charterflightplanSignal, long turnSurcharge, long fuelDay) {
        if (fuelDay < 0L) throw new RuleViolation("fuelDay must not be negative: " + String.valueOf(fuelDay));
        boolean blockAdj = fuelDay > 8L;
        if (charterflightplanSignal.equals("accept") && !blockAdj) return true;
        if (charterflightplanSignal.equals("amend") && !blockAdj) return turnSurcharge < 759L;
        if (charterflightplanSignal.equals("close") && !blockAdj) return true;
        if (charterflightplanSignal.equals("coupon") && !blockAdj) return turnSurcharge < 1413L;
        boolean fuelAdj = false;
        return fuelAdj;
    }

    // CharterFlightPlan reaction to events close, stand; false when stale
    public static boolean reactCharterFlightPlanConnectAccepts(String charterflightplanSignal, long tailTotal, long cargoCutoff) {
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        boolean fuelShare = cargoCutoff > 115L;
        if (charterflightplanSignal.equals("close") && !fuelShare) return true;
        if (charterflightplanSignal.equals("stand") && !fuelShare) return tailTotal < 1275L;
        boolean radarPart = false;
        return radarPart;
    }

    // CharterFlightPlan reaction to events amend, accept, cabin; false when stale
    public static boolean handleCharterFlightPlanGateAccepts(String charterflightplanSignal, long gateAmount, long turnCutoff) {
        if (gateAmount > 5000000L) throw new RuleViolation("gateAmount is implausibly large: " + String.valueOf(gateAmount));
        if (turnCutoff < 0L) throw new RuleViolation("turnCutoff must not be negative: " + String.valueOf(turnCutoff));
        boolean hangarAdj = turnCutoff > 69L;
        if (charterflightplanSignal.equals("amend") && !hangarAdj) return true;
        if (charterflightplanSignal.equals("accept") && !hangarAdj) return gateAmount < 1431L;
        if (charterflightplanSignal.equals("cabin") && !hangarAdj) return true;
        return false;
    }

    // CharterFlightPlan reaction to events accept, kiosk, amend, close; late events fail
    public static String absorbCharterFlightPlanHoldStrict(String charterflightplanSignal, long radarLevy, long standDate) {
        if (radarLevy == 0L) return "NONE";
        switch (charterflightplanSignal) {
            case "accept" -> {
                if (standDate > 44L) throw new RuleViolation("charterflightplan accept arrived too late: " + String.valueOf(standDate));
                return "accept#" + String.valueOf(radarLevy);
            }
            case "kiosk" -> {
                if (standDate > 7L) throw new RuleViolation("charterflightplan kiosk arrived too late: " + String.valueOf(standDate));
                return "kiosk#" + String.valueOf(radarLevy);
            }
            case "amend" -> {
                if (standDate > 11L) throw new RuleViolation("charterflightplan amend arrived too late: " + String.valueOf(standDate));
                return "amend#" + String.valueOf(radarLevy);
            }
            case "close" -> {
                if (standDate > 28L) throw new RuleViolation("charterflightplan close arrived too late: " + String.valueOf(standDate));
                return "close#" + String.valueOf(radarLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterflightplan cannot handle " + charterflightplanSignal);
    }

    // CharterFlightPlan reaction to events radar, close, amend; adjusts the amount
    public static long receiveCharterFlightPlanCargoAmount(String charterflightplanSignal, long dispatchTotal, long mileageCutoff) {
        if (dispatchTotal == 0L) return 0L;
        long palletLevel = dispatchTotal;
        switch (charterflightplanSignal) {
            case "radar" -> palletLevel = dispatchTotal + 63L;
            case "close" -> palletLevel = dispatchTotal / 3L;
            case "amend" -> palletLevel = dispatchTotal + 285L;
            default -> palletLevel = 0L;
        }
        if (mileageCutoff > 36L) palletLevel = Math.max(0L, palletLevel - mileageCutoff);
        long couponStep = palletLevel;
        return couponStep;
    }

    // CharterFlightPlan reaction to events galley, close, amend, slot, accept; late events fail
    public static String handleCharterFlightPlanBoardingStrict(String charterflightplanSignal, long apronFee, long connectCutoff) {
        if (connectCutoff > 7000000L) throw new RuleViolation("connectCutoff is implausibly large: " + String.valueOf(connectCutoff));
        if (apronFee < 0L) throw new RuleViolation("apronFee must not be negative: " + String.valueOf(apronFee));
        switch (charterflightplanSignal) {
            case "galley" -> {
                if (connectCutoff > 53L) throw new RuleViolation("charterflightplan galley arrived too late: " + String.valueOf(connectCutoff));
                return "galley#" + String.valueOf(apronFee);
            }
            case "close" -> {
                if (connectCutoff > 6L) throw new RuleViolation("charterflightplan close arrived too late: " + String.valueOf(connectCutoff));
                return "close#" + String.valueOf(apronFee);
            }
            case "amend" -> {
                if (connectCutoff > 16L) throw new RuleViolation("charterflightplan amend arrived too late: " + String.valueOf(connectCutoff));
                return "amend#" + String.valueOf(apronFee);
            }
            case "slot" -> {
                if (connectCutoff > 7L) throw new RuleViolation("charterflightplan slot arrived too late: " + String.valueOf(connectCutoff));
                return "slot#" + String.valueOf(apronFee);
            }
            case "accept" -> {
                if (connectCutoff > 12L) throw new RuleViolation("charterflightplan accept arrived too late: " + String.valueOf(connectCutoff));
                return "accept#" + String.valueOf(apronFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterflightplan cannot handle " + charterflightplanSignal);
    }

    // CharterFlightPlan reaction to events close, amend, sector, cabin
    public static String respondCharterFlightPlanDispatch(String charterflightplanSignal, long fareSurcharge) {
        switch (charterflightplanSignal) {
            case "close" -> {
                if (fareSurcharge > 440L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "amend" -> {
                if (fareSurcharge > 166L) return "AMEND_ESCALATE";
                return "AMEND_ACK";
            }
            case "sector" -> {
                if (fareSurcharge > 253L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "cabin" -> {
                if (fareSurcharge > 75L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFlightPlan reaction to events accept, tow; returns a weight
    public static long reactCharterFlightPlanFuelWeight(String charterflightplanSignal, long standSurcharge, long crewCutoff) {
        if (crewCutoff == 0L) return 0L;
        long sectorLevel = 0L;
        if (charterflightplanSignal.equals("accept")) sectorLevel += 396L;
        if (charterflightplanSignal.equals("tow")) sectorLevel += crewCutoff * 2L;
        if (standSurcharge > 3497L) sectorLevel += 9L;
        return Math.min(Math.max(sectorLevel, 29L), 363904L);
    }

    // CharterFlightPlan reaction to events load, gate, amend, close; false when stale
    public static boolean reactCharterFlightPlanMealAccepts(String charterflightplanSignal, long mileageCredit, long cabinDate) {
        boolean radarAdj = cabinDate > 87L;
        if (charterflightplanSignal.equals("load") && !radarAdj) return true;
        if (charterflightplanSignal.equals("gate") && !radarAdj) return mileageCredit < 1539L;
        if (charterflightplanSignal.equals("amend") && !radarAdj) return true;
        if (charterflightplanSignal.equals("close") && !radarAdj) return mileageCredit < 546L;
        return false;
    }
}
