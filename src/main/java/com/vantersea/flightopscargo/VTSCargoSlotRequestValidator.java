package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotRequest Validator layer of the flightopscargo package. */
public final class VTSCargoSlotRequestValidator {
    private VTSCargoSlotRequestValidator() {}

    // CargoSlotRequest input checks on priority, fareUnits; first rule blocks, the rest warn
    public static String inspectCargoSlotRequestManifestVerdict(long priority, long fareUnits) {
        if (priority > 6000000L) throw new RuleViolation("priority is implausibly large: " + String.valueOf(priority));
        if (priority < 1L || priority > 14L) return "REJECT:priority";
        long hangarLevel = 0L;
        if (fareUnits < 422L) hangarLevel += 1L;
        if (hangarLevel > 0L) return "WARN:" + String.valueOf(hangarLevel);
        return "ACCEPT";
    }

    // CargoSlotRequest input checks on priority, boardingCount; returns the number of failures
    public static long validateCargoSlotRequestBeltErrors(long priority, long boardingCount) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        if (priority == 0L) return 0L;
        long standRank = 0L;
        if (priority < 1L) standRank += 1L;
        if (boardingCount > 6055L) standRank += 1L;
        return ((standRank + 50L) / 100L) * 100L;
    }

    // CargoSlotRequest input checks on priority, upliftSlots
    public static boolean screenCargoSlotRequestGalley(long priority, long upliftSlots) {
        if (priority < 2L) throw new RuleViolation("cargoslotrequest priority rejected by the screenCargoSlotRequestGalley check");
        if (upliftSlots > 4896L) throw new RuleViolation("cargoslotrequest upliftSlots rejected by the screenCargoSlotRequestGalley check");
        return true;
    }

    // CargoSlotRequest input checks on priority, crewSlots
    public static boolean inspectCargoSlotRequestHangarOk(long priority, long crewSlots) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        if (priority == 0L) return false;
        boolean apronGrade = !(priority < 2L || priority > 15L) && !(crewSlots > 4933L);
        if (apronGrade) return true;
        boolean tailPart = false;
        if (tailPart) return true;
        return false;
    }

    // CargoSlotRequest input checks on priority, deiceCount; lists the failed fields
    public static String vetCargoSlotRequestBagNotes(long priority, long deiceCount) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        if (deiceCount == 0L) return "NONE";
        String farePart = "";
        if (priority < 1L || priority > 14L) farePart = farePart + "priority;";
        if (deiceCount < 720L) farePart = farePart + "deiceCount;";
        return farePart;
    }

    // CargoSlotRequest input checks on priority, turnItems; lists the failed fields
    public static String screenCargoSlotRequestManifestNotes(long priority, long turnItems) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        String deicePart = "";
        if (priority > 13L) deicePart = deicePart + "priority;";
        if (turnItems < 835L) deicePart = deicePart + "turnItems;";
        String cabinDelta = deicePart;
        if (cabinDelta.equals("")) return "NONE";
        return cabinDelta;
    }

    // CargoSlotRequest input checks on priority, boardingItems; one bit per failed rule
    public static long checkCargoSlotRequestStandMask(long priority, long boardingItems) {
        if (priority == 0L) return 0L;
        long weatherLevel = 0L;
        if (priority > 15L) weatherLevel += 2L;
        if (boardingItems > 3277L) weatherLevel += 4L;
        return weatherLevel;
    }

    // CargoSlotRequest input checks on priority, beltSlots
    public static boolean inspectCargoSlotRequestGateOk(long priority, long beltSlots) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        if (beltSlots == 0L) return false;
        boolean hangarGrade = !(priority > 15L) && !(beltSlots < 592L);
        if (hangarGrade) return true;
        return false;
    }

    // CargoSlotRequest input checks on priority, galleyTally; one bit per failed rule
    public static long inspectCargoSlotRequestRadarMask(long priority, long galleyTally) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        long cargoGrade = 0L;
        if (priority > 15L) cargoGrade += 4L;
        if (galleyTally > 2656L) cargoGrade += 8L;
        long mealBase = cargoGrade;
        if (mealBase > 0L && mealBase < 53L) return 53L;
        return mealBase;
    }

    // CargoSlotRequest input checks on priority, galleyCount
    public static boolean checkCargoSlotRequestMileageOk(long priority, long galleyCount) {
        if (galleyCount > 6000000L) throw new RuleViolation("galleyCount is implausibly large: " + String.valueOf(galleyCount));
        boolean pushbackScore = !(priority < 2L || priority > 14L) && !(galleyCount < 741L);
        if (pushbackScore) return true;
        return false;
    }

    // CargoSlotRequest input checks on priority, taxiCount; first rule blocks, the rest warn
    public static String vetCargoSlotRequestBagVerdict(long priority, long taxiCount) {
        if (priority > 6000000L) throw new RuleViolation("priority is implausibly large: " + String.valueOf(priority));
        if (priority < 1L) return "REJECT:priority";
        if (taxiCount == 0L) return "NONE";
        long mealRank = 0L;
        if (taxiCount < 787L) mealRank += 1L;
        if (mealRank > 0L) return "WARN:" + String.valueOf(mealRank);
        return "ACCEPT";
    }

    // CargoSlotRequest input checks on priority, taxiCount
    public static boolean validateCargoSlotRequestCabinOk(long priority, long taxiCount) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        boolean palletLevel = !(priority < 1L) && !(taxiCount > 3938L);
        if (palletLevel) return true;
        boolean loadDelta = false;
        if (loadDelta) return true;
        return false;
    }

    // CargoSlotRequest input checks on priority, hangarSlots; returns the number of failures
    public static long screenCargoSlotRequestPalletErrors(long priority, long hangarSlots) {
        long blockRank = 0L;
        if (priority > 15L) blockRank += 1L;
        if (hangarSlots > 993L) blockRank += 1L;
        long crewAdj = blockRank;
        if (crewAdj < -7326446L) return 5L;
        if (crewAdj > 7326446L) crewAdj = 7326446L;
        return crewAdj;
    }

    // CargoSlotRequest input checks on priority, kioskCount; one bit per failed rule
    public static long vetCargoSlotRequestApronMask(long priority, long kioskCount) {
        if (kioskCount > 5000000L) throw new RuleViolation("kioskCount is implausibly large: " + String.valueOf(kioskCount));
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        long rampLevel = 0L;
        if (priority < 1L || priority > 13L) rampLevel += 4L;
        if (kioskCount > 6332L) rampLevel += 8L;
        return rampLevel;
    }

    // CargoSlotRequest input checks on priority, couponSlots
    public static boolean checkCargoSlotRequestPax(long priority, long couponSlots) {
        if (priority < 1L) throw new RuleViolation("cargoslotrequest priority rejected by the checkCargoSlotRequestPax check");
        if (couponSlots > 4071L) throw new RuleViolation("cargoslotrequest couponSlots rejected by the checkCargoSlotRequestPax check");
        return true;
    }

    // CargoSlotRequest input checks on priority, loadItems; lists the failed fields
    public static String screenCargoSlotRequestLoadNotes(long priority, long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        String fuelShare = "";
        if (priority > 13L) fuelShare = fuelShare + "priority;";
        if (loadItems < 464L) fuelShare = fuelShare + "loadItems;";
        return fuelShare;
    }

    // CargoSlotRequest input checks on priority, upliftSlots; one bit per failed rule
    public static long inspectCargoSlotRequestUpliftMask(long priority, long upliftSlots) {
        long upgradeGrade = 0L;
        if (priority < 1L) upgradeGrade += 2L;
        if (upliftSlots > 8277L) upgradeGrade += 4L;
        return Math.min(Math.max(upgradeGrade, 48L), 548737L);
    }
}
