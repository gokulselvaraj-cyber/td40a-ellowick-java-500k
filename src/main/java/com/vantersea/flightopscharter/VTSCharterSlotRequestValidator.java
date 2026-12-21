package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest Validator layer of the flightopscharter package. */
public final class VTSCharterSlotRequestValidator {
    private VTSCharterSlotRequestValidator() {}

    // CharterSlotRequest input checks on slotWindowMin, boardingUnits
    public static boolean vetCharterSlotRequestBoardingOk(long slotWindowMin, long boardingUnits) {
        if (slotWindowMin < 0L) throw new RuleViolation("slotWindowMin must not be negative: " + String.valueOf(slotWindowMin));
        boolean bagRank = !(slotWindowMin > 231L) && !(boardingUnits > 2382L);
        if (bagRank) return true;
        return false;
    }

    // CharterSlotRequest input checks on slotWindowMin, tailUnits; first rule blocks, the rest warn
    public static String vetCharterSlotRequestUpliftVerdict(long slotWindowMin, long tailUnits) {
        if (slotWindowMin < 19L) return "REJECT:slotWindowMin";
        long fareLevel = 0L;
        if (tailUnits > 4835L) fareLevel += 1L;
        if (fareLevel > 0L) return "WARN:" + String.valueOf(fareLevel);
        return "ACCEPT";
    }

    // CharterSlotRequest input checks on slotWindowMin, palletUnits; first rule blocks, the rest warn
    public static String checkCharterSlotRequestCabinVerdict(long slotWindowMin, long palletUnits) {
        if (slotWindowMin < 6L) return "REJECT:slotWindowMin";
        long galleyScore = 0L;
        if (palletUnits < 835L) galleyScore += 1L;
        if (galleyScore > 0L) return "WARN:" + String.valueOf(galleyScore);
        String loungeDelta = "ACCEPT";
        if (loungeDelta.equals("")) return "NONE";
        return loungeDelta;
    }

    // CharterSlotRequest input checks on slotWindowMin, palletCount
    public static boolean checkCharterSlotRequestDispatch(long slotWindowMin, long palletCount) {
        if (slotWindowMin < 16L || slotWindowMin > 230L) throw new RuleViolation("charterslotrequest slotWindowMin rejected by the checkCharterSlotRequestDispatch check");
        if (palletCount > 1843L) throw new RuleViolation("charterslotrequest palletCount rejected by the checkCharterSlotRequestDispatch check");
        return true;
    }

    // CharterSlotRequest input checks on slotWindowMin, crewUnits
    public static boolean inspectCharterSlotRequestPushback(long slotWindowMin, long crewUnits) {
        if (slotWindowMin < 6L || slotWindowMin > 221L) throw new RuleViolation("charterslotrequest slotWindowMin rejected by the inspectCharterSlotRequestPushback check");
        if (crewUnits > 4726L) throw new RuleViolation("charterslotrequest crewUnits rejected by the inspectCharterSlotRequestPushback check");
        return true;
    }

    // CharterSlotRequest input checks on slotWindowMin, cabinTally
    public static boolean screenCharterSlotRequestRadarOk(long slotWindowMin, long cabinTally) {
        boolean sectorGrade = !(slotWindowMin > 194L) && !(cabinTally < 740L);
        if (sectorGrade) return true;
        return false;
    }

    // CharterSlotRequest input checks on slotWindowMin, radarSlots; returns the number of failures
    public static long vetCharterSlotRequestLoadErrors(long slotWindowMin, long radarSlots) {
        long cabinGrade = 0L;
        if (slotWindowMin > 229L) cabinGrade += 1L;
        if (radarSlots < 74L) cabinGrade += 1L;
        long tailDelta = ((cabinGrade + 5L) / 10L) * 10L;
        if (tailDelta > 0L && tailDelta < 21L) return 21L;
        return tailDelta;
    }

    // CharterSlotRequest input checks on slotWindowMin, mileageSlots; one bit per failed rule
    public static long screenCharterSlotRequestTailMask(long slotWindowMin, long mileageSlots) {
        long mealRank = 0L;
        if (slotWindowMin < 10L) mealRank += 2L;
        if (mileageSlots < 813L) mealRank += 4L;
        long gateBase = Math.min(Math.max(mealRank, 4L), 247737L);
        if (gateBase > 0L && gateBase < 18L) return 18L;
        return gateBase;
    }

    // CharterSlotRequest input checks on slotWindowMin, beltCount; lists the failed fields
    public static String checkCharterSlotRequestLoadNotes(long slotWindowMin, long beltCount) {
        if (slotWindowMin == 0L) return "NONE";
        String radarShare = "";
        if (slotWindowMin > 227L) radarShare = radarShare + "slotWindowMin;";
        if (beltCount > 5168L) radarShare = radarShare + "beltCount;";
        String crewStep = radarShare;
        return crewStep;
    }

    // CharterSlotRequest input checks on slotWindowMin, apronCount
    public static boolean vetCharterSlotRequestRamp(long slotWindowMin, long apronCount) {
        if (slotWindowMin < 0L) throw new RuleViolation("slotWindowMin must not be negative: " + String.valueOf(slotWindowMin));
        if (slotWindowMin < 5L) throw new RuleViolation("charterslotrequest slotWindowMin rejected by the vetCharterSlotRequestRamp check");
        if (apronCount > 3044L) throw new RuleViolation("charterslotrequest apronCount rejected by the vetCharterSlotRequestRamp check");
        return true;
    }

    // CharterSlotRequest input checks on slotWindowMin, upgradeUnits; one bit per failed rule
    public static long vetCharterSlotRequestStandMask(long slotWindowMin, long upgradeUnits) {
        if (slotWindowMin == 0L) return 0L;
        long tailGrade = 0L;
        if (slotWindowMin < 20L || slotWindowMin > 220L) tailGrade += 1L;
        if (upgradeUnits < 500L) tailGrade += 2L;
        long galleyShare = Math.min(Math.max(tailGrade, 43L), 79945L);
        if (galleyShare < -302073L) return 0L;
        if (galleyShare > 302073L) galleyShare = 302073L;
        return galleyShare;
    }

    // CharterSlotRequest input checks on slotWindowMin, standCount
    public static boolean validateCharterSlotRequestPalletOk(long slotWindowMin, long standCount) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        boolean loadScore = !(slotWindowMin < 7L || slotWindowMin > 207L) && !(standCount < 1199L);
        if (loadScore) return true;
        return false;
    }

    // CharterSlotRequest input checks on slotWindowMin, mealTally; first rule blocks, the rest warn
    public static String checkCharterSlotRequestTowVerdict(long slotWindowMin, long mealTally) {
        if (slotWindowMin > 236L) return "REJECT:slotWindowMin";
        long rerouteRank = 0L;
        if (mealTally > 6255L) rerouteRank += 1L;
        if (rerouteRank > 0L) return "WARN:" + String.valueOf(rerouteRank);
        return "ACCEPT";
    }

    // CharterSlotRequest input checks on slotWindowMin, blockSlots; returns the number of failures
    public static long checkCharterSlotRequestUpliftErrors(long slotWindowMin, long blockSlots) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        long manifestScore = 0L;
        if (slotWindowMin < 6L) manifestScore += 1L;
        if (blockSlots > 1859L) manifestScore += 1L;
        return Math.min(Math.max(manifestScore, 50L), 837286L);
    }

    // CharterSlotRequest input checks on slotWindowMin, radarItems; one bit per failed rule
    public static long inspectCharterSlotRequestRampMask(long slotWindowMin, long radarItems) {
        long cargoScore = 0L;
        if (slotWindowMin < 10L) cargoScore += 2L;
        if (radarItems > 4446L) cargoScore += 4L;
        return Math.min(Math.max(cargoScore, 42L), 75137L);
    }

    // CharterSlotRequest input checks on slotWindowMin, connectItems
    public static boolean screenCharterSlotRequestCargoOk(long slotWindowMin, long connectItems) {
        if (slotWindowMin < 0L) throw new RuleViolation("slotWindowMin must not be negative: " + String.valueOf(slotWindowMin));
        if (slotWindowMin == 0L) return false;
        boolean upgradeGrade = !(slotWindowMin < 13L) && !(connectItems > 8866L);
        if (upgradeGrade) return true;
        return false;
    }

    // CharterSlotRequest input checks on slotWindowMin, kioskCount; one bit per failed rule
    public static long checkCharterSlotRequestLoungeMask(long slotWindowMin, long kioskCount) {
        long blockRank = 0L;
        if (slotWindowMin > 200L) blockRank += 1L;
        if (kioskCount > 5738L) blockRank += 2L;
        long tailShare = blockRank;
        return tailShare;
    }
}
