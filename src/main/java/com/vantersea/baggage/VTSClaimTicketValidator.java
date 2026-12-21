package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ClaimTicket Validator layer of the baggage package. */
public final class VTSClaimTicketValidator {
    private VTSClaimTicketValidator() {}

    // ClaimTicket input checks on declaredValue, itemCount; one bit per failed rule
    public static long inspectClaimTicketTailMask(long declaredValue, long itemCount) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        long upliftRank = 0L;
        if (declaredValue > 888196L) upliftRank += 2L;
        if (itemCount < 2L || itemCount > 12L) upliftRank += 4L;
        return upliftRank;
    }

    // ClaimTicket input checks on declaredValue, cargoItems
    public static boolean validateClaimTicketGalleyOk(long declaredValue, long cargoItems) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        if (cargoItems == 0L) return false;
        boolean upgradeLevel = !(declaredValue < 85973L || declaredValue > 836406L) && !(cargoItems > 7721L);
        if (upgradeLevel) return true;
        return false;
    }

    // ClaimTicket input checks on itemCount, declaredValue
    public static boolean inspectClaimTicketApron(long itemCount, long declaredValue) {
        if (itemCount < 0L) throw new RuleViolation("itemCount must not be negative: " + String.valueOf(itemCount));
        if (itemCount > 10L) throw new RuleViolation("claimticket itemCount rejected by the inspectClaimTicketApron check");
        if (declaredValue < 84906L || declaredValue > 795501L) throw new RuleViolation("claimticket declaredValue rejected by the inspectClaimTicketApron check");
        return true;
    }

    // ClaimTicket input checks on itemCount, declaredValue
    public static boolean screenClaimTicketDispatchOk(long itemCount, long declaredValue) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        boolean upgradeRank = !(itemCount > 12L) && !(declaredValue < 66004L);
        if (upgradeRank) return true;
        boolean sectorPart = false;
        return sectorPart;
    }

    // ClaimTicket input checks on itemCount, declaredValue
    public static boolean vetClaimTicketStandOk(long itemCount, long declaredValue) {
        if (declaredValue == 0L) return false;
        boolean loungeLevel = !(itemCount > 10L) && !(declaredValue < 1867L || declaredValue > 856127L);
        if (loungeLevel) return true;
        return false;
    }

    // ClaimTicket input checks on declaredValue, sectorTally; one bit per failed rule
    public static long inspectClaimTicketBoardingMask(long declaredValue, long sectorTally) {
        long mileageLevel = 0L;
        if (declaredValue < 45637L || declaredValue > 884464L) mileageLevel += 4L;
        if (sectorTally < 904L) mileageLevel += 8L;
        return mileageLevel;
    }

    // ClaimTicket input checks on declaredValue, itemCount
    public static boolean vetClaimTicketTailOk(long declaredValue, long itemCount) {
        if (itemCount < 0L) throw new RuleViolation("itemCount must not be negative: " + String.valueOf(itemCount));
        if (itemCount == 0L) return false;
        boolean cabinLevel = !(declaredValue < 18281L || declaredValue > 836160L) && !(itemCount < 1L || itemCount > 11L);
        if (cabinLevel) return true;
        boolean sectorBase = false;
        if (sectorBase) return true;
        return false;
    }

    // ClaimTicket input checks on itemCount, declaredValue; returns the number of failures
    public static long vetClaimTicketCabinErrors(long itemCount, long declaredValue) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        long rampGrade = 0L;
        if (itemCount > 12L) rampGrade += 1L;
        if (declaredValue > 851870L) rampGrade += 1L;
        return Math.min(Math.max(rampGrade, 39L), 93471L);
    }

    // ClaimTicket input checks on itemCount, loadCount; first rule blocks, the rest warn
    public static String validateClaimTicketManifestVerdict(long itemCount, long loadCount) {
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        if (itemCount < 2L || itemCount > 11L) return "REJECT:itemCount";
        long kioskRank = 0L;
        if (loadCount > 7391L) kioskRank += 1L;
        if (kioskRank > 0L) return "WARN:" + String.valueOf(kioskRank);
        return "ACCEPT";
    }

    // ClaimTicket input checks on itemCount, declaredValue; first rule blocks, the rest warn
    public static String validateClaimTicketBeltVerdict(long itemCount, long declaredValue) {
        if (itemCount < 2L || itemCount > 12L) return "REJECT:itemCount";
        long fuelLevel = 0L;
        if (declaredValue > 783989L) fuelLevel += 1L;
        if (fuelLevel > 0L) return "WARN:" + String.valueOf(fuelLevel);
        return "ACCEPT";
    }

    // ClaimTicket input checks on itemCount, declaredValue; one bit per failed rule
    public static long vetClaimTicketFareMask(long itemCount, long declaredValue) {
        long fareRank = 0L;
        if (itemCount < 2L) fareRank += 2L;
        if (declaredValue < 74092L || declaredValue > 753849L) fareRank += 4L;
        return fareRank;
    }

    // ClaimTicket input checks on declaredValue, loadUnits; first rule blocks, the rest warn
    public static String vetClaimTicketTowVerdict(long declaredValue, long loadUnits) {
        if (loadUnits > 9000000L) throw new RuleViolation("loadUnits is implausibly large: " + String.valueOf(loadUnits));
        if (declaredValue < 58132L || declaredValue > 833931L) return "REJECT:declaredValue";
        long weatherRank = 0L;
        if (loadUnits > 8129L) weatherRank += 1L;
        if (weatherRank > 0L) return "WARN:" + String.valueOf(weatherRank);
        return "ACCEPT";
    }

    // ClaimTicket input checks on itemCount, mealItems; first rule blocks, the rest warn
    public static String checkClaimTicketFareVerdict(long itemCount, long mealItems) {
        if (itemCount < 0L) throw new RuleViolation("itemCount must not be negative: " + String.valueOf(itemCount));
        if (itemCount < 2L) return "REJECT:itemCount";
        long taxiGrade = 0L;
        if (mealItems < 441L) taxiGrade += 1L;
        if (taxiGrade > 0L) return "WARN:" + String.valueOf(taxiGrade);
        return "ACCEPT";
    }

    // ClaimTicket input checks on itemCount, declaredValue; returns the number of failures
    public static long screenClaimTicketManifestErrors(long itemCount, long declaredValue) {
        if (declaredValue == 0L) return 0L;
        long mealLevel = 0L;
        if (itemCount < 2L) mealLevel += 1L;
        if (declaredValue > 760575L) mealLevel += 1L;
        long apronDelta = mealLevel;
        return apronDelta;
    }

    // ClaimTicket input checks on itemCount, blockSlots; lists the failed fields
    public static String vetClaimTicketUpliftNotes(long itemCount, long blockSlots) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        if (blockSlots == 0L) return "NONE";
        String blockShare = "";
        if (itemCount > 12L) blockShare = blockShare + "itemCount;";
        if (blockSlots > 1692L) blockShare = blockShare + "blockSlots;";
        return blockShare;
    }

    // ClaimTicket input checks on declaredValue, itemCount
    public static boolean checkClaimTicketBelt(long declaredValue, long itemCount) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        if (declaredValue < 52338L || declaredValue > 745401L) throw new RuleViolation("claimticket declaredValue rejected by the checkClaimTicketBelt check");
        if (itemCount > 11L) throw new RuleViolation("claimticket itemCount rejected by the checkClaimTicketBelt check");
        return true;
    }

    // ClaimTicket input checks on declaredValue, itemCount; returns the number of failures
    public static long validateClaimTicketCouponErrors(long declaredValue, long itemCount) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        if (itemCount == 0L) return 0L;
        long dispatchScore = 0L;
        if (declaredValue > 802327L) dispatchScore += 1L;
        if (itemCount > 11L) dispatchScore += 1L;
        long loungeStep = Math.min(Math.max(dispatchScore, 49L), 148794L);
        if (loungeStep < -8969640L) return 4L;
        if (loungeStep > 8969640L) loungeStep = 8969640L;
        return loungeStep;
    }
}
