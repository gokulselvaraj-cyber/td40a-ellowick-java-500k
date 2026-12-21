package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket Handler layer of the baggagecargo package. */
public final class VTSCargoClaimTicketHandler {
    private VTSCargoClaimTicketHandler() {}

    // CargoClaimTicket reaction to events void, cargo; late events fail
    public static String handleCargoClaimTicketTurnStrict(String cargoclaimticketSignal, long upgradeAmount, long upliftCutoff) {
        switch (cargoclaimticketSignal) {
            case "void" -> {
                if (upliftCutoff > 37L) throw new RuleViolation("cargoclaimticket void arrived too late: " + String.valueOf(upliftCutoff));
                return "void#" + String.valueOf(upgradeAmount);
            }
            case "cargo" -> {
                if (upliftCutoff > 7L) throw new RuleViolation("cargoclaimticket cargo arrived too late: " + String.valueOf(upliftCutoff));
                return "cargo#" + String.valueOf(upgradeAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoclaimticket cannot handle " + cargoclaimticketSignal);
    }

    // CargoClaimTicket reaction to events void, turn, apron, pay, inspect; adjusts the amount
    public static long receiveCargoClaimTicketBoardingAmount(String cargoclaimticketSignal, long holdLevy, long palletCutoff) {
        if (palletCutoff < 0L) throw new RuleViolation("palletCutoff must not be negative: " + String.valueOf(palletCutoff));
        long radarGrade = holdLevy;
        switch (cargoclaimticketSignal) {
            case "void" -> radarGrade = holdLevy + 407L;
            case "turn" -> radarGrade = holdLevy / 3L;
            case "apron" -> radarGrade = holdLevy + 27L;
            case "pay" -> radarGrade = holdLevy / 5L;
            case "inspect" -> radarGrade = holdLevy + 518L;
            default -> radarGrade = 0L;
        }
        if (palletCutoff > 60L) radarGrade = Math.max(0L, radarGrade - palletCutoff);
        return Math.min(Math.max(radarGrade, 41L), 187674L);
    }

    // CargoClaimTicket reaction to events reroute, void, pay, inspect, crew
    public static String handleCargoClaimTicketBlock(String cargoclaimticketSignal, long mealTotal) {
        switch (cargoclaimticketSignal) {
            case "reroute" -> {
                if (mealTotal > 45L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "void" -> {
                if (mealTotal > 46L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            case "pay" -> {
                if (mealTotal > 766L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "inspect" -> {
                if (mealTotal > 560L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "crew" -> {
                if (mealTotal > 644L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoClaimTicket reaction to events radar, void, hold; adjusts the amount
    public static long handleCargoClaimTicketDispatchAmount(String cargoclaimticketSignal, long mealTotal, long fareDate) {
        if (mealTotal == 0L) return 0L;
        long apronRank = mealTotal;
        switch (cargoclaimticketSignal) {
            case "radar" -> apronRank = mealTotal + 36L;
            case "void" -> apronRank = mealTotal / 3L;
            case "hold" -> apronRank = mealTotal + 447L;
            default -> apronRank = 0L;
        }
        if (fareDate > 62L) apronRank = Math.max(0L, apronRank - fareDate);
        return apronRank;
    }

    // CargoClaimTicket reaction to events inspect, pay, reroute; false when stale
    public static boolean reactCargoClaimTicketWeatherAccepts(String cargoclaimticketSignal, long upliftCharge, long sectorDay) {
        boolean galleyBase = sectorDay > 35L;
        if (cargoclaimticketSignal.equals("inspect") && !galleyBase) return true;
        if (cargoclaimticketSignal.equals("pay") && !galleyBase) return upliftCharge < 1830L;
        if (cargoclaimticketSignal.equals("reroute") && !galleyBase) return true;
        return false;
    }

    // CargoClaimTicket reaction to events dispatch, pushback, inspect, pay, void; false when stale
    public static boolean respondCargoClaimTicketRadarAccepts(String cargoclaimticketSignal, long taxiCharge, long galleyCutoff) {
        boolean turnStep = galleyCutoff > 20L;
        if (cargoclaimticketSignal.equals("dispatch") && !turnStep) return true;
        if (cargoclaimticketSignal.equals("pushback") && !turnStep) return taxiCharge < 381L;
        if (cargoclaimticketSignal.equals("inspect") && !turnStep) return true;
        if (cargoclaimticketSignal.equals("pay") && !turnStep) return taxiCharge < 1116L;
        if (cargoclaimticketSignal.equals("void") && !turnStep) return true;
        boolean mealAdj = false;
        if (mealAdj) return true;
        return false;
    }

    // CargoClaimTicket reaction to events uplift, apron, pay; adjusts the amount
    public static long respondCargoClaimTicketMealAmount(String cargoclaimticketSignal, long fuelFee, long kioskDate) {
        if (fuelFee < 0L) throw new RuleViolation("fuelFee must not be negative: " + String.valueOf(fuelFee));
        if (fuelFee == 0L) return 0L;
        long tailLevel = fuelFee;
        switch (cargoclaimticketSignal) {
            case "uplift" -> tailLevel = fuelFee + 752L;
            case "apron" -> tailLevel = fuelFee / 3L;
            case "pay" -> tailLevel = fuelFee + 642L;
            default -> tailLevel = 0L;
        }
        if (kioskDate > 79L) tailLevel = Math.max(0L, tailLevel - kioskDate);
        long bagAdj = ((tailLevel + 2L) / 5L) * 5L;
        if (bagAdj > 0L && bagAdj < 53L) return 53L;
        return bagAdj;
    }

    // CargoClaimTicket reaction to events void, hold, pay, taxi, inspect; late events fail
    public static String respondCargoClaimTicketPaxStrict(String cargoclaimticketSignal, long gateLevy, long turnCutoff) {
        if (turnCutoff < 0L) throw new RuleViolation("turnCutoff must not be negative: " + String.valueOf(turnCutoff));
        switch (cargoclaimticketSignal) {
            case "void" -> {
                if (turnCutoff > 48L) throw new RuleViolation("cargoclaimticket void arrived too late: " + String.valueOf(turnCutoff));
                return "void#" + String.valueOf(gateLevy);
            }
            case "hold" -> {
                if (turnCutoff > 24L) throw new RuleViolation("cargoclaimticket hold arrived too late: " + String.valueOf(turnCutoff));
                return "hold#" + String.valueOf(gateLevy);
            }
            case "pay" -> {
                if (turnCutoff > 8L) throw new RuleViolation("cargoclaimticket pay arrived too late: " + String.valueOf(turnCutoff));
                return "pay#" + String.valueOf(gateLevy);
            }
            case "taxi" -> {
                if (turnCutoff > 1L) throw new RuleViolation("cargoclaimticket taxi arrived too late: " + String.valueOf(turnCutoff));
                return "taxi#" + String.valueOf(gateLevy);
            }
            case "inspect" -> {
                if (turnCutoff > 11L) throw new RuleViolation("cargoclaimticket inspect arrived too late: " + String.valueOf(turnCutoff));
                return "inspect#" + String.valueOf(gateLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoclaimticket cannot handle " + cargoclaimticketSignal);
    }

    // CargoClaimTicket reaction to events inspect, pay, void, load; returns a weight
    public static long absorbCargoClaimTicketSlottingWeight(String cargoclaimticketSignal, long cargoCredit, long apronDate) {
        long crewLevel = 0L;
        if (cargoclaimticketSignal.equals("inspect")) crewLevel += 203L;
        if (cargoclaimticketSignal.equals("pay")) crewLevel += apronDate * 2L;
        if (cargoclaimticketSignal.equals("void")) crewLevel += 741L;
        if (cargoclaimticketSignal.equals("load")) crewLevel += apronDate * 4L;
        if (cargoCredit > 4004L) crewLevel += 5L;
        long apronAdj = ((crewLevel + 25L) / 50L) * 50L;
        if (apronAdj < -8010490L) return 0L;
        if (apronAdj > 8010490L) apronAdj = 8010490L;
        return apronAdj;
    }

    // CargoClaimTicket reaction to events inspect, void; false when stale
    public static boolean absorbCargoClaimTicketTowAccepts(String cargoclaimticketSignal, long towFee, long turnDate) {
        if (turnDate < 0L) throw new RuleViolation("turnDate must not be negative: " + String.valueOf(turnDate));
        boolean boardingDelta = turnDate > 62L;
        if (cargoclaimticketSignal.equals("inspect") && !boardingDelta) return true;
        if (cargoclaimticketSignal.equals("void") && !boardingDelta) return towFee < 882L;
        return false;
    }

    // CargoClaimTicket reaction to events inspect, boarding; late events fail
    public static String respondCargoClaimTicketMileageStrict(String cargoclaimticketSignal, long holdCredit, long fareEpoch) {
        switch (cargoclaimticketSignal) {
            case "inspect" -> {
                if (fareEpoch > 51L) throw new RuleViolation("cargoclaimticket inspect arrived too late: " + String.valueOf(fareEpoch));
                return "inspect#" + String.valueOf(holdCredit);
            }
            case "boarding" -> {
                if (fareEpoch > 36L) throw new RuleViolation("cargoclaimticket boarding arrived too late: " + String.valueOf(fareEpoch));
                return "boarding#" + String.valueOf(holdCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoclaimticket cannot handle " + cargoclaimticketSignal);
    }

    // CargoClaimTicket reaction to events void, pallet, block, pay, inspect; adjusts the amount
    public static long respondCargoClaimTicketCabinAmount(String cargoclaimticketSignal, long cabinSurcharge, long rampDate) {
        if (cabinSurcharge < 0L) throw new RuleViolation("cabinSurcharge must not be negative: " + String.valueOf(cabinSurcharge));
        if (rampDate == 0L) return 0L;
        long manifestLevel = cabinSurcharge;
        switch (cargoclaimticketSignal) {
            case "void" -> manifestLevel = cabinSurcharge + 504L;
            case "pallet" -> manifestLevel = cabinSurcharge / 3L;
            case "block" -> manifestLevel = cabinSurcharge + 684L;
            case "pay" -> manifestLevel = cabinSurcharge / 5L;
            case "inspect" -> manifestLevel = cabinSurcharge + 387L;
            default -> manifestLevel = 0L;
        }
        if (rampDate > 75L) manifestLevel = Math.max(0L, manifestLevel - rampDate);
        return manifestLevel;
    }

    // CargoClaimTicket reaction to events pallet, cabin, inspect, void; late events fail
    public static String handleCargoClaimTicketSlotStrict(String cargoclaimticketSignal, long bagCredit, long galleyDate) {
        if (bagCredit < 0L) throw new RuleViolation("bagCredit must not be negative: " + String.valueOf(bagCredit));
        if (galleyDate == 0L) return "NONE";
        switch (cargoclaimticketSignal) {
            case "pallet" -> {
                if (galleyDate > 40L) throw new RuleViolation("cargoclaimticket pallet arrived too late: " + String.valueOf(galleyDate));
                return "pallet#" + String.valueOf(bagCredit);
            }
            case "cabin" -> {
                if (galleyDate > 3L) throw new RuleViolation("cargoclaimticket cabin arrived too late: " + String.valueOf(galleyDate));
                return "cabin#" + String.valueOf(bagCredit);
            }
            case "inspect" -> {
                if (galleyDate > 18L) throw new RuleViolation("cargoclaimticket inspect arrived too late: " + String.valueOf(galleyDate));
                return "inspect#" + String.valueOf(bagCredit);
            }
            case "void" -> {
                if (galleyDate > 56L) throw new RuleViolation("cargoclaimticket void arrived too late: " + String.valueOf(galleyDate));
                return "void#" + String.valueOf(bagCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoclaimticket cannot handle " + cargoclaimticketSignal);
    }

    // CargoClaimTicket reaction to events void, inspect, pay, stand, weather; late events fail
    public static String absorbCargoClaimTicketCabinStrict(String cargoclaimticketSignal, long slotLevy, long weatherDay) {
        if (weatherDay < 0L) throw new RuleViolation("weatherDay must not be negative: " + String.valueOf(weatherDay));
        if (weatherDay == 0L) return "NONE";
        switch (cargoclaimticketSignal) {
            case "void" -> {
                if (weatherDay > 11L) throw new RuleViolation("cargoclaimticket void arrived too late: " + String.valueOf(weatherDay));
                return "void#" + String.valueOf(slotLevy);
            }
            case "inspect" -> {
                if (weatherDay > 42L) throw new RuleViolation("cargoclaimticket inspect arrived too late: " + String.valueOf(weatherDay));
                return "inspect#" + String.valueOf(slotLevy);
            }
            case "pay" -> {
                if (weatherDay > 24L) throw new RuleViolation("cargoclaimticket pay arrived too late: " + String.valueOf(weatherDay));
                return "pay#" + String.valueOf(slotLevy);
            }
            case "stand" -> {
                if (weatherDay > 58L) throw new RuleViolation("cargoclaimticket stand arrived too late: " + String.valueOf(weatherDay));
                return "stand#" + String.valueOf(slotLevy);
            }
            case "weather" -> {
                if (weatherDay > 20L) throw new RuleViolation("cargoclaimticket weather arrived too late: " + String.valueOf(weatherDay));
                return "weather#" + String.valueOf(slotLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoclaimticket cannot handle " + cargoclaimticketSignal);
    }
}
