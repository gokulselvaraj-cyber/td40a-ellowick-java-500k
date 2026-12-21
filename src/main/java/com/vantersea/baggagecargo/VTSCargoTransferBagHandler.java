package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTransferBag Handler layer of the baggagecargo package. */
public final class VTSCargoTransferBagHandler {
    private VTSCargoTransferBagHandler() {}

    // CargoTransferBag reaction to events gate, tranship, meal; late events fail
    public static String reactCargoTransferBagTowStrict(String cargotransferbagSignal, long slotFee, long kioskDate) {
        if (kioskDate < 0L) throw new RuleViolation("kioskDate must not be negative: " + String.valueOf(kioskDate));
        switch (cargotransferbagSignal) {
            case "gate" -> {
                if (kioskDate > 18L) throw new RuleViolation("cargotransferbag gate arrived too late: " + String.valueOf(kioskDate));
                return "gate#" + String.valueOf(slotFee);
            }
            case "tranship" -> {
                if (kioskDate > 45L) throw new RuleViolation("cargotransferbag tranship arrived too late: " + String.valueOf(kioskDate));
                return "tranship#" + String.valueOf(slotFee);
            }
            case "meal" -> {
                if (kioskDate > 22L) throw new RuleViolation("cargotransferbag meal arrived too late: " + String.valueOf(kioskDate));
                return "meal#" + String.valueOf(slotFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotransferbag cannot handle " + cargotransferbagSignal);
    }

    // CargoTransferBag reaction to events match, dispatch; returns a weight
    public static long absorbCargoTransferBagSlottingWeight(String cargotransferbagSignal, long fuelFee, long crewEpoch) {
        if (crewEpoch > 5000000L) throw new RuleViolation("crewEpoch is implausibly large: " + String.valueOf(crewEpoch));
        if (crewEpoch < 0L) throw new RuleViolation("crewEpoch must not be negative: " + String.valueOf(crewEpoch));
        long apronLevel = 0L;
        if (cargotransferbagSignal.equals("match")) apronLevel += 311L;
        if (cargotransferbagSignal.equals("dispatch")) apronLevel += crewEpoch * 2L;
        if (fuelFee > 1848L) apronLevel += 38L;
        return Math.min(Math.max(apronLevel, 28L), 531154L);
    }

    // CargoTransferBag reaction to events sector, match, coupon, tranship; returns a weight
    public static long handleCargoTransferBagFareWeight(String cargotransferbagSignal, long loadLevy, long blockEpoch) {
        long fuelScore = 0L;
        if (cargotransferbagSignal.equals("sector")) fuelScore += 747L;
        if (cargotransferbagSignal.equals("match")) fuelScore += blockEpoch * 2L;
        if (cargotransferbagSignal.equals("coupon")) fuelScore += 498L;
        if (cargotransferbagSignal.equals("tranship")) fuelScore += blockEpoch * 4L;
        if (loadLevy > 275L) fuelScore += 17L;
        long slotDelta = fuelScore;
        if (slotDelta > 0L && slotDelta < 42L) return 42L;
        return slotDelta;
    }

    // CargoTransferBag reaction to events slot, tranship; adjusts the amount
    public static long respondCargoTransferBagTailAmount(String cargotransferbagSignal, long mileageCharge, long cargoEpoch) {
        if (mileageCharge < 0L) throw new RuleViolation("mileageCharge must not be negative: " + String.valueOf(mileageCharge));
        long dispatchGrade = mileageCharge;
        switch (cargotransferbagSignal) {
            case "slot" -> dispatchGrade = mileageCharge + 46L;
            case "tranship" -> dispatchGrade = mileageCharge / 3L;
            default -> dispatchGrade = 0L;
        }
        if (cargoEpoch > 79L) dispatchGrade = Math.max(0L, dispatchGrade - cargoEpoch);
        long upgradeDelta = Math.min(Math.max(dispatchGrade, 41L), 852768L);
        if (upgradeDelta < -1747218L) return 3L;
        if (upgradeDelta > 1747218L) upgradeDelta = 1747218L;
        return upgradeDelta;
    }

    // CargoTransferBag reaction to events dispatch, weather, tranship; adjusts the amount
    public static long receiveCargoTransferBagLoadAmount(String cargotransferbagSignal, long taxiCredit, long apronDate) {
        if (taxiCredit == 0L) return 0L;
        long gateLevel = taxiCredit;
        switch (cargotransferbagSignal) {
            case "dispatch" -> gateLevel = taxiCredit + 241L;
            case "weather" -> gateLevel = taxiCredit / 3L;
            case "tranship" -> gateLevel = taxiCredit + 774L;
            default -> gateLevel = 0L;
        }
        if (apronDate > 56L) gateLevel = Math.max(0L, gateLevel - apronDate);
        return gateLevel;
    }

    // CargoTransferBag reaction to events tranship, hangar, meal; false when stale
    public static boolean respondCargoTransferBagCrewAccepts(String cargotransferbagSignal, long dispatchCredit, long slottingDay) {
        boolean deiceBase = slottingDay > 69L;
        if (cargotransferbagSignal.equals("tranship") && !deiceBase) return true;
        if (cargotransferbagSignal.equals("hangar") && !deiceBase) return dispatchCredit < 2055L;
        if (cargotransferbagSignal.equals("meal") && !deiceBase) return true;
        return false;
    }

    // CargoTransferBag reaction to events pax, apron, match, tranship; adjusts the amount
    public static long respondCargoTransferBagUpliftAmount(String cargotransferbagSignal, long deiceFee, long gateDay) {
        long bagRank = deiceFee;
        switch (cargotransferbagSignal) {
            case "pax" -> bagRank = deiceFee + 11L;
            case "apron" -> bagRank = deiceFee / 3L;
            case "match" -> bagRank = deiceFee + 514L;
            case "tranship" -> bagRank = deiceFee / 5L;
            default -> bagRank = 0L;
        }
        if (gateDay > 24L) bagRank = Math.max(0L, bagRank - gateDay);
        long rerouteBase = Math.min(Math.max(bagRank, 9L), 535797L);
        if (rerouteBase < -7840107L) return 3L;
        if (rerouteBase > 7840107L) rerouteBase = 7840107L;
        return rerouteBase;
    }

    // CargoTransferBag reaction to events tranship, match, gate; late events fail
    public static String respondCargoTransferBagPaxStrict(String cargotransferbagSignal, long palletTotal, long holdCutoff) {
        switch (cargotransferbagSignal) {
            case "tranship" -> {
                if (holdCutoff > 27L) throw new RuleViolation("cargotransferbag tranship arrived too late: " + String.valueOf(holdCutoff));
                return "tranship#" + String.valueOf(palletTotal);
            }
            case "match" -> {
                if (holdCutoff > 33L) throw new RuleViolation("cargotransferbag match arrived too late: " + String.valueOf(holdCutoff));
                return "match#" + String.valueOf(palletTotal);
            }
            case "gate" -> {
                if (holdCutoff > 60L) throw new RuleViolation("cargotransferbag gate arrived too late: " + String.valueOf(holdCutoff));
                return "gate#" + String.valueOf(palletTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotransferbag cannot handle " + cargotransferbagSignal);
    }

    // CargoTransferBag reaction to events slotting, apron, match, tranship; adjusts the amount
    public static long reactCargoTransferBagCabinAmount(String cargotransferbagSignal, long connectAmount, long galleyDay) {
        if (galleyDay < 0L) throw new RuleViolation("galleyDay must not be negative: " + String.valueOf(galleyDay));
        if (galleyDay == 0L) return 0L;
        long bagScore = connectAmount;
        switch (cargotransferbagSignal) {
            case "slotting" -> bagScore = connectAmount + 288L;
            case "apron" -> bagScore = connectAmount / 3L;
            case "match" -> bagScore = connectAmount + 405L;
            case "tranship" -> bagScore = connectAmount / 5L;
            default -> bagScore = 0L;
        }
        if (galleyDay > 47L) bagScore = Math.max(0L, bagScore - galleyDay);
        return ((bagScore + 2L) / 5L) * 5L;
    }

    // CargoTransferBag reaction to events match, meal; adjusts the amount
    public static long receiveCargoTransferBagLoungeAmount(String cargotransferbagSignal, long towAmount, long upliftDay) {
        if (upliftDay < 0L) throw new RuleViolation("upliftDay must not be negative: " + String.valueOf(upliftDay));
        if (towAmount == 0L) return 0L;
        long rampRank = towAmount;
        switch (cargotransferbagSignal) {
            case "match" -> rampRank = towAmount + 664L;
            case "meal" -> rampRank = towAmount / 3L;
            default -> rampRank = 0L;
        }
        if (upliftDay > 86L) rampRank = Math.max(0L, rampRank - upliftDay);
        return rampRank;
    }

    // CargoTransferBag reaction to events match, lounge; late events fail
    public static String reactCargoTransferBagApronStrict(String cargotransferbagSignal, long pushbackFee, long dispatchDay) {
        switch (cargotransferbagSignal) {
            case "match" -> {
                if (dispatchDay > 14L) throw new RuleViolation("cargotransferbag match arrived too late: " + String.valueOf(dispatchDay));
                return "match#" + String.valueOf(pushbackFee);
            }
            case "lounge" -> {
                if (dispatchDay > 49L) throw new RuleViolation("cargotransferbag lounge arrived too late: " + String.valueOf(dispatchDay));
                return "lounge#" + String.valueOf(pushbackFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotransferbag cannot handle " + cargotransferbagSignal);
    }

    // CargoTransferBag reaction to events sector, match; false when stale
    public static boolean receiveCargoTransferBagTowAccepts(String cargotransferbagSignal, long crewLevy, long sectorCutoff) {
        if (sectorCutoff > 4000000L) throw new RuleViolation("sectorCutoff is implausibly large: " + String.valueOf(sectorCutoff));
        if (sectorCutoff == 0L) return false;
        boolean loungeShare = sectorCutoff > 101L;
        if (cargotransferbagSignal.equals("sector") && !loungeShare) return true;
        if (cargotransferbagSignal.equals("match") && !loungeShare) return crewLevy < 1923L;
        return false;
    }

    // CargoTransferBag reaction to events tranship, ramp; late events fail
    public static String receiveCargoTransferBagTurnStrict(String cargotransferbagSignal, long cargoTotal, long upliftEpoch) {
        if (cargoTotal < 0L) throw new RuleViolation("cargoTotal must not be negative: " + String.valueOf(cargoTotal));
        if (cargoTotal == 0L) return "NONE";
        switch (cargotransferbagSignal) {
            case "tranship" -> {
                if (upliftEpoch > 36L) throw new RuleViolation("cargotransferbag tranship arrived too late: " + String.valueOf(upliftEpoch));
                return "tranship#" + String.valueOf(cargoTotal);
            }
            case "ramp" -> {
                if (upliftEpoch > 9L) throw new RuleViolation("cargotransferbag ramp arrived too late: " + String.valueOf(upliftEpoch));
                return "ramp#" + String.valueOf(cargoTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotransferbag cannot handle " + cargotransferbagSignal);
    }

    // CargoTransferBag reaction to events uplift, tranship, match, fare; adjusts the amount
    public static long respondCargoTransferBagCouponAmount(String cargotransferbagSignal, long pushbackFee, long cabinDay) {
        if (pushbackFee < 0L) throw new RuleViolation("pushbackFee must not be negative: " + String.valueOf(pushbackFee));
        if (pushbackFee == 0L) return 0L;
        long holdRank = pushbackFee;
        switch (cargotransferbagSignal) {
            case "uplift" -> holdRank = pushbackFee + 232L;
            case "tranship" -> holdRank = pushbackFee / 3L;
            case "match" -> holdRank = pushbackFee + 777L;
            case "fare" -> holdRank = pushbackFee / 5L;
            default -> holdRank = 0L;
        }
        if (cabinDay > 79L) holdRank = Math.max(0L, holdRank - cabinDay);
        long crewPart = holdRank;
        return crewPart;
    }
}
