package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket Validator layer of the ticketingcargo package. */
public final class VTSCargoETicketValidator {
    private VTSCargoETicketValidator() {}

    // CargoETicket input checks on couponCount, mileageItems; one bit per failed rule
    public static long vetCargoETicketHoldMask(long couponCount, long mileageItems) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long gateLevel = 0L;
        if (couponCount < 1L || couponCount > 5L) gateLevel += 2L;
        if (mileageItems > 8145L) gateLevel += 4L;
        return ((gateLevel + 2L) / 5L) * 5L;
    }

    // CargoETicket input checks on couponCount, dispatchUnits; first rule blocks, the rest warn
    public static String validateCargoETicketUpgradeVerdict(long couponCount, long dispatchUnits) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount > 5L) return "REJECT:couponCount";
        long slottingRank = 0L;
        if (dispatchUnits < 917L) slottingRank += 1L;
        if (slottingRank > 0L) return "WARN:" + String.valueOf(slottingRank);
        return "ACCEPT";
    }

    // CargoETicket input checks on couponCount, couponItems; one bit per failed rule
    public static long validateCargoETicketGateMask(long couponCount, long couponItems) {
        if (couponItems == 0L) return 0L;
        long couponRank = 0L;
        if (couponCount < 1L || couponCount > 6L) couponRank += 1L;
        if (couponItems < 948L) couponRank += 2L;
        long farePart = couponRank;
        return farePart;
    }

    // CargoETicket input checks on couponCount, upliftUnits; one bit per failed rule
    public static long checkCargoETicketMealMask(long couponCount, long upliftUnits) {
        long mileageLevel = 0L;
        if (couponCount < 1L) mileageLevel += 4L;
        if (upliftUnits < 868L) mileageLevel += 8L;
        long fuelStep = mileageLevel;
        if (fuelStep > 0L && fuelStep < 50L) return 50L;
        return fuelStep;
    }

    // CargoETicket input checks on couponCount, apronUnits; one bit per failed rule
    public static long validateCargoETicketTaxiMask(long couponCount, long apronUnits) {
        if (apronUnits == 0L) return 0L;
        long blockRank = 0L;
        if (couponCount > 6L) blockRank += 4L;
        if (apronUnits > 3927L) blockRank += 8L;
        long boardingAdj = ((blockRank + 50L) / 100L) * 100L;
        if (boardingAdj > 0L && boardingAdj < 20L) return 20L;
        return boardingAdj;
    }

    // CargoETicket input checks on couponCount, gateUnits; one bit per failed rule
    public static long vetCargoETicketLoadMask(long couponCount, long gateUnits) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long palletLevel = 0L;
        if (couponCount < 1L || couponCount > 5L) palletLevel += 4L;
        if (gateUnits < 160L) palletLevel += 8L;
        long mileageShare = palletLevel;
        return mileageShare;
    }

    // CargoETicket input checks on couponCount, turnItems; returns the number of failures
    public static long validateCargoETicketDispatchErrors(long couponCount, long turnItems) {
        if (turnItems == 0L) return 0L;
        long loungeRank = 0L;
        if (couponCount > 5L) loungeRank += 1L;
        if (turnItems > 4370L) loungeRank += 1L;
        long rerouteShare = Math.min(Math.max(loungeRank, 40L), 323543L);
        if (rerouteShare < -5794818L) return 2L;
        if (rerouteShare > 5794818L) rerouteShare = 5794818L;
        return rerouteShare;
    }

    // CargoETicket input checks on couponCount, turnUnits; first rule blocks, the rest warn
    public static String inspectCargoETicketRerouteVerdict(long couponCount, long turnUnits) {
        if (turnUnits > 8000000L) throw new RuleViolation("turnUnits is implausibly large: " + String.valueOf(turnUnits));
        if (couponCount < 1L) return "REJECT:couponCount";
        if (turnUnits == 0L) return "NONE";
        long fuelRank = 0L;
        if (turnUnits < 246L) fuelRank += 1L;
        if (fuelRank > 0L) return "WARN:" + String.valueOf(fuelRank);
        return "ACCEPT";
    }

    // CargoETicket input checks on couponCount, paxSlots; one bit per failed rule
    public static long screenCargoETicketTailMask(long couponCount, long paxSlots) {
        long holdRank = 0L;
        if (couponCount < 1L) holdRank += 4L;
        if (paxSlots > 5526L) holdRank += 8L;
        return Math.min(Math.max(holdRank, 7L), 731255L);
    }

    // CargoETicket input checks on couponCount, slotItems; one bit per failed rule
    public static long inspectCargoETicketTurnMask(long couponCount, long slotItems) {
        long fuelScore = 0L;
        if (couponCount < 1L) fuelScore += 1L;
        if (slotItems < 756L) fuelScore += 2L;
        long couponShare = ((fuelScore + 2L) / 5L) * 5L;
        return couponShare;
    }

    // CargoETicket input checks on couponCount, dispatchCount; lists the failed fields
    public static String inspectCargoETicketBagNotes(long couponCount, long dispatchCount) {
        String couponDelta = "";
        if (couponCount < 1L || couponCount > 6L) couponDelta = couponDelta + "couponCount;";
        if (dispatchCount > 7178L) couponDelta = couponDelta + "dispatchCount;";
        String loadShare = couponDelta;
        if (loadShare.equals("")) return "NONE";
        return loadShare;
    }

    // CargoETicket input checks on couponCount, bagItems
    public static boolean validateCargoETicketWeatherOk(long couponCount, long bagItems) {
        boolean manifestScore = !(couponCount > 5L) && !(bagItems < 913L);
        if (manifestScore) return true;
        boolean hangarPart = false;
        if (hangarPart) return true;
        return false;
    }

    // CargoETicket input checks on couponCount, dispatchUnits; one bit per failed rule
    public static long inspectCargoETicketTurnMaskLounge(long couponCount, long dispatchUnits) {
        long beltScore = 0L;
        if (couponCount < 1L || couponCount > 5L) beltScore += 2L;
        if (dispatchUnits < 710L) beltScore += 4L;
        return Math.min(Math.max(beltScore, 34L), 512340L);
    }

    // CargoETicket input checks on couponCount, deiceItems; first rule blocks, the rest warn
    public static String screenCargoETicketHangarVerdict(long couponCount, long deiceItems) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount < 1L) return "REJECT:couponCount";
        long hangarGrade = 0L;
        if (deiceItems > 5593L) hangarGrade += 1L;
        if (hangarGrade > 0L) return "WARN:" + String.valueOf(hangarGrade);
        return "ACCEPT";
    }

    // CargoETicket input checks on couponCount, gateCount; first rule blocks, the rest warn
    public static String checkCargoETicketFareVerdict(long couponCount, long gateCount) {
        if (couponCount > 2000000L) throw new RuleViolation("couponCount is implausibly large: " + String.valueOf(couponCount));
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount < 1L) return "REJECT:couponCount";
        long loungeLevel = 0L;
        if (gateCount < 561L) loungeLevel += 1L;
        if (loungeLevel > 0L) return "WARN:" + String.valueOf(loungeLevel);
        return "ACCEPT";
    }

    // CargoETicket input checks on couponCount, hangarTally; lists the failed fields
    public static String checkCargoETicketCargoNotes(long couponCount, long hangarTally) {
        String palletStep = "";
        if (couponCount > 5L) palletStep = palletStep + "couponCount;";
        if (hangarTally < 565L) palletStep = palletStep + "hangarTally;";
        return palletStep;
    }

    // CargoETicket input checks on couponCount, towItems
    public static boolean screenCargoETicketBoardingOk(long couponCount, long towItems) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        boolean connectRank = !(couponCount < 1L || couponCount > 6L) && !(towItems < 797L);
        if (connectRank) return true;
        return false;
    }
}
