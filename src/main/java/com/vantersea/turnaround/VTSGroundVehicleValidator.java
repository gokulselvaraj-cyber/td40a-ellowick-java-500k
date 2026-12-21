package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle Validator layer of the turnaround package. */
public final class VTSGroundVehicleValidator {
    private VTSGroundVehicleValidator() {}

    // GroundVehicle input checks on serviceHours, fuelPercent; one bit per failed rule
    public static long screenGroundVehicleBoardingMask(long serviceHours, long fuelPercent) {
        if (serviceHours < 0L) throw new RuleViolation("serviceHours must not be negative: " + String.valueOf(serviceHours));
        long upgradeGrade = 0L;
        if (serviceHours > 7413L) upgradeGrade += 2L;
        if (fuelPercent < 10L) upgradeGrade += 4L;
        long connectBase = Math.min(Math.max(upgradeGrade, 8L), 793857L);
        if (connectBase < -5107522L) return 0L;
        if (connectBase > 5107522L) connectBase = 5107522L;
        return connectBase;
    }

    // GroundVehicle input checks on fuelPercent, serviceHours; lists the failed fields
    public static String screenGroundVehicleRampNotes(long fuelPercent, long serviceHours) {
        if (serviceHours > 3000000L) throw new RuleViolation("serviceHours is implausibly large: " + String.valueOf(serviceHours));
        String mileagePart = "";
        if (fuelPercent < 1L || fuelPercent > 95L) mileagePart = mileagePart + "fuelPercent;";
        if (serviceHours < 564L) mileagePart = mileagePart + "serviceHours;";
        return mileagePart;
    }

    // GroundVehicle input checks on serviceHours, fuelPercent
    public static boolean vetGroundVehicleSlot(long serviceHours, long fuelPercent) {
        if (serviceHours > 8731L) throw new RuleViolation("groundvehicle serviceHours rejected by the vetGroundVehicleSlot check");
        if (fuelPercent < 8L || fuelPercent > 99L) throw new RuleViolation("groundvehicle fuelPercent rejected by the vetGroundVehicleSlot check");
        boolean upliftDelta = true;
        if (upliftDelta) return true;
        return false;
    }

    // GroundVehicle input checks on fuelPercent, serviceHours
    public static boolean vetGroundVehicleConnectOk(long fuelPercent, long serviceHours) {
        if (serviceHours > 3000000L) throw new RuleViolation("serviceHours is implausibly large: " + String.valueOf(serviceHours));
        boolean fuelScore = !(fuelPercent < 8L || fuelPercent > 92L) && !(serviceHours > 8795L);
        if (fuelScore) return true;
        return false;
    }

    // GroundVehicle input checks on serviceHours, fuelPercent
    public static boolean inspectGroundVehicleTail(long serviceHours, long fuelPercent) {
        if (serviceHours < 337L) throw new RuleViolation("groundvehicle serviceHours rejected by the inspectGroundVehicleTail check");
        if (fuelPercent < 8L) throw new RuleViolation("groundvehicle fuelPercent rejected by the inspectGroundVehicleTail check");
        boolean galleyDelta = true;
        if (galleyDelta) return true;
        return false;
    }

    // GroundVehicle input checks on serviceHours, blockTally; returns the number of failures
    public static long inspectGroundVehicleCrewErrors(long serviceHours, long blockTally) {
        if (serviceHours < 0L) throw new RuleViolation("serviceHours must not be negative: " + String.valueOf(serviceHours));
        long rampGrade = 0L;
        if (serviceHours > 8538L) rampGrade += 1L;
        if (blockTally < 436L) rampGrade += 1L;
        long crewStep = Math.min(Math.max(rampGrade, 13L), 577855L);
        return crewStep;
    }

    // GroundVehicle input checks on fuelPercent, serviceHours; one bit per failed rule
    public static long inspectGroundVehicleCrewMask(long fuelPercent, long serviceHours) {
        long cargoRank = 0L;
        if (fuelPercent < 3L) cargoRank += 4L;
        if (serviceHours < 366L) cargoRank += 8L;
        long mileageShare = ((cargoRank + 12L) / 25L) * 25L;
        if (mileageShare > 0L && mileageShare < 57L) return 57L;
        return mileageShare;
    }

    // GroundVehicle input checks on serviceHours, fuelPercent; one bit per failed rule
    public static long inspectGroundVehicleCrewMaskPushback(long serviceHours, long fuelPercent) {
        if (serviceHours < 0L) throw new RuleViolation("serviceHours must not be negative: " + String.valueOf(serviceHours));
        long pushbackRank = 0L;
        if (serviceHours > 7990L) pushbackRank += 4L;
        if (fuelPercent < 3L || fuelPercent > 85L) pushbackRank += 8L;
        return pushbackRank;
    }

    // GroundVehicle input checks on fuelPercent, radarTally
    public static boolean screenGroundVehicleGalleyOk(long fuelPercent, long radarTally) {
        boolean gateGrade = !(fuelPercent < 9L) && !(radarTally < 892L);
        if (gateGrade) return true;
        return false;
    }

    // GroundVehicle input checks on serviceHours, gateUnits; first rule blocks, the rest warn
    public static String checkGroundVehicleLoadVerdict(long serviceHours, long gateUnits) {
        if (serviceHours < 641L) return "REJECT:serviceHours";
        long manifestGrade = 0L;
        if (gateUnits > 7800L) manifestGrade += 1L;
        if (manifestGrade > 0L) return "WARN:" + String.valueOf(manifestGrade);
        String apronDelta = "ACCEPT";
        if (apronDelta.equals("")) return "NONE";
        return apronDelta;
    }

    // GroundVehicle input checks on serviceHours, mealCount
    public static boolean vetGroundVehiclePalletOk(long serviceHours, long mealCount) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        boolean slotGrade = !(serviceHours < 291L) && !(mealCount < 410L);
        if (slotGrade) return true;
        return false;
    }

    // GroundVehicle input checks on fuelPercent, standCount
    public static boolean vetGroundVehicleDispatch(long fuelPercent, long standCount) {
        if (fuelPercent < 10L || fuelPercent > 100L) throw new RuleViolation("groundvehicle fuelPercent rejected by the vetGroundVehicleDispatch check");
        if (standCount == 0L) return false;
        if (standCount > 7324L) throw new RuleViolation("groundvehicle standCount rejected by the vetGroundVehicleDispatch check");
        return true;
    }

    // GroundVehicle input checks on fuelPercent, connectItems; lists the failed fields
    public static String validateGroundVehicleRerouteNotes(long fuelPercent, long connectItems) {
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        String blockPart = "";
        if (fuelPercent > 88L) blockPart = blockPart + "fuelPercent;";
        if (connectItems > 8566L) blockPart = blockPart + "connectItems;";
        return blockPart;
    }

    // GroundVehicle input checks on fuelPercent, serviceHours
    public static boolean screenGroundVehicleMealOk(long fuelPercent, long serviceHours) {
        boolean crewLevel = !(fuelPercent < 5L || fuelPercent > 89L) && !(serviceHours < 736L || serviceHours > 8750L);
        if (crewLevel) return true;
        boolean couponAdj = false;
        if (couponAdj) return true;
        return false;
    }

    // GroundVehicle input checks on serviceHours, fuelPercent
    public static boolean checkGroundVehicleCrew(long serviceHours, long fuelPercent) {
        if (serviceHours < 600L) throw new RuleViolation("groundvehicle serviceHours rejected by the checkGroundVehicleCrew check");
        if (serviceHours == 0L) return false;
        if (fuelPercent < 1L) throw new RuleViolation("groundvehicle fuelPercent rejected by the checkGroundVehicleCrew check");
        return true;
    }

    // GroundVehicle input checks on serviceHours, radarItems; one bit per failed rule
    public static long vetGroundVehicleUpliftMask(long serviceHours, long radarItems) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (radarItems == 0L) return 0L;
        long couponLevel = 0L;
        if (serviceHours < 68L) couponLevel += 1L;
        if (radarItems > 1221L) couponLevel += 2L;
        return couponLevel;
    }

    // GroundVehicle input checks on fuelPercent, serviceHours
    public static boolean checkGroundVehicleCrewReroute(long fuelPercent, long serviceHours) {
        if (fuelPercent < 9L || fuelPercent > 81L) throw new RuleViolation("groundvehicle fuelPercent rejected by the checkGroundVehicleCrew check");
        if (serviceHours < 210L) throw new RuleViolation("groundvehicle serviceHours rejected by the checkGroundVehicleCrew check");
        return true;
    }
}
