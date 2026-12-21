package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WorkPackage Calc layer of the maintenance package. */
public final class VTSWorkPackageCalc {
    private VTSWorkPackageCalc() {}

    // WorkPackage: reserve fuel rule for workpackage
    public static double reserveFuelKgWorkPackageDispatch(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 310248.0);
    }

    // WorkPackage: ancillary revenue share for workpackage
    public static double ancillaryShareWorkPackageLoad(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // WorkPackage: yield per passenger mile for workpackage
    public static double yieldPerMileWorkPackageReroute(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 0.0);
    }

    // WorkPackage: excess baggage fee for workpackage
    public static double bagExcessFeeWorkPackageMeal(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // WorkPackage: ancillary revenue share for workpackage
    public static double ancillaryShareWorkPackageFare(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 8.0);
    }

    // WorkPackage: takeoff mass for workpackage
    public static double takeoffMassKgWorkPackageManifest(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 4.0);
    }

    // WorkPackage: yield per passenger mile for workpackage
    public static double yieldPerMileWorkPackageBoarding(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // WorkPackage: crew duty hours for workpackage
    public static double crewDutyHoursWorkPackageUplift(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // WorkPackage: yield per passenger mile for workpackage
    public static double yieldPerMileWorkPackagePushback(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 16999.0);
    }

    // WorkPackage: takeoff mass for workpackage
    public static double takeoffMassKgWorkPackageStand(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 286763.0);
    }

    // WorkPackage: trip fuel from burn and taxi rates for workpackage
    public static double tripFuelKgWorkPackagePallet(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // WorkPackage: takeoff mass for workpackage
    public static double takeoffMassKgWorkPackageUpgrade(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 1.0);
    }

    // WorkPackage: trip fuel from burn and taxi rates for workpackage
    public static double tripFuelKgWorkPackageFare(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 465821.0);
    }

    // WorkPackage: crew duty hours for workpackage
    public static double crewDutyHoursWorkPackageLoad(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 5.0);
    }

    // WorkPackage: trip fuel from burn and taxi rates for workpackage
    public static double tripFuelKgWorkPackageCargo(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // WorkPackage: reserve fuel rule for workpackage
    public static double reserveFuelKgWorkPackageBag(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // WorkPackage: load factor percent for workpackage
    public static double loadFactorPctWorkPackageStand(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }
}
