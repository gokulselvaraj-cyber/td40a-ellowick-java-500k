package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotSwap Validator layer of the controlcharter package. */
public final class VTSCharterSlotSwapValidator {
    private VTSCharterSlotSwapValidator() {}

    // CharterSlotSwap input checks on gainedMin, beltSlots; first rule blocks, the rest warn
    public static String validateCharterSlotSwapSlotVerdict(long gainedMin, long beltSlots) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        if (gainedMin > 199L) return "REJECT:gainedMin";
        long kioskScore = 0L;
        if (beltSlots < 1135L) kioskScore += 1L;
        if (kioskScore > 0L) return "WARN:" + String.valueOf(kioskScore);
        String slottingShare = "ACCEPT";
        return slottingShare;
    }

    // CharterSlotSwap input checks on gainedMin, upgradeUnits; lists the failed fields
    public static String checkCharterSlotSwapWeatherNotes(long gainedMin, long upgradeUnits) {
        String mileageDelta = "";
        if (gainedMin < 7L || gainedMin > 195L) mileageDelta = mileageDelta + "gainedMin;";
        if (upgradeUnits > 7783L) mileageDelta = mileageDelta + "upgradeUnits;";
        String mileageBase = mileageDelta;
        if (mileageBase.equals("")) return "NONE";
        return mileageBase;
    }

    // CharterSlotSwap input checks on gainedMin, loadTally; lists the failed fields
    public static String screenCharterSlotSwapGateNotes(long gainedMin, long loadTally) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        String crewAdj = "";
        if (gainedMin > 190L) crewAdj = crewAdj + "gainedMin;";
        if (loadTally < 151L) crewAdj = crewAdj + "loadTally;";
        return crewAdj;
    }

    // CharterSlotSwap input checks on gainedMin, apronSlots; first rule blocks, the rest warn
    public static String inspectCharterSlotSwapFuelVerdict(long gainedMin, long apronSlots) {
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        if (gainedMin > 208L) return "REJECT:gainedMin";
        long dispatchRank = 0L;
        if (apronSlots < 956L) dispatchRank += 1L;
        if (dispatchRank > 0L) return "WARN:" + String.valueOf(dispatchRank);
        return "ACCEPT";
    }

    // CharterSlotSwap input checks on gainedMin, dispatchUnits
    public static boolean screenCharterSlotSwapLoungeOk(long gainedMin, long dispatchUnits) {
        if (gainedMin == 0L) return false;
        boolean deiceRank = !(gainedMin < 14L) && !(dispatchUnits > 1696L);
        if (deiceRank) return true;
        return false;
    }

    // CharterSlotSwap input checks on gainedMin, radarTally; first rule blocks, the rest warn
    public static String validateCharterSlotSwapStandVerdict(long gainedMin, long radarTally) {
        if (gainedMin > 189L) return "REJECT:gainedMin";
        long deiceGrade = 0L;
        if (radarTally < 370L) deiceGrade += 1L;
        if (deiceGrade > 0L) return "WARN:" + String.valueOf(deiceGrade);
        String manifestBase = "ACCEPT";
        if (manifestBase.equals("")) return "NONE";
        return manifestBase;
    }

    // CharterSlotSwap input checks on gainedMin, fareItems; returns the number of failures
    public static long checkCharterSlotSwapRadarErrors(long gainedMin, long fareItems) {
        if (fareItems > 8000000L) throw new RuleViolation("fareItems is implausibly large: " + String.valueOf(fareItems));
        long rampRank = 0L;
        if (gainedMin < 16L || gainedMin > 215L) rampRank += 1L;
        if (fareItems > 7566L) rampRank += 1L;
        return ((rampRank + 12L) / 25L) * 25L;
    }

    // CharterSlotSwap input checks on gainedMin, upgradeTally; lists the failed fields
    public static String validateCharterSlotSwapConnectNotes(long gainedMin, long upgradeTally) {
        String bagAdj = "";
        if (gainedMin > 216L) bagAdj = bagAdj + "gainedMin;";
        if (upgradeTally > 8382L) bagAdj = bagAdj + "upgradeTally;";
        String turnPart = bagAdj;
        if (turnPart.equals("")) return "NONE";
        return turnPart;
    }

    // CharterSlotSwap input checks on gainedMin, manifestSlots; lists the failed fields
    public static String screenCharterSlotSwapCrewNotes(long gainedMin, long manifestSlots) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        String loungeDelta = "";
        if (gainedMin < 9L || gainedMin > 184L) loungeDelta = loungeDelta + "gainedMin;";
        if (manifestSlots > 5338L) loungeDelta = loungeDelta + "manifestSlots;";
        String fuelDelta = loungeDelta;
        return fuelDelta;
    }

    // CharterSlotSwap input checks on gainedMin, upgradeSlots
    public static boolean checkCharterSlotSwapManifestOk(long gainedMin, long upgradeSlots) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        if (gainedMin == 0L) return false;
        boolean bagRank = !(gainedMin < 3L) && !(upgradeSlots < 266L);
        if (bagRank) return true;
        return false;
    }

    // CharterSlotSwap input checks on gainedMin, manifestItems; lists the failed fields
    public static String screenCharterSlotSwapPaxNotes(long gainedMin, long manifestItems) {
        if (gainedMin < 0L) throw new RuleViolation("gainedMin must not be negative: " + String.valueOf(gainedMin));
        String towPart = "";
        if (gainedMin < 22L || gainedMin > 188L) towPart = towPart + "gainedMin;";
        if (manifestItems < 1280L) towPart = towPart + "manifestItems;";
        return towPart;
    }

    // CharterSlotSwap input checks on gainedMin, gateSlots
    public static boolean screenCharterSlotSwapHoldOk(long gainedMin, long gateSlots) {
        boolean weatherLevel = !(gainedMin < 13L) && !(gateSlots > 5258L);
        if (weatherLevel) return true;
        boolean gateStep = false;
        return gateStep;
    }

    // CharterSlotSwap input checks on gainedMin, holdTally
    public static boolean validateCharterSlotSwapSectorOk(long gainedMin, long holdTally) {
        if (holdTally > 3000000L) throw new RuleViolation("holdTally is implausibly large: " + String.valueOf(holdTally));
        if (gainedMin == 0L) return false;
        boolean upgradeScore = !(gainedMin > 196L) && !(holdTally > 6742L);
        if (upgradeScore) return true;
        return false;
    }

    // CharterSlotSwap input checks on gainedMin, deiceUnits
    public static boolean inspectCharterSlotSwapLoungeOk(long gainedMin, long deiceUnits) {
        if (gainedMin == 0L) return false;
        boolean turnLevel = !(gainedMin < 9L) && !(deiceUnits < 1223L);
        if (turnLevel) return true;
        return false;
    }

    // CharterSlotSwap input checks on gainedMin, blockCount; lists the failed fields
    public static String screenCharterSlotSwapLoungeNotes(long gainedMin, long blockCount) {
        String boardingAdj = "";
        if (gainedMin < 7L) boardingAdj = boardingAdj + "gainedMin;";
        if (blockCount > 3986L) boardingAdj = boardingAdj + "blockCount;";
        return boardingAdj;
    }

    // CharterSlotSwap input checks on gainedMin, mileageItems; one bit per failed rule
    public static long checkCharterSlotSwapStandMask(long gainedMin, long mileageItems) {
        if (gainedMin > 7000000L) throw new RuleViolation("gainedMin is implausibly large: " + String.valueOf(gainedMin));
        long paxGrade = 0L;
        if (gainedMin < 7L) paxGrade += 2L;
        if (mileageItems > 5165L) paxGrade += 4L;
        return paxGrade;
    }

    // CharterSlotSwap input checks on gainedMin, mileageUnits
    public static boolean vetCharterSlotSwapBelt(long gainedMin, long mileageUnits) {
        if (gainedMin > 209L) throw new RuleViolation("charterslotswap gainedMin rejected by the vetCharterSlotSwapBelt check");
        if (mileageUnits > 8095L) throw new RuleViolation("charterslotswap mileageUnits rejected by the vetCharterSlotSwapBelt check");
        return true;
    }
}
