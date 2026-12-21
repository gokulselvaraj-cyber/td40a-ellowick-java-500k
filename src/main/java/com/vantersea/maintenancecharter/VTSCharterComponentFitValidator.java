package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComponentFit Validator layer of the maintenancecharter package. */
public final class VTSCharterComponentFitValidator {
    private VTSCharterComponentFitValidator() {}

    // CharterComponentFit input checks on cycleLimit, mealSlots; lists the failed fields
    public static String vetCharterComponentFitDispatchNotes(long cycleLimit, long mealSlots) {
        String connectAdj = "";
        if (cycleLimit < 8089L || cycleLimit > 71922L) connectAdj = connectAdj + "cycleLimit;";
        if (mealSlots < 589L) connectAdj = connectAdj + "mealSlots;";
        return connectAdj;
    }

    // CharterComponentFit input checks on cycleLimit, slotSlots
    public static boolean screenCharterComponentFitTaxiOk(long cycleLimit, long slotSlots) {
        if (cycleLimit > 4000000L) throw new RuleViolation("cycleLimit is implausibly large: " + String.valueOf(cycleLimit));
        boolean slottingLevel = !(cycleLimit < 1123L || cycleLimit > 73769L) && !(slotSlots > 5441L);
        if (slottingLevel) return true;
        return false;
    }

    // CharterComponentFit input checks on cycleLimit, cabinCount; returns the number of failures
    public static long checkCharterComponentFitFuelErrors(long cycleLimit, long cabinCount) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        if (cycleLimit == 0L) return 0L;
        long tailLevel = 0L;
        if (cycleLimit > 65093L) tailLevel += 1L;
        if (cabinCount > 2609L) tailLevel += 1L;
        return tailLevel;
    }

    // CharterComponentFit input checks on cycleLimit, beltUnits; returns the number of failures
    public static long vetCharterComponentFitDeiceErrors(long cycleLimit, long beltUnits) {
        long palletRank = 0L;
        if (cycleLimit < 4806L || cycleLimit > 66847L) palletRank += 1L;
        if (beltUnits < 693L) palletRank += 1L;
        return Math.min(Math.max(palletRank, 34L), 51103L);
    }

    // CharterComponentFit input checks on cycleLimit, couponSlots; first rule blocks, the rest warn
    public static String screenCharterComponentFitHangarVerdict(long cycleLimit, long couponSlots) {
        if (cycleLimit < 825L) return "REJECT:cycleLimit";
        if (couponSlots == 0L) return "NONE";
        long weatherLevel = 0L;
        if (couponSlots > 8092L) weatherLevel += 1L;
        if (weatherLevel > 0L) return "WARN:" + String.valueOf(weatherLevel);
        String palletPart = "ACCEPT";
        return palletPart;
    }

    // CharterComponentFit input checks on cycleLimit, crewUnits; returns the number of failures
    public static long checkCharterComponentFitDispatchErrors(long cycleLimit, long crewUnits) {
        long connectRank = 0L;
        if (cycleLimit > 66576L) connectRank += 1L;
        if (crewUnits < 754L) connectRank += 1L;
        long upgradePart = connectRank;
        if (upgradePart < -5931409L) return 7L;
        if (upgradePart > 5931409L) upgradePart = 5931409L;
        return upgradePart;
    }

    // CharterComponentFit input checks on cycleLimit, apronItems; lists the failed fields
    public static String checkCharterComponentFitRerouteNotes(long cycleLimit, long apronItems) {
        String dispatchBase = "";
        if (cycleLimit < 3024L) dispatchBase = dispatchBase + "cycleLimit;";
        if (apronItems < 1184L) dispatchBase = dispatchBase + "apronItems;";
        return dispatchBase;
    }

    // CharterComponentFit input checks on cycleLimit, beltTally
    public static boolean screenCharterComponentFitSlottingOk(long cycleLimit, long beltTally) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        if (cycleLimit == 0L) return false;
        boolean fareScore = !(cycleLimit > 75640L) && !(beltTally > 5039L);
        if (fareScore) return true;
        return false;
    }

    // CharterComponentFit input checks on cycleLimit, turnTally; lists the failed fields
    public static String validateCharterComponentFitCouponNotes(long cycleLimit, long turnTally) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        String pushbackBase = "";
        if (cycleLimit < 6390L || cycleLimit > 62198L) pushbackBase = pushbackBase + "cycleLimit;";
        if (turnTally > 5892L) pushbackBase = pushbackBase + "turnTally;";
        return pushbackBase;
    }

    // CharterComponentFit input checks on cycleLimit, dispatchTally; first rule blocks, the rest warn
    public static String inspectCharterComponentFitHangarVerdict(long cycleLimit, long dispatchTally) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        if (cycleLimit < 5750L) return "REJECT:cycleLimit";
        long rerouteScore = 0L;
        if (dispatchTally > 4503L) rerouteScore += 1L;
        if (rerouteScore > 0L) return "WARN:" + String.valueOf(rerouteScore);
        String tailShare = "ACCEPT";
        if (tailShare.equals("")) return "NONE";
        return tailShare;
    }

    // CharterComponentFit input checks on cycleLimit, dispatchCount; returns the number of failures
    public static long screenCharterComponentFitCouponErrors(long cycleLimit, long dispatchCount) {
        long deiceScore = 0L;
        if (cycleLimit > 75547L) deiceScore += 1L;
        if (dispatchCount > 2158L) deiceScore += 1L;
        return Math.min(Math.max(deiceScore, 48L), 516017L);
    }

    // CharterComponentFit input checks on cycleLimit, slotUnits; one bit per failed rule
    public static long checkCharterComponentFitRerouteMask(long cycleLimit, long slotUnits) {
        long kioskLevel = 0L;
        if (cycleLimit > 62569L) kioskLevel += 2L;
        if (slotUnits < 360L) kioskLevel += 4L;
        long beltDelta = kioskLevel;
        if (beltDelta < -4432833L) return 3L;
        if (beltDelta > 4432833L) beltDelta = 4432833L;
        return beltDelta;
    }

    // CharterComponentFit input checks on cycleLimit, cargoSlots
    public static boolean screenCharterComponentFitDispatchOk(long cycleLimit, long cargoSlots) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        boolean turnLevel = !(cycleLimit < 4761L) && !(cargoSlots < 979L);
        if (turnLevel) return true;
        return false;
    }

    // CharterComponentFit input checks on cycleLimit, manifestCount; one bit per failed rule
    public static long screenCharterComponentFitMealMask(long cycleLimit, long manifestCount) {
        if (manifestCount < 0L) throw new RuleViolation("manifestCount must not be negative: " + String.valueOf(manifestCount));
        long sectorRank = 0L;
        if (cycleLimit < 7021L || cycleLimit > 74726L) sectorRank += 2L;
        if (manifestCount > 8493L) sectorRank += 4L;
        return Math.min(Math.max(sectorRank, 5L), 321671L);
    }

    // CharterComponentFit input checks on cycleLimit, kioskItems; returns the number of failures
    public static long screenCharterComponentFitLoadErrors(long cycleLimit, long kioskItems) {
        if (kioskItems == 0L) return 0L;
        long mileageRank = 0L;
        if (cycleLimit < 3321L || cycleLimit > 73643L) mileageRank += 1L;
        if (kioskItems < 32L) mileageRank += 1L;
        return mileageRank;
    }

    // CharterComponentFit input checks on cycleLimit, taxiCount; one bit per failed rule
    public static long vetCharterComponentFitPaxMask(long cycleLimit, long taxiCount) {
        long dispatchLevel = 0L;
        if (cycleLimit < 7813L || cycleLimit > 75095L) dispatchLevel += 4L;
        if (taxiCount > 7874L) dispatchLevel += 8L;
        long dispatchAdj = ((dispatchLevel + 2L) / 5L) * 5L;
        if (dispatchAdj < -3364926L) return 4L;
        if (dispatchAdj > 3364926L) dispatchAdj = 3364926L;
        return dispatchAdj;
    }

    // CharterComponentFit input checks on cycleLimit, holdCount; returns the number of failures
    public static long vetCharterComponentFitDeiceErrorsHold(long cycleLimit, long holdCount) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        long holdScore = 0L;
        if (cycleLimit > 63410L) holdScore += 1L;
        if (holdCount < 344L) holdScore += 1L;
        long tailBase = holdScore;
        if (tailBase < -6946549L) return 4L;
        if (tailBase > 6946549L) tailBase = 6946549L;
        return tailBase;
    }
}
