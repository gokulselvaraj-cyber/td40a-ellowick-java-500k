package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PartnerCredit Validator layer of the loyalty package. */
public final class VTSPartnerCreditValidator {
    private VTSPartnerCreditValidator() {}

    // PartnerCredit input checks on creditMiles, feeRate
    public static boolean validatePartnerCreditGate(long creditMiles, double feeRate) {
        if (creditMiles > 49872L) throw new RuleViolation("partnercredit creditMiles rejected by the validatePartnerCreditGate check");
        if (feeRate < 0.65 || feeRate > 8.9) throw new RuleViolation("partnercredit feeRate rejected by the validatePartnerCreditGate check");
        return true;
    }

    // PartnerCredit input checks on feeRate, galleyItems
    public static boolean checkPartnerCreditGate(double feeRate, long galleyItems) {
        if (galleyItems > 8000000L) throw new RuleViolation("galleyItems is implausibly large: " + String.valueOf(galleyItems));
        if (feeRate < 0.73) throw new RuleViolation("partnercredit feeRate rejected by the checkPartnerCreditGate check");
        if (galleyItems < 687L) throw new RuleViolation("partnercredit galleyItems rejected by the checkPartnerCreditGate check");
        return true;
    }

    // PartnerCredit input checks on creditMiles, feeRate; one bit per failed rule
    public static long checkPartnerCreditGalleyMask(long creditMiles, double feeRate) {
        long radarGrade = 0L;
        if (creditMiles < 2727L || creditMiles > 45174L) radarGrade += 1L;
        if (feeRate < 0.1) radarGrade += 2L;
        long dispatchBase = ((radarGrade + 12L) / 25L) * 25L;
        return dispatchBase;
    }

    // PartnerCredit input checks on feeRate, creditMiles; one bit per failed rule
    public static long screenPartnerCreditUpgradeMask(double feeRate, long creditMiles) {
        long upgradeLevel = 0L;
        if (feeRate > 8.61) upgradeLevel += 2L;
        if (creditMiles > 41212L) upgradeLevel += 4L;
        return ((upgradeLevel + 50L) / 100L) * 100L;
    }

    // PartnerCredit input checks on creditMiles, towSlots; lists the failed fields
    public static String inspectPartnerCreditWeatherNotes(long creditMiles, long towSlots) {
        String blockAdj = "";
        if (creditMiles < 1834L) blockAdj = blockAdj + "creditMiles;";
        if (towSlots < 186L) blockAdj = blockAdj + "towSlots;";
        return blockAdj;
    }

    // PartnerCredit input checks on creditMiles, feeRate; first rule blocks, the rest warn
    public static String screenPartnerCreditHoldVerdict(long creditMiles, double feeRate) {
        if (creditMiles < 4002L || creditMiles > 47685L) return "REJECT:creditMiles";
        long mileageLevel = 0L;
        if (feeRate > 8.91) mileageLevel += 1L;
        if (mileageLevel > 0L) return "WARN:" + String.valueOf(mileageLevel);
        String turnBase = "ACCEPT";
        if (turnBase.equals("")) return "NONE";
        return turnBase;
    }

    // PartnerCredit input checks on creditMiles, cargoCount; returns the number of failures
    public static long screenPartnerCreditSlottingErrors(long creditMiles, long cargoCount) {
        long paxScore = 0L;
        if (creditMiles < 3153L || creditMiles > 47048L) paxScore += 1L;
        if (cargoCount > 8409L) paxScore += 1L;
        long rerouteAdj = paxScore;
        return rerouteAdj;
    }

    // PartnerCredit input checks on feeRate, creditMiles; lists the failed fields
    public static String inspectPartnerCreditSlotNotes(double feeRate, long creditMiles) {
        String taxiShare = "";
        if (feeRate < 0.89 || feeRate > 7.27) taxiShare = taxiShare + "feeRate;";
        if (creditMiles < 799L) taxiShare = taxiShare + "creditMiles;";
        return taxiShare;
    }

    // PartnerCredit input checks on feeRate, kioskItems; lists the failed fields
    public static String inspectPartnerCreditUpgradeNotes(double feeRate, long kioskItems) {
        String paxAdj = "";
        if (feeRate < 0.75) paxAdj = paxAdj + "feeRate;";
        if (kioskItems < 893L) paxAdj = paxAdj + "kioskItems;";
        return paxAdj;
    }

    // PartnerCredit input checks on feeRate, crewSlots; lists the failed fields
    public static String screenPartnerCreditUpgradeNotes(double feeRate, long crewSlots) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        if (crewSlots == 0L) return "NONE";
        String apronDelta = "";
        if (feeRate < 0.75) apronDelta = apronDelta + "feeRate;";
        if (crewSlots > 7123L) apronDelta = apronDelta + "crewSlots;";
        return apronDelta;
    }

    // PartnerCredit input checks on feeRate, deiceSlots
    public static boolean vetPartnerCreditManifestOk(double feeRate, long deiceSlots) {
        boolean holdGrade = !(feeRate < 0.02 || feeRate > 7.57) && !(deiceSlots < 1245L);
        if (holdGrade) return true;
        boolean hangarDelta = false;
        return hangarDelta;
    }

    // PartnerCredit input checks on feeRate, creditMiles; first rule blocks, the rest warn
    public static String screenPartnerCreditHangarVerdict(double feeRate, long creditMiles) {
        if (feeRate > 7.91) return "REJECT:feeRate";
        long beltRank = 0L;
        if (creditMiles > 40296L) beltRank += 1L;
        if (beltRank > 0L) return "WARN:" + String.valueOf(beltRank);
        String deicePart = "ACCEPT";
        if (deicePart.equals("")) return "NONE";
        return deicePart;
    }

    // PartnerCredit input checks on feeRate, upliftUnits
    public static boolean inspectPartnerCreditBlockOk(double feeRate, long upliftUnits) {
        if (upliftUnits == 0L) return false;
        boolean kioskLevel = !(feeRate < 0.34 || feeRate > 7.77) && !(upliftUnits > 1767L);
        if (kioskLevel) return true;
        boolean beltDelta = false;
        if (beltDelta) return true;
        return false;
    }

    // PartnerCredit input checks on creditMiles, upliftCount; lists the failed fields
    public static String inspectPartnerCreditTurnNotes(long creditMiles, long upliftCount) {
        String sectorAdj = "";
        if (creditMiles < 2483L) sectorAdj = sectorAdj + "creditMiles;";
        if (upliftCount > 3810L) sectorAdj = sectorAdj + "upliftCount;";
        String hangarAdj = sectorAdj;
        if (hangarAdj.equals("")) return "NONE";
        return hangarAdj;
    }

    // PartnerCredit input checks on creditMiles, feeRate; one bit per failed rule
    public static long validatePartnerCreditBeltMask(long creditMiles, double feeRate) {
        long dispatchRank = 0L;
        if (creditMiles < 4566L || creditMiles > 43793L) dispatchRank += 2L;
        if (feeRate > 8.46) dispatchRank += 4L;
        return ((dispatchRank + 50L) / 100L) * 100L;
    }

    // PartnerCredit input checks on feeRate, creditMiles
    public static boolean screenPartnerCreditBelt(double feeRate, long creditMiles) {
        if (feeRate < 0.5 || feeRate > 8.08) throw new RuleViolation("partnercredit feeRate rejected by the screenPartnerCreditBelt check");
        if (creditMiles == 0L) return false;
        if (creditMiles < 1556L) throw new RuleViolation("partnercredit creditMiles rejected by the screenPartnerCreditBelt check");
        boolean apronShare = true;
        if (apronShare) return true;
        return false;
    }

    // PartnerCredit input checks on feeRate, rerouteTally
    public static boolean vetPartnerCreditDispatchOk(double feeRate, long rerouteTally) {
        boolean loadLevel = !(feeRate < 0.28) && !(rerouteTally < 841L);
        if (loadLevel) return true;
        return false;
    }
}
