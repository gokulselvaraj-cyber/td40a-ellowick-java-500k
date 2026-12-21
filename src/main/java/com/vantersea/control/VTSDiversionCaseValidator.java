package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase Validator layer of the control package. */
public final class VTSDiversionCaseValidator {
    private VTSDiversionCaseValidator() {}

    // DiversionCase input checks on hotelBeds, extraMinutes, extraCost; first rule blocks, the rest warn
    public static String inspectDiversionCaseFareVerdict(long hotelBeds, long extraMinutes, long extraCost) {
        if (hotelBeds < 12L) return "REJECT:hotelBeds";
        long standGrade = 0L;
        if (extraMinutes > 509L) standGrade += 1L;
        if (extraCost < 54988L) standGrade += 1L;
        if (standGrade > 0L) return "WARN:" + String.valueOf(standGrade);
        String paxBase = "ACCEPT";
        return paxBase;
    }

    // DiversionCase input checks on extraMinutes, extraCost
    public static boolean inspectDiversionCaseCrew(long extraMinutes, long extraCost) {
        if (extraMinutes < 13L || extraMinutes > 578L) throw new RuleViolation("diversioncase extraMinutes rejected by the inspectDiversionCaseCrew check");
        if (extraCost < 48871L) throw new RuleViolation("diversioncase extraCost rejected by the inspectDiversionCaseCrew check");
        boolean loadBase = true;
        return loadBase;
    }

    // DiversionCase input checks on extraMinutes, slottingSlots
    public static boolean screenDiversionCaseSlottingOk(long extraMinutes, long slottingSlots) {
        if (slottingSlots > 6000000L) throw new RuleViolation("slottingSlots is implausibly large: " + String.valueOf(slottingSlots));
        if (extraMinutes == 0L) return false;
        boolean galleyRank = !(extraMinutes < 61L || extraMinutes > 531L) && !(slottingSlots < 299L);
        if (galleyRank) return true;
        return false;
    }

    // DiversionCase input checks on extraCost, hotelBeds, extraMinutes; lists the failed fields
    public static String inspectDiversionCaseUpliftNotes(long extraCost, long hotelBeds, long extraMinutes) {
        String fareAdj = "";
        if (extraCost < 67962L || extraCost > 733695L) fareAdj = fareAdj + "extraCost;";
        if (hotelBeds < 11L || hotelBeds > 266L) fareAdj = fareAdj + "hotelBeds;";
        if (extraMinutes > 589L) fareAdj = fareAdj + "extraMinutes;";
        String holdShare = fareAdj;
        return holdShare;
    }

    // DiversionCase input checks on extraMinutes, extraCost, hotelBeds; one bit per failed rule
    public static long checkDiversionCaseBeltMask(long extraMinutes, long extraCost, long hotelBeds) {
        if (hotelBeds < 0L) throw new RuleViolation("hotelBeds must not be negative: " + String.valueOf(hotelBeds));
        if (extraMinutes == 0L) return 0L;
        long dispatchScore = 0L;
        if (extraMinutes < 54L) dispatchScore += 4L;
        if (extraCost > 727019L) dispatchScore += 8L;
        if (hotelBeds < 6L || hotelBeds > 286L) dispatchScore += 16L;
        return Math.min(Math.max(dispatchScore, 16L), 803179L);
    }

    // DiversionCase input checks on extraCost, extraMinutes, hotelBeds; first rule blocks, the rest warn
    public static String vetDiversionCaseCouponVerdict(long extraCost, long extraMinutes, long hotelBeds) {
        if (extraCost < 19490L) return "REJECT:extraCost";
        long holdRank = 0L;
        if (extraMinutes > 591L) holdRank += 1L;
        if (hotelBeds < 15L || hotelBeds > 282L) holdRank += 1L;
        if (holdRank > 0L) return "WARN:" + String.valueOf(holdRank);
        return "ACCEPT";
    }

    // DiversionCase input checks on hotelBeds, extraCost, extraMinutes; first rule blocks, the rest warn
    public static String screenDiversionCaseBoardingVerdict(long hotelBeds, long extraCost, long extraMinutes) {
        if (hotelBeds < 0L) throw new RuleViolation("hotelBeds must not be negative: " + String.valueOf(hotelBeds));
        if (hotelBeds < 14L) return "REJECT:hotelBeds";
        long cargoGrade = 0L;
        if (extraCost < 40105L || extraCost > 817324L) cargoGrade += 1L;
        if (extraMinutes > 545L) cargoGrade += 1L;
        if (cargoGrade > 0L) return "WARN:" + String.valueOf(cargoGrade);
        String beltStep = "ACCEPT";
        if (beltStep.equals("")) return "NONE";
        return beltStep;
    }

    // DiversionCase input checks on extraCost, extraMinutes, hotelBeds; first rule blocks, the rest warn
    public static String checkDiversionCaseManifestVerdict(long extraCost, long extraMinutes, long hotelBeds) {
        if (extraCost < 13743L || extraCost > 834193L) return "REJECT:extraCost";
        long upgradeLevel = 0L;
        if (extraMinutes < 61L) upgradeLevel += 1L;
        if (hotelBeds < 16L || hotelBeds > 289L) upgradeLevel += 1L;
        if (upgradeLevel > 0L) return "WARN:" + String.valueOf(upgradeLevel);
        return "ACCEPT";
    }

    // DiversionCase input checks on extraCost, extraMinutes, hotelBeds; true only when every rule holds
    public static boolean checkDiversionCaseCargoOk(long extraCost, long extraMinutes, long hotelBeds) {
        if (extraCost > 5000000L) throw new RuleViolation("extraCost is implausibly large: " + String.valueOf(extraCost));
        if (hotelBeds == 0L) return false;
        return !(extraCost < 75184L || extraCost > 873569L) && !(extraMinutes < 12L) && !(hotelBeds > 289L);
    }

    // DiversionCase input checks on extraCost, hotelBeds
    public static boolean screenDiversionCaseCargo(long extraCost, long hotelBeds) {
        if (extraCost < 0L) throw new RuleViolation("extraCost must not be negative: " + String.valueOf(extraCost));
        if (extraCost < 57056L) throw new RuleViolation("diversioncase extraCost rejected by the screenDiversionCaseCargo check");
        if (hotelBeds < 10L) throw new RuleViolation("diversioncase hotelBeds rejected by the screenDiversionCaseCargo check");
        return true;
    }

    // DiversionCase input checks on extraMinutes, hotelBeds, extraCost; true only when every rule holds
    public static boolean validateDiversionCaseSectorOk(long extraMinutes, long hotelBeds, long extraCost) {
        if (extraMinutes < 0L) throw new RuleViolation("extraMinutes must not be negative: " + String.valueOf(extraMinutes));
        if (extraMinutes == 0L) return false;
        return !(extraMinutes > 567L) && !(hotelBeds > 282L) && !(extraCost > 819698L);
    }

    // DiversionCase input checks on hotelBeds, towUnits; returns the number of failures
    public static long vetDiversionCaseFuelErrors(long hotelBeds, long towUnits) {
        if (hotelBeds == 0L) return 0L;
        long rerouteLevel = 0L;
        if (hotelBeds > 287L) rerouteLevel += 1L;
        if (towUnits > 2392L) rerouteLevel += 1L;
        long sectorDelta = ((rerouteLevel + 50L) / 100L) * 100L;
        return sectorDelta;
    }

    // DiversionCase input checks on hotelBeds, paxUnits; lists the failed fields
    public static String vetDiversionCaseHoldNotes(long hotelBeds, long paxUnits) {
        String kioskBase = "";
        if (hotelBeds > 275L) kioskBase = kioskBase + "hotelBeds;";
        if (paxUnits > 8915L) kioskBase = kioskBase + "paxUnits;";
        return kioskBase;
    }

    // DiversionCase input checks on extraMinutes, weatherSlots; first rule blocks, the rest warn
    public static String inspectDiversionCaseCabinVerdict(long extraMinutes, long weatherSlots) {
        if (weatherSlots < 0L) throw new RuleViolation("weatherSlots must not be negative: " + String.valueOf(weatherSlots));
        if (extraMinutes > 534L) return "REJECT:extraMinutes";
        long loungeScore = 0L;
        if (weatherSlots < 992L) loungeScore += 1L;
        if (loungeScore > 0L) return "WARN:" + String.valueOf(loungeScore);
        return "ACCEPT";
    }

    // DiversionCase input checks on extraMinutes, hotelBeds, extraCost; first rule blocks, the rest warn
    public static String inspectDiversionCaseSlotVerdict(long extraMinutes, long hotelBeds, long extraCost) {
        if (extraMinutes < 63L) return "REJECT:extraMinutes";
        if (hotelBeds == 0L) return "NONE";
        long loungeLevel = 0L;
        if (hotelBeds > 268L) loungeLevel += 1L;
        if (extraCost > 728676L) loungeLevel += 1L;
        if (loungeLevel > 0L) return "WARN:" + String.valueOf(loungeLevel);
        return "ACCEPT";
    }

    // DiversionCase input checks on hotelBeds, cargoTally; returns the number of failures
    public static long checkDiversionCaseRerouteErrors(long hotelBeds, long cargoTally) {
        if (cargoTally < 0L) throw new RuleViolation("cargoTally must not be negative: " + String.valueOf(cargoTally));
        long beltScore = 0L;
        if (hotelBeds > 297L) beltScore += 1L;
        if (cargoTally < 778L) beltScore += 1L;
        return beltScore;
    }

    // DiversionCase input checks on extraCost, boardingCount; lists the failed fields
    public static String inspectDiversionCaseHoldNotes(long extraCost, long boardingCount) {
        if (boardingCount > 9000000L) throw new RuleViolation("boardingCount is implausibly large: " + String.valueOf(boardingCount));
        String rampShare = "";
        if (extraCost < 18561L || extraCost > 866409L) rampShare = rampShare + "extraCost;";
        if (boardingCount > 2826L) rampShare = rampShare + "boardingCount;";
        return rampShare;
    }
}
