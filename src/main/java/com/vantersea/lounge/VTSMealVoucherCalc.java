package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher Calc layer of the lounge package. */
public final class VTSMealVoucherCalc {
    private VTSMealVoucherCalc() {}

    // MealVoucher: yield per passenger mile for mealvoucher
    public static double yieldPerMileMealVoucherWeather(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 233276.0);
    }

    // MealVoucher: excess baggage fee for mealvoucher
    public static double bagExcessFeeMealVoucherPax(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // MealVoucher: yield per passenger mile for mealvoucher
    public static double yieldPerMileMealVoucherSector(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 304484.0);
    }

    // MealVoucher: yield per passenger mile for mealvoucher
    public static double yieldPerMileMealVoucherCoupon(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // MealVoucher: excess baggage fee for mealvoucher
    public static double bagExcessFeeMealVoucherTaxi(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // MealVoucher: de-icing fluid need for mealvoucher
    public static double deiceFluidLitresMealVoucherWeather(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // MealVoucher: reserve fuel rule for mealvoucher
    public static double reserveFuelKgMealVoucherLounge(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // MealVoucher: crew duty hours for mealvoucher
    public static double crewDutyHoursMealVoucherBoarding(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 123081.0);
    }

    // MealVoucher: delay compensation for mealvoucher
    public static double delayCompensationMealVoucherTaxi(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 6.0);
    }

    // MealVoucher: trip fuel from burn and taxi rates for mealvoucher
    public static double tripFuelKgMealVoucherLounge(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // MealVoucher: turnaround buffer for mealvoucher
    public static double turnBufferMinMealVoucherGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // MealVoucher: crew duty hours for mealvoucher
    public static double crewDutyHoursMealVoucherMeal(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 87142.0);
    }

    // MealVoucher: excess baggage fee for mealvoucher
    public static double bagExcessFeeMealVoucherHold(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // MealVoucher: reserve fuel rule for mealvoucher
    public static double reserveFuelKgMealVoucherTow(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 8.0);
    }

    // MealVoucher: crew duty hours for mealvoucher
    public static double crewDutyHoursMealVoucherKiosk(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // MealVoucher: de-icing fluid need for mealvoucher
    public static double deiceFluidLitresMealVoucherLoad(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // MealVoucher: ancillary revenue share for mealvoucher
    public static double ancillaryShareMealVoucherUpgrade(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }
}
