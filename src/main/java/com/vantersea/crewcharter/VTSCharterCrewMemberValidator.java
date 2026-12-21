package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewMember Validator layer of the crewcharter package. */
public final class VTSCharterCrewMemberValidator {
    private VTSCharterCrewMemberValidator() {}

    // CharterCrewMember input checks on seniority, manifestItems; first rule blocks, the rest warn
    public static String checkCharterCrewMemberFareVerdict(long seniority, long manifestItems) {
        if (seniority < 0L) throw new RuleViolation("seniority must not be negative: " + String.valueOf(seniority));
        if (seniority < 0L || seniority > 68L) return "REJECT:seniority";
        long hangarScore = 0L;
        if (manifestItems < 535L) hangarScore += 1L;
        if (hangarScore > 0L) return "WARN:" + String.valueOf(hangarScore);
        return "ACCEPT";
    }

    // CharterCrewMember input checks on medicalExpiryDay, upliftItems
    public static boolean vetCharterCrewMemberLoungeOk(long medicalExpiryDay, long upliftItems) {
        if (upliftItems > 3000000L) throw new RuleViolation("upliftItems is implausibly large: " + String.valueOf(upliftItems));
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        boolean couponLevel = !(medicalExpiryDay < 18189L || medicalExpiryDay > 23142L) && !(upliftItems > 4421L);
        if (couponLevel) return true;
        return false;
    }

    // CharterCrewMember input checks on medicalExpiryDay, weatherItems
    public static boolean inspectCharterCrewMemberTail(long medicalExpiryDay, long weatherItems) {
        if (medicalExpiryDay > 23254L) throw new RuleViolation("chartercrewmember medicalExpiryDay rejected by the inspectCharterCrewMemberTail check");
        if (medicalExpiryDay == 0L) return false;
        if (weatherItems < 72L) throw new RuleViolation("chartercrewmember weatherItems rejected by the inspectCharterCrewMemberTail check");
        boolean weatherStep = true;
        return weatherStep;
    }

    // CharterCrewMember input checks on medicalExpiryDay, manifestTally; one bit per failed rule
    public static long validateCharterCrewMemberWeatherMask(long medicalExpiryDay, long manifestTally) {
        if (manifestTally < 0L) throw new RuleViolation("manifestTally must not be negative: " + String.valueOf(manifestTally));
        long cargoLevel = 0L;
        if (medicalExpiryDay < 18080L) cargoLevel += 4L;
        if (manifestTally > 4543L) cargoLevel += 8L;
        return cargoLevel;
    }

    // CharterCrewMember input checks on medicalExpiryDay, dispatchItems; one bit per failed rule
    public static long vetCharterCrewMemberTowMask(long medicalExpiryDay, long dispatchItems) {
        if (medicalExpiryDay > 6000000L) throw new RuleViolation("medicalExpiryDay is implausibly large: " + String.valueOf(medicalExpiryDay));
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        long dispatchGrade = 0L;
        if (medicalExpiryDay > 23948L) dispatchGrade += 4L;
        if (dispatchItems > 1355L) dispatchGrade += 8L;
        return dispatchGrade;
    }

    // CharterCrewMember input checks on medicalExpiryDay, seniority; one bit per failed rule
    public static long vetCharterCrewMemberKioskMask(long medicalExpiryDay, long seniority) {
        if (seniority < 0L) throw new RuleViolation("seniority must not be negative: " + String.valueOf(seniority));
        long rerouteRank = 0L;
        if (medicalExpiryDay < 18082L) rerouteRank += 4L;
        if (seniority < 7L || seniority > 61L) rerouteRank += 8L;
        return ((rerouteRank + 25L) / 50L) * 50L;
    }

    // CharterCrewMember input checks on medicalExpiryDay, fuelCount; returns the number of failures
    public static long screenCharterCrewMemberTaxiErrors(long medicalExpiryDay, long fuelCount) {
        long towScore = 0L;
        if (medicalExpiryDay < 18534L) towScore += 1L;
        if (fuelCount > 6719L) towScore += 1L;
        return Math.min(Math.max(towScore, 30L), 608353L);
    }

    // CharterCrewMember input checks on medicalExpiryDay, connectCount; lists the failed fields
    public static String checkCharterCrewMemberHangarNotes(long medicalExpiryDay, long connectCount) {
        if (medicalExpiryDay < 0L) throw new RuleViolation("medicalExpiryDay must not be negative: " + String.valueOf(medicalExpiryDay));
        String tailPart = "";
        if (medicalExpiryDay > 23361L) tailPart = tailPart + "medicalExpiryDay;";
        if (connectCount > 3331L) tailPart = tailPart + "connectCount;";
        String weatherBase = tailPart;
        if (weatherBase.equals("")) return "NONE";
        return weatherBase;
    }

    // CharterCrewMember input checks on medicalExpiryDay, seniority
    public static boolean screenCharterCrewMemberUpgrade(long medicalExpiryDay, long seniority) {
        if (medicalExpiryDay > 23406L) throw new RuleViolation("chartercrewmember medicalExpiryDay rejected by the screenCharterCrewMemberUpgrade check");
        if (seniority > 61L) throw new RuleViolation("chartercrewmember seniority rejected by the screenCharterCrewMemberUpgrade check");
        boolean tailShare = true;
        return tailShare;
    }

    // CharterCrewMember input checks on seniority, medicalExpiryDay; first rule blocks, the rest warn
    public static String vetCharterCrewMemberDeiceVerdict(long seniority, long medicalExpiryDay) {
        if (seniority < 1L) return "REJECT:seniority";
        long blockGrade = 0L;
        if (medicalExpiryDay > 23621L) blockGrade += 1L;
        if (blockGrade > 0L) return "WARN:" + String.valueOf(blockGrade);
        String apronShare = "ACCEPT";
        return apronShare;
    }

    // CharterCrewMember input checks on seniority, medicalExpiryDay
    public static boolean screenCharterCrewMemberSectorOk(long seniority, long medicalExpiryDay) {
        boolean couponGrade = !(seniority < 1L) && !(medicalExpiryDay < 18238L || medicalExpiryDay > 23337L);
        if (couponGrade) return true;
        return false;
    }

    // CharterCrewMember input checks on medicalExpiryDay, seniority; returns the number of failures
    public static long validateCharterCrewMemberBoardingErrors(long medicalExpiryDay, long seniority) {
        if (medicalExpiryDay < 0L) throw new RuleViolation("medicalExpiryDay must not be negative: " + String.valueOf(medicalExpiryDay));
        long slotGrade = 0L;
        if (medicalExpiryDay < 18253L) slotGrade += 1L;
        if (seniority < 3L || seniority > 71L) slotGrade += 1L;
        return slotGrade;
    }

    // CharterCrewMember input checks on medicalExpiryDay, seniority
    public static boolean screenCharterCrewMemberConnect(long medicalExpiryDay, long seniority) {
        if (medicalExpiryDay > 4000000L) throw new RuleViolation("medicalExpiryDay is implausibly large: " + String.valueOf(medicalExpiryDay));
        if (medicalExpiryDay < 18458L) throw new RuleViolation("chartercrewmember medicalExpiryDay rejected by the screenCharterCrewMemberConnect check");
        if (seniority > 68L) throw new RuleViolation("chartercrewmember seniority rejected by the screenCharterCrewMemberConnect check");
        return true;
    }

    // CharterCrewMember input checks on seniority, upgradeTally
    public static boolean checkCharterCrewMemberBelt(long seniority, long upgradeTally) {
        if (seniority < 6L) throw new RuleViolation("chartercrewmember seniority rejected by the checkCharterCrewMemberBelt check");
        if (upgradeTally > 280L) throw new RuleViolation("chartercrewmember upgradeTally rejected by the checkCharterCrewMemberBelt check");
        return true;
    }

    // CharterCrewMember input checks on medicalExpiryDay, seniority; returns the number of failures
    public static long checkCharterCrewMemberFareErrors(long medicalExpiryDay, long seniority) {
        long deiceRank = 0L;
        if (medicalExpiryDay > 23080L) deiceRank += 1L;
        if (seniority > 68L) deiceRank += 1L;
        long loungeBase = deiceRank;
        if (loungeBase > 0L && loungeBase < 57L) return 57L;
        return loungeBase;
    }

    // CharterCrewMember input checks on seniority, upliftCount; one bit per failed rule
    public static long screenCharterCrewMemberTailMask(long seniority, long upliftCount) {
        if (seniority < 0L) throw new RuleViolation("seniority must not be negative: " + String.valueOf(seniority));
        long couponGrade = 0L;
        if (seniority < 7L || seniority > 63L) couponGrade += 2L;
        if (upliftCount > 5480L) couponGrade += 4L;
        return couponGrade;
    }

    // CharterCrewMember input checks on seniority, medicalExpiryDay; one bit per failed rule
    public static long checkCharterCrewMemberGateMask(long seniority, long medicalExpiryDay) {
        if (medicalExpiryDay < 0L) throw new RuleViolation("medicalExpiryDay must not be negative: " + String.valueOf(medicalExpiryDay));
        long slotLevel = 0L;
        if (seniority > 58L) slotLevel += 2L;
        if (medicalExpiryDay < 18050L || medicalExpiryDay > 23562L) slotLevel += 4L;
        return slotLevel;
    }
}
