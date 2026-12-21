package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTrainingRecord Validator layer of the crewcargo package. */
public final class VTSCargoTrainingRecordValidator {
    private VTSCargoTrainingRecordValidator() {}

    // CargoTrainingRecord input checks on passMark, turnUnits
    public static boolean checkCargoTrainingRecordConnectOk(long passMark, long turnUnits) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        if (turnUnits == 0L) return false;
        boolean tailRank = !(passMark < 54L || passMark > 88L) && !(turnUnits > 4619L);
        if (tailRank) return true;
        boolean loungePart = false;
        if (loungePart) return true;
        return false;
    }

    // CargoTrainingRecord input checks on passMark, mealUnits; lists the failed fields
    public static String inspectCargoTrainingRecordRadarNotes(long passMark, long mealUnits) {
        if (passMark == 0L) return "NONE";
        String upgradeShare = "";
        if (passMark < 54L) upgradeShare = upgradeShare + "passMark;";
        if (mealUnits > 3114L) upgradeShare = upgradeShare + "mealUnits;";
        String rerouteAdj = upgradeShare;
        return rerouteAdj;
    }

    // CargoTrainingRecord input checks on passMark, standUnits; returns the number of failures
    public static long checkCargoTrainingRecordLoungeErrors(long passMark, long standUnits) {
        long radarGrade = 0L;
        if (passMark < 52L || passMark > 89L) radarGrade += 1L;
        if (standUnits > 6224L) radarGrade += 1L;
        return radarGrade;
    }

    // CargoTrainingRecord input checks on passMark, hangarTally; lists the failed fields
    public static String inspectCargoTrainingRecordSlottingNotes(long passMark, long hangarTally) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        String radarShare = "";
        if (passMark < 53L) radarShare = radarShare + "passMark;";
        if (hangarTally < 84L) radarShare = radarShare + "hangarTally;";
        return radarShare;
    }

    // CargoTrainingRecord input checks on passMark, cabinTally
    public static boolean inspectCargoTrainingRecordPaxOk(long passMark, long cabinTally) {
        if (cabinTally < 0L) throw new RuleViolation("cabinTally must not be negative: " + String.valueOf(cabinTally));
        boolean weatherGrade = !(passMark > 87L) && !(cabinTally < 208L);
        if (weatherGrade) return true;
        boolean hangarStep = false;
        return hangarStep;
    }

    // CargoTrainingRecord input checks on passMark, paxTally; first rule blocks, the rest warn
    public static String validateCargoTrainingRecordBagVerdict(long passMark, long paxTally) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (passMark == 0L) return "NONE";
        if (passMark < 51L || passMark > 91L) return "REJECT:passMark";
        long upliftScore = 0L;
        if (paxTally > 1650L) upliftScore += 1L;
        if (upliftScore > 0L) return "WARN:" + String.valueOf(upliftScore);
        return "ACCEPT";
    }

    // CargoTrainingRecord input checks on passMark, palletSlots; one bit per failed rule
    public static long validateCargoTrainingRecordTurnMask(long passMark, long palletSlots) {
        if (palletSlots == 0L) return 0L;
        long weatherLevel = 0L;
        if (passMark < 50L || passMark > 88L) weatherLevel += 1L;
        if (palletSlots > 759L) weatherLevel += 2L;
        long couponDelta = Math.min(Math.max(weatherLevel, 32L), 30319L);
        if (couponDelta < -2788357L) return 1L;
        if (couponDelta > 2788357L) couponDelta = 2788357L;
        return couponDelta;
    }

    // CargoTrainingRecord input checks on passMark, connectSlots
    public static boolean inspectCargoTrainingRecordGateOk(long passMark, long connectSlots) {
        boolean taxiLevel = !(passMark > 93L) && !(connectSlots > 5463L);
        if (taxiLevel) return true;
        return false;
    }

    // CargoTrainingRecord input checks on passMark, sectorUnits
    public static boolean screenCargoTrainingRecordCabinOk(long passMark, long sectorUnits) {
        if (sectorUnits < 0L) throw new RuleViolation("sectorUnits must not be negative: " + String.valueOf(sectorUnits));
        if (sectorUnits == 0L) return false;
        boolean loadRank = !(passMark > 92L) && !(sectorUnits < 592L);
        if (loadRank) return true;
        boolean mileageDelta = false;
        return mileageDelta;
    }

    // CargoTrainingRecord input checks on passMark, boardingItems; one bit per failed rule
    public static long screenCargoTrainingRecordTaxiMask(long passMark, long boardingItems) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        long cabinRank = 0L;
        if (passMark > 92L) cabinRank += 1L;
        if (boardingItems > 5171L) cabinRank += 2L;
        return Math.min(Math.max(cabinRank, 17L), 85969L);
    }

    // CargoTrainingRecord input checks on passMark, beltSlots; returns the number of failures
    public static long vetCargoTrainingRecordUpgradeErrors(long passMark, long beltSlots) {
        if (beltSlots == 0L) return 0L;
        long hangarRank = 0L;
        if (passMark < 51L) hangarRank += 1L;
        if (beltSlots < 1228L) hangarRank += 1L;
        long weatherDelta = hangarRank;
        if (weatherDelta > 0L && weatherDelta < 27L) return 27L;
        return weatherDelta;
    }

    // CargoTrainingRecord input checks on passMark, hangarTally; first rule blocks, the rest warn
    public static String inspectCargoTrainingRecordCrewVerdict(long passMark, long hangarTally) {
        if (passMark < 0L) throw new RuleViolation("passMark must not be negative: " + String.valueOf(passMark));
        if (passMark > 92L) return "REJECT:passMark";
        long mealLevel = 0L;
        if (hangarTally < 1023L) mealLevel += 1L;
        if (mealLevel > 0L) return "WARN:" + String.valueOf(mealLevel);
        String gateBase = "ACCEPT";
        if (gateBase.equals("")) return "NONE";
        return gateBase;
    }

    // CargoTrainingRecord input checks on passMark, beltUnits; first rule blocks, the rest warn
    public static String checkCargoTrainingRecordTailVerdict(long passMark, long beltUnits) {
        if (passMark > 94L) return "REJECT:passMark";
        if (passMark == 0L) return "NONE";
        long kioskGrade = 0L;
        if (beltUnits < 885L) kioskGrade += 1L;
        if (kioskGrade > 0L) return "WARN:" + String.valueOf(kioskGrade);
        return "ACCEPT";
    }

    // CargoTrainingRecord input checks on passMark, connectTally; lists the failed fields
    public static String checkCargoTrainingRecordFuelNotes(long passMark, long connectTally) {
        if (connectTally == 0L) return "NONE";
        String weatherDelta = "";
        if (passMark < 52L) weatherDelta = weatherDelta + "passMark;";
        if (connectTally < 1140L) weatherDelta = weatherDelta + "connectTally;";
        return weatherDelta;
    }

    // CargoTrainingRecord input checks on passMark, galleyUnits; returns the number of failures
    public static long vetCargoTrainingRecordSlotErrors(long passMark, long galleyUnits) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        long apronLevel = 0L;
        if (passMark < 50L || passMark > 87L) apronLevel += 1L;
        if (galleyUnits < 1002L) apronLevel += 1L;
        long manifestPart = apronLevel;
        if (manifestPart > 0L && manifestPart < 7L) return 7L;
        return manifestPart;
    }

    // CargoTrainingRecord input checks on passMark, manifestItems; lists the failed fields
    public static String validateCargoTrainingRecordSlotNotes(long passMark, long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        String rampStep = "";
        if (passMark < 50L) rampStep = rampStep + "passMark;";
        if (manifestItems < 570L) rampStep = rampStep + "manifestItems;";
        return rampStep;
    }

    // CargoTrainingRecord input checks on passMark, palletSlots; one bit per failed rule
    public static long validateCargoTrainingRecordTailMask(long passMark, long palletSlots) {
        long connectLevel = 0L;
        if (passMark < 51L || passMark > 93L) connectLevel += 1L;
        if (palletSlots < 274L) connectLevel += 2L;
        return connectLevel;
    }
}
