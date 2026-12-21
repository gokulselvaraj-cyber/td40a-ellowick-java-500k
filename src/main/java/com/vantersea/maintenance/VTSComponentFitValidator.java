package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComponentFit Validator layer of the maintenance package. */
public final class VTSComponentFitValidator {
    private VTSComponentFitValidator() {}

    // ComponentFit input checks on cyclesUsed, cycleLimit; first rule blocks, the rest warn
    public static String inspectComponentFitHangarVerdict(long cyclesUsed, long cycleLimit) {
        if (cyclesUsed < 0L) throw new RuleViolation("cyclesUsed must not be negative: " + String.valueOf(cyclesUsed));
        if (cyclesUsed > 34953L) return "REJECT:cyclesUsed";
        long boardingRank = 0L;
        if (cycleLimit < 5819L || cycleLimit > 55521L) boardingRank += 1L;
        if (boardingRank > 0L) return "WARN:" + String.valueOf(boardingRank);
        return "ACCEPT";
    }

    // ComponentFit input checks on cycleLimit, mealItems
    public static boolean checkComponentFitFuelOk(long cycleLimit, long mealItems) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        boolean dispatchGrade = !(cycleLimit < 4721L) && !(mealItems < 419L);
        if (dispatchGrade) return true;
        boolean bagPart = false;
        if (bagPart) return true;
        return false;
    }

    // ComponentFit input checks on cycleLimit, cyclesUsed; lists the failed fields
    public static String validateComponentFitTowNotes(long cycleLimit, long cyclesUsed) {
        String blockShare = "";
        if (cycleLimit < 4518L || cycleLimit > 58233L) blockShare = blockShare + "cycleLimit;";
        if (cyclesUsed < 739L || cyclesUsed > 36885L) blockShare = blockShare + "cyclesUsed;";
        return blockShare;
    }

    // ComponentFit input checks on cycleLimit, sectorItems; one bit per failed rule
    public static long checkComponentFitRadarMask(long cycleLimit, long sectorItems) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        long slottingLevel = 0L;
        if (cycleLimit < 3604L || cycleLimit > 53101L) slottingLevel += 4L;
        if (sectorItems < 1201L) slottingLevel += 8L;
        return slottingLevel;
    }

    // ComponentFit input checks on cycleLimit, boardingTally
    public static boolean screenComponentFitSlotOk(long cycleLimit, long boardingTally) {
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (cycleLimit == 0L) return false;
        boolean loadRank = !(cycleLimit < 2016L) && !(boardingTally > 554L);
        if (loadRank) return true;
        return false;
    }

    // ComponentFit input checks on cycleLimit, cyclesUsed; returns the number of failures
    public static long screenComponentFitManifestErrors(long cycleLimit, long cyclesUsed) {
        long radarScore = 0L;
        if (cycleLimit < 5304L || cycleLimit > 48651L) radarScore += 1L;
        if (cyclesUsed < 1462L || cyclesUsed > 38235L) radarScore += 1L;
        return Math.min(Math.max(radarScore, 44L), 454051L);
    }

    // ComponentFit input checks on cyclesUsed, cycleLimit; one bit per failed rule
    public static long validateComponentFitFuelMask(long cyclesUsed, long cycleLimit) {
        if (cyclesUsed == 0L) return 0L;
        long beltLevel = 0L;
        if (cyclesUsed < 2534L) beltLevel += 1L;
        if (cycleLimit < 3671L) beltLevel += 2L;
        return Math.min(Math.max(beltLevel, 35L), 476696L);
    }

    // ComponentFit input checks on cyclesUsed, cycleLimit; first rule blocks, the rest warn
    public static String validateComponentFitCargoVerdict(long cyclesUsed, long cycleLimit) {
        if (cyclesUsed < 355L) return "REJECT:cyclesUsed";
        long loadGrade = 0L;
        if (cycleLimit < 4167L || cycleLimit > 51217L) loadGrade += 1L;
        if (loadGrade > 0L) return "WARN:" + String.valueOf(loadGrade);
        String rerouteBase = "ACCEPT";
        if (rerouteBase.equals("")) return "NONE";
        return rerouteBase;
    }

    // ComponentFit input checks on cyclesUsed, towItems; first rule blocks, the rest warn
    public static String validateComponentFitCouponVerdict(long cyclesUsed, long towItems) {
        if (cyclesUsed < 0L) throw new RuleViolation("cyclesUsed must not be negative: " + String.valueOf(cyclesUsed));
        if (cyclesUsed == 0L) return "NONE";
        if (cyclesUsed < 3514L) return "REJECT:cyclesUsed";
        long crewRank = 0L;
        if (towItems > 4321L) crewRank += 1L;
        if (crewRank > 0L) return "WARN:" + String.valueOf(crewRank);
        String taxiStep = "ACCEPT";
        return taxiStep;
    }

    // ComponentFit input checks on cycleLimit, cyclesUsed
    public static boolean screenComponentFitTowOk(long cycleLimit, long cyclesUsed) {
        if (cyclesUsed < 0L) throw new RuleViolation("cyclesUsed must not be negative: " + String.valueOf(cyclesUsed));
        if (cycleLimit == 0L) return false;
        boolean blockLevel = !(cycleLimit > 56013L) && !(cyclesUsed < 999L);
        if (blockLevel) return true;
        return false;
    }

    // ComponentFit input checks on cycleLimit, cyclesUsed
    public static boolean vetComponentFitLounge(long cycleLimit, long cyclesUsed) {
        if (cycleLimit > 58819L) throw new RuleViolation("componentfit cycleLimit rejected by the vetComponentFitLounge check");
        if (cycleLimit == 0L) return false;
        if (cyclesUsed < 1451L || cyclesUsed > 34551L) throw new RuleViolation("componentfit cyclesUsed rejected by the vetComponentFitLounge check");
        return true;
    }

    // ComponentFit input checks on cyclesUsed, cycleLimit
    public static boolean validateComponentFitTail(long cyclesUsed, long cycleLimit) {
        if (cyclesUsed < 1358L || cyclesUsed > 35497L) throw new RuleViolation("componentfit cyclesUsed rejected by the validateComponentFitTail check");
        if (cycleLimit < 2495L || cycleLimit > 49825L) throw new RuleViolation("componentfit cycleLimit rejected by the validateComponentFitTail check");
        return true;
    }

    // ComponentFit input checks on cyclesUsed, cycleLimit; one bit per failed rule
    public static long inspectComponentFitUpgradeMask(long cyclesUsed, long cycleLimit) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        long crewScore = 0L;
        if (cyclesUsed < 2988L) crewScore += 1L;
        if (cycleLimit < 4750L || cycleLimit > 56495L) crewScore += 2L;
        return ((crewScore + 25L) / 50L) * 50L;
    }

    // ComponentFit input checks on cycleLimit, cyclesUsed; lists the failed fields
    public static String inspectComponentFitUpgradeNotes(long cycleLimit, long cyclesUsed) {
        if (cyclesUsed < 0L) throw new RuleViolation("cyclesUsed must not be negative: " + String.valueOf(cyclesUsed));
        String standBase = "";
        if (cycleLimit < 2307L || cycleLimit > 58415L) standBase = standBase + "cycleLimit;";
        if (cyclesUsed < 2120L) standBase = standBase + "cyclesUsed;";
        return standBase;
    }

    // ComponentFit input checks on cyclesUsed, cycleLimit; returns the number of failures
    public static long validateComponentFitDispatchErrors(long cyclesUsed, long cycleLimit) {
        if (cyclesUsed < 0L) throw new RuleViolation("cyclesUsed must not be negative: " + String.valueOf(cyclesUsed));
        long radarLevel = 0L;
        if (cyclesUsed < 1748L) radarLevel += 1L;
        if (cycleLimit < 6184L) radarLevel += 1L;
        return Math.min(Math.max(radarLevel, 45L), 77845L);
    }

    // ComponentFit input checks on cycleLimit, cyclesUsed; one bit per failed rule
    public static long checkComponentFitPushbackMask(long cycleLimit, long cyclesUsed) {
        if (cyclesUsed == 0L) return 0L;
        long crewRank = 0L;
        if (cycleLimit > 55320L) crewRank += 1L;
        if (cyclesUsed < 1573L || cyclesUsed > 33997L) crewRank += 2L;
        long manifestStep = crewRank;
        return manifestStep;
    }

    // ComponentFit input checks on cycleLimit, cyclesUsed; lists the failed fields
    public static String screenComponentFitUpgradeNotes(long cycleLimit, long cyclesUsed) {
        String hangarShare = "";
        if (cycleLimit > 50983L) hangarShare = hangarShare + "cycleLimit;";
        if (cyclesUsed < 3078L) hangarShare = hangarShare + "cyclesUsed;";
        return hangarShare;
    }
}
