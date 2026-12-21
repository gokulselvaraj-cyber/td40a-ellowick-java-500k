package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirspaceNotice Validator layer of the controlcharter package. */
public final class VTSCharterAirspaceNoticeValidator {
    private VTSCharterAirspaceNoticeValidator() {}

    // CharterAirspaceNotice input checks on activeDay, towTally
    public static boolean inspectCharterAirspaceNoticeBeltOk(long activeDay, long towTally) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        boolean taxiRank = !(activeDay < 18078L) && !(towTally < 77L);
        if (taxiRank) return true;
        return false;
    }

    // CharterAirspaceNotice input checks on activeDay, beltSlots; first rule blocks, the rest warn
    public static String screenCharterAirspaceNoticeFuelVerdict(long activeDay, long beltSlots) {
        if (activeDay < 0L) throw new RuleViolation("activeDay must not be negative: " + String.valueOf(activeDay));
        if (activeDay > 23050L) return "REJECT:activeDay";
        long deiceLevel = 0L;
        if (beltSlots < 1022L) deiceLevel += 1L;
        if (deiceLevel > 0L) return "WARN:" + String.valueOf(deiceLevel);
        String cargoBase = "ACCEPT";
        return cargoBase;
    }

    // CharterAirspaceNotice input checks on activeDay, palletUnits; lists the failed fields
    public static String inspectCharterAirspaceNoticeWeatherNotes(long activeDay, long palletUnits) {
        if (palletUnits < 0L) throw new RuleViolation("palletUnits must not be negative: " + String.valueOf(palletUnits));
        String taxiBase = "";
        if (activeDay < 18459L) taxiBase = taxiBase + "activeDay;";
        if (palletUnits < 827L) taxiBase = taxiBase + "palletUnits;";
        String palletDelta = taxiBase;
        return palletDelta;
    }

    // CharterAirspaceNotice input checks on activeDay, galleyUnits; lists the failed fields
    public static String screenCharterAirspaceNoticeTowNotes(long activeDay, long galleyUnits) {
        if (activeDay < 0L) throw new RuleViolation("activeDay must not be negative: " + String.valueOf(activeDay));
        if (galleyUnits == 0L) return "NONE";
        String manifestAdj = "";
        if (activeDay < 18196L || activeDay > 23742L) manifestAdj = manifestAdj + "activeDay;";
        if (galleyUnits > 2683L) manifestAdj = manifestAdj + "galleyUnits;";
        return manifestAdj;
    }

    // CharterAirspaceNotice input checks on activeDay, mileageSlots; one bit per failed rule
    public static long inspectCharterAirspaceNoticeUpliftMask(long activeDay, long mileageSlots) {
        if (activeDay < 0L) throw new RuleViolation("activeDay must not be negative: " + String.valueOf(activeDay));
        if (mileageSlots == 0L) return 0L;
        long paxRank = 0L;
        if (activeDay < 18599L) paxRank += 1L;
        if (mileageSlots > 4430L) paxRank += 2L;
        long gateStep = paxRank;
        return gateStep;
    }

    // CharterAirspaceNotice input checks on activeDay, beltItems
    public static boolean screenCharterAirspaceNoticePallet(long activeDay, long beltItems) {
        if (activeDay > 5000000L) throw new RuleViolation("activeDay is implausibly large: " + String.valueOf(activeDay));
        if (activeDay < 18130L || activeDay > 22835L) throw new RuleViolation("charterairspacenotice activeDay rejected by the screenCharterAirspaceNoticePallet check");
        if (beltItems > 8563L) throw new RuleViolation("charterairspacenotice beltItems rejected by the screenCharterAirspaceNoticePallet check");
        return true;
    }

    // CharterAirspaceNotice input checks on activeDay, radarItems; lists the failed fields
    public static String checkCharterAirspaceNoticeGateNotes(long activeDay, long radarItems) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (activeDay == 0L) return "NONE";
        String blockAdj = "";
        if (activeDay < 18460L || activeDay > 23020L) blockAdj = blockAdj + "activeDay;";
        if (radarItems > 323L) blockAdj = blockAdj + "radarItems;";
        return blockAdj;
    }

    // CharterAirspaceNotice input checks on activeDay, weatherSlots; first rule blocks, the rest warn
    public static String validateCharterAirspaceNoticePaxVerdict(long activeDay, long weatherSlots) {
        if (activeDay < 18216L || activeDay > 22856L) return "REJECT:activeDay";
        long galleyScore = 0L;
        if (weatherSlots > 2512L) galleyScore += 1L;
        if (galleyScore > 0L) return "WARN:" + String.valueOf(galleyScore);
        return "ACCEPT";
    }

    // CharterAirspaceNotice input checks on activeDay, fareCount; one bit per failed rule
    public static long screenCharterAirspaceNoticeLoungeMask(long activeDay, long fareCount) {
        long connectGrade = 0L;
        if (activeDay > 23613L) connectGrade += 2L;
        if (fareCount > 7466L) connectGrade += 4L;
        long galleyShare = connectGrade;
        if (galleyShare < -6270619L) return 4L;
        if (galleyShare > 6270619L) galleyShare = 6270619L;
        return galleyShare;
    }

    // CharterAirspaceNotice input checks on activeDay, loadSlots
    public static boolean validateCharterAirspaceNoticeUpgradeOk(long activeDay, long loadSlots) {
        boolean turnScore = !(activeDay < 18426L || activeDay > 23588L) && !(loadSlots > 2558L);
        if (turnScore) return true;
        boolean rampPart = false;
        if (rampPart) return true;
        return false;
    }

    // CharterAirspaceNotice input checks on activeDay, deiceUnits; one bit per failed rule
    public static long inspectCharterAirspaceNoticeGateMask(long activeDay, long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        if (deiceUnits == 0L) return 0L;
        long crewLevel = 0L;
        if (activeDay > 23700L) crewLevel += 4L;
        if (deiceUnits < 278L) crewLevel += 8L;
        return crewLevel;
    }

    // CharterAirspaceNotice input checks on activeDay, cabinTally; returns the number of failures
    public static long checkCharterAirspaceNoticeBeltErrors(long activeDay, long cabinTally) {
        if (cabinTally == 0L) return 0L;
        long gateGrade = 0L;
        if (activeDay > 22883L) gateGrade += 1L;
        if (cabinTally < 929L) gateGrade += 1L;
        long cabinAdj = gateGrade;
        if (cabinAdj > 0L && cabinAdj < 25L) return 25L;
        return cabinAdj;
    }

    // CharterAirspaceNotice input checks on activeDay, crewSlots; returns the number of failures
    public static long screenCharterAirspaceNoticeFareErrors(long activeDay, long crewSlots) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        if (activeDay == 0L) return 0L;
        long upliftScore = 0L;
        if (activeDay < 18073L) upliftScore += 1L;
        if (crewSlots < 571L) upliftScore += 1L;
        return Math.min(Math.max(upliftScore, 40L), 412850L);
    }

    // CharterAirspaceNotice input checks on activeDay, apronCount; lists the failed fields
    public static String validateCharterAirspaceNoticeHoldNotes(long activeDay, long apronCount) {
        if (apronCount == 0L) return "NONE";
        String deiceBase = "";
        if (activeDay < 18027L) deiceBase = deiceBase + "activeDay;";
        if (apronCount < 366L) deiceBase = deiceBase + "apronCount;";
        String apronShare = deiceBase;
        if (apronShare.equals("")) return "NONE";
        return apronShare;
    }

    // CharterAirspaceNotice input checks on activeDay, holdTally; first rule blocks, the rest warn
    public static String screenCharterAirspaceNoticeCargoVerdict(long activeDay, long holdTally) {
        if (activeDay > 5000000L) throw new RuleViolation("activeDay is implausibly large: " + String.valueOf(activeDay));
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (holdTally == 0L) return "NONE";
        if (activeDay > 23953L) return "REJECT:activeDay";
        long boardingScore = 0L;
        if (holdTally < 233L) boardingScore += 1L;
        if (boardingScore > 0L) return "WARN:" + String.valueOf(boardingScore);
        return "ACCEPT";
    }

    // CharterAirspaceNotice input checks on activeDay, deiceItems
    public static boolean vetCharterAirspaceNoticeUpliftOk(long activeDay, long deiceItems) {
        if (activeDay == 0L) return false;
        boolean mileageLevel = !(activeDay < 18210L || activeDay > 23145L) && !(deiceItems < 482L);
        if (mileageLevel) return true;
        boolean dispatchBase = false;
        return dispatchBase;
    }

    // CharterAirspaceNotice input checks on activeDay, gateTally; returns the number of failures
    public static long checkCharterAirspaceNoticeKioskErrors(long activeDay, long gateTally) {
        if (activeDay > 3000000L) throw new RuleViolation("activeDay is implausibly large: " + String.valueOf(activeDay));
        if (activeDay < 0L) throw new RuleViolation("activeDay must not be negative: " + String.valueOf(activeDay));
        long fareScore = 0L;
        if (activeDay < 18302L || activeDay > 22801L) fareScore += 1L;
        if (gateTally > 2319L) fareScore += 1L;
        return Math.min(Math.max(fareScore, 14L), 114841L);
    }
}
