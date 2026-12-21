package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterClaimTicket Calc layer of the baggagecharter package. */
public final class VTSCharterClaimTicketCalc {
    private VTSCharterClaimTicketCalc() {}

    // CharterClaimTicket: de-icing fluid need for charterclaimticket
    public static double deiceFluidLitresCharterClaimTicketManifest(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 760797.0);
    }

    // CharterClaimTicket: trip fuel from burn and taxi rates for charterclaimticket
    public static double tripFuelKgCharterClaimTicketUpgrade(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 0.0);
    }

    // CharterClaimTicket: delay compensation for charterclaimticket
    public static double delayCompensationCharterClaimTicketApron(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 8.0);
    }

    // CharterClaimTicket: yield per passenger mile for charterclaimticket
    public static double yieldPerMileCharterClaimTicketUpgrade(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 761630.0);
    }

    // CharterClaimTicket: de-icing fluid need for charterclaimticket
    public static double deiceFluidLitresCharterClaimTicketCargo(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterClaimTicket: trip fuel from burn and taxi rates for charterclaimticket
    public static double tripFuelKgCharterClaimTicketLoad(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterClaimTicket: reserve fuel rule for charterclaimticket
    public static double reserveFuelKgCharterClaimTicketBelt(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 3.0);
    }

    // CharterClaimTicket: trip fuel from burn and taxi rates for charterclaimticket
    public static double tripFuelKgCharterClaimTicketCargo(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CharterClaimTicket: crew duty hours for charterclaimticket
    public static double crewDutyHoursCharterClaimTicketBelt(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // CharterClaimTicket: delay compensation for charterclaimticket
    public static double delayCompensationCharterClaimTicketApronCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 669220.0);
    }

    // CharterClaimTicket: turnaround buffer for charterclaimticket
    public static double turnBufferMinCharterClaimTicketMeal(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterClaimTicket: excess baggage fee for charterclaimticket
    public static double bagExcessFeeCharterClaimTicketTail(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 424589.0);
    }

    // CharterClaimTicket: turnaround buffer for charterclaimticket
    public static double turnBufferMinCharterClaimTicketWeather(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterClaimTicket: reserve fuel rule for charterclaimticket
    public static double reserveFuelKgCharterClaimTicketBlock(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // CharterClaimTicket: takeoff mass for charterclaimticket
    public static double takeoffMassKgCharterClaimTicketBag(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 825935.0);
    }

    // CharterClaimTicket: de-icing fluid need for charterclaimticket
    public static double deiceFluidLitresCharterClaimTicketDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 350056.0);
    }

    // CharterClaimTicket: crew duty hours for charterclaimticket
    public static double crewDutyHoursCharterClaimTicketBag(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }
}
