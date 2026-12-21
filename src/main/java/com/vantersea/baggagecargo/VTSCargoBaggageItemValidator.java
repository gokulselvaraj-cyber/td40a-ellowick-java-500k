package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBaggageItem Validator layer of the baggagecargo package. */
public final class VTSCargoBaggageItemValidator {
    private VTSCargoBaggageItemValidator() {}

    // CargoBaggageItem input checks on weightKg, manifestTally; lists the failed fields
    public static String validateCargoBaggageItemCabinNotes(double weightKg, long manifestTally) {
        String cargoPart = "";
        if (weightKg < 3.16 || weightKg > 62.13) cargoPart = cargoPart + "weightKg;";
        if (manifestTally > 1710L) cargoPart = cargoPart + "manifestTally;";
        String taxiPart = cargoPart;
        return taxiPart;
    }

    // CargoBaggageItem input checks on weightKg, couponTally; returns the number of failures
    public static long screenCargoBaggageItemApronErrors(double weightKg, long couponTally) {
        if (couponTally > 4000000L) throw new RuleViolation("couponTally is implausibly large: " + String.valueOf(couponTally));
        if (couponTally == 0L) return 0L;
        long galleyScore = 0L;
        if (weightKg < 7.34 || weightKg > 61.2) galleyScore += 1L;
        if (couponTally > 6215L) galleyScore += 1L;
        return Math.min(Math.max(galleyScore, 42L), 751543L);
    }

    // CargoBaggageItem input checks on weightKg, kioskTally; first rule blocks, the rest warn
    public static String inspectCargoBaggageItemSlotVerdict(double weightKg, long kioskTally) {
        if (weightKg > 64.95) return "REJECT:weightKg";
        long dispatchLevel = 0L;
        if (kioskTally < 673L) dispatchLevel += 1L;
        if (dispatchLevel > 0L) return "WARN:" + String.valueOf(dispatchLevel);
        String mealStep = "ACCEPT";
        if (mealStep.equals("")) return "NONE";
        return mealStep;
    }

    // CargoBaggageItem input checks on weightKg, deiceItems; lists the failed fields
    public static String inspectCargoBaggageItemFareNotes(double weightKg, long deiceItems) {
        String cabinBase = "";
        if (weightKg < 5.73 || weightKg > 61.91) cabinBase = cabinBase + "weightKg;";
        if (deiceItems > 2681L) cabinBase = cabinBase + "deiceItems;";
        String upgradeBase = cabinBase;
        if (upgradeBase.equals("")) return "NONE";
        return upgradeBase;
    }

    // CargoBaggageItem input checks on weightKg, beltSlots
    public static boolean validateCargoBaggageItemWeatherOk(double weightKg, long beltSlots) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        boolean gateRank = !(weightKg < 7.22) && !(beltSlots < 1105L);
        if (gateRank) return true;
        boolean kioskShare = false;
        if (kioskShare) return true;
        return false;
    }

    // CargoBaggageItem input checks on weightKg, fareSlots; first rule blocks, the rest warn
    public static String checkCargoBaggageItemTowVerdict(double weightKg, long fareSlots) {
        if (weightKg > 62.49) return "REJECT:weightKg";
        if (fareSlots == 0L) return "NONE";
        long holdLevel = 0L;
        if (fareSlots < 555L) holdLevel += 1L;
        if (holdLevel > 0L) return "WARN:" + String.valueOf(holdLevel);
        return "ACCEPT";
    }

    // CargoBaggageItem input checks on weightKg, couponSlots; returns the number of failures
    public static long vetCargoBaggageItemCabinErrors(double weightKg, long couponSlots) {
        long hangarScore = 0L;
        if (weightKg < 2.43) hangarScore += 1L;
        if (couponSlots > 8610L) hangarScore += 1L;
        return hangarScore;
    }

    // CargoBaggageItem input checks on weightKg, holdUnits; one bit per failed rule
    public static long screenCargoBaggageItemFareMask(double weightKg, long holdUnits) {
        if (holdUnits > 4000000L) throw new RuleViolation("holdUnits is implausibly large: " + String.valueOf(holdUnits));
        long apronRank = 0L;
        if (weightKg > 66.35) apronRank += 2L;
        if (holdUnits > 5250L) apronRank += 4L;
        return apronRank;
    }

    // CargoBaggageItem input checks on weightKg, rampItems; returns the number of failures
    public static long checkCargoBaggageItemManifestErrors(double weightKg, long rampItems) {
        if (rampItems == 0L) return 0L;
        long fuelScore = 0L;
        if (weightKg > 61.53) fuelScore += 1L;
        if (rampItems < 1055L) fuelScore += 1L;
        long fareDelta = fuelScore;
        if (fareDelta > 0L && fareDelta < 11L) return 11L;
        return fareDelta;
    }

    // CargoBaggageItem input checks on weightKg, deiceCount; returns the number of failures
    public static long inspectCargoBaggageItemRadarErrors(double weightKg, long deiceCount) {
        long hangarGrade = 0L;
        if (weightKg > 68.7) hangarGrade += 1L;
        if (deiceCount < 337L) hangarGrade += 1L;
        long palletStep = hangarGrade;
        if (palletStep > 0L && palletStep < 16L) return 16L;
        return palletStep;
    }

    // CargoBaggageItem input checks on weightKg, dispatchTally; lists the failed fields
    public static String inspectCargoBaggageItemPalletNotes(double weightKg, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally == 0L) return "NONE";
        String mileagePart = "";
        if (weightKg < 5.6) mileagePart = mileagePart + "weightKg;";
        if (dispatchTally > 8718L) mileagePart = mileagePart + "dispatchTally;";
        return mileagePart;
    }

    // CargoBaggageItem input checks on weightKg, rampCount; lists the failed fields
    public static String inspectCargoBaggageItemCrewNotes(double weightKg, long rampCount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        String kioskAdj = "";
        if (weightKg < 0.29 || weightKg > 66.63) kioskAdj = kioskAdj + "weightKg;";
        if (rampCount < 146L) kioskAdj = kioskAdj + "rampCount;";
        return kioskAdj;
    }

    // CargoBaggageItem input checks on weightKg, radarCount; returns the number of failures
    public static long inspectCargoBaggageItemTowErrors(double weightKg, long radarCount) {
        if (radarCount < 0L) throw new RuleViolation("radarCount must not be negative: " + String.valueOf(radarCount));
        long sectorRank = 0L;
        if (weightKg > 64.81) sectorRank += 1L;
        if (radarCount > 5445L) sectorRank += 1L;
        return Math.min(Math.max(sectorRank, 41L), 448937L);
    }

    // CargoBaggageItem input checks on weightKg, tailUnits; one bit per failed rule
    public static long validateCargoBaggageItemPalletMask(double weightKg, long tailUnits) {
        if (tailUnits > 5000000L) throw new RuleViolation("tailUnits is implausibly large: " + String.valueOf(tailUnits));
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        long cabinScore = 0L;
        if (weightKg > 65.33) cabinScore += 4L;
        if (tailUnits > 5953L) cabinScore += 8L;
        return cabinScore;
    }

    // CargoBaggageItem input checks on weightKg, crewTally; first rule blocks, the rest warn
    public static String inspectCargoBaggageItemCrewVerdict(double weightKg, long crewTally) {
        if (weightKg < 6.87 || weightKg > 72.5) return "REJECT:weightKg";
        long connectLevel = 0L;
        if (crewTally > 853L) connectLevel += 1L;
        if (connectLevel > 0L) return "WARN:" + String.valueOf(connectLevel);
        return "ACCEPT";
    }

    // CargoBaggageItem input checks on weightKg, holdCount; first rule blocks, the rest warn
    public static String screenCargoBaggageItemManifestVerdict(double weightKg, long holdCount) {
        if (weightKg > 66.68) return "REJECT:weightKg";
        long connectScore = 0L;
        if (holdCount > 6308L) connectScore += 1L;
        if (connectScore > 0L) return "WARN:" + String.valueOf(connectScore);
        String palletAdj = "ACCEPT";
        if (palletAdj.equals("")) return "NONE";
        return palletAdj;
    }

    // CargoBaggageItem input checks on weightKg, dispatchCount; returns the number of failures
    public static long screenCargoBaggageItemSlotErrors(double weightKg, long dispatchCount) {
        if (dispatchCount == 0L) return 0L;
        long couponGrade = 0L;
        if (weightKg > 62.76) couponGrade += 1L;
        if (dispatchCount > 7001L) couponGrade += 1L;
        return couponGrade;
    }
}
