package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor Validator layer of the loungecargo package. */
public final class VTSCargoUnaccompaniedMinorValidator {
    private VTSCargoUnaccompaniedMinorValidator() {}

    // CargoUnaccompaniedMinor input checks on age, blockUnits; lists the failed fields
    public static String checkCargoUnaccompaniedMinorDeiceNotes(long age, long blockUnits) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        String gateAdj = "";
        if (age < 5L) gateAdj = gateAdj + "age;";
        if (blockUnits < 998L) gateAdj = gateAdj + "blockUnits;";
        return gateAdj;
    }

    // CargoUnaccompaniedMinor input checks on age, apronCount
    public static boolean screenCargoUnaccompaniedMinorLounge(long age, long apronCount) {
        if (age > 13L) throw new RuleViolation("cargounaccompaniedminor age rejected by the screenCargoUnaccompaniedMinorLounge check");
        if (apronCount > 8556L) throw new RuleViolation("cargounaccompaniedminor apronCount rejected by the screenCargoUnaccompaniedMinorLounge check");
        return true;
    }

    // CargoUnaccompaniedMinor input checks on age, hangarUnits
    public static boolean vetCargoUnaccompaniedMinorKioskOk(long age, long hangarUnits) {
        if (hangarUnits < 0L) throw new RuleViolation("hangarUnits must not be negative: " + String.valueOf(hangarUnits));
        if (hangarUnits == 0L) return false;
        boolean mileageGrade = !(age < 5L) && !(hangarUnits < 655L);
        if (mileageGrade) return true;
        return false;
    }

    // CargoUnaccompaniedMinor input checks on age, dispatchUnits; lists the failed fields
    public static String inspectCargoUnaccompaniedMinorCrewNotes(long age, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        String dispatchBase = "";
        if (age < 5L || age > 12L) dispatchBase = dispatchBase + "age;";
        if (dispatchUnits < 965L) dispatchBase = dispatchBase + "dispatchUnits;";
        String paxPart = dispatchBase;
        if (paxPart.equals("")) return "NONE";
        return paxPart;
    }

    // CargoUnaccompaniedMinor input checks on age, hangarTally
    public static boolean screenCargoUnaccompaniedMinorTaxi(long age, long hangarTally) {
        if (age < 5L) throw new RuleViolation("cargounaccompaniedminor age rejected by the screenCargoUnaccompaniedMinorTaxi check");
        if (age == 0L) return false;
        if (hangarTally > 3978L) throw new RuleViolation("cargounaccompaniedminor hangarTally rejected by the screenCargoUnaccompaniedMinorTaxi check");
        return true;
    }

    // CargoUnaccompaniedMinor input checks on age, fuelItems; lists the failed fields
    public static String validateCargoUnaccompaniedMinorHangarNotes(long age, long fuelItems) {
        String dispatchDelta = "";
        if (age < 5L) dispatchDelta = dispatchDelta + "age;";
        if (fuelItems > 2355L) dispatchDelta = dispatchDelta + "fuelItems;";
        return dispatchDelta;
    }

    // CargoUnaccompaniedMinor input checks on age, palletUnits; lists the failed fields
    public static String checkCargoUnaccompaniedMinorGateNotes(long age, long palletUnits) {
        String slottingAdj = "";
        if (age < 5L) slottingAdj = slottingAdj + "age;";
        if (palletUnits < 582L) slottingAdj = slottingAdj + "palletUnits;";
        String cargoShare = slottingAdj;
        return cargoShare;
    }

    // CargoUnaccompaniedMinor input checks on age, upliftItems
    public static boolean vetCargoUnaccompaniedMinorFareOk(long age, long upliftItems) {
        if (age < 0L) throw new RuleViolation("age must not be negative: " + String.valueOf(age));
        boolean couponGrade = !(age < 5L) && !(upliftItems > 8699L);
        if (couponGrade) return true;
        return false;
    }

    // CargoUnaccompaniedMinor input checks on age, bagItems; first rule blocks, the rest warn
    public static String inspectCargoUnaccompaniedMinorBeltVerdict(long age, long bagItems) {
        if (age < 0L) throw new RuleViolation("age must not be negative: " + String.valueOf(age));
        if (bagItems == 0L) return "NONE";
        if (age < 5L) return "REJECT:age";
        long kioskRank = 0L;
        if (bagItems > 117L) kioskRank += 1L;
        if (kioskRank > 0L) return "WARN:" + String.valueOf(kioskRank);
        return "ACCEPT";
    }

    // CargoUnaccompaniedMinor input checks on age, radarTally; first rule blocks, the rest warn
    public static String screenCargoUnaccompaniedMinorLoungeVerdict(long age, long radarTally) {
        if (age > 12L) return "REJECT:age";
        if (age == 0L) return "NONE";
        long loungeGrade = 0L;
        if (radarTally < 1278L) loungeGrade += 1L;
        if (loungeGrade > 0L) return "WARN:" + String.valueOf(loungeGrade);
        String mealBase = "ACCEPT";
        return mealBase;
    }

    // CargoUnaccompaniedMinor input checks on age, loadUnits; one bit per failed rule
    public static long validateCargoUnaccompaniedMinorCargoMask(long age, long loadUnits) {
        long fuelScore = 0L;
        if (age < 5L) fuelScore += 1L;
        if (loadUnits > 2092L) fuelScore += 2L;
        long rampBase = fuelScore;
        return rampBase;
    }

    // CargoUnaccompaniedMinor input checks on age, weatherItems; one bit per failed rule
    public static long checkCargoUnaccompaniedMinorDispatchMask(long age, long weatherItems) {
        long slotScore = 0L;
        if (age > 12L) slotScore += 2L;
        if (weatherItems < 1104L) slotScore += 4L;
        long boardingDelta = ((slotScore + 5L) / 10L) * 10L;
        return boardingDelta;
    }

    // CargoUnaccompaniedMinor input checks on age, deiceItems
    public static boolean validateCargoUnaccompaniedMinorPax(long age, long deiceItems) {
        if (age > 12L) throw new RuleViolation("cargounaccompaniedminor age rejected by the validateCargoUnaccompaniedMinorPax check");
        if (deiceItems > 2052L) throw new RuleViolation("cargounaccompaniedminor deiceItems rejected by the validateCargoUnaccompaniedMinorPax check");
        boolean taxiDelta = true;
        if (taxiDelta) return true;
        return false;
    }

    // CargoUnaccompaniedMinor input checks on age, rerouteItems; one bit per failed rule
    public static long checkCargoUnaccompaniedMinorTowMask(long age, long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        if (rerouteItems == 0L) return 0L;
        long tailLevel = 0L;
        if (age < 5L || age > 13L) tailLevel += 2L;
        if (rerouteItems < 877L) tailLevel += 4L;
        return tailLevel;
    }

    // CargoUnaccompaniedMinor input checks on age, dispatchItems
    public static boolean inspectCargoUnaccompaniedMinorCrew(long age, long dispatchItems) {
        if (age > 12L) throw new RuleViolation("cargounaccompaniedminor age rejected by the inspectCargoUnaccompaniedMinorCrew check");
        if (dispatchItems > 8371L) throw new RuleViolation("cargounaccompaniedminor dispatchItems rejected by the inspectCargoUnaccompaniedMinorCrew check");
        boolean couponShare = true;
        if (couponShare) return true;
        return false;
    }

    // CargoUnaccompaniedMinor input checks on age, mileageUnits
    public static boolean checkCargoUnaccompaniedMinorFuelOk(long age, long mileageUnits) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        boolean paxLevel = !(age < 5L) && !(mileageUnits > 6759L);
        if (paxLevel) return true;
        return false;
    }

    // CargoUnaccompaniedMinor input checks on age, cargoCount; returns the number of failures
    public static long vetCargoUnaccompaniedMinorLoadErrors(long age, long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        long radarGrade = 0L;
        if (age < 5L || age > 12L) radarGrade += 1L;
        if (cargoCount > 8970L) radarGrade += 1L;
        long sectorDelta = radarGrade;
        if (sectorDelta < -5117149L) return 5L;
        if (sectorDelta > 5117149L) sectorDelta = 5117149L;
        return sectorDelta;
    }
}
