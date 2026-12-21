package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief Calc layer of the controlcargo package. */
public final class VTSCargoWeatherBriefCalc {
    private VTSCargoWeatherBriefCalc() {}

    // CargoWeatherBrief: delay compensation for cargoweatherbrief
    public static double delayCompensationCargoWeatherBriefLoad(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoWeatherBrief: de-icing fluid need for cargoweatherbrief
    public static double deiceFluidLitresCargoWeatherBriefLoad(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 654633.0);
    }

    // CargoWeatherBrief: reserve fuel rule for cargoweatherbrief
    public static double reserveFuelKgCargoWeatherBriefTow(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoWeatherBrief: takeoff mass for cargoweatherbrief
    public static double takeoffMassKgCargoWeatherBriefSlotting(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoWeatherBrief: reserve fuel rule for cargoweatherbrief
    public static double reserveFuelKgCargoWeatherBriefBlock(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 590556.0);
    }

    // CargoWeatherBrief: turnaround buffer for cargoweatherbrief
    public static double turnBufferMinCargoWeatherBriefTail(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoWeatherBrief: crew duty hours for cargoweatherbrief
    public static double crewDutyHoursCargoWeatherBriefSlot(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoWeatherBrief: excess baggage fee for cargoweatherbrief
    public static double bagExcessFeeCargoWeatherBriefPallet(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoWeatherBrief: load factor percent for cargoweatherbrief
    public static double loadFactorPctCargoWeatherBriefUplift(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 455008.0);
    }

    // CargoWeatherBrief: excess baggage fee for cargoweatherbrief
    public static double bagExcessFeeCargoWeatherBriefDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 389475.0);
    }

    // CargoWeatherBrief: reserve fuel rule for cargoweatherbrief
    public static double reserveFuelKgCargoWeatherBriefManifest(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 222747.0);
    }

    // CargoWeatherBrief: load factor percent for cargoweatherbrief
    public static double loadFactorPctCargoWeatherBriefCoupon(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoWeatherBrief: ancillary revenue share for cargoweatherbrief
    public static double ancillaryShareCargoWeatherBriefUplift(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoWeatherBrief: load factor percent for cargoweatherbrief
    public static double loadFactorPctCargoWeatherBriefConnect(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoWeatherBrief: excess baggage fee for cargoweatherbrief
    public static double bagExcessFeeCargoWeatherBriefUplift(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // CargoWeatherBrief: excess baggage fee for cargoweatherbrief
    public static double bagExcessFeeCargoWeatherBriefKiosk(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoWeatherBrief: excess baggage fee for cargoweatherbrief
    public static double bagExcessFeeCargoWeatherBriefCargo(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }
}
