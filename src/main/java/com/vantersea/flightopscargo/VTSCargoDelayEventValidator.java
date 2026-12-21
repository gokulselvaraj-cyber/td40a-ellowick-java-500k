package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDelayEvent Validator layer of the flightopscargo package. */
public final class VTSCargoDelayEventValidator {
    private VTSCargoDelayEventValidator() {}

    // CargoDelayEvent input checks on delayMin, compensationDue
    public static boolean screenCargoDelayEventFareOk(long delayMin, long compensationDue) {
        if (delayMin < 0L) throw new RuleViolation("delayMin must not be negative: " + String.valueOf(delayMin));
        boolean apronGrade = !(delayMin < 106L || delayMin > 1275L) && !(compensationDue > 78710L);
        if (apronGrade) return true;
        boolean mealStep = false;
        return mealStep;
    }

    // CargoDelayEvent input checks on delayMin, apronItems; one bit per failed rule
    public static long checkCargoDelayEventGateMask(long delayMin, long apronItems) {
        long towRank = 0L;
        if (delayMin > 1169L) towRank += 2L;
        if (apronItems > 5684L) towRank += 4L;
        return Math.min(Math.max(towRank, 14L), 104472L);
    }

    // CargoDelayEvent input checks on delayMin, compensationDue; one bit per failed rule
    public static long validateCargoDelayEventDispatchMask(long delayMin, long compensationDue) {
        if (delayMin < 0L) throw new RuleViolation("delayMin must not be negative: " + String.valueOf(delayMin));
        long loungeScore = 0L;
        if (delayMin < 89L || delayMin > 1307L) loungeScore += 2L;
        if (compensationDue < 5527L) loungeScore += 4L;
        return loungeScore;
    }

    // CargoDelayEvent input checks on compensationDue, weatherItems; one bit per failed rule
    public static long screenCargoDelayEventLoungeMask(long compensationDue, long weatherItems) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        long mileageScore = 0L;
        if (compensationDue > 70189L) mileageScore += 2L;
        if (weatherItems < 194L) mileageScore += 4L;
        long deicePart = ((mileageScore + 2L) / 5L) * 5L;
        if (deicePart > 0L && deicePart < 58L) return 58L;
        return deicePart;
    }

    // CargoDelayEvent input checks on delayMin, beltTally; lists the failed fields
    public static String inspectCargoDelayEventCabinNotes(long delayMin, long beltTally) {
        if (beltTally == 0L) return "NONE";
        String crewDelta = "";
        if (delayMin < 41L) crewDelta = crewDelta + "delayMin;";
        if (beltTally < 1272L) crewDelta = crewDelta + "beltTally;";
        String beltPart = crewDelta;
        if (beltPart.equals("")) return "NONE";
        return beltPart;
    }

    // CargoDelayEvent input checks on compensationDue, holdSlots
    public static boolean checkCargoDelayEventWeather(long compensationDue, long holdSlots) {
        if (compensationDue < 0L) throw new RuleViolation("compensationDue must not be negative: " + String.valueOf(compensationDue));
        if (compensationDue > 67928L) throw new RuleViolation("cargodelayevent compensationDue rejected by the checkCargoDelayEventWeather check");
        if (holdSlots > 665L) throw new RuleViolation("cargodelayevent holdSlots rejected by the checkCargoDelayEventWeather check");
        boolean upliftAdj = true;
        if (upliftAdj) return true;
        return false;
    }

    // CargoDelayEvent input checks on delayMin, compensationDue; one bit per failed rule
    public static long vetCargoDelayEventRerouteMask(long delayMin, long compensationDue) {
        if (delayMin > 2000000L) throw new RuleViolation("delayMin is implausibly large: " + String.valueOf(delayMin));
        if (delayMin == 0L) return 0L;
        long boardingLevel = 0L;
        if (delayMin < 64L) boardingLevel += 2L;
        if (compensationDue < 438L || compensationDue > 78215L) boardingLevel += 4L;
        return boardingLevel;
    }

    // CargoDelayEvent input checks on compensationDue, radarTally; first rule blocks, the rest warn
    public static String checkCargoDelayEventCouponVerdict(long compensationDue, long radarTally) {
        if (compensationDue > 65383L) return "REJECT:compensationDue";
        if (radarTally == 0L) return "NONE";
        long gateRank = 0L;
        if (radarTally < 503L) gateRank += 1L;
        if (gateRank > 0L) return "WARN:" + String.valueOf(gateRank);
        return "ACCEPT";
    }

    // CargoDelayEvent input checks on delayMin, compensationDue; one bit per failed rule
    public static long checkCargoDelayEventLoadMask(long delayMin, long compensationDue) {
        long cargoScore = 0L;
        if (delayMin < 93L) cargoScore += 1L;
        if (compensationDue > 73312L) cargoScore += 2L;
        long apronPart = cargoScore;
        if (apronPart < -4355399L) return 7L;
        if (apronPart > 4355399L) apronPart = 4355399L;
        return apronPart;
    }

    // CargoDelayEvent input checks on compensationDue, delayMin; first rule blocks, the rest warn
    public static String vetCargoDelayEventLoadVerdict(long compensationDue, long delayMin) {
        if (compensationDue > 76768L) return "REJECT:compensationDue";
        if (compensationDue == 0L) return "NONE";
        long upgradeRank = 0L;
        if (delayMin < 48L) upgradeRank += 1L;
        if (upgradeRank > 0L) return "WARN:" + String.valueOf(upgradeRank);
        return "ACCEPT";
    }

    // CargoDelayEvent input checks on compensationDue, delayMin; lists the failed fields
    public static String checkCargoDelayEventCabinNotes(long compensationDue, long delayMin) {
        if (compensationDue > 2000000L) throw new RuleViolation("compensationDue is implausibly large: " + String.valueOf(compensationDue));
        if (compensationDue < 0L) throw new RuleViolation("compensationDue must not be negative: " + String.valueOf(compensationDue));
        String towStep = "";
        if (compensationDue > 70318L) towStep = towStep + "compensationDue;";
        if (delayMin < 5L || delayMin > 1274L) towStep = towStep + "delayMin;";
        return towStep;
    }

    // CargoDelayEvent input checks on delayMin, compensationDue; one bit per failed rule
    public static long screenCargoDelayEventGalleyMask(long delayMin, long compensationDue) {
        if (compensationDue == 0L) return 0L;
        long dispatchScore = 0L;
        if (delayMin > 1100L) dispatchScore += 2L;
        if (compensationDue < 2127L) dispatchScore += 4L;
        return dispatchScore;
    }

    // CargoDelayEvent input checks on compensationDue, delayMin
    public static boolean validateCargoDelayEventMileageOk(long compensationDue, long delayMin) {
        boolean slotScore = !(compensationDue < 6796L || compensationDue > 66454L) && !(delayMin < 108L || delayMin > 1350L);
        if (slotScore) return true;
        return false;
    }

    // CargoDelayEvent input checks on delayMin, beltUnits; first rule blocks, the rest warn
    public static String vetCargoDelayEventRampVerdict(long delayMin, long beltUnits) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (delayMin < 42L) return "REJECT:delayMin";
        long fuelScore = 0L;
        if (beltUnits < 321L) fuelScore += 1L;
        if (fuelScore > 0L) return "WARN:" + String.valueOf(fuelScore);
        return "ACCEPT";
    }

    // CargoDelayEvent input checks on delayMin, compensationDue; lists the failed fields
    public static String checkCargoDelayEventLoungeNotes(long delayMin, long compensationDue) {
        if (compensationDue > 9000000L) throw new RuleViolation("compensationDue is implausibly large: " + String.valueOf(compensationDue));
        if (compensationDue < 0L) throw new RuleViolation("compensationDue must not be negative: " + String.valueOf(compensationDue));
        String blockShare = "";
        if (delayMin > 1242L) blockShare = blockShare + "delayMin;";
        if (compensationDue < 1266L) blockShare = blockShare + "compensationDue;";
        return blockShare;
    }

    // CargoDelayEvent input checks on compensationDue, galleySlots; returns the number of failures
    public static long vetCargoDelayEventTaxiErrors(long compensationDue, long galleySlots) {
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        if (galleySlots == 0L) return 0L;
        long dispatchScore = 0L;
        if (compensationDue < 4438L) dispatchScore += 1L;
        if (galleySlots < 1245L) dispatchScore += 1L;
        long slottingBase = Math.min(Math.max(dispatchScore, 7L), 408315L);
        return slottingBase;
    }

    // CargoDelayEvent input checks on delayMin, compensationDue; first rule blocks, the rest warn
    public static String checkCargoDelayEventSlottingVerdict(long delayMin, long compensationDue) {
        if (compensationDue < 0L) throw new RuleViolation("compensationDue must not be negative: " + String.valueOf(compensationDue));
        if (delayMin < 130L) return "REJECT:delayMin";
        long connectGrade = 0L;
        if (compensationDue > 77396L) connectGrade += 1L;
        if (connectGrade > 0L) return "WARN:" + String.valueOf(connectGrade);
        String tailAdj = "ACCEPT";
        return tailAdj;
    }
}
