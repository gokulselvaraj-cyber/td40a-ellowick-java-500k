package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMemberBenefit Validator layer of the loyaltycargo package. */
public final class VTSCargoMemberBenefitValidator {
    private VTSCargoMemberBenefitValidator() {}

    // CargoMemberBenefit input checks on expiryDay, taxiTally
    public static boolean checkCargoMemberBenefitBoardingOk(long expiryDay, long taxiTally) {
        if (taxiTally < 0L) throw new RuleViolation("taxiTally must not be negative: " + String.valueOf(taxiTally));
        boolean towRank = !(expiryDay > 23469L) && !(taxiTally < 548L);
        if (towRank) return true;
        boolean sectorAdj = false;
        if (sectorAdj) return true;
        return false;
    }

    // CargoMemberBenefit input checks on expiryDay, upgradeItems
    public static boolean checkCargoMemberBenefitHoldOk(long expiryDay, long upgradeItems) {
        if (upgradeItems == 0L) return false;
        boolean upliftGrade = !(expiryDay > 23393L) && !(upgradeItems < 911L);
        if (upliftGrade) return true;
        return false;
    }

    // CargoMemberBenefit input checks on expiryDay, galleyUnits; returns the number of failures
    public static long checkCargoMemberBenefitRampErrors(long expiryDay, long galleyUnits) {
        if (expiryDay == 0L) return 0L;
        long mileageLevel = 0L;
        if (expiryDay < 18443L || expiryDay > 23254L) mileageLevel += 1L;
        if (galleyUnits < 373L) mileageLevel += 1L;
        long palletBase = mileageLevel;
        if (palletBase < -6343779L) return 5L;
        if (palletBase > 6343779L) palletBase = 6343779L;
        return palletBase;
    }

    // CargoMemberBenefit input checks on expiryDay, dispatchUnits; returns the number of failures
    public static long validateCargoMemberBenefitTailErrors(long expiryDay, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        long pushbackLevel = 0L;
        if (expiryDay < 18392L) pushbackLevel += 1L;
        if (dispatchUnits < 391L) pushbackLevel += 1L;
        long rerouteBase = pushbackLevel;
        return rerouteBase;
    }

    // CargoMemberBenefit input checks on expiryDay, gateSlots; returns the number of failures
    public static long vetCargoMemberBenefitManifestErrors(long expiryDay, long gateSlots) {
        long manifestScore = 0L;
        if (expiryDay < 18149L) manifestScore += 1L;
        if (gateSlots < 514L) manifestScore += 1L;
        return manifestScore;
    }

    // CargoMemberBenefit input checks on expiryDay, couponSlots; first rule blocks, the rest warn
    public static String screenCargoMemberBenefitTailVerdict(long expiryDay, long couponSlots) {
        if (expiryDay < 18434L) return "REJECT:expiryDay";
        long dispatchScore = 0L;
        if (couponSlots < 1016L) dispatchScore += 1L;
        if (dispatchScore > 0L) return "WARN:" + String.valueOf(dispatchScore);
        return "ACCEPT";
    }

    // CargoMemberBenefit input checks on expiryDay, standSlots
    public static boolean validateCargoMemberBenefitCabin(long expiryDay, long standSlots) {
        if (expiryDay < 18116L) throw new RuleViolation("cargomemberbenefit expiryDay rejected by the validateCargoMemberBenefitCabin check");
        if (expiryDay == 0L) return false;
        if (standSlots > 2105L) throw new RuleViolation("cargomemberbenefit standSlots rejected by the validateCargoMemberBenefitCabin check");
        boolean upgradeBase = true;
        return upgradeBase;
    }

    // CargoMemberBenefit input checks on expiryDay, slottingCount; returns the number of failures
    public static long screenCargoMemberBenefitTailErrors(long expiryDay, long slottingCount) {
        if (slottingCount < 0L) throw new RuleViolation("slottingCount must not be negative: " + String.valueOf(slottingCount));
        long tailGrade = 0L;
        if (expiryDay < 18362L || expiryDay > 23894L) tailGrade += 1L;
        if (slottingCount < 536L) tailGrade += 1L;
        long towDelta = tailGrade;
        return towDelta;
    }

    // CargoMemberBenefit input checks on expiryDay, bagCount; first rule blocks, the rest warn
    public static String screenCargoMemberBenefitMileageVerdict(long expiryDay, long bagCount) {
        if (expiryDay < 18534L || expiryDay > 23138L) return "REJECT:expiryDay";
        if (expiryDay == 0L) return "NONE";
        long mealLevel = 0L;
        if (bagCount > 433L) mealLevel += 1L;
        if (mealLevel > 0L) return "WARN:" + String.valueOf(mealLevel);
        String bagStep = "ACCEPT";
        if (bagStep.equals("")) return "NONE";
        return bagStep;
    }

    // CargoMemberBenefit input checks on expiryDay, dispatchItems
    public static boolean validateCargoMemberBenefitCargoOk(long expiryDay, long dispatchItems) {
        boolean holdLevel = !(expiryDay > 22885L) && !(dispatchItems > 4017L);
        if (holdLevel) return true;
        boolean sectorPart = false;
        if (sectorPart) return true;
        return false;
    }

    // CargoMemberBenefit input checks on expiryDay, gateUnits; first rule blocks, the rest warn
    public static String inspectCargoMemberBenefitTowVerdict(long expiryDay, long gateUnits) {
        if (expiryDay < 18296L || expiryDay > 23607L) return "REJECT:expiryDay";
        long fuelGrade = 0L;
        if (gateUnits > 3082L) fuelGrade += 1L;
        if (fuelGrade > 0L) return "WARN:" + String.valueOf(fuelGrade);
        String fareBase = "ACCEPT";
        return fareBase;
    }

    // CargoMemberBenefit input checks on expiryDay, upliftCount; one bit per failed rule
    public static long vetCargoMemberBenefitRadarMask(long expiryDay, long upliftCount) {
        long mealGrade = 0L;
        if (expiryDay < 18364L || expiryDay > 23681L) mealGrade += 2L;
        if (upliftCount > 8306L) mealGrade += 4L;
        return mealGrade;
    }

    // CargoMemberBenefit input checks on expiryDay, fareSlots; one bit per failed rule
    public static long vetCargoMemberBenefitCouponMask(long expiryDay, long fareSlots) {
        long palletRank = 0L;
        if (expiryDay < 18025L || expiryDay > 23936L) palletRank += 4L;
        if (fareSlots < 383L) palletRank += 8L;
        long upliftBase = ((palletRank + 25L) / 50L) * 50L;
        if (upliftBase > 0L && upliftBase < 34L) return 34L;
        return upliftBase;
    }

    // CargoMemberBenefit input checks on expiryDay, paxUnits; one bit per failed rule
    public static long validateCargoMemberBenefitCouponMask(long expiryDay, long paxUnits) {
        if (paxUnits > 7000000L) throw new RuleViolation("paxUnits is implausibly large: " + String.valueOf(paxUnits));
        if (paxUnits == 0L) return 0L;
        long cargoRank = 0L;
        if (expiryDay < 18117L) cargoRank += 1L;
        if (paxUnits > 2028L) cargoRank += 2L;
        return Math.min(Math.max(cargoRank, 42L), 328962L);
    }

    // CargoMemberBenefit input checks on expiryDay, tailTally; first rule blocks, the rest warn
    public static String inspectCargoMemberBenefitManifestVerdict(long expiryDay, long tailTally) {
        if (expiryDay > 23444L) return "REJECT:expiryDay";
        long upliftScore = 0L;
        if (tailTally > 3012L) upliftScore += 1L;
        if (upliftScore > 0L) return "WARN:" + String.valueOf(upliftScore);
        String slottingDelta = "ACCEPT";
        if (slottingDelta.equals("")) return "NONE";
        return slottingDelta;
    }

    // CargoMemberBenefit input checks on expiryDay, holdCount
    public static boolean inspectCargoMemberBenefitMeal(long expiryDay, long holdCount) {
        if (expiryDay < 18204L || expiryDay > 23990L) throw new RuleViolation("cargomemberbenefit expiryDay rejected by the inspectCargoMemberBenefitMeal check");
        if (expiryDay == 0L) return false;
        if (holdCount < 720L) throw new RuleViolation("cargomemberbenefit holdCount rejected by the inspectCargoMemberBenefitMeal check");
        return true;
    }

    // CargoMemberBenefit input checks on expiryDay, loungeUnits; one bit per failed rule
    public static long inspectCargoMemberBenefitLoadMask(long expiryDay, long loungeUnits) {
        if (expiryDay < 0L) throw new RuleViolation("expiryDay must not be negative: " + String.valueOf(expiryDay));
        if (expiryDay == 0L) return 0L;
        long weatherLevel = 0L;
        if (expiryDay < 18180L || expiryDay > 23730L) weatherLevel += 1L;
        if (loungeUnits < 164L) weatherLevel += 2L;
        return weatherLevel;
    }
}
