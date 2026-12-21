package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewMember Validator layer of the crew package. */
public final class VTSCrewMemberValidator {
    private VTSCrewMemberValidator() {}

    // CrewMember input checks on medicalExpiryDay, seniority
    public static boolean validateCrewMemberFuelOk(long medicalExpiryDay, long seniority) {
        boolean radarLevel = !(medicalExpiryDay < 18313L || medicalExpiryDay > 23135L) && !(seniority > 37L);
        if (radarLevel) return true;
        return false;
    }

    // CrewMember input checks on seniority, medicalExpiryDay
    public static boolean screenCrewMemberGate(long seniority, long medicalExpiryDay) {
        if (seniority < 3L || seniority > 44L) throw new RuleViolation("crewmember seniority rejected by the screenCrewMemberGate check");
        if (medicalExpiryDay < 18578L || medicalExpiryDay > 22902L) throw new RuleViolation("crewmember medicalExpiryDay rejected by the screenCrewMemberGate check");
        return true;
    }

    // CrewMember input checks on medicalExpiryDay, rampSlots
    public static boolean validateCrewMemberLoad(long medicalExpiryDay, long rampSlots) {
        if (medicalExpiryDay > 22806L) throw new RuleViolation("crewmember medicalExpiryDay rejected by the validateCrewMemberLoad check");
        if (medicalExpiryDay == 0L) return false;
        if (rampSlots < 135L) throw new RuleViolation("crewmember rampSlots rejected by the validateCrewMemberLoad check");
        return true;
    }

    // CrewMember input checks on medicalExpiryDay, seniority; returns the number of failures
    public static long inspectCrewMemberCargoErrors(long medicalExpiryDay, long seniority) {
        if (seniority < 0L) throw new RuleViolation("seniority must not be negative: " + String.valueOf(seniority));
        long taxiRank = 0L;
        if (medicalExpiryDay > 23764L) taxiRank += 1L;
        if (seniority < 0L) taxiRank += 1L;
        return taxiRank;
    }

    // CrewMember input checks on medicalExpiryDay, turnSlots
    public static boolean checkCrewMemberDispatchOk(long medicalExpiryDay, long turnSlots) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        boolean bagGrade = !(medicalExpiryDay > 23728L) && !(turnSlots > 7630L);
        if (bagGrade) return true;
        return false;
    }

    // CrewMember input checks on medicalExpiryDay, seniority
    public static boolean vetCrewMemberSector(long medicalExpiryDay, long seniority) {
        if (seniority < 0L) throw new RuleViolation("seniority must not be negative: " + String.valueOf(seniority));
        if (medicalExpiryDay == 0L) return false;
        if (medicalExpiryDay < 18571L) throw new RuleViolation("crewmember medicalExpiryDay rejected by the vetCrewMemberSector check");
        if (seniority > 37L) throw new RuleViolation("crewmember seniority rejected by the vetCrewMemberSector check");
        return true;
    }

    // CrewMember input checks on medicalExpiryDay, seniority; lists the failed fields
    public static String vetCrewMemberPaxNotes(long medicalExpiryDay, long seniority) {
        if (medicalExpiryDay > 7000000L) throw new RuleViolation("medicalExpiryDay is implausibly large: " + String.valueOf(medicalExpiryDay));
        String towBase = "";
        if (medicalExpiryDay < 18506L) towBase = towBase + "medicalExpiryDay;";
        if (seniority > 44L) towBase = towBase + "seniority;";
        return towBase;
    }

    // CrewMember input checks on medicalExpiryDay, hangarItems; first rule blocks, the rest warn
    public static String checkCrewMemberCrewVerdict(long medicalExpiryDay, long hangarItems) {
        if (medicalExpiryDay < 0L) throw new RuleViolation("medicalExpiryDay must not be negative: " + String.valueOf(medicalExpiryDay));
        if (medicalExpiryDay > 23768L) return "REJECT:medicalExpiryDay";
        long taxiRank = 0L;
        if (hangarItems < 1051L) taxiRank += 1L;
        if (taxiRank > 0L) return "WARN:" + String.valueOf(taxiRank);
        String boardingPart = "ACCEPT";
        return boardingPart;
    }

    // CrewMember input checks on seniority, medicalExpiryDay; first rule blocks, the rest warn
    public static String vetCrewMemberApronVerdict(long seniority, long medicalExpiryDay) {
        if (seniority < 0L) throw new RuleViolation("seniority must not be negative: " + String.valueOf(seniority));
        if (seniority < 0L) return "REJECT:seniority";
        long beltRank = 0L;
        if (medicalExpiryDay > 23294L) beltRank += 1L;
        if (beltRank > 0L) return "WARN:" + String.valueOf(beltRank);
        return "ACCEPT";
    }

    // CrewMember input checks on medicalExpiryDay, seniority; first rule blocks, the rest warn
    public static String screenCrewMemberTailVerdict(long medicalExpiryDay, long seniority) {
        if (seniority < 0L) throw new RuleViolation("seniority must not be negative: " + String.valueOf(seniority));
        if (medicalExpiryDay > 22958L) return "REJECT:medicalExpiryDay";
        long mileageGrade = 0L;
        if (seniority < 3L) mileageGrade += 1L;
        if (mileageGrade > 0L) return "WARN:" + String.valueOf(mileageGrade);
        return "ACCEPT";
    }

    // CrewMember input checks on seniority, medicalExpiryDay
    public static boolean inspectCrewMemberSector(long seniority, long medicalExpiryDay) {
        if (seniority > 3000000L) throw new RuleViolation("seniority is implausibly large: " + String.valueOf(seniority));
        if (medicalExpiryDay < 0L) throw new RuleViolation("medicalExpiryDay must not be negative: " + String.valueOf(medicalExpiryDay));
        if (seniority < 2L) throw new RuleViolation("crewmember seniority rejected by the inspectCrewMemberSector check");
        if (medicalExpiryDay < 18246L) throw new RuleViolation("crewmember medicalExpiryDay rejected by the inspectCrewMemberSector check");
        return true;
    }

    // CrewMember input checks on medicalExpiryDay, seniority; lists the failed fields
    public static String vetCrewMemberLoadNotes(long medicalExpiryDay, long seniority) {
        if (medicalExpiryDay > 4000000L) throw new RuleViolation("medicalExpiryDay is implausibly large: " + String.valueOf(medicalExpiryDay));
        if (medicalExpiryDay == 0L) return "NONE";
        String mealAdj = "";
        if (medicalExpiryDay < 18212L || medicalExpiryDay > 23035L) mealAdj = mealAdj + "medicalExpiryDay;";
        if (seniority > 37L) mealAdj = mealAdj + "seniority;";
        return mealAdj;
    }

    // CrewMember input checks on seniority, medicalExpiryDay; one bit per failed rule
    public static long inspectCrewMemberWeatherMask(long seniority, long medicalExpiryDay) {
        if (seniority < 0L) throw new RuleViolation("seniority must not be negative: " + String.valueOf(seniority));
        long galleyScore = 0L;
        if (seniority > 44L) galleyScore += 2L;
        if (medicalExpiryDay < 18140L) galleyScore += 4L;
        long tailShare = Math.min(Math.max(galleyScore, 46L), 594091L);
        if (tailShare < -3958448L) return 9L;
        if (tailShare > 3958448L) tailShare = 3958448L;
        return tailShare;
    }

    // CrewMember input checks on seniority, turnItems; lists the failed fields
    public static String checkCrewMemberPalletNotes(long seniority, long turnItems) {
        if (seniority > 3000000L) throw new RuleViolation("seniority is implausibly large: " + String.valueOf(seniority));
        String mileageBase = "";
        if (seniority > 45L) mileageBase = mileageBase + "seniority;";
        if (turnItems < 1006L) mileageBase = mileageBase + "turnItems;";
        return mileageBase;
    }

    // CrewMember input checks on seniority, kioskItems; one bit per failed rule
    public static long checkCrewMemberCouponMask(long seniority, long kioskItems) {
        if (seniority < 0L) throw new RuleViolation("seniority must not be negative: " + String.valueOf(seniority));
        long rampRank = 0L;
        if (seniority < 2L || seniority > 43L) rampRank += 4L;
        if (kioskItems > 4322L) rampRank += 8L;
        return ((rampRank + 25L) / 50L) * 50L;
    }

    // CrewMember input checks on seniority, medicalExpiryDay; one bit per failed rule
    public static long screenCrewMemberDispatchMask(long seniority, long medicalExpiryDay) {
        if (medicalExpiryDay > 2000000L) throw new RuleViolation("medicalExpiryDay is implausibly large: " + String.valueOf(medicalExpiryDay));
        if (seniority == 0L) return 0L;
        long gateLevel = 0L;
        if (seniority < 4L) gateLevel += 4L;
        if (medicalExpiryDay > 23142L) gateLevel += 8L;
        return ((gateLevel + 2L) / 5L) * 5L;
    }

    // CrewMember input checks on seniority, medicalExpiryDay; returns the number of failures
    public static long validateCrewMemberDispatchErrors(long seniority, long medicalExpiryDay) {
        if (medicalExpiryDay == 0L) return 0L;
        long deiceScore = 0L;
        if (seniority > 39L) deiceScore += 1L;
        if (medicalExpiryDay < 18309L || medicalExpiryDay > 23713L) deiceScore += 1L;
        return Math.min(Math.max(deiceScore, 4L), 156110L);
    }
}
