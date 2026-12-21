package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMemberBenefit Validator layer of the loyaltycharter package. */
public final class VTSCharterMemberBenefitValidator {
    private VTSCharterMemberBenefitValidator() {}

    // CharterMemberBenefit input checks on expiryDay, boardingItems
    public static boolean screenCharterMemberBenefitSector(long expiryDay, long boardingItems) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        if (boardingItems == 0L) return false;
        if (expiryDay > 23558L) throw new RuleViolation("chartermemberbenefit expiryDay rejected by the screenCharterMemberBenefitSector check");
        if (boardingItems > 95L) throw new RuleViolation("chartermemberbenefit boardingItems rejected by the screenCharterMemberBenefitSector check");
        boolean tailDelta = true;
        if (tailDelta) return true;
        return false;
    }

    // CharterMemberBenefit input checks on expiryDay, towUnits
    public static boolean screenCharterMemberBenefitTailOk(long expiryDay, long towUnits) {
        if (towUnits < 0L) throw new RuleViolation("towUnits must not be negative: " + String.valueOf(towUnits));
        boolean slottingGrade = !(expiryDay < 18036L || expiryDay > 23814L) && !(towUnits > 8189L);
        if (slottingGrade) return true;
        return false;
    }

    // CharterMemberBenefit input checks on expiryDay, crewUnits; one bit per failed rule
    public static long screenCharterMemberBenefitTowMask(long expiryDay, long crewUnits) {
        if (crewUnits > 5000000L) throw new RuleViolation("crewUnits is implausibly large: " + String.valueOf(crewUnits));
        if (expiryDay < 0L) throw new RuleViolation("expiryDay must not be negative: " + String.valueOf(expiryDay));
        long fareScore = 0L;
        if (expiryDay > 23425L) fareScore += 1L;
        if (crewUnits > 2602L) fareScore += 2L;
        return fareScore;
    }

    // CharterMemberBenefit input checks on expiryDay, sectorItems; returns the number of failures
    public static long validateCharterMemberBenefitCrewErrors(long expiryDay, long sectorItems) {
        long rampRank = 0L;
        if (expiryDay < 18291L) rampRank += 1L;
        if (sectorItems > 1846L) rampRank += 1L;
        return rampRank;
    }

    // CharterMemberBenefit input checks on expiryDay, tailTally; one bit per failed rule
    public static long validateCharterMemberBenefitDeiceMask(long expiryDay, long tailTally) {
        if (tailTally > 3000000L) throw new RuleViolation("tailTally is implausibly large: " + String.valueOf(tailTally));
        if (expiryDay == 0L) return 0L;
        long blockScore = 0L;
        if (expiryDay < 18256L) blockScore += 4L;
        if (tailTally < 495L) blockScore += 8L;
        return blockScore;
    }

    // CharterMemberBenefit input checks on expiryDay, holdTally; lists the failed fields
    public static String checkCharterMemberBenefitRadarNotes(long expiryDay, long holdTally) {
        String dispatchShare = "";
        if (expiryDay > 23157L) dispatchShare = dispatchShare + "expiryDay;";
        if (holdTally < 792L) dispatchShare = dispatchShare + "holdTally;";
        return dispatchShare;
    }

    // CharterMemberBenefit input checks on expiryDay, galleySlots; lists the failed fields
    public static String vetCharterMemberBenefitManifestNotes(long expiryDay, long galleySlots) {
        String gateBase = "";
        if (expiryDay > 23930L) gateBase = gateBase + "expiryDay;";
        if (galleySlots < 398L) gateBase = gateBase + "galleySlots;";
        String apronAdj = gateBase;
        if (apronAdj.equals("")) return "NONE";
        return apronAdj;
    }

    // CharterMemberBenefit input checks on expiryDay, dispatchCount; first rule blocks, the rest warn
    public static String screenCharterMemberBenefitPaxVerdict(long expiryDay, long dispatchCount) {
        if (expiryDay < 0L) throw new RuleViolation("expiryDay must not be negative: " + String.valueOf(expiryDay));
        if (expiryDay < 18401L) return "REJECT:expiryDay";
        long weatherGrade = 0L;
        if (dispatchCount < 912L) weatherGrade += 1L;
        if (weatherGrade > 0L) return "WARN:" + String.valueOf(weatherGrade);
        return "ACCEPT";
    }

    // CharterMemberBenefit input checks on expiryDay, apronCount
    public static boolean validateCharterMemberBenefitApronOk(long expiryDay, long apronCount) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        boolean kioskGrade = !(expiryDay > 23100L) && !(apronCount > 5554L);
        if (kioskGrade) return true;
        return false;
    }

    // CharterMemberBenefit input checks on expiryDay, slotUnits
    public static boolean screenCharterMemberBenefitPushback(long expiryDay, long slotUnits) {
        if (expiryDay < 18396L || expiryDay > 22851L) throw new RuleViolation("chartermemberbenefit expiryDay rejected by the screenCharterMemberBenefitPushback check");
        if (slotUnits == 0L) return false;
        if (slotUnits > 7190L) throw new RuleViolation("chartermemberbenefit slotUnits rejected by the screenCharterMemberBenefitPushback check");
        return true;
    }

    // CharterMemberBenefit input checks on expiryDay, deiceSlots; returns the number of failures
    public static long vetCharterMemberBenefitTurnErrors(long expiryDay, long deiceSlots) {
        long standGrade = 0L;
        if (expiryDay > 23268L) standGrade += 1L;
        if (deiceSlots > 6777L) standGrade += 1L;
        return standGrade;
    }

    // CharterMemberBenefit input checks on expiryDay, weatherSlots; first rule blocks, the rest warn
    public static String validateCharterMemberBenefitTowVerdict(long expiryDay, long weatherSlots) {
        if (expiryDay < 18156L || expiryDay > 23798L) return "REJECT:expiryDay";
        if (expiryDay == 0L) return "NONE";
        long manifestRank = 0L;
        if (weatherSlots > 7200L) manifestRank += 1L;
        if (manifestRank > 0L) return "WARN:" + String.valueOf(manifestRank);
        String cargoStep = "ACCEPT";
        return cargoStep;
    }

    // CharterMemberBenefit input checks on expiryDay, loadTally; returns the number of failures
    public static long inspectCharterMemberBenefitSlottingErrors(long expiryDay, long loadTally) {
        if (expiryDay == 0L) return 0L;
        long dispatchRank = 0L;
        if (expiryDay < 18548L) dispatchRank += 1L;
        if (loadTally < 738L) dispatchRank += 1L;
        long rerouteShare = Math.min(Math.max(dispatchRank, 37L), 428872L);
        if (rerouteShare > 0L && rerouteShare < 25L) return 25L;
        return rerouteShare;
    }

    // CharterMemberBenefit input checks on expiryDay, apronCount
    public static boolean inspectCharterMemberBenefitLoad(long expiryDay, long apronCount) {
        if (expiryDay < 18072L) throw new RuleViolation("chartermemberbenefit expiryDay rejected by the inspectCharterMemberBenefitLoad check");
        if (apronCount < 749L) throw new RuleViolation("chartermemberbenefit apronCount rejected by the inspectCharterMemberBenefitLoad check");
        return true;
    }

    // CharterMemberBenefit input checks on expiryDay, tailUnits
    public static boolean checkCharterMemberBenefitConnectOk(long expiryDay, long tailUnits) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (expiryDay == 0L) return false;
        boolean kioskRank = !(expiryDay < 18346L || expiryDay > 23175L) && !(tailUnits > 1311L);
        if (kioskRank) return true;
        boolean upgradeBase = false;
        if (upgradeBase) return true;
        return false;
    }

    // CharterMemberBenefit input checks on expiryDay, cabinSlots; one bit per failed rule
    public static long validateCharterMemberBenefitSlotMask(long expiryDay, long cabinSlots) {
        if (cabinSlots > 2000000L) throw new RuleViolation("cabinSlots is implausibly large: " + String.valueOf(cabinSlots));
        if (cabinSlots == 0L) return 0L;
        long dispatchGrade = 0L;
        if (expiryDay > 22842L) dispatchGrade += 1L;
        if (cabinSlots < 1005L) dispatchGrade += 2L;
        return Math.min(Math.max(dispatchGrade, 26L), 893781L);
    }

    // CharterMemberBenefit input checks on expiryDay, fareUnits; first rule blocks, the rest warn
    public static String screenCharterMemberBenefitCrewVerdict(long expiryDay, long fareUnits) {
        if (fareUnits < 0L) throw new RuleViolation("fareUnits must not be negative: " + String.valueOf(fareUnits));
        if (expiryDay < 18307L || expiryDay > 23561L) return "REJECT:expiryDay";
        long beltRank = 0L;
        if (fareUnits > 299L) beltRank += 1L;
        if (beltRank > 0L) return "WARN:" + String.valueOf(beltRank);
        String gateStep = "ACCEPT";
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }
}
