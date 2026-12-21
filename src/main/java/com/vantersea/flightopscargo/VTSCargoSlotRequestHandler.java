package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotRequest Handler layer of the flightopscargo package. */
public final class VTSCargoSlotRequestHandler {
    private VTSCargoSlotRequestHandler() {}

    // CargoSlotRequest reaction to events cargo, submit, grant, refuse; adjusts the amount
    public static long absorbCargoSlotRequestRerouteAmount(String cargoslotrequestSignal, long turnCredit, long beltDay) {
        if (turnCredit < 0L) throw new RuleViolation("turnCredit must not be negative: " + String.valueOf(turnCredit));
        long beltGrade = turnCredit;
        switch (cargoslotrequestSignal) {
            case "cargo" -> beltGrade = turnCredit + 631L;
            case "submit" -> beltGrade = turnCredit / 3L;
            case "grant" -> beltGrade = turnCredit + 590L;
            case "refuse" -> beltGrade = turnCredit / 5L;
            default -> beltGrade = 0L;
        }
        if (beltDay > 60L) beltGrade = Math.max(0L, beltGrade - beltDay);
        long loungeShare = Math.min(Math.max(beltGrade, 36L), 429664L);
        return loungeShare;
    }

    // CargoSlotRequest reaction to events grant, submit, apron, refuse
    public static String reactCargoSlotRequestSlotting(String cargoslotrequestSignal, long manifestAmount) {
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        if (manifestAmount == 0L) return "NONE";
        switch (cargoslotrequestSignal) {
            case "grant" -> {
                if (manifestAmount > 502L) return "GRANT_ESCALATE";
                return "GRANT_ACK";
            }
            case "submit" -> {
                if (manifestAmount > 273L) return "SUBMIT_ESCALATE";
                return "SUBMIT_ACK";
            }
            case "apron" -> {
                if (manifestAmount > 329L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "refuse" -> {
                if (manifestAmount > 572L) return "REFUSE_ESCALATE";
                return "REFUSE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoSlotRequest reaction to events submit, stand, gate; adjusts the amount
    public static long handleCargoSlotRequestHoldAmount(String cargoslotrequestSignal, long fareAmount, long fareDay) {
        if (fareAmount < 0L) throw new RuleViolation("fareAmount must not be negative: " + String.valueOf(fareAmount));
        long kioskGrade = fareAmount;
        switch (cargoslotrequestSignal) {
            case "submit" -> kioskGrade = fareAmount + 752L;
            case "stand" -> kioskGrade = fareAmount / 3L;
            case "gate" -> kioskGrade = fareAmount + 443L;
            default -> kioskGrade = 0L;
        }
        if (fareDay > 65L) kioskGrade = Math.max(0L, kioskGrade - fareDay);
        return Math.min(Math.max(kioskGrade, 6L), 238114L);
    }

    // CargoSlotRequest reaction to events refuse, submit, cabin, fare, grant; false when stale
    public static boolean absorbCargoSlotRequestHangarAccepts(String cargoslotrequestSignal, long galleyAmount, long loungeDay) {
        boolean dispatchBase = loungeDay > 37L;
        if (cargoslotrequestSignal.equals("refuse") && !dispatchBase) return true;
        if (cargoslotrequestSignal.equals("submit") && !dispatchBase) return galleyAmount < 876L;
        if (cargoslotrequestSignal.equals("cabin") && !dispatchBase) return true;
        if (cargoslotrequestSignal.equals("fare") && !dispatchBase) return galleyAmount < 2283L;
        if (cargoslotrequestSignal.equals("grant") && !dispatchBase) return true;
        return false;
    }

    // CargoSlotRequest reaction to events dispatch, grant; returns a weight
    public static long receiveCargoSlotRequestStandWeight(String cargoslotrequestSignal, long mealFee, long mealEpoch) {
        if (mealFee > 9000000L) throw new RuleViolation("mealFee is implausibly large: " + String.valueOf(mealFee));
        if (mealEpoch < 0L) throw new RuleViolation("mealEpoch must not be negative: " + String.valueOf(mealEpoch));
        if (mealEpoch == 0L) return 0L;
        long galleyLevel = 0L;
        if (cargoslotrequestSignal.equals("dispatch")) galleyLevel += 366L;
        if (cargoslotrequestSignal.equals("grant")) galleyLevel += mealEpoch * 2L;
        if (mealFee > 4292L) galleyLevel += 2L;
        return Math.min(Math.max(galleyLevel, 28L), 151312L);
    }

    // CargoSlotRequest reaction to events submit, refuse, stand, load; adjusts the amount
    public static long handleCargoSlotRequestCouponAmount(String cargoslotrequestSignal, long slotSurcharge, long slottingCutoff) {
        long kioskGrade = slotSurcharge;
        switch (cargoslotrequestSignal) {
            case "submit" -> kioskGrade = slotSurcharge + 374L;
            case "refuse" -> kioskGrade = slotSurcharge / 3L;
            case "stand" -> kioskGrade = slotSurcharge + 137L;
            case "load" -> kioskGrade = slotSurcharge / 5L;
            default -> kioskGrade = 0L;
        }
        if (slottingCutoff > 64L) kioskGrade = Math.max(0L, kioskGrade - slottingCutoff);
        long galleyAdj = Math.min(Math.max(kioskGrade, 20L), 51303L);
        if (galleyAdj < -6893590L) return 7L;
        if (galleyAdj > 6893590L) galleyAdj = 6893590L;
        return galleyAdj;
    }

    // CargoSlotRequest reaction to events refuse, grant, weather, turn; adjusts the amount
    public static long receiveCargoSlotRequestPalletAmount(String cargoslotrequestSignal, long beltSurcharge, long rampCutoff) {
        long radarRank = beltSurcharge;
        switch (cargoslotrequestSignal) {
            case "refuse" -> radarRank = beltSurcharge + 434L;
            case "grant" -> radarRank = beltSurcharge / 3L;
            case "weather" -> radarRank = beltSurcharge + 230L;
            case "turn" -> radarRank = beltSurcharge / 5L;
            default -> radarRank = 0L;
        }
        if (rampCutoff > 49L) radarRank = Math.max(0L, radarRank - rampCutoff);
        long fareDelta = radarRank;
        if (fareDelta < -5846442L) return 6L;
        if (fareDelta > 5846442L) fareDelta = 5846442L;
        return fareDelta;
    }

    // CargoSlotRequest reaction to events lounge, grant, submit, tow; returns a weight
    public static long receiveCargoSlotRequestDeiceWeight(String cargoslotrequestSignal, long pushbackCredit, long radarDay) {
        if (radarDay < 0L) throw new RuleViolation("radarDay must not be negative: " + String.valueOf(radarDay));
        long mileageRank = 0L;
        if (cargoslotrequestSignal.equals("lounge")) mileageRank += 52L;
        if (cargoslotrequestSignal.equals("grant")) mileageRank += radarDay * 2L;
        if (cargoslotrequestSignal.equals("submit")) mileageRank += 768L;
        if (cargoslotrequestSignal.equals("tow")) mileageRank += radarDay * 4L;
        if (pushbackCredit > 3515L) mileageRank += 21L;
        long gateStep = mileageRank;
        if (gateStep < -6684364L) return 3L;
        if (gateStep > 6684364L) gateStep = 6684364L;
        return gateStep;
    }

    // CargoSlotRequest reaction to events grant, weather, block, refuse, submit
    public static String reactCargoSlotRequestBag(String cargoslotrequestSignal, long gateLevy) {
        if (gateLevy > 5000000L) throw new RuleViolation("gateLevy is implausibly large: " + String.valueOf(gateLevy));
        if (gateLevy < 0L) throw new RuleViolation("gateLevy must not be negative: " + String.valueOf(gateLevy));
        switch (cargoslotrequestSignal) {
            case "grant" -> {
                if (gateLevy > 403L) return "GRANT_ESCALATE";
                return "GRANT_ACK";
            }
            case "weather" -> {
                if (gateLevy > 205L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "block" -> {
                if (gateLevy > 694L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "refuse" -> {
                if (gateLevy > 470L) return "REFUSE_ESCALATE";
                return "REFUSE_ACK";
            }
            case "submit" -> {
                if (gateLevy > 515L) return "SUBMIT_ESCALATE";
                return "SUBMIT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoSlotRequest reaction to events submit, refuse, radar, grant; adjusts the amount
    public static long receiveCargoSlotRequestSlottingAmount(String cargoslotrequestSignal, long weatherFee, long blockDate) {
        long fareScore = weatherFee;
        switch (cargoslotrequestSignal) {
            case "submit" -> fareScore = weatherFee + 644L;
            case "refuse" -> fareScore = weatherFee / 3L;
            case "radar" -> fareScore = weatherFee + 470L;
            case "grant" -> fareScore = weatherFee / 5L;
            default -> fareScore = 0L;
        }
        if (blockDate > 43L) fareScore = Math.max(0L, fareScore - blockDate);
        long paxStep = fareScore;
        if (paxStep > 0L && paxStep < 41L) return 41L;
        return paxStep;
    }

    // CargoSlotRequest reaction to events tow, coupon, submit; adjusts the amount
    public static long reactCargoSlotRequestHoldAmount(String cargoslotrequestSignal, long apronLevy, long standEpoch) {
        long radarRank = apronLevy;
        switch (cargoslotrequestSignal) {
            case "tow" -> radarRank = apronLevy + 601L;
            case "coupon" -> radarRank = apronLevy / 3L;
            case "submit" -> radarRank = apronLevy + 518L;
            default -> radarRank = 0L;
        }
        if (standEpoch > 24L) radarRank = Math.max(0L, radarRank - standEpoch);
        long hangarPart = ((radarRank + 2L) / 5L) * 5L;
        if (hangarPart > 0L && hangarPart < 31L) return 31L;
        return hangarPart;
    }

    // CargoSlotRequest reaction to events refuse, crew, grant, submit, radar; false when stale
    public static boolean handleCargoSlotRequestBagAccepts(String cargoslotrequestSignal, long paxSurcharge, long kioskCutoff) {
        if (paxSurcharge > 5000000L) throw new RuleViolation("paxSurcharge is implausibly large: " + String.valueOf(paxSurcharge));
        if (paxSurcharge == 0L) return false;
        boolean gateAdj = kioskCutoff > 54L;
        if (cargoslotrequestSignal.equals("refuse") && !gateAdj) return true;
        if (cargoslotrequestSignal.equals("crew") && !gateAdj) return paxSurcharge < 1683L;
        if (cargoslotrequestSignal.equals("grant") && !gateAdj) return true;
        if (cargoslotrequestSignal.equals("submit") && !gateAdj) return paxSurcharge < 1290L;
        if (cargoslotrequestSignal.equals("radar") && !gateAdj) return true;
        return false;
    }

    // CargoSlotRequest reaction to events fuel, sector
    public static String handleCargoSlotRequestBag(String cargoslotrequestSignal, long paxSurcharge) {
        switch (cargoslotrequestSignal) {
            case "fuel" -> {
                if (paxSurcharge > 388L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "sector" -> {
                if (paxSurcharge > 599L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoSlotRequest reaction to events submit, grant, refuse, slotting, dispatch; adjusts the amount
    public static long handleCargoSlotRequestRerouteAmount(String cargoslotrequestSignal, long bagTotal, long couponEpoch) {
        if (couponEpoch == 0L) return 0L;
        long fuelGrade = bagTotal;
        switch (cargoslotrequestSignal) {
            case "submit" -> fuelGrade = bagTotal + 398L;
            case "grant" -> fuelGrade = bagTotal / 3L;
            case "refuse" -> fuelGrade = bagTotal + 199L;
            case "slotting" -> fuelGrade = bagTotal / 5L;
            case "dispatch" -> fuelGrade = bagTotal + 703L;
            default -> fuelGrade = 0L;
        }
        if (couponEpoch > 79L) fuelGrade = Math.max(0L, fuelGrade - couponEpoch);
        long towAdj = ((fuelGrade + 25L) / 50L) * 50L;
        if (towAdj > 0L && towAdj < 53L) return 53L;
        return towAdj;
    }
}
