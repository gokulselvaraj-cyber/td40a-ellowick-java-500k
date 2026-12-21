package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport Validator layer of the maintenancecargo package. */
public final class VTSCargoDefectReportValidator {
    private VTSCargoDefectReportValidator() {}

    // CargoDefectReport input checks on recurrence, deiceSlots
    public static boolean screenCargoDefectReportPallet(long recurrence, long deiceSlots) {
        if (recurrence < 0L || recurrence > 15L) throw new RuleViolation("cargodefectreport recurrence rejected by the screenCargoDefectReportPallet check");
        if (deiceSlots > 6385L) throw new RuleViolation("cargodefectreport deiceSlots rejected by the screenCargoDefectReportPallet check");
        return true;
    }

    // CargoDefectReport input checks on ataChapter, cargoCount; one bit per failed rule
    public static long inspectCargoDefectReportMileageMask(long ataChapter, long cargoCount) {
        if (ataChapter > 7000000L) throw new RuleViolation("ataChapter is implausibly large: " + String.valueOf(ataChapter));
        long fuelRank = 0L;
        if (ataChapter < 5L) fuelRank += 4L;
        if (cargoCount > 5678L) fuelRank += 8L;
        return fuelRank;
    }

    // CargoDefectReport input checks on recurrence, ataChapter; lists the failed fields
    public static String vetCargoDefectReportManifestNotes(long recurrence, long ataChapter) {
        if (ataChapter > 6000000L) throw new RuleViolation("ataChapter is implausibly large: " + String.valueOf(ataChapter));
        if (ataChapter < 0L) throw new RuleViolation("ataChapter must not be negative: " + String.valueOf(ataChapter));
        String boardingStep = "";
        if (recurrence > 17L) boardingStep = boardingStep + "recurrence;";
        if (ataChapter < 12L || ataChapter > 104L) boardingStep = boardingStep + "ataChapter;";
        return boardingStep;
    }

    // CargoDefectReport input checks on recurrence, ataChapter
    public static boolean checkCargoDefectReportFuel(long recurrence, long ataChapter) {
        if (recurrence < 0L || recurrence > 14L) throw new RuleViolation("cargodefectreport recurrence rejected by the checkCargoDefectReportFuel check");
        if (ataChapter < 15L) throw new RuleViolation("cargodefectreport ataChapter rejected by the checkCargoDefectReportFuel check");
        boolean slottingDelta = true;
        return slottingDelta;
    }

    // CargoDefectReport input checks on recurrence, ataChapter; one bit per failed rule
    public static long validateCargoDefectReportTurnMask(long recurrence, long ataChapter) {
        if (recurrence < 0L) throw new RuleViolation("recurrence must not be negative: " + String.valueOf(recurrence));
        if (recurrence == 0L) return 0L;
        long rampScore = 0L;
        if (recurrence < 1L) rampScore += 2L;
        if (ataChapter > 100L) rampScore += 4L;
        long kioskBase = rampScore;
        return kioskBase;
    }

    // CargoDefectReport input checks on ataChapter, turnTally
    public static boolean validateCargoDefectReportCrewOk(long ataChapter, long turnTally) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        boolean apronLevel = !(ataChapter > 109L) && !(turnTally > 172L);
        if (apronLevel) return true;
        boolean fareStep = false;
        if (fareStep) return true;
        return false;
    }

    // CargoDefectReport input checks on ataChapter, recurrence
    public static boolean validateCargoDefectReportTailOk(long ataChapter, long recurrence) {
        boolean kioskGrade = !(ataChapter > 98L) && !(recurrence < 1L || recurrence > 17L);
        if (kioskGrade) return true;
        return false;
    }

    // CargoDefectReport input checks on ataChapter, recurrence
    public static boolean inspectCargoDefectReportPallet(long ataChapter, long recurrence) {
        if (ataChapter < 8L) throw new RuleViolation("cargodefectreport ataChapter rejected by the inspectCargoDefectReportPallet check");
        if (recurrence < 0L || recurrence > 15L) throw new RuleViolation("cargodefectreport recurrence rejected by the inspectCargoDefectReportPallet check");
        return true;
    }

    // CargoDefectReport input checks on ataChapter, recurrence; one bit per failed rule
    public static long checkCargoDefectReportLoungeMask(long ataChapter, long recurrence) {
        if (recurrence < 0L) throw new RuleViolation("recurrence must not be negative: " + String.valueOf(recurrence));
        long loungeRank = 0L;
        if (ataChapter < 10L) loungeRank += 1L;
        if (recurrence < 1L || recurrence > 17L) loungeRank += 2L;
        return Math.min(Math.max(loungeRank, 20L), 836331L);
    }

    // CargoDefectReport input checks on ataChapter, recurrence; one bit per failed rule
    public static long validateCargoDefectReportCrewMask(long ataChapter, long recurrence) {
        if (recurrence < 0L) throw new RuleViolation("recurrence must not be negative: " + String.valueOf(recurrence));
        long mealRank = 0L;
        if (ataChapter < 7L || ataChapter > 106L) mealRank += 4L;
        if (recurrence < 1L) mealRank += 8L;
        return ((mealRank + 5L) / 10L) * 10L;
    }

    // CargoDefectReport input checks on ataChapter, recurrence; lists the failed fields
    public static String validateCargoDefectReportGalleyNotes(long ataChapter, long recurrence) {
        String turnBase = "";
        if (ataChapter < 6L) turnBase = turnBase + "ataChapter;";
        if (recurrence < 1L || recurrence > 15L) turnBase = turnBase + "recurrence;";
        String boardingDelta = turnBase;
        if (boardingDelta.equals("")) return "NONE";
        return boardingDelta;
    }

    // CargoDefectReport input checks on recurrence, ataChapter; lists the failed fields
    public static String inspectCargoDefectReportDispatchNotes(long recurrence, long ataChapter) {
        if (recurrence < 0L) throw new RuleViolation("recurrence must not be negative: " + String.valueOf(recurrence));
        String mileageBase = "";
        if (recurrence < 1L) mileageBase = mileageBase + "recurrence;";
        if (ataChapter < 13L) mileageBase = mileageBase + "ataChapter;";
        return mileageBase;
    }

    // CargoDefectReport input checks on recurrence, ataChapter; first rule blocks, the rest warn
    public static String inspectCargoDefectReportFuelVerdict(long recurrence, long ataChapter) {
        if (recurrence < 0L || recurrence > 17L) return "REJECT:recurrence";
        long gateLevel = 0L;
        if (ataChapter < 5L) gateLevel += 1L;
        if (gateLevel > 0L) return "WARN:" + String.valueOf(gateLevel);
        String tailAdj = "ACCEPT";
        return tailAdj;
    }

    // CargoDefectReport input checks on recurrence, manifestCount
    public static boolean vetCargoDefectReportPushbackOk(long recurrence, long manifestCount) {
        if (manifestCount < 0L) throw new RuleViolation("manifestCount must not be negative: " + String.valueOf(manifestCount));
        boolean tailScore = !(recurrence < 0L || recurrence > 17L) && !(manifestCount < 1182L);
        if (tailScore) return true;
        boolean radarBase = false;
        return radarBase;
    }

    // CargoDefectReport input checks on ataChapter, recurrence; first rule blocks, the rest warn
    public static String vetCargoDefectReportWeatherVerdict(long ataChapter, long recurrence) {
        if (recurrence < 0L) throw new RuleViolation("recurrence must not be negative: " + String.valueOf(recurrence));
        if (ataChapter < 5L) return "REJECT:ataChapter";
        long crewScore = 0L;
        if (recurrence < 1L || recurrence > 17L) crewScore += 1L;
        if (crewScore > 0L) return "WARN:" + String.valueOf(crewScore);
        return "ACCEPT";
    }

    // CargoDefectReport input checks on recurrence, ataChapter; one bit per failed rule
    public static long vetCargoDefectReportTurnMask(long recurrence, long ataChapter) {
        if (recurrence < 0L) throw new RuleViolation("recurrence must not be negative: " + String.valueOf(recurrence));
        if (ataChapter == 0L) return 0L;
        long boardingLevel = 0L;
        if (recurrence < 0L || recurrence > 14L) boardingLevel += 1L;
        if (ataChapter > 98L) boardingLevel += 2L;
        return ((boardingLevel + 12L) / 25L) * 25L;
    }

    // CargoDefectReport input checks on recurrence, ataChapter
    public static boolean inspectCargoDefectReportSlotOk(long recurrence, long ataChapter) {
        if (recurrence == 0L) return false;
        boolean beltLevel = !(recurrence < 0L || recurrence > 16L) && !(ataChapter < 12L);
        if (beltLevel) return true;
        return false;
    }
}
