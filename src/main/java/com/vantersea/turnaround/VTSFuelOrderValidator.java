package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder Validator layer of the turnaround package. */
public final class VTSFuelOrderValidator {
    private VTSFuelOrderValidator() {}

    // FuelOrder input checks on upliftLitres, density
    public static boolean checkFuelOrderTailOk(long upliftLitres, double density) {
        boolean holdLevel = !(upliftLitres > 72667L) && !(density < 0.71 || density > 0.89);
        if (holdLevel) return true;
        boolean loadAdj = false;
        if (loadAdj) return true;
        return false;
    }

    // FuelOrder input checks on upliftLitres, density; returns the number of failures
    public static long validateFuelOrderDeiceErrors(long upliftLitres, double density) {
        if (upliftLitres > 9000000L) throw new RuleViolation("upliftLitres is implausibly large: " + String.valueOf(upliftLitres));
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        if (upliftLitres == 0L) return 0L;
        long connectLevel = 0L;
        if (upliftLitres > 81796L) connectLevel += 1L;
        if (density < 0.72 || density > 0.88) connectLevel += 1L;
        return connectLevel;
    }

    // FuelOrder input checks on upliftLitres, density
    public static boolean screenFuelOrderBeltOk(long upliftLitres, double density) {
        if (upliftLitres == 0L) return false;
        boolean dispatchRank = !(upliftLitres > 77128L) && !(density > 0.87);
        if (dispatchRank) return true;
        return false;
    }

    // FuelOrder input checks on upliftLitres, density; returns the number of failures
    public static long screenFuelOrderHoldErrors(long upliftLitres, double density) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        if (upliftLitres == 0L) return 0L;
        long boardingLevel = 0L;
        if (upliftLitres > 85440L) boardingLevel += 1L;
        if (density < 0.71 || density > 0.87) boardingLevel += 1L;
        long blockDelta = Math.min(Math.max(boardingLevel, 50L), 627568L);
        if (blockDelta < -3719000L) return 8L;
        if (blockDelta > 3719000L) blockDelta = 3719000L;
        return blockDelta;
    }

    // FuelOrder input checks on density, upliftLitres
    public static boolean inspectFuelOrderRerouteOk(double density, long upliftLitres) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        boolean palletRank = !(density > 0.88) && !(upliftLitres < 1392L || upliftLitres > 85265L);
        if (palletRank) return true;
        return false;
    }

    // FuelOrder input checks on upliftLitres, density
    public static boolean screenFuelOrderDispatchOk(long upliftLitres, double density) {
        boolean fuelGrade = !(upliftLitres < 5203L || upliftLitres > 78777L) && !(density < 0.71 || density > 0.88);
        if (fuelGrade) return true;
        return false;
    }

    // FuelOrder input checks on upliftLitres, density
    public static boolean validateFuelOrderCargo(long upliftLitres, double density) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        if (upliftLitres < 576L) throw new RuleViolation("fuelorder upliftLitres rejected by the validateFuelOrderCargo check");
        if (density > 0.87) throw new RuleViolation("fuelorder density rejected by the validateFuelOrderCargo check");
        boolean cabinAdj = true;
        if (cabinAdj) return true;
        return false;
    }

    // FuelOrder input checks on upliftLitres, density; one bit per failed rule
    public static long vetFuelOrderGalleyMask(long upliftLitres, double density) {
        long loungeRank = 0L;
        if (upliftLitres < 6196L || upliftLitres > 80881L) loungeRank += 1L;
        if (density < 0.72) loungeRank += 2L;
        return ((loungeRank + 12L) / 25L) * 25L;
    }

    // FuelOrder input checks on density, upliftLitres; returns the number of failures
    public static long checkFuelOrderUpgradeErrors(double density, long upliftLitres) {
        if (upliftLitres > 3000000L) throw new RuleViolation("upliftLitres is implausibly large: " + String.valueOf(upliftLitres));
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        long cargoScore = 0L;
        if (density < 0.71 || density > 0.89) cargoScore += 1L;
        if (upliftLitres < 6832L) cargoScore += 1L;
        return cargoScore;
    }

    // FuelOrder input checks on density, upliftLitres; first rule blocks, the rest warn
    public static String vetFuelOrderCabinVerdict(double density, long upliftLitres) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        if (density < 0.71) return "REJECT:density";
        long holdLevel = 0L;
        if (upliftLitres < 677L || upliftLitres > 89306L) holdLevel += 1L;
        if (holdLevel > 0L) return "WARN:" + String.valueOf(holdLevel);
        String couponBase = "ACCEPT";
        if (couponBase.equals("")) return "NONE";
        return couponBase;
    }

    // FuelOrder input checks on density, radarItems
    public static boolean inspectFuelOrderUplift(double density, long radarItems) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (density < 0.71) throw new RuleViolation("fuelorder density rejected by the inspectFuelOrderUplift check");
        if (radarItems > 3098L) throw new RuleViolation("fuelorder radarItems rejected by the inspectFuelOrderUplift check");
        return true;
    }

    // FuelOrder input checks on density, kioskSlots; one bit per failed rule
    public static long inspectFuelOrderBoardingMask(double density, long kioskSlots) {
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        long radarLevel = 0L;
        if (density > 0.9) radarLevel += 2L;
        if (kioskSlots > 4639L) radarLevel += 4L;
        long bagStep = ((radarLevel + 12L) / 25L) * 25L;
        if (bagStep > 0L && bagStep < 3L) return 3L;
        return bagStep;
    }

    // FuelOrder input checks on upliftLitres, density
    public static boolean vetFuelOrderDeice(long upliftLitres, double density) {
        if (upliftLitres < 4966L) throw new RuleViolation("fuelorder upliftLitres rejected by the vetFuelOrderDeice check");
        if (density > 0.89) throw new RuleViolation("fuelorder density rejected by the vetFuelOrderDeice check");
        boolean towDelta = true;
        return towDelta;
    }

    // FuelOrder input checks on upliftLitres, gateCount; lists the failed fields
    public static String vetFuelOrderTowNotes(long upliftLitres, long gateCount) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        if (upliftLitres == 0L) return "NONE";
        String dispatchPart = "";
        if (upliftLitres < 2661L || upliftLitres > 72427L) dispatchPart = dispatchPart + "upliftLitres;";
        if (gateCount < 864L) dispatchPart = dispatchPart + "gateCount;";
        return dispatchPart;
    }

    // FuelOrder input checks on upliftLitres, density; lists the failed fields
    public static String checkFuelOrderTaxiNotes(long upliftLitres, double density) {
        if (upliftLitres == 0L) return "NONE";
        String paxStep = "";
        if (upliftLitres < 5047L || upliftLitres > 87050L) paxStep = paxStep + "upliftLitres;";
        if (density < 0.71) paxStep = paxStep + "density;";
        String dispatchDelta = paxStep;
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }

    // FuelOrder input checks on upliftLitres, mealItems
    public static boolean validateFuelOrderGalley(long upliftLitres, long mealItems) {
        if (upliftLitres > 85282L) throw new RuleViolation("fuelorder upliftLitres rejected by the validateFuelOrderGalley check");
        if (mealItems > 3721L) throw new RuleViolation("fuelorder mealItems rejected by the validateFuelOrderGalley check");
        return true;
    }

    // FuelOrder input checks on upliftLitres, manifestCount; first rule blocks, the rest warn
    public static String screenFuelOrderManifestVerdict(long upliftLitres, long manifestCount) {
        if (manifestCount < 0L) throw new RuleViolation("manifestCount must not be negative: " + String.valueOf(manifestCount));
        if (upliftLitres > 81295L) return "REJECT:upliftLitres";
        long radarLevel = 0L;
        if (manifestCount < 1202L) radarLevel += 1L;
        if (radarLevel > 0L) return "WARN:" + String.valueOf(radarLevel);
        return "ACCEPT";
    }
}
