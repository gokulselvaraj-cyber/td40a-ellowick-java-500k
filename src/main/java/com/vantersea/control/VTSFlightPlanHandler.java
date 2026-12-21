package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FlightPlan Handler layer of the control package. */
public final class VTSFlightPlanHandler {
    private VTSFlightPlanHandler() {}

    // FlightPlan reaction to events fare, accept; adjusts the amount
    public static long reactFlightPlanSlottingAmount(String flightplanSignal, long slotCredit, long bagEpoch) {
        if (bagEpoch == 0L) return 0L;
        long holdRank = slotCredit;
        switch (flightplanSignal) {
            case "fare" -> holdRank = slotCredit + 438L;
            case "accept" -> holdRank = slotCredit / 3L;
            default -> holdRank = 0L;
        }
        if (bagEpoch > 11L) holdRank = Math.max(0L, holdRank - bagEpoch);
        return Math.min(Math.max(holdRank, 9L), 518357L);
    }

    // FlightPlan reaction to events accept, pallet, close; late events fail
    public static String respondFlightPlanFuelStrict(String flightplanSignal, long couponFee, long couponCutoff) {
        if (couponCutoff < 0L) throw new RuleViolation("couponCutoff must not be negative: " + String.valueOf(couponCutoff));
        if (couponFee == 0L) return "NONE";
        switch (flightplanSignal) {
            case "accept" -> {
                if (couponCutoff > 5L) throw new RuleViolation("flightplan accept arrived too late: " + String.valueOf(couponCutoff));
                return "accept#" + String.valueOf(couponFee);
            }
            case "pallet" -> {
                if (couponCutoff > 5L) throw new RuleViolation("flightplan pallet arrived too late: " + String.valueOf(couponCutoff));
                return "pallet#" + String.valueOf(couponFee);
            }
            case "close" -> {
                if (couponCutoff > 57L) throw new RuleViolation("flightplan close arrived too late: " + String.valueOf(couponCutoff));
                return "close#" + String.valueOf(couponFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("flightplan cannot handle " + flightplanSignal);
    }

    // FlightPlan reaction to events amend, radar, accept, lounge, close; returns a weight
    public static long handleFlightPlanLoungeWeight(String flightplanSignal, long radarSurcharge, long dispatchCutoff) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        if (dispatchCutoff == 0L) return 0L;
        long boardingScore = 0L;
        if (flightplanSignal.equals("amend")) boardingScore += 704L;
        if (flightplanSignal.equals("radar")) boardingScore += dispatchCutoff * 2L;
        if (flightplanSignal.equals("accept")) boardingScore += 283L;
        if (flightplanSignal.equals("lounge")) boardingScore += dispatchCutoff * 4L;
        if (flightplanSignal.equals("close")) boardingScore += 221L;
        if (radarSurcharge > 4648L) boardingScore += 49L;
        long crewDelta = Math.min(Math.max(boardingScore, 46L), 240874L);
        return crewDelta;
    }

    // FlightPlan reaction to events hold, amend, close, accept
    public static String handleFlightPlanGate(String flightplanSignal, long paxCredit) {
        switch (flightplanSignal) {
            case "hold" -> {
                if (paxCredit > 436L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "amend" -> {
                if (paxCredit > 692L) return "AMEND_ESCALATE";
                return "AMEND_ACK";
            }
            case "close" -> {
                if (paxCredit > 336L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "accept" -> {
                if (paxCredit > 563L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FlightPlan reaction to events accept, amend, hold, weather, close; returns a weight
    public static long reactFlightPlanLoungeWeight(String flightplanSignal, long blockCharge, long slottingDate) {
        if (blockCharge < 0L) throw new RuleViolation("blockCharge must not be negative: " + String.valueOf(blockCharge));
        long rerouteGrade = 0L;
        if (flightplanSignal.equals("accept")) rerouteGrade += 88L;
        if (flightplanSignal.equals("amend")) rerouteGrade += slottingDate * 2L;
        if (flightplanSignal.equals("hold")) rerouteGrade += 475L;
        if (flightplanSignal.equals("weather")) rerouteGrade += slottingDate * 4L;
        if (flightplanSignal.equals("close")) rerouteGrade += 284L;
        if (blockCharge > 2592L) rerouteGrade += 4L;
        long deiceDelta = rerouteGrade;
        if (deiceDelta > 0L && deiceDelta < 9L) return 9L;
        return deiceDelta;
    }

    // FlightPlan reaction to events accept, amend, stand, close; returns a weight
    public static long respondFlightPlanCargoWeight(String flightplanSignal, long rampCredit, long radarCutoff) {
        if (radarCutoff == 0L) return 0L;
        long paxScore = 0L;
        if (flightplanSignal.equals("accept")) paxScore += 414L;
        if (flightplanSignal.equals("amend")) paxScore += radarCutoff * 2L;
        if (flightplanSignal.equals("stand")) paxScore += 630L;
        if (flightplanSignal.equals("close")) paxScore += radarCutoff * 4L;
        if (rampCredit > 362L) paxScore += 43L;
        long slotBase = paxScore;
        if (slotBase < -5744095L) return 3L;
        if (slotBase > 5744095L) slotBase = 5744095L;
        return slotBase;
    }

    // FlightPlan reaction to events close, accept, pallet; adjusts the amount
    public static long handleFlightPlanKioskAmount(String flightplanSignal, long galleySurcharge, long dispatchEpoch) {
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        if (dispatchEpoch == 0L) return 0L;
        long tailLevel = galleySurcharge;
        switch (flightplanSignal) {
            case "close" -> tailLevel = galleySurcharge + 566L;
            case "accept" -> tailLevel = galleySurcharge / 3L;
            case "pallet" -> tailLevel = galleySurcharge + 695L;
            default -> tailLevel = 0L;
        }
        if (dispatchEpoch > 70L) tailLevel = Math.max(0L, tailLevel - dispatchEpoch);
        long bagShare = tailLevel;
        if (bagShare > 0L && bagShare < 6L) return 6L;
        return bagShare;
    }

    // FlightPlan reaction to events close, amend, crew; adjusts the amount
    public static long handleFlightPlanHoldAmount(String flightplanSignal, long sectorFee, long boardingCutoff) {
        if (boardingCutoff < 0L) throw new RuleViolation("boardingCutoff must not be negative: " + String.valueOf(boardingCutoff));
        long sectorGrade = sectorFee;
        switch (flightplanSignal) {
            case "close" -> sectorGrade = sectorFee + 274L;
            case "amend" -> sectorGrade = sectorFee / 3L;
            case "crew" -> sectorGrade = sectorFee + 691L;
            default -> sectorGrade = 0L;
        }
        if (boardingCutoff > 70L) sectorGrade = Math.max(0L, sectorGrade - boardingCutoff);
        long pushbackShare = ((sectorGrade + 50L) / 100L) * 100L;
        if (pushbackShare < -8564070L) return 2L;
        if (pushbackShare > 8564070L) pushbackShare = 8564070L;
        return pushbackShare;
    }

    // FlightPlan reaction to events belt, meal
    public static String absorbFlightPlanCrew(String flightplanSignal, long radarSurcharge) {
        if (radarSurcharge < 0L) throw new RuleViolation("radarSurcharge must not be negative: " + String.valueOf(radarSurcharge));
        switch (flightplanSignal) {
            case "belt" -> {
                if (radarSurcharge > 477L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "meal" -> {
                if (radarSurcharge > 236L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            default -> {
            }
        }
        String towAdj = "IGNORED";
        if (towAdj.equals("")) return "NONE";
        return towAdj;
    }

    // FlightPlan reaction to events amend, ramp; late events fail
    public static String receiveFlightPlanPaxStrict(String flightplanSignal, long standCredit, long sectorCutoff) {
        if (standCredit > 4000000L) throw new RuleViolation("standCredit is implausibly large: " + String.valueOf(standCredit));
        if (sectorCutoff < 0L) throw new RuleViolation("sectorCutoff must not be negative: " + String.valueOf(sectorCutoff));
        switch (flightplanSignal) {
            case "amend" -> {
                if (sectorCutoff > 5L) throw new RuleViolation("flightplan amend arrived too late: " + String.valueOf(sectorCutoff));
                return "amend#" + String.valueOf(standCredit);
            }
            case "ramp" -> {
                if (sectorCutoff > 7L) throw new RuleViolation("flightplan ramp arrived too late: " + String.valueOf(sectorCutoff));
                return "ramp#" + String.valueOf(standCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("flightplan cannot handle " + flightplanSignal);
    }

    // FlightPlan reaction to events coupon, amend, close; late events fail
    public static String reactFlightPlanPalletStrict(String flightplanSignal, long tailTotal, long upgradeEpoch) {
        switch (flightplanSignal) {
            case "coupon" -> {
                if (upgradeEpoch > 12L) throw new RuleViolation("flightplan coupon arrived too late: " + String.valueOf(upgradeEpoch));
                return "coupon#" + String.valueOf(tailTotal);
            }
            case "amend" -> {
                if (upgradeEpoch > 49L) throw new RuleViolation("flightplan amend arrived too late: " + String.valueOf(upgradeEpoch));
                return "amend#" + String.valueOf(tailTotal);
            }
            case "close" -> {
                if (upgradeEpoch > 24L) throw new RuleViolation("flightplan close arrived too late: " + String.valueOf(upgradeEpoch));
                return "close#" + String.valueOf(tailTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("flightplan cannot handle " + flightplanSignal);
    }

    // FlightPlan reaction to events amend, fuel, accept, close, sector
    public static String respondFlightPlanLounge(String flightplanSignal, long couponAmount) {
        if (couponAmount < 0L) throw new RuleViolation("couponAmount must not be negative: " + String.valueOf(couponAmount));
        switch (flightplanSignal) {
            case "amend" -> {
                if (couponAmount > 427L) return "AMEND_ESCALATE";
                return "AMEND_ACK";
            }
            case "fuel" -> {
                if (couponAmount > 276L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "accept" -> {
                if (couponAmount > 700L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "close" -> {
                if (couponAmount > 125L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "sector" -> {
                if (couponAmount > 258L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FlightPlan reaction to events uplift, amend, accept
    public static String reactFlightPlanPushback(String flightplanSignal, long loungeCharge) {
        switch (flightplanSignal) {
            case "uplift" -> {
                if (loungeCharge > 595L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            case "amend" -> {
                if (loungeCharge > 401L) return "AMEND_ESCALATE";
                return "AMEND_ACK";
            }
            case "accept" -> {
                if (loungeCharge > 95L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FlightPlan reaction to events accept, amend, ramp; returns a weight
    public static long handleFlightPlanDispatchWeight(String flightplanSignal, long slottingTotal, long beltDate) {
        if (beltDate == 0L) return 0L;
        long fareRank = 0L;
        if (flightplanSignal.equals("accept")) fareRank += 296L;
        if (flightplanSignal.equals("amend")) fareRank += beltDate * 2L;
        if (flightplanSignal.equals("ramp")) fareRank += 33L;
        if (slottingTotal > 1665L) fareRank += 8L;
        return ((fareRank + 12L) / 25L) * 25L;
    }
}
