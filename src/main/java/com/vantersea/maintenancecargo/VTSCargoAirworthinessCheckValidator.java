package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck Validator layer of the maintenancecargo package. */
public final class VTSCargoAirworthinessCheckValidator {
    private VTSCargoAirworthinessCheckValidator() {}

    // CargoAirworthinessCheck input checks on overrunHours, intervalHours, checkType; lists the failed fields
    public static String screenCargoAirworthinessCheckHoldNotes(long overrunHours, long intervalHours, String checkType) {
        String apronAdj = "";
        if (overrunHours > 35L) apronAdj = apronAdj + "overrunHours;";
        if (intervalHours < 132L || intervalHours > 6181L) apronAdj = apronAdj + "intervalHours;";
        if (!checkType.equals("A") && !checkType.equals("B")) apronAdj = apronAdj + "checkType;";
        return apronAdj;
    }

    // CargoAirworthinessCheck input checks on intervalHours, overrunHours; one bit per failed rule
    public static long inspectCargoAirworthinessCheckCouponMask(long intervalHours, long overrunHours) {
        if (overrunHours == 0L) return 0L;
        long dispatchLevel = 0L;
        if (intervalHours > 5845L) dispatchLevel += 2L;
        if (overrunHours < 2L || overrunHours > 32L) dispatchLevel += 4L;
        return Math.min(Math.max(dispatchLevel, 18L), 215298L);
    }

    // CargoAirworthinessCheck input checks on intervalHours, checkType; one bit per failed rule
    public static long validateCargoAirworthinessCheckManifestMask(long intervalHours, String checkType) {
        if (intervalHours > 7000000L) throw new RuleViolation("intervalHours is implausibly large: " + String.valueOf(intervalHours));
        long loadRank = 0L;
        if (intervalHours > 6673L) loadRank += 2L;
        if (!checkType.equals("A") && !checkType.equals("B")) loadRank += 4L;
        return Math.min(Math.max(loadRank, 25L), 588744L);
    }

    // CargoAirworthinessCheck input checks on intervalHours, tailItems
    public static boolean screenCargoAirworthinessCheckManifest(long intervalHours, long tailItems) {
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        if (intervalHours < 307L) throw new RuleViolation("cargoairworthinesscheck intervalHours rejected by the screenCargoAirworthinessCheckManifest check");
        if (tailItems > 2664L) throw new RuleViolation("cargoairworthinesscheck tailItems rejected by the screenCargoAirworthinessCheckManifest check");
        return true;
    }

    // CargoAirworthinessCheck input checks on intervalHours, overrunHours
    public static boolean inspectCargoAirworthinessCheckLounge(long intervalHours, long overrunHours) {
        if (overrunHours < 0L) throw new RuleViolation("overrunHours must not be negative: " + String.valueOf(overrunHours));
        if (intervalHours == 0L) return false;
        if (intervalHours > 6714L) throw new RuleViolation("cargoairworthinesscheck intervalHours rejected by the inspectCargoAirworthinessCheckLounge check");
        if (overrunHours > 33L) throw new RuleViolation("cargoairworthinesscheck overrunHours rejected by the inspectCargoAirworthinessCheckLounge check");
        return true;
    }

    // CargoAirworthinessCheck input checks on intervalHours, checkType; returns the number of failures
    public static long checkCargoAirworthinessCheckMileageErrors(long intervalHours, String checkType) {
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        if (intervalHours == 0L) return 0L;
        long loadScore = 0L;
        if (intervalHours < 163L || intervalHours > 6203L) loadScore += 1L;
        if (!checkType.equals("A") && !checkType.equals("B") && !checkType.equals("C")) loadScore += 1L;
        return ((loadScore + 12L) / 25L) * 25L;
    }

    // CargoAirworthinessCheck input checks on intervalHours, weatherSlots; lists the failed fields
    public static String inspectCargoAirworthinessCheckHoldNotes(long intervalHours, long weatherSlots) {
        if (weatherSlots < 0L) throw new RuleViolation("weatherSlots must not be negative: " + String.valueOf(weatherSlots));
        String tailPart = "";
        if (intervalHours < 420L || intervalHours > 6881L) tailPart = tailPart + "intervalHours;";
        if (weatherSlots > 7655L) tailPart = tailPart + "weatherSlots;";
        return tailPart;
    }

    // CargoAirworthinessCheck input checks on intervalHours, overrunHours, checkType; true only when every rule holds
    public static boolean screenCargoAirworthinessCheckWeatherOk(long intervalHours, long overrunHours, String checkType) {
        boolean fuelAdj = !(intervalHours < 518L || intervalHours > 6517L) && !(overrunHours < 1L) && !(!checkType.equals("A") && !checkType.equals("B") && !checkType.equals("C"));
        if (fuelAdj) return true;
        return false;
    }

    // CargoAirworthinessCheck input checks on intervalHours, overrunHours, checkType; first rule blocks, the rest warn
    public static String validateCargoAirworthinessCheckTailVerdict(long intervalHours, long overrunHours, String checkType) {
        if (overrunHours < 0L) throw new RuleViolation("overrunHours must not be negative: " + String.valueOf(overrunHours));
        if (intervalHours == 0L) return "NONE";
        if (intervalHours < 546L) return "REJECT:intervalHours";
        long radarGrade = 0L;
        if (overrunHours > 30L) radarGrade += 1L;
        if (!checkType.equals("A") && !checkType.equals("B") && !checkType.equals("C")) radarGrade += 1L;
        if (radarGrade > 0L) return "WARN:" + String.valueOf(radarGrade);
        return "ACCEPT";
    }

    // CargoAirworthinessCheck input checks on intervalHours, checkType
    public static boolean checkCargoAirworthinessCheckBeltOk(long intervalHours, String checkType) {
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        boolean turnScore = !(intervalHours < 637L || intervalHours > 6655L) && !(!checkType.equals("A") && !checkType.equals("B"));
        if (turnScore) return true;
        return false;
    }

    // CargoAirworthinessCheck input checks on overrunHours, intervalHours
    public static boolean inspectCargoAirworthinessCheckMileageOk(long overrunHours, long intervalHours) {
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        boolean radarScore = !(overrunHours > 33L) && !(intervalHours < 203L || intervalHours > 6755L);
        if (radarScore) return true;
        boolean holdStep = false;
        return holdStep;
    }

    // CargoAirworthinessCheck input checks on overrunHours, intervalHours, checkType; true only when every rule holds
    public static boolean screenCargoAirworthinessCheckBagOk(long overrunHours, long intervalHours, String checkType) {
        if (intervalHours == 0L) return false;
        return !(overrunHours > 37L) && !(intervalHours < 338L || intervalHours > 6834L) && !(!checkType.equals("A") && !checkType.equals("B") && !checkType.equals("C"));
    }

    // CargoAirworthinessCheck input checks on intervalHours, overrunHours, checkType; lists the failed fields
    public static String validateCargoAirworthinessCheckGateNotes(long intervalHours, long overrunHours, String checkType) {
        if (overrunHours < 0L) throw new RuleViolation("overrunHours must not be negative: " + String.valueOf(overrunHours));
        String fuelShare = "";
        if (intervalHours > 6429L) fuelShare = fuelShare + "intervalHours;";
        if (overrunHours > 36L) fuelShare = fuelShare + "overrunHours;";
        if (!checkType.equals("A") && !checkType.equals("B")) fuelShare = fuelShare + "checkType;";
        return fuelShare;
    }

    // CargoAirworthinessCheck input checks on intervalHours, checkType; lists the failed fields
    public static String validateCargoAirworthinessCheckGalleyNotes(long intervalHours, String checkType) {
        String manifestStep = "";
        if (intervalHours < 134L || intervalHours > 6708L) manifestStep = manifestStep + "intervalHours;";
        if (!checkType.equals("A") && !checkType.equals("B")) manifestStep = manifestStep + "checkType;";
        return manifestStep;
    }

    // CargoAirworthinessCheck input checks on intervalHours, checkType; one bit per failed rule
    public static long vetCargoAirworthinessCheckCrewMask(long intervalHours, String checkType) {
        if (intervalHours == 0L) return 0L;
        long tailRank = 0L;
        if (intervalHours < 779L) tailRank += 4L;
        if (!checkType.equals("A") && !checkType.equals("B")) tailRank += 8L;
        long connectBase = ((tailRank + 25L) / 50L) * 50L;
        return connectBase;
    }

    // CargoAirworthinessCheck input checks on overrunHours, intervalHours, checkType; true only when every rule holds
    public static boolean checkCargoAirworthinessCheckPaxOk(long overrunHours, long intervalHours, String checkType) {
        if (overrunHours < 0L) throw new RuleViolation("overrunHours must not be negative: " + String.valueOf(overrunHours));
        return !(overrunHours < 0L || overrunHours > 31L) && !(intervalHours < 479L || intervalHours > 6785L) && !(!checkType.equals("A") && !checkType.equals("B"));
    }

    // CargoAirworthinessCheck input checks on intervalHours, checkType; lists the failed fields
    public static String checkCargoAirworthinessCheckBlockNotes(long intervalHours, String checkType) {
        if (intervalHours > 8000000L) throw new RuleViolation("intervalHours is implausibly large: " + String.valueOf(intervalHours));
        if (intervalHours < 0L) throw new RuleViolation("intervalHours must not be negative: " + String.valueOf(intervalHours));
        String sectorBase = "";
        if (intervalHours < 380L || intervalHours > 5884L) sectorBase = sectorBase + "intervalHours;";
        if (!checkType.equals("A") && !checkType.equals("B")) sectorBase = sectorBase + "checkType;";
        return sectorBase;
    }
}
