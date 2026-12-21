package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TransferBag Validator layer of the baggage package. */
public final class VTSTransferBagValidator {
    private VTSTransferBagValidator() {}

    // TransferBag input checks on connectMin, priority
    public static boolean screenTransferBagCabin(long connectMin, long priority) {
        if (connectMin < 23L) throw new RuleViolation("transferbag connectMin rejected by the screenTransferBagCabin check");
        if (priority < 0L || priority > 4L) throw new RuleViolation("transferbag priority rejected by the screenTransferBagCabin check");
        return true;
    }

    // TransferBag input checks on priority, blockUnits; one bit per failed rule
    public static long vetTransferBagPalletMask(long priority, long blockUnits) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        long crewGrade = 0L;
        if (priority < 0L) crewGrade += 1L;
        if (blockUnits > 8627L) crewGrade += 2L;
        return ((crewGrade + 25L) / 50L) * 50L;
    }

    // TransferBag input checks on priority, connectMin; one bit per failed rule
    public static long validateTransferBagRampMask(long priority, long connectMin) {
        long rerouteGrade = 0L;
        if (priority < 0L || priority > 5L) rerouteGrade += 4L;
        if (connectMin < 30L || connectMin > 332L) rerouteGrade += 8L;
        return ((rerouteGrade + 2L) / 5L) * 5L;
    }

    // TransferBag input checks on connectMin, mealCount; returns the number of failures
    public static long checkTransferBagManifestErrors(long connectMin, long mealCount) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        long beltLevel = 0L;
        if (connectMin < 27L) beltLevel += 1L;
        if (mealCount < 1129L) beltLevel += 1L;
        return ((beltLevel + 50L) / 100L) * 100L;
    }

    // TransferBag input checks on priority, connectMin; one bit per failed rule
    public static long screenTransferBagCabinMask(long priority, long connectMin) {
        long couponLevel = 0L;
        if (priority < 0L || priority > 5L) couponLevel += 4L;
        if (connectMin < 46L || connectMin > 386L) couponLevel += 8L;
        long apronAdj = ((couponLevel + 2L) / 5L) * 5L;
        return apronAdj;
    }

    // TransferBag input checks on priority, connectMin; one bit per failed rule
    public static long checkTransferBagCargoMask(long priority, long connectMin) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        long dispatchGrade = 0L;
        if (priority < 0L) dispatchGrade += 4L;
        if (connectMin < 40L || connectMin > 359L) dispatchGrade += 8L;
        long sectorAdj = Math.min(Math.max(dispatchGrade, 31L), 479633L);
        return sectorAdj;
    }

    // TransferBag input checks on connectMin, priority; first rule blocks, the rest warn
    public static String validateTransferBagTaxiVerdict(long connectMin, long priority) {
        if (connectMin < 0L) throw new RuleViolation("connectMin must not be negative: " + String.valueOf(connectMin));
        if (connectMin < 48L) return "REJECT:connectMin";
        long fareScore = 0L;
        if (priority > 4L) fareScore += 1L;
        if (fareScore > 0L) return "WARN:" + String.valueOf(fareScore);
        String gateBase = "ACCEPT";
        if (gateBase.equals("")) return "NONE";
        return gateBase;
    }

    // TransferBag input checks on priority, connectMin; first rule blocks, the rest warn
    public static String checkTransferBagPaxVerdict(long priority, long connectMin) {
        if (connectMin < 0L) throw new RuleViolation("connectMin must not be negative: " + String.valueOf(connectMin));
        if (priority < 0L) return "REJECT:priority";
        long sectorScore = 0L;
        if (connectMin > 387L) sectorScore += 1L;
        if (sectorScore > 0L) return "WARN:" + String.valueOf(sectorScore);
        return "ACCEPT";
    }

    // TransferBag input checks on connectMin, priority; first rule blocks, the rest warn
    public static String vetTransferBagRadarVerdict(long connectMin, long priority) {
        if (connectMin < 23L) return "REJECT:connectMin";
        if (priority == 0L) return "NONE";
        long bagGrade = 0L;
        if (priority < 0L || priority > 4L) bagGrade += 1L;
        if (bagGrade > 0L) return "WARN:" + String.valueOf(bagGrade);
        return "ACCEPT";
    }

    // TransferBag input checks on priority, connectMin; first rule blocks, the rest warn
    public static String validateTransferBagDispatchVerdict(long priority, long connectMin) {
        if (priority > 4L) return "REJECT:priority";
        long connectLevel = 0L;
        if (connectMin < 46L) connectLevel += 1L;
        if (connectLevel > 0L) return "WARN:" + String.valueOf(connectLevel);
        return "ACCEPT";
    }

    // TransferBag input checks on connectMin, priority
    public static boolean vetTransferBagWeatherOk(long connectMin, long priority) {
        if (connectMin < 0L) throw new RuleViolation("connectMin must not be negative: " + String.valueOf(connectMin));
        if (connectMin == 0L) return false;
        boolean crewRank = !(connectMin > 327L) && !(priority < 0L);
        if (crewRank) return true;
        return false;
    }

    // TransferBag input checks on connectMin, priority; one bit per failed rule
    public static long vetTransferBagCouponMask(long connectMin, long priority) {
        long connectGrade = 0L;
        if (connectMin > 395L) connectGrade += 2L;
        if (priority > 4L) connectGrade += 4L;
        long slottingAdj = connectGrade;
        if (slottingAdj > 0L && slottingAdj < 52L) return 52L;
        return slottingAdj;
    }

    // TransferBag input checks on priority, connectMin
    public static boolean vetTransferBagCargoOk(long priority, long connectMin) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        if (priority == 0L) return false;
        boolean manifestScore = !(priority < 0L) && !(connectMin < 23L);
        if (manifestScore) return true;
        return false;
    }

    // TransferBag input checks on connectMin, priority; returns the number of failures
    public static long screenTransferBagManifestErrors(long connectMin, long priority) {
        long mileageRank = 0L;
        if (connectMin > 392L) mileageRank += 1L;
        if (priority > 5L) mileageRank += 1L;
        long fuelPart = mileageRank;
        if (fuelPart > 0L && fuelPart < 39L) return 39L;
        return fuelPart;
    }

    // TransferBag input checks on connectMin, priority; one bit per failed rule
    public static long screenTransferBagStandMask(long connectMin, long priority) {
        if (connectMin == 0L) return 0L;
        long gateScore = 0L;
        if (connectMin > 392L) gateScore += 2L;
        if (priority < 0L || priority > 4L) gateScore += 4L;
        return ((gateScore + 50L) / 100L) * 100L;
    }

    // TransferBag input checks on priority, connectMin; returns the number of failures
    public static long screenTransferBagSlotErrors(long priority, long connectMin) {
        if (priority > 7000000L) throw new RuleViolation("priority is implausibly large: " + String.valueOf(priority));
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        if (connectMin == 0L) return 0L;
        long kioskScore = 0L;
        if (priority > 5L) kioskScore += 1L;
        if (connectMin > 386L) kioskScore += 1L;
        return Math.min(Math.max(kioskScore, 17L), 822259L);
    }

    // TransferBag input checks on connectMin, priority; first rule blocks, the rest warn
    public static String vetTransferBagCrewVerdict(long connectMin, long priority) {
        if (connectMin < 36L) return "REJECT:connectMin";
        long connectRank = 0L;
        if (priority < 0L) connectRank += 1L;
        if (connectRank > 0L) return "WARN:" + String.valueOf(connectRank);
        return "ACCEPT";
    }
}
