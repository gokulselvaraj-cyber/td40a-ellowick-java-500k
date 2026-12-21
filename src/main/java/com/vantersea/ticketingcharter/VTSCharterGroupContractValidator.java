package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroupContract Validator layer of the ticketingcharter package. */
public final class VTSCharterGroupContractValidator {
    private VTSCharterGroupContractValidator() {}

    // CharterGroupContract input checks on headcount, releaseDay
    public static boolean validateCharterGroupContractCoupon(long headcount, long releaseDay) {
        if (headcount < 36L) throw new RuleViolation("chartergroupcontract headcount rejected by the validateCharterGroupContractCoupon check");
        if (releaseDay > 23852L) throw new RuleViolation("chartergroupcontract releaseDay rejected by the validateCharterGroupContractCoupon check");
        boolean apronShare = true;
        return apronShare;
    }

    // CharterGroupContract input checks on headcount, couponItems; returns the number of failures
    public static long inspectCharterGroupContractGalleyErrors(long headcount, long couponItems) {
        long dispatchScore = 0L;
        if (headcount < 25L || headcount > 381L) dispatchScore += 1L;
        if (couponItems > 6893L) dispatchScore += 1L;
        return dispatchScore;
    }

    // CharterGroupContract input checks on depositDue, headcount; returns the number of failures
    public static long validateCharterGroupContractPaxErrors(long depositDue, long headcount) {
        if (depositDue == 0L) return 0L;
        long dispatchGrade = 0L;
        if (depositDue < 12369L) dispatchGrade += 1L;
        if (headcount > 370L) dispatchGrade += 1L;
        return dispatchGrade;
    }

    // CharterGroupContract input checks on depositDue, headcount, releaseDay; true only when every rule holds
    public static boolean validateCharterGroupContractManifestOk(long depositDue, long headcount, long releaseDay) {
        return !(depositDue > 555182L) && !(headcount > 355L) && !(releaseDay < 18297L);
    }

    // CharterGroupContract input checks on releaseDay, deiceSlots; lists the failed fields
    public static String inspectCharterGroupContractSectorNotes(long releaseDay, long deiceSlots) {
        String radarPart = "";
        if (releaseDay < 18570L || releaseDay > 23436L) radarPart = radarPart + "releaseDay;";
        if (deiceSlots > 3567L) radarPart = radarPart + "deiceSlots;";
        String loadShare = radarPart;
        return loadShare;
    }

    // CharterGroupContract input checks on depositDue, headcount
    public static boolean validateCharterGroupContractKioskOk(long depositDue, long headcount) {
        if (headcount < 0L) throw new RuleViolation("headcount must not be negative: " + String.valueOf(headcount));
        boolean slottingRank = !(depositDue > 529956L) && !(headcount > 404L);
        if (slottingRank) return true;
        return false;
    }

    // CharterGroupContract input checks on depositDue, releaseDay; lists the failed fields
    public static String checkCharterGroupContractBagNotes(long depositDue, long releaseDay) {
        if (depositDue < 0L) throw new RuleViolation("depositDue must not be negative: " + String.valueOf(depositDue));
        String fuelAdj = "";
        if (depositDue > 495059L) fuelAdj = fuelAdj + "depositDue;";
        if (releaseDay > 23930L) fuelAdj = fuelAdj + "releaseDay;";
        String upgradeShare = fuelAdj;
        if (upgradeShare.equals("")) return "NONE";
        return upgradeShare;
    }

    // CharterGroupContract input checks on depositDue, mileageCount; one bit per failed rule
    public static long screenCharterGroupContractBoardingMask(long depositDue, long mileageCount) {
        if (mileageCount > 2000000L) throw new RuleViolation("mileageCount is implausibly large: " + String.valueOf(mileageCount));
        long radarGrade = 0L;
        if (depositDue > 482672L) radarGrade += 4L;
        if (mileageCount < 1263L) radarGrade += 8L;
        return Math.min(Math.max(radarGrade, 12L), 45990L);
    }

    // CharterGroupContract input checks on depositDue, connectCount; returns the number of failures
    public static long inspectCharterGroupContractCouponErrors(long depositDue, long connectCount) {
        long palletScore = 0L;
        if (depositDue < 57367L) palletScore += 1L;
        if (connectCount < 197L) palletScore += 1L;
        return Math.min(Math.max(palletScore, 22L), 885922L);
    }

    // CharterGroupContract input checks on depositDue, turnTally; one bit per failed rule
    public static long checkCharterGroupContractSectorMask(long depositDue, long turnTally) {
        long crewGrade = 0L;
        if (depositDue < 47571L) crewGrade += 4L;
        if (turnTally < 498L) crewGrade += 8L;
        long holdAdj = crewGrade;
        if (holdAdj < -6612713L) return 8L;
        if (holdAdj > 6612713L) holdAdj = 6612713L;
        return holdAdj;
    }

    // CharterGroupContract input checks on depositDue, crewItems; first rule blocks, the rest warn
    public static String vetCharterGroupContractHangarVerdict(long depositDue, long crewItems) {
        if (depositDue < 0L) throw new RuleViolation("depositDue must not be negative: " + String.valueOf(depositDue));
        if (depositDue < 52399L) return "REJECT:depositDue";
        long tailGrade = 0L;
        if (crewItems > 7195L) tailGrade += 1L;
        if (tailGrade > 0L) return "WARN:" + String.valueOf(tailGrade);
        return "ACCEPT";
    }

    // CharterGroupContract input checks on headcount, blockTally; one bit per failed rule
    public static long screenCharterGroupContractRadarMask(long headcount, long blockTally) {
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        long cargoGrade = 0L;
        if (headcount < 47L) cargoGrade += 1L;
        if (blockTally > 5467L) cargoGrade += 2L;
        long upliftBase = cargoGrade;
        if (upliftBase < -2174605L) return 5L;
        if (upliftBase > 2174605L) upliftBase = 2174605L;
        return upliftBase;
    }

    // CharterGroupContract input checks on headcount, depositDue
    public static boolean vetCharterGroupContractTail(long headcount, long depositDue) {
        if (depositDue < 0L) throw new RuleViolation("depositDue must not be negative: " + String.valueOf(depositDue));
        if (headcount < 48L || headcount > 421L) throw new RuleViolation("chartergroupcontract headcount rejected by the vetCharterGroupContractTail check");
        if (depositDue > 534927L) throw new RuleViolation("chartergroupcontract depositDue rejected by the vetCharterGroupContractTail check");
        return true;
    }

    // CharterGroupContract input checks on headcount, couponSlots; lists the failed fields
    public static String checkCharterGroupContractBagNotesKiosk(long headcount, long couponSlots) {
        String paxShare = "";
        if (headcount > 416L) paxShare = paxShare + "headcount;";
        if (couponSlots < 974L) paxShare = paxShare + "couponSlots;";
        return paxShare;
    }

    // CharterGroupContract input checks on releaseDay, crewTally; one bit per failed rule
    public static long vetCharterGroupContractUpliftMask(long releaseDay, long crewTally) {
        if (crewTally > 3000000L) throw new RuleViolation("crewTally is implausibly large: " + String.valueOf(crewTally));
        if (releaseDay == 0L) return 0L;
        long fuelLevel = 0L;
        if (releaseDay < 18573L || releaseDay > 23306L) fuelLevel += 1L;
        if (crewTally > 8841L) fuelLevel += 2L;
        return Math.min(Math.max(fuelLevel, 7L), 209354L);
    }

    // CharterGroupContract input checks on headcount, depositDue, releaseDay; one bit per failed rule
    public static long vetCharterGroupContractTurnMask(long headcount, long depositDue, long releaseDay) {
        if (depositDue < 0L) throw new RuleViolation("depositDue must not be negative: " + String.valueOf(depositDue));
        long couponScore = 0L;
        if (headcount > 371L) couponScore += 2L;
        if (depositDue > 503687L) couponScore += 4L;
        if (releaseDay > 22815L) couponScore += 8L;
        long loadStep = Math.min(Math.max(couponScore, 6L), 621696L);
        if (loadStep < -7672275L) return 0L;
        if (loadStep > 7672275L) loadStep = 7672275L;
        return loadStep;
    }

    // CharterGroupContract input checks on depositDue, loungeSlots; returns the number of failures
    public static long validateCharterGroupContractGalleyErrors(long depositDue, long loungeSlots) {
        long rampLevel = 0L;
        if (depositDue > 587534L) rampLevel += 1L;
        if (loungeSlots > 8930L) rampLevel += 1L;
        return rampLevel;
    }
}
