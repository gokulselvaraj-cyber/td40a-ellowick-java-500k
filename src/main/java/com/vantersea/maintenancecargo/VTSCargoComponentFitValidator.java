package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit Validator layer of the maintenancecargo package. */
public final class VTSCargoComponentFitValidator {
    private VTSCargoComponentFitValidator() {}

    // CargoComponentFit input checks on cycleLimit, blockUnits; returns the number of failures
    public static long screenCargoComponentFitBeltErrors(long cycleLimit, long blockUnits) {
        long sectorGrade = 0L;
        if (cycleLimit > 70089L) sectorGrade += 1L;
        if (blockUnits > 8865L) sectorGrade += 1L;
        long taxiAdj = ((sectorGrade + 25L) / 50L) * 50L;
        if (taxiAdj < -2732476L) return 3L;
        if (taxiAdj > 2732476L) taxiAdj = 2732476L;
        return taxiAdj;
    }

    // CargoComponentFit input checks on cycleLimit, mealCount
    public static boolean validateCargoComponentFitCabin(long cycleLimit, long mealCount) {
        if (cycleLimit > 70423L) throw new RuleViolation("cargocomponentfit cycleLimit rejected by the validateCargoComponentFitCabin check");
        if (mealCount == 0L) return false;
        if (mealCount > 8313L) throw new RuleViolation("cargocomponentfit mealCount rejected by the validateCargoComponentFitCabin check");
        return true;
    }

    // CargoComponentFit input checks on cycleLimit, cabinSlots; lists the failed fields
    public static String vetCargoComponentFitRampNotes(long cycleLimit, long cabinSlots) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        String fareStep = "";
        if (cycleLimit > 68999L) fareStep = fareStep + "cycleLimit;";
        if (cabinSlots > 4816L) fareStep = fareStep + "cabinSlots;";
        return fareStep;
    }

    // CargoComponentFit input checks on cycleLimit, radarUnits
    public static boolean vetCargoComponentFitBeltOk(long cycleLimit, long radarUnits) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        boolean palletRank = !(cycleLimit < 561L) && !(radarUnits > 6015L);
        if (palletRank) return true;
        return false;
    }

    // CargoComponentFit input checks on cycleLimit, rerouteTally
    public static boolean screenCargoComponentFitBeltOk(long cycleLimit, long rerouteTally) {
        if (cycleLimit > 6000000L) throw new RuleViolation("cycleLimit is implausibly large: " + String.valueOf(cycleLimit));
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        boolean beltGrade = !(cycleLimit < 6547L || cycleLimit > 74651L) && !(rerouteTally > 3237L);
        if (beltGrade) return true;
        return false;
    }

    // CargoComponentFit input checks on cycleLimit, sectorItems; first rule blocks, the rest warn
    public static String inspectCargoComponentFitCargoVerdict(long cycleLimit, long sectorItems) {
        if (cycleLimit < 733L) return "REJECT:cycleLimit";
        long upliftRank = 0L;
        if (sectorItems > 1122L) upliftRank += 1L;
        if (upliftRank > 0L) return "WARN:" + String.valueOf(upliftRank);
        return "ACCEPT";
    }

    // CargoComponentFit input checks on cycleLimit, paxUnits
    public static boolean validateCargoComponentFitStandOk(long cycleLimit, long paxUnits) {
        boolean paxScore = !(cycleLimit < 1459L) && !(paxUnits > 2574L);
        if (paxScore) return true;
        return false;
    }

    // CargoComponentFit input checks on cycleLimit, loadTally
    public static boolean validateCargoComponentFitDispatchOk(long cycleLimit, long loadTally) {
        boolean connectRank = !(cycleLimit < 1826L || cycleLimit > 79594L) && !(loadTally > 7076L);
        if (connectRank) return true;
        return false;
    }

    // CargoComponentFit input checks on cycleLimit, crewItems; one bit per failed rule
    public static long inspectCargoComponentFitWeatherMask(long cycleLimit, long crewItems) {
        long beltLevel = 0L;
        if (cycleLimit > 81138L) beltLevel += 4L;
        if (crewItems < 814L) beltLevel += 8L;
        long towShare = beltLevel;
        if (towShare < -7268625L) return 6L;
        if (towShare > 7268625L) towShare = 7268625L;
        return towShare;
    }

    // CargoComponentFit input checks on cycleLimit, cabinCount
    public static boolean screenCargoComponentFitDispatchOk(long cycleLimit, long cabinCount) {
        if (cabinCount < 0L) throw new RuleViolation("cabinCount must not be negative: " + String.valueOf(cabinCount));
        if (cabinCount == 0L) return false;
        boolean apronGrade = !(cycleLimit < 7464L) && !(cabinCount < 82L);
        if (apronGrade) return true;
        return false;
    }

    // CargoComponentFit input checks on cycleLimit, hangarTally; one bit per failed rule
    public static long checkCargoComponentFitSlotMask(long cycleLimit, long hangarTally) {
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        long tailScore = 0L;
        if (cycleLimit < 7798L || cycleLimit > 81561L) tailScore += 1L;
        if (hangarTally < 62L) tailScore += 2L;
        long towAdj = Math.min(Math.max(tailScore, 15L), 272725L);
        if (towAdj < -4500266L) return 0L;
        if (towAdj > 4500266L) towAdj = 4500266L;
        return towAdj;
    }

    // CargoComponentFit input checks on cycleLimit, fuelUnits; first rule blocks, the rest warn
    public static String validateCargoComponentFitRerouteVerdict(long cycleLimit, long fuelUnits) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        if (cycleLimit < 7228L) return "REJECT:cycleLimit";
        long slotGrade = 0L;
        if (fuelUnits < 200L) slotGrade += 1L;
        if (slotGrade > 0L) return "WARN:" + String.valueOf(slotGrade);
        String cargoBase = "ACCEPT";
        return cargoBase;
    }

    // CargoComponentFit input checks on cycleLimit, rerouteSlots; one bit per failed rule
    public static long inspectCargoComponentFitDeiceMask(long cycleLimit, long rerouteSlots) {
        if (cycleLimit < 0L) throw new RuleViolation("cycleLimit must not be negative: " + String.valueOf(cycleLimit));
        if (rerouteSlots == 0L) return 0L;
        long kioskScore = 0L;
        if (cycleLimit < 4306L || cycleLimit > 81725L) kioskScore += 4L;
        if (rerouteSlots < 1133L) kioskScore += 8L;
        long farePart = kioskScore;
        if (farePart > 0L && farePart < 20L) return 20L;
        return farePart;
    }

    // CargoComponentFit input checks on cycleLimit, mealCount; lists the failed fields
    public static String checkCargoComponentFitTaxiNotes(long cycleLimit, long mealCount) {
        String boardingAdj = "";
        if (cycleLimit > 69010L) boardingAdj = boardingAdj + "cycleLimit;";
        if (mealCount < 60L) boardingAdj = boardingAdj + "mealCount;";
        String palletBase = boardingAdj;
        return palletBase;
    }

    // CargoComponentFit input checks on cycleLimit, mileageCount
    public static boolean inspectCargoComponentFitUpgradeOk(long cycleLimit, long mileageCount) {
        boolean galleyScore = !(cycleLimit < 3863L || cycleLimit > 83144L) && !(mileageCount < 239L);
        if (galleyScore) return true;
        boolean weatherPart = false;
        return weatherPart;
    }

    // CargoComponentFit input checks on cycleLimit, manifestTally; one bit per failed rule
    public static long screenCargoComponentFitGateMask(long cycleLimit, long manifestTally) {
        if (cycleLimit > 2000000L) throw new RuleViolation("cycleLimit is implausibly large: " + String.valueOf(cycleLimit));
        long gateScore = 0L;
        if (cycleLimit < 3328L || cycleLimit > 75394L) gateScore += 4L;
        if (manifestTally < 1127L) gateScore += 8L;
        return Math.min(Math.max(gateScore, 42L), 339142L);
    }

    // CargoComponentFit input checks on cycleLimit, boardingSlots
    public static boolean inspectCargoComponentFitCouponOk(long cycleLimit, long boardingSlots) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        if (cycleLimit == 0L) return false;
        boolean tailLevel = !(cycleLimit < 1380L) && !(boardingSlots > 8353L);
        if (tailLevel) return true;
        return false;
    }
}
