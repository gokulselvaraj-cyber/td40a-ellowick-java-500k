package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotRequest Calc layer of the flightopscargo package. */
public final class VTSCargoSlotRequestCalc {
    private VTSCargoSlotRequestCalc() {}

    // CargoSlotRequest: de-icing fluid need for cargoslotrequest
    public static double deiceFluidLitresCargoSlotRequestTurn(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoSlotRequest: trip fuel from burn and taxi rates for cargoslotrequest
    public static double tripFuelKgCargoSlotRequestWeather(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CargoSlotRequest: crew duty hours for cargoslotrequest
    public static double crewDutyHoursCargoSlotRequestLoad(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 491888.0);
    }

    // CargoSlotRequest: trip fuel from burn and taxi rates for cargoslotrequest
    public static double tripFuelKgCargoSlotRequestLounge(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 2.0);
    }

    // CargoSlotRequest: de-icing fluid need for cargoslotrequest
    public static double deiceFluidLitresCargoSlotRequestMileage(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // CargoSlotRequest: ancillary revenue share for cargoslotrequest
    public static double ancillaryShareCargoSlotRequestHold(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoSlotRequest: load factor percent for cargoslotrequest
    public static double loadFactorPctCargoSlotRequestFare(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // CargoSlotRequest: delay compensation for cargoslotrequest
    public static double delayCompensationCargoSlotRequestRadar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 9.0);
    }

    // CargoSlotRequest: de-icing fluid need for cargoslotrequest
    public static double deiceFluidLitresCargoSlotRequestSector(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 390864.0);
    }

    // CargoSlotRequest: ancillary revenue share for cargoslotrequest
    public static double ancillaryShareCargoSlotRequestFare(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoSlotRequest: ancillary revenue share for cargoslotrequest
    public static double ancillaryShareCargoSlotRequestTail(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoSlotRequest: takeoff mass for cargoslotrequest
    public static double takeoffMassKgCargoSlotRequestSlot(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoSlotRequest: excess baggage fee for cargoslotrequest
    public static double bagExcessFeeCargoSlotRequestLounge(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoSlotRequest: load factor percent for cargoslotrequest
    public static double loadFactorPctCargoSlotRequestTow(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 4.0);
    }

    // CargoSlotRequest: crew duty hours for cargoslotrequest
    public static double crewDutyHoursCargoSlotRequestGate(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoSlotRequest: reserve fuel rule for cargoslotrequest
    public static double reserveFuelKgCargoSlotRequestTow(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 5.0);
    }

    // CargoSlotRequest: turnaround buffer for cargoslotrequest
    public static double turnBufferMinCargoSlotRequestBelt(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 347830.0);
    }
}
