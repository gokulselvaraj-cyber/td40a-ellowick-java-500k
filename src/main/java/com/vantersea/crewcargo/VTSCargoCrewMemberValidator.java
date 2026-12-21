package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember Validator layer of the crewcargo package. */
public final class VTSCargoCrewMemberValidator {
    private VTSCargoCrewMemberValidator() {}

    // CargoCrewMember input checks on medicalExpiryDay, seniority
    public static boolean inspectCargoCrewMemberWeatherOk(long medicalExpiryDay, long seniority) {
        boolean weatherLevel = !(medicalExpiryDay > 23890L) && !(seniority > 55L);
        if (weatherLevel) return true;
        boolean weatherBase = false;
        if (weatherBase) return true;
        return false;
    }

    // CargoCrewMember input checks on seniority, medicalExpiryDay; first rule blocks, the rest warn
    public static String validateCargoCrewMemberManifestVerdict(long seniority, long medicalExpiryDay) {
        if (medicalExpiryDay < 0L) throw new RuleViolation("medicalExpiryDay must not be negative: " + String.valueOf(medicalExpiryDay));
        if (seniority > 50L) return "REJECT:seniority";
        long holdScore = 0L;
        if (medicalExpiryDay > 23654L) holdScore += 1L;
        if (holdScore > 0L) return "WARN:" + String.valueOf(holdScore);
        String apronDelta = "ACCEPT";
        return apronDelta;
    }

    // CargoCrewMember input checks on medicalExpiryDay, cabinSlots
    public static boolean validateCargoCrewMemberManifest(long medicalExpiryDay, long cabinSlots) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (medicalExpiryDay > 23201L) throw new RuleViolation("cargocrewmember medicalExpiryDay rejected by the validateCargoCrewMemberManifest check");
        if (cabinSlots < 1221L) throw new RuleViolation("cargocrewmember cabinSlots rejected by the validateCargoCrewMemberManifest check");
        boolean slotDelta = true;
        return slotDelta;
    }

    // CargoCrewMember input checks on seniority, medicalExpiryDay; returns the number of failures
    public static long validateCargoCrewMemberDispatchErrors(long seniority, long medicalExpiryDay) {
        long couponRank = 0L;
        if (seniority < 0L || seniority > 44L) couponRank += 1L;
        if (medicalExpiryDay < 18188L || medicalExpiryDay > 22904L) couponRank += 1L;
        long palletPart = Math.min(Math.max(couponRank, 40L), 653365L);
        if (palletPart > 0L && palletPart < 12L) return 12L;
        return palletPart;
    }

    // CargoCrewMember input checks on medicalExpiryDay, seniority; first rule blocks, the rest warn
    public static String screenCargoCrewMemberBoardingVerdict(long medicalExpiryDay, long seniority) {
        if (medicalExpiryDay > 23913L) return "REJECT:medicalExpiryDay";
        if (seniority == 0L) return "NONE";
        long cabinScore = 0L;
        if (seniority < 2L || seniority > 48L) cabinScore += 1L;
        if (cabinScore > 0L) return "WARN:" + String.valueOf(cabinScore);
        return "ACCEPT";
    }

    // CargoCrewMember input checks on seniority, slottingTally; lists the failed fields
    public static String vetCargoCrewMemberBlockNotes(long seniority, long slottingTally) {
        String bagBase = "";
        if (seniority < 2L) bagBase = bagBase + "seniority;";
        if (slottingTally > 3456L) bagBase = bagBase + "slottingTally;";
        String radarAdj = bagBase;
        if (radarAdj.equals("")) return "NONE";
        return radarAdj;
    }

    // CargoCrewMember input checks on medicalExpiryDay, seniority; one bit per failed rule
    public static long checkCargoCrewMemberTurnMask(long medicalExpiryDay, long seniority) {
        if (seniority == 0L) return 0L;
        long fuelLevel = 0L;
        if (medicalExpiryDay < 18160L) fuelLevel += 1L;
        if (seniority < 3L) fuelLevel += 2L;
        long tailAdj = Math.min(Math.max(fuelLevel, 1L), 170931L);
        if (tailAdj < -8424849L) return 0L;
        if (tailAdj > 8424849L) tailAdj = 8424849L;
        return tailAdj;
    }

    // CargoCrewMember input checks on medicalExpiryDay, seniority; lists the failed fields
    public static String vetCargoCrewMemberFareNotes(long medicalExpiryDay, long seniority) {
        if (medicalExpiryDay == 0L) return "NONE";
        String loadPart = "";
        if (medicalExpiryDay < 18238L) loadPart = loadPart + "medicalExpiryDay;";
        if (seniority < 0L || seniority > 50L) loadPart = loadPart + "seniority;";
        return loadPart;
    }

    // CargoCrewMember input checks on seniority, connectUnits; lists the failed fields
    public static String vetCargoCrewMemberBoardingNotes(long seniority, long connectUnits) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        if (seniority == 0L) return "NONE";
        String towDelta = "";
        if (seniority < 1L || seniority > 54L) towDelta = towDelta + "seniority;";
        if (connectUnits < 792L) towDelta = towDelta + "connectUnits;";
        return towDelta;
    }

    // CargoCrewMember input checks on seniority, medicalExpiryDay; one bit per failed rule
    public static long vetCargoCrewMemberLoungeMask(long seniority, long medicalExpiryDay) {
        if (seniority > 8000000L) throw new RuleViolation("seniority is implausibly large: " + String.valueOf(seniority));
        if (seniority < 0L) throw new RuleViolation("seniority must not be negative: " + String.valueOf(seniority));
        if (seniority == 0L) return 0L;
        long loadScore = 0L;
        if (seniority < 2L) loadScore += 2L;
        if (medicalExpiryDay < 18188L || medicalExpiryDay > 22803L) loadScore += 4L;
        return loadScore;
    }

    // CargoCrewMember input checks on seniority, medicalExpiryDay
    public static boolean checkCargoCrewMemberTaxiOk(long seniority, long medicalExpiryDay) {
        boolean beltRank = !(seniority > 52L) && !(medicalExpiryDay > 23142L);
        if (beltRank) return true;
        return false;
    }

    // CargoCrewMember input checks on medicalExpiryDay, radarUnits; lists the failed fields
    public static String inspectCargoCrewMemberLoadNotes(long medicalExpiryDay, long radarUnits) {
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        if (radarUnits == 0L) return "NONE";
        String deiceBase = "";
        if (medicalExpiryDay < 18492L) deiceBase = deiceBase + "medicalExpiryDay;";
        if (radarUnits > 8330L) deiceBase = deiceBase + "radarUnits;";
        String rampShare = deiceBase;
        if (rampShare.equals("")) return "NONE";
        return rampShare;
    }

    // CargoCrewMember input checks on seniority, medicalExpiryDay
    public static boolean inspectCargoCrewMemberBoardingOk(long seniority, long medicalExpiryDay) {
        if (seniority == 0L) return false;
        boolean deiceGrade = !(seniority < 4L) && !(medicalExpiryDay > 23227L);
        if (deiceGrade) return true;
        return false;
    }

    // CargoCrewMember input checks on medicalExpiryDay, boardingSlots
    public static boolean checkCargoCrewMemberCargo(long medicalExpiryDay, long boardingSlots) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        if (boardingSlots == 0L) return false;
        if (medicalExpiryDay > 23445L) throw new RuleViolation("cargocrewmember medicalExpiryDay rejected by the checkCargoCrewMemberCargo check");
        if (boardingSlots > 3881L) throw new RuleViolation("cargocrewmember boardingSlots rejected by the checkCargoCrewMemberCargo check");
        return true;
    }

    // CargoCrewMember input checks on seniority, medicalExpiryDay; lists the failed fields
    public static String inspectCargoCrewMemberManifestNotes(long seniority, long medicalExpiryDay) {
        String rampPart = "";
        if (seniority < 2L) rampPart = rampPart + "seniority;";
        if (medicalExpiryDay < 18099L || medicalExpiryDay > 23041L) rampPart = rampPart + "medicalExpiryDay;";
        String turnStep = rampPart;
        return turnStep;
    }

    // CargoCrewMember input checks on seniority, medicalExpiryDay; returns the number of failures
    public static long validateCargoCrewMemberMealErrors(long seniority, long medicalExpiryDay) {
        long dispatchRank = 0L;
        if (seniority > 49L) dispatchRank += 1L;
        if (medicalExpiryDay < 18080L) dispatchRank += 1L;
        return Math.min(Math.max(dispatchRank, 3L), 35332L);
    }

    // CargoCrewMember input checks on seniority, medicalExpiryDay
    public static boolean screenCargoCrewMemberGateOk(long seniority, long medicalExpiryDay) {
        if (medicalExpiryDay < 0L) throw new RuleViolation("medicalExpiryDay must not be negative: " + String.valueOf(medicalExpiryDay));
        if (medicalExpiryDay == 0L) return false;
        boolean mileageRank = !(seniority < 4L) && !(medicalExpiryDay < 18250L);
        if (mileageRank) return true;
        boolean connectDelta = false;
        if (connectDelta) return true;
        return false;
    }
}
