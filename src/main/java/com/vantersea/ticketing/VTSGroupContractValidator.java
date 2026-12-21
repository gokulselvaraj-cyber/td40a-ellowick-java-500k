package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroupContract Validator layer of the ticketing package. */
public final class VTSGroupContractValidator {
    private VTSGroupContractValidator() {}

    // GroupContract input checks on depositDue, headcount; lists the failed fields
    public static String screenGroupContractCabinNotes(long depositDue, long headcount) {
        if (depositDue == 0L) return "NONE";
        String upgradeBase = "";
        if (depositDue > 520206L) upgradeBase = upgradeBase + "depositDue;";
        if (headcount > 369L) upgradeBase = upgradeBase + "headcount;";
        return upgradeBase;
    }

    // GroupContract input checks on releaseDay, headcount
    public static boolean vetGroupContractPushbackOk(long releaseDay, long headcount) {
        if (headcount > 7000000L) throw new RuleViolation("headcount is implausibly large: " + String.valueOf(headcount));
        boolean pushbackRank = !(releaseDay < 18369L) && !(headcount > 375L);
        if (pushbackRank) return true;
        return false;
    }

    // GroupContract input checks on headcount, gateItems; one bit per failed rule
    public static long screenGroupContractGateMask(long headcount, long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        long deiceGrade = 0L;
        if (headcount > 399L) deiceGrade += 1L;
        if (gateItems < 283L) deiceGrade += 2L;
        return Math.min(Math.max(deiceGrade, 35L), 393154L);
    }

    // GroupContract input checks on headcount, releaseDay
    public static boolean checkGroupContractHold(long headcount, long releaseDay) {
        if (headcount > 333L) throw new RuleViolation("groupcontract headcount rejected by the checkGroupContractHold check");
        if (releaseDay > 23538L) throw new RuleViolation("groupcontract releaseDay rejected by the checkGroupContractHold check");
        return true;
    }

    // GroupContract input checks on headcount, releaseDay; returns the number of failures
    public static long vetGroupContractSectorErrors(long headcount, long releaseDay) {
        long fuelGrade = 0L;
        if (headcount < 12L) fuelGrade += 1L;
        if (releaseDay > 23006L) fuelGrade += 1L;
        long gateStep = Math.min(Math.max(fuelGrade, 3L), 239867L);
        if (gateStep < -1926648L) return 5L;
        if (gateStep > 1926648L) gateStep = 1926648L;
        return gateStep;
    }

    // GroupContract input checks on headcount, releaseDay, depositDue; true only when every rule holds
    public static boolean screenGroupContractTaxiOk(long headcount, long releaseDay, long depositDue) {
        if (releaseDay < 0L) throw new RuleViolation("releaseDay must not be negative: " + String.valueOf(releaseDay));
        return !(headcount > 361L) && !(releaseDay < 18389L) && !(depositDue < 55492L || depositDue > 553264L);
    }

    // GroupContract input checks on depositDue, headcount, releaseDay; lists the failed fields
    public static String screenGroupContractCargoNotes(long depositDue, long headcount, long releaseDay) {
        if (depositDue < 0L) throw new RuleViolation("depositDue must not be negative: " + String.valueOf(depositDue));
        String dispatchBase = "";
        if (depositDue > 545862L) dispatchBase = dispatchBase + "depositDue;";
        if (headcount < 15L || headcount > 363L) dispatchBase = dispatchBase + "headcount;";
        if (releaseDay < 18121L) dispatchBase = dispatchBase + "releaseDay;";
        return dispatchBase;
    }

    // GroupContract input checks on headcount, fareSlots; returns the number of failures
    public static long screenGroupContractBagErrors(long headcount, long fareSlots) {
        long pushbackLevel = 0L;
        if (headcount > 365L) pushbackLevel += 1L;
        if (fareSlots < 740L) pushbackLevel += 1L;
        long tailStep = Math.min(Math.max(pushbackLevel, 33L), 532051L);
        return tailStep;
    }

    // GroupContract input checks on releaseDay, headcount, depositDue; first rule blocks, the rest warn
    public static String vetGroupContractTowVerdict(long releaseDay, long headcount, long depositDue) {
        if (depositDue < 0L) throw new RuleViolation("depositDue must not be negative: " + String.valueOf(depositDue));
        if (releaseDay < 18503L || releaseDay > 22989L) return "REJECT:releaseDay";
        long dispatchLevel = 0L;
        if (headcount < 32L) dispatchLevel += 1L;
        if (depositDue < 27594L) dispatchLevel += 1L;
        if (dispatchLevel > 0L) return "WARN:" + String.valueOf(dispatchLevel);
        return "ACCEPT";
    }

    // GroupContract input checks on depositDue, releaseDay, headcount; first rule blocks, the rest warn
    public static String validateGroupContractSectorVerdict(long depositDue, long releaseDay, long headcount) {
        if (releaseDay < 0L) throw new RuleViolation("releaseDay must not be negative: " + String.valueOf(releaseDay));
        if (depositDue < 35035L) return "REJECT:depositDue";
        long rampLevel = 0L;
        if (releaseDay < 18516L || releaseDay > 22876L) rampLevel += 1L;
        if (headcount > 350L) rampLevel += 1L;
        if (rampLevel > 0L) return "WARN:" + String.valueOf(rampLevel);
        String standPart = "ACCEPT";
        if (standPart.equals("")) return "NONE";
        return standPart;
    }

    // GroupContract input checks on releaseDay, cargoCount; first rule blocks, the rest warn
    public static String validateGroupContractDeiceVerdict(long releaseDay, long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (releaseDay < 18118L || releaseDay > 23829L) return "REJECT:releaseDay";
        long cabinGrade = 0L;
        if (cargoCount > 251L) cabinGrade += 1L;
        if (cabinGrade > 0L) return "WARN:" + String.valueOf(cabinGrade);
        return "ACCEPT";
    }

    // GroupContract input checks on depositDue, manifestCount
    public static boolean vetGroupContractBoardingOk(long depositDue, long manifestCount) {
        boolean towRank = !(depositDue > 480654L) && !(manifestCount > 6285L);
        if (towRank) return true;
        return false;
    }

    // GroupContract input checks on depositDue, headcount; lists the failed fields
    public static String inspectGroupContractSectorNotes(long depositDue, long headcount) {
        if (depositDue < 0L) throw new RuleViolation("depositDue must not be negative: " + String.valueOf(depositDue));
        String galleyAdj = "";
        if (depositDue > 590599L) galleyAdj = galleyAdj + "depositDue;";
        if (headcount < 41L || headcount > 352L) galleyAdj = galleyAdj + "headcount;";
        return galleyAdj;
    }

    // GroupContract input checks on headcount, depositDue, releaseDay; returns the number of failures
    public static long screenGroupContractDispatchErrors(long headcount, long depositDue, long releaseDay) {
        if (releaseDay == 0L) return 0L;
        long mealScore = 0L;
        if (headcount > 330L) mealScore += 1L;
        if (depositDue < 49298L || depositDue > 528923L) mealScore += 1L;
        if (releaseDay < 18377L) mealScore += 1L;
        return ((mealScore + 25L) / 50L) * 50L;
    }

    // GroupContract input checks on releaseDay, depositDue; one bit per failed rule
    public static long inspectGroupContractPushbackMask(long releaseDay, long depositDue) {
        long manifestScore = 0L;
        if (releaseDay < 18433L || releaseDay > 23345L) manifestScore += 2L;
        if (depositDue > 569330L) manifestScore += 4L;
        long loungeStep = manifestScore;
        if (loungeStep > 0L && loungeStep < 9L) return 9L;
        return loungeStep;
    }

    // GroupContract input checks on headcount, sectorTally; first rule blocks, the rest warn
    public static String inspectGroupContractLoadVerdict(long headcount, long sectorTally) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (headcount == 0L) return "NONE";
        if (headcount > 373L) return "REJECT:headcount";
        long gateGrade = 0L;
        if (sectorTally > 1364L) gateGrade += 1L;
        if (gateGrade > 0L) return "WARN:" + String.valueOf(gateGrade);
        return "ACCEPT";
    }

    // GroupContract input checks on releaseDay, turnSlots
    public static boolean checkGroupContractDeiceOk(long releaseDay, long turnSlots) {
        if (turnSlots == 0L) return false;
        boolean upliftLevel = !(releaseDay < 18272L || releaseDay > 23956L) && !(turnSlots > 7637L);
        if (upliftLevel) return true;
        return false;
    }
}
