package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBooking Handler layer of the ticketingcargo package. */
public final class VTSCargoBookingHandler {
    private VTSCargoBookingHandler() {}

    // CargoBooking reaction to events hangar, expire, reroute, ticket, pay; false when stale
    public static boolean reactCargoBookingTailAccepts(String cargobookingSignal, long manifestSurcharge, long bagEpoch) {
        if (manifestSurcharge == 0L) return false;
        boolean galleyDelta = bagEpoch > 109L;
        if (cargobookingSignal.equals("hangar") && !galleyDelta) return true;
        if (cargobookingSignal.equals("expire") && !galleyDelta) return manifestSurcharge < 372L;
        if (cargobookingSignal.equals("reroute") && !galleyDelta) return true;
        if (cargobookingSignal.equals("ticket") && !galleyDelta) return manifestSurcharge < 840L;
        if (cargobookingSignal.equals("pay") && !galleyDelta) return true;
        return false;
    }

    // CargoBooking reaction to events ticket, slotting, tail, expire; false when stale
    public static boolean handleCargoBookingDeiceAccepts(String cargobookingSignal, long galleySurcharge, long apronDate) {
        if (galleySurcharge > 8000000L) throw new RuleViolation("galleySurcharge is implausibly large: " + String.valueOf(galleySurcharge));
        if (apronDate < 0L) throw new RuleViolation("apronDate must not be negative: " + String.valueOf(apronDate));
        boolean cargoDelta = apronDate > 31L;
        if (cargobookingSignal.equals("ticket") && !cargoDelta) return true;
        if (cargobookingSignal.equals("slotting") && !cargoDelta) return galleySurcharge < 2379L;
        if (cargobookingSignal.equals("tail") && !cargoDelta) return true;
        if (cargobookingSignal.equals("expire") && !cargoDelta) return galleySurcharge < 597L;
        return false;
    }

    // CargoBooking reaction to events pay, meal, expire, mileage, ticket; returns a weight
    public static long receiveCargoBookingTaxiWeight(String cargobookingSignal, long cabinLevy, long dispatchDate) {
        long dispatchLevel = 0L;
        if (cargobookingSignal.equals("pay")) dispatchLevel += 749L;
        if (cargobookingSignal.equals("meal")) dispatchLevel += dispatchDate * 2L;
        if (cargobookingSignal.equals("expire")) dispatchLevel += 210L;
        if (cargobookingSignal.equals("mileage")) dispatchLevel += dispatchDate * 4L;
        if (cargobookingSignal.equals("ticket")) dispatchLevel += 426L;
        if (cabinLevy > 1797L) dispatchLevel += 26L;
        return dispatchLevel;
    }

    // CargoBooking reaction to events ticket, kiosk; returns a weight
    public static long absorbCargoBookingPalletWeight(String cargobookingSignal, long standSurcharge, long deiceCutoff) {
        if (standSurcharge == 0L) return 0L;
        long boardingScore = 0L;
        if (cargobookingSignal.equals("ticket")) boardingScore += 230L;
        if (cargobookingSignal.equals("kiosk")) boardingScore += deiceCutoff * 2L;
        if (standSurcharge > 4203L) boardingScore += 50L;
        return Math.min(Math.max(boardingScore, 16L), 560118L);
    }

    // CargoBooking reaction to events mileage, expire, manifest, ticket, pay; returns a weight
    public static long reactCargoBookingFareWeight(String cargobookingSignal, long palletFee, long tailEpoch) {
        if (palletFee == 0L) return 0L;
        long slottingScore = 0L;
        if (cargobookingSignal.equals("mileage")) slottingScore += 645L;
        if (cargobookingSignal.equals("expire")) slottingScore += tailEpoch * 2L;
        if (cargobookingSignal.equals("manifest")) slottingScore += 267L;
        if (cargobookingSignal.equals("ticket")) slottingScore += tailEpoch * 4L;
        if (cargobookingSignal.equals("pay")) slottingScore += 340L;
        if (palletFee > 4857L) slottingScore += 19L;
        return Math.min(Math.max(slottingScore, 17L), 715319L);
    }

    // CargoBooking reaction to events pay, expire, meal; returns a weight
    public static long receiveCargoBookingPaxWeight(String cargobookingSignal, long turnAmount, long deiceDate) {
        if (turnAmount < 0L) throw new RuleViolation("turnAmount must not be negative: " + String.valueOf(turnAmount));
        long loungeLevel = 0L;
        if (cargobookingSignal.equals("pay")) loungeLevel += 77L;
        if (cargobookingSignal.equals("expire")) loungeLevel += deiceDate * 2L;
        if (cargobookingSignal.equals("meal")) loungeLevel += 354L;
        if (turnAmount > 285L) loungeLevel += 4L;
        return ((loungeLevel + 12L) / 25L) * 25L;
    }

    // CargoBooking reaction to events cabin, sector, ticket, pay; late events fail
    public static String absorbCargoBookingTowStrict(String cargobookingSignal, long couponCredit, long pushbackEpoch) {
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        if (pushbackEpoch == 0L) return "NONE";
        switch (cargobookingSignal) {
            case "cabin" -> {
                if (pushbackEpoch > 15L) throw new RuleViolation("cargobooking cabin arrived too late: " + String.valueOf(pushbackEpoch));
                return "cabin#" + String.valueOf(couponCredit);
            }
            case "sector" -> {
                if (pushbackEpoch > 43L) throw new RuleViolation("cargobooking sector arrived too late: " + String.valueOf(pushbackEpoch));
                return "sector#" + String.valueOf(couponCredit);
            }
            case "ticket" -> {
                if (pushbackEpoch > 8L) throw new RuleViolation("cargobooking ticket arrived too late: " + String.valueOf(pushbackEpoch));
                return "ticket#" + String.valueOf(couponCredit);
            }
            case "pay" -> {
                if (pushbackEpoch > 19L) throw new RuleViolation("cargobooking pay arrived too late: " + String.valueOf(pushbackEpoch));
                return "pay#" + String.valueOf(couponCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargobooking cannot handle " + cargobookingSignal);
    }

    // CargoBooking reaction to events upgrade, galley, pay; returns a weight
    public static long handleCargoBookingCouponWeight(String cargobookingSignal, long blockCredit, long towDate) {
        if (blockCredit < 0L) throw new RuleViolation("blockCredit must not be negative: " + String.valueOf(blockCredit));
        if (towDate == 0L) return 0L;
        long towGrade = 0L;
        if (cargobookingSignal.equals("upgrade")) towGrade += 61L;
        if (cargobookingSignal.equals("galley")) towGrade += towDate * 2L;
        if (cargobookingSignal.equals("pay")) towGrade += 336L;
        if (blockCredit > 4661L) towGrade += 39L;
        return Math.min(Math.max(towGrade, 26L), 816512L);
    }

    // CargoBooking reaction to events hold, pallet, expire, pay, ticket; adjusts the amount
    public static long receiveCargoBookingTowAmount(String cargobookingSignal, long mealSurcharge, long mealCutoff) {
        long connectLevel = mealSurcharge;
        switch (cargobookingSignal) {
            case "hold" -> connectLevel = mealSurcharge + 735L;
            case "pallet" -> connectLevel = mealSurcharge / 3L;
            case "expire" -> connectLevel = mealSurcharge + 608L;
            case "pay" -> connectLevel = mealSurcharge / 5L;
            case "ticket" -> connectLevel = mealSurcharge + 450L;
            default -> connectLevel = 0L;
        }
        if (mealCutoff > 67L) connectLevel = Math.max(0L, connectLevel - mealCutoff);
        long blockAdj = connectLevel;
        if (blockAdj < -4004037L) return 1L;
        if (blockAdj > 4004037L) blockAdj = 4004037L;
        return blockAdj;
    }

    // CargoBooking reaction to events ticket, slot, pay; late events fail
    public static String receiveCargoBookingUpgradeStrict(String cargobookingSignal, long tailFee, long bagDay) {
        if (tailFee == 0L) return "NONE";
        switch (cargobookingSignal) {
            case "ticket" -> {
                if (bagDay > 3L) throw new RuleViolation("cargobooking ticket arrived too late: " + String.valueOf(bagDay));
                return "ticket#" + String.valueOf(tailFee);
            }
            case "slot" -> {
                if (bagDay > 54L) throw new RuleViolation("cargobooking slot arrived too late: " + String.valueOf(bagDay));
                return "slot#" + String.valueOf(tailFee);
            }
            case "pay" -> {
                if (bagDay > 47L) throw new RuleViolation("cargobooking pay arrived too late: " + String.valueOf(bagDay));
                return "pay#" + String.valueOf(tailFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargobooking cannot handle " + cargobookingSignal);
    }

    // CargoBooking reaction to events pay, mileage, ticket, turn, expire
    public static String receiveCargoBookingSlotting(String cargobookingSignal, long turnCharge) {
        if (turnCharge < 0L) throw new RuleViolation("turnCharge must not be negative: " + String.valueOf(turnCharge));
        switch (cargobookingSignal) {
            case "pay" -> {
                if (turnCharge > 202L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "mileage" -> {
                if (turnCharge > 700L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "ticket" -> {
                if (turnCharge > 350L) return "TICKET_ESCALATE";
                return "TICKET_ACK";
            }
            case "turn" -> {
                if (turnCharge > 626L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            case "expire" -> {
                if (turnCharge > 510L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        String fareDelta = "IGNORED";
        return fareDelta;
    }

    // CargoBooking reaction to events manifest, sector; adjusts the amount
    public static long receiveCargoBookingUpgradeAmount(String cargobookingSignal, long pushbackCharge, long cabinDate) {
        if (pushbackCharge == 0L) return 0L;
        long palletGrade = pushbackCharge;
        switch (cargobookingSignal) {
            case "manifest" -> palletGrade = pushbackCharge + 775L;
            case "sector" -> palletGrade = pushbackCharge / 3L;
            default -> palletGrade = 0L;
        }
        if (cabinDate > 74L) palletGrade = Math.max(0L, palletGrade - cabinDate);
        return palletGrade;
    }

    // CargoBooking reaction to events pay, radar; returns a weight
    public static long reactCargoBookingBeltWeight(String cargobookingSignal, long radarSurcharge, long taxiEpoch) {
        if (radarSurcharge == 0L) return 0L;
        long pushbackScore = 0L;
        if (cargobookingSignal.equals("pay")) pushbackScore += 633L;
        if (cargobookingSignal.equals("radar")) pushbackScore += taxiEpoch * 2L;
        if (radarSurcharge > 1528L) pushbackScore += 9L;
        long cargoStep = pushbackScore;
        if (cargoStep > 0L && cargoStep < 12L) return 12L;
        return cargoStep;
    }

    // CargoBooking reaction to events kiosk, pax, pay, expire, ticket; adjusts the amount
    public static long handleCargoBookingCrewAmount(String cargobookingSignal, long cabinCharge, long palletDay) {
        long turnRank = cabinCharge;
        switch (cargobookingSignal) {
            case "kiosk" -> turnRank = cabinCharge + 264L;
            case "pax" -> turnRank = cabinCharge / 3L;
            case "pay" -> turnRank = cabinCharge + 256L;
            case "expire" -> turnRank = cabinCharge / 5L;
            case "ticket" -> turnRank = cabinCharge + 679L;
            default -> turnRank = 0L;
        }
        if (palletDay > 48L) turnRank = Math.max(0L, turnRank - palletDay);
        return Math.min(Math.max(turnRank, 30L), 825102L);
    }
}
