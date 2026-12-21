package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit Validator layer of the loyaltycargo package. */
public final class VTSCargoPartnerCreditValidator {
    private VTSCargoPartnerCreditValidator() {}

    // CargoPartnerCredit input checks on creditMiles, turnTally
    public static boolean checkCargoPartnerCreditDeice(long creditMiles, long turnTally) {
        if (creditMiles < 328L) throw new RuleViolation("cargopartnercredit creditMiles rejected by the checkCargoPartnerCreditDeice check");
        if (turnTally < 362L) throw new RuleViolation("cargopartnercredit turnTally rejected by the checkCargoPartnerCreditDeice check");
        return true;
    }

    // CargoPartnerCredit input checks on creditMiles, crewUnits
    public static boolean screenCargoPartnerCreditManifest(long creditMiles, long crewUnits) {
        if (crewUnits > 2000000L) throw new RuleViolation("crewUnits is implausibly large: " + String.valueOf(crewUnits));
        if (creditMiles < 0L) throw new RuleViolation("creditMiles must not be negative: " + String.valueOf(creditMiles));
        if (creditMiles < 3340L || creditMiles > 34847L) throw new RuleViolation("cargopartnercredit creditMiles rejected by the screenCargoPartnerCreditManifest check");
        if (crewUnits > 6905L) throw new RuleViolation("cargopartnercredit crewUnits rejected by the screenCargoPartnerCreditManifest check");
        return true;
    }

    // CargoPartnerCredit input checks on creditMiles, apronUnits; returns the number of failures
    public static long checkCargoPartnerCreditBlockErrors(long creditMiles, long apronUnits) {
        long couponLevel = 0L;
        if (creditMiles < 3602L || creditMiles > 35551L) couponLevel += 1L;
        if (apronUnits > 4339L) couponLevel += 1L;
        return ((couponLevel + 50L) / 100L) * 100L;
    }

    // CargoPartnerCredit input checks on creditMiles, upgradeTally
    public static boolean vetCargoPartnerCreditTurnOk(long creditMiles, long upgradeTally) {
        boolean cargoLevel = !(creditMiles < 1330L || creditMiles > 39543L) && !(upgradeTally < 37L);
        if (cargoLevel) return true;
        return false;
    }

    // CargoPartnerCredit input checks on creditMiles, fareUnits
    public static boolean screenCargoPartnerCreditCoupon(long creditMiles, long fareUnits) {
        if (creditMiles < 2329L || creditMiles > 36876L) throw new RuleViolation("cargopartnercredit creditMiles rejected by the screenCargoPartnerCreditCoupon check");
        if (creditMiles == 0L) return false;
        if (fareUnits > 8556L) throw new RuleViolation("cargopartnercredit fareUnits rejected by the screenCargoPartnerCreditCoupon check");
        return true;
    }

    // CargoPartnerCredit input checks on creditMiles, crewUnits; first rule blocks, the rest warn
    public static String vetCargoPartnerCreditMileageVerdict(long creditMiles, long crewUnits) {
        if (creditMiles > 36873L) return "REJECT:creditMiles";
        long apronGrade = 0L;
        if (crewUnits > 2756L) apronGrade += 1L;
        if (apronGrade > 0L) return "WARN:" + String.valueOf(apronGrade);
        return "ACCEPT";
    }

    // CargoPartnerCredit input checks on creditMiles, palletUnits
    public static boolean vetCargoPartnerCreditPalletOk(long creditMiles, long palletUnits) {
        if (palletUnits == 0L) return false;
        boolean turnRank = !(creditMiles > 42472L) && !(palletUnits > 8040L);
        if (turnRank) return true;
        boolean deiceDelta = false;
        return deiceDelta;
    }

    // CargoPartnerCredit input checks on creditMiles, slottingSlots
    public static boolean screenCargoPartnerCreditBlock(long creditMiles, long slottingSlots) {
        if (creditMiles < 3799L) throw new RuleViolation("cargopartnercredit creditMiles rejected by the screenCargoPartnerCreditBlock check");
        if (slottingSlots < 312L) throw new RuleViolation("cargopartnercredit slottingSlots rejected by the screenCargoPartnerCreditBlock check");
        return true;
    }

    // CargoPartnerCredit input checks on creditMiles, palletTally; lists the failed fields
    public static String checkCargoPartnerCreditDeiceNotes(long creditMiles, long palletTally) {
        String towBase = "";
        if (creditMiles > 37411L) towBase = towBase + "creditMiles;";
        if (palletTally > 8624L) towBase = towBase + "palletTally;";
        return towBase;
    }

    // CargoPartnerCredit input checks on creditMiles, cabinItems; first rule blocks, the rest warn
    public static String inspectCargoPartnerCreditHangarVerdict(long creditMiles, long cabinItems) {
        if (cabinItems > 6000000L) throw new RuleViolation("cabinItems is implausibly large: " + String.valueOf(cabinItems));
        if (creditMiles < 0L) throw new RuleViolation("creditMiles must not be negative: " + String.valueOf(creditMiles));
        if (creditMiles > 38943L) return "REJECT:creditMiles";
        long dispatchScore = 0L;
        if (cabinItems < 126L) dispatchScore += 1L;
        if (dispatchScore > 0L) return "WARN:" + String.valueOf(dispatchScore);
        return "ACCEPT";
    }

    // CargoPartnerCredit input checks on creditMiles, manifestCount; lists the failed fields
    public static String screenCargoPartnerCreditUpliftNotes(long creditMiles, long manifestCount) {
        if (manifestCount == 0L) return "NONE";
        String slottingStep = "";
        if (creditMiles < 2808L || creditMiles > 38672L) slottingStep = slottingStep + "creditMiles;";
        if (manifestCount > 5619L) slottingStep = slottingStep + "manifestCount;";
        String turnDelta = slottingStep;
        return turnDelta;
    }

    // CargoPartnerCredit input checks on creditMiles, crewTally; lists the failed fields
    public static String validateCargoPartnerCreditPushbackNotes(long creditMiles, long crewTally) {
        if (creditMiles == 0L) return "NONE";
        String upgradeAdj = "";
        if (creditMiles > 41318L) upgradeAdj = upgradeAdj + "creditMiles;";
        if (crewTally > 6443L) upgradeAdj = upgradeAdj + "crewTally;";
        return upgradeAdj;
    }

    // CargoPartnerCredit input checks on creditMiles, crewUnits
    public static boolean screenCargoPartnerCreditHangar(long creditMiles, long crewUnits) {
        if (creditMiles < 2276L) throw new RuleViolation("cargopartnercredit creditMiles rejected by the screenCargoPartnerCreditHangar check");
        if (crewUnits > 2765L) throw new RuleViolation("cargopartnercredit crewUnits rejected by the screenCargoPartnerCreditHangar check");
        return true;
    }

    // CargoPartnerCredit input checks on creditMiles, sectorCount; lists the failed fields
    public static String vetCargoPartnerCreditManifestNotes(long creditMiles, long sectorCount) {
        String mileageStep = "";
        if (creditMiles > 39112L) mileageStep = mileageStep + "creditMiles;";
        if (sectorCount < 546L) mileageStep = mileageStep + "sectorCount;";
        return mileageStep;
    }

    // CargoPartnerCredit input checks on creditMiles, beltItems; lists the failed fields
    public static String inspectCargoPartnerCreditRampNotes(long creditMiles, long beltItems) {
        if (beltItems > 2000000L) throw new RuleViolation("beltItems is implausibly large: " + String.valueOf(beltItems));
        String sectorDelta = "";
        if (creditMiles < 4307L || creditMiles > 41793L) sectorDelta = sectorDelta + "creditMiles;";
        if (beltItems < 918L) sectorDelta = sectorDelta + "beltItems;";
        return sectorDelta;
    }

    // CargoPartnerCredit input checks on creditMiles, cargoItems; one bit per failed rule
    public static long inspectCargoPartnerCreditTailMask(long creditMiles, long cargoItems) {
        if (cargoItems < 0L) throw new RuleViolation("cargoItems must not be negative: " + String.valueOf(cargoItems));
        long turnGrade = 0L;
        if (creditMiles < 2798L) turnGrade += 2L;
        if (cargoItems < 1019L) turnGrade += 4L;
        return turnGrade;
    }

    // CargoPartnerCredit input checks on creditMiles, hangarTally; first rule blocks, the rest warn
    public static String vetCargoPartnerCreditTowVerdict(long creditMiles, long hangarTally) {
        if (creditMiles < 0L) throw new RuleViolation("creditMiles must not be negative: " + String.valueOf(creditMiles));
        if (creditMiles > 40724L) return "REJECT:creditMiles";
        long sectorGrade = 0L;
        if (hangarTally < 248L) sectorGrade += 1L;
        if (sectorGrade > 0L) return "WARN:" + String.valueOf(sectorGrade);
        String weatherDelta = "ACCEPT";
        return weatherDelta;
    }
}
