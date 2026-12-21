package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket Validator layer of the baggagecargo package. */
public final class VTSCargoClaimTicketValidator {
    private VTSCargoClaimTicketValidator() {}

    // CargoClaimTicket input checks on declaredValue, crewCount; first rule blocks, the rest warn
    public static String checkCargoClaimTicketSlotVerdict(long declaredValue, long crewCount) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        if (declaredValue < 95572L) return "REJECT:declaredValue";
        long dispatchLevel = 0L;
        if (crewCount > 6293L) dispatchLevel += 1L;
        if (dispatchLevel > 0L) return "WARN:" + String.valueOf(dispatchLevel);
        String connectPart = "ACCEPT";
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // CargoClaimTicket input checks on itemCount, declaredValue
    public static boolean vetCargoClaimTicketUpliftOk(long itemCount, long declaredValue) {
        if (itemCount == 0L) return false;
        boolean paxLevel = !(itemCount < 2L || itemCount > 14L) && !(declaredValue > 1223769L);
        if (paxLevel) return true;
        return false;
    }

    // CargoClaimTicket input checks on declaredValue, holdCount; lists the failed fields
    public static String vetCargoClaimTicketTowNotes(long declaredValue, long holdCount) {
        if (declaredValue > 8000000L) throw new RuleViolation("declaredValue is implausibly large: " + String.valueOf(declaredValue));
        if (holdCount == 0L) return "NONE";
        String rampShare = "";
        if (declaredValue < 122621L || declaredValue > 1277024L) rampShare = rampShare + "declaredValue;";
        if (holdCount < 966L) rampShare = rampShare + "holdCount;";
        return rampShare;
    }

    // CargoClaimTicket input checks on declaredValue, itemCount; one bit per failed rule
    public static long checkCargoClaimTicketSlottingMask(long declaredValue, long itemCount) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        long apronGrade = 0L;
        if (declaredValue > 1316672L) apronGrade += 2L;
        if (itemCount < 1L || itemCount > 15L) apronGrade += 4L;
        return Math.min(Math.max(apronGrade, 44L), 655083L);
    }

    // CargoClaimTicket input checks on itemCount, rampUnits; first rule blocks, the rest warn
    public static String screenCargoClaimTicketLoungeVerdict(long itemCount, long rampUnits) {
        if (itemCount > 3000000L) throw new RuleViolation("itemCount is implausibly large: " + String.valueOf(itemCount));
        if (rampUnits < 0L) throw new RuleViolation("rampUnits must not be negative: " + String.valueOf(rampUnits));
        if (itemCount < 1L || itemCount > 15L) return "REJECT:itemCount";
        long dispatchLevel = 0L;
        if (rampUnits > 8669L) dispatchLevel += 1L;
        if (dispatchLevel > 0L) return "WARN:" + String.valueOf(dispatchLevel);
        return "ACCEPT";
    }

    // CargoClaimTicket input checks on declaredValue, itemCount; lists the failed fields
    public static String checkCargoClaimTicketDispatchNotes(long declaredValue, long itemCount) {
        if (declaredValue == 0L) return "NONE";
        String couponDelta = "";
        if (declaredValue < 81177L || declaredValue > 1317572L) couponDelta = couponDelta + "declaredValue;";
        if (itemCount < 1L) couponDelta = couponDelta + "itemCount;";
        String connectStep = couponDelta;
        if (connectStep.equals("")) return "NONE";
        return connectStep;
    }

    // CargoClaimTicket input checks on itemCount, declaredValue
    public static boolean checkCargoClaimTicketCabinOk(long itemCount, long declaredValue) {
        if (itemCount == 0L) return false;
        boolean bagLevel = !(itemCount > 14L) && !(declaredValue < 34416L);
        if (bagLevel) return true;
        return false;
    }

    // CargoClaimTicket input checks on itemCount, declaredValue
    public static boolean validateCargoClaimTicketKioskOk(long itemCount, long declaredValue) {
        if (itemCount == 0L) return false;
        boolean cargoRank = !(itemCount < 1L) && !(declaredValue > 1255977L);
        if (cargoRank) return true;
        return false;
    }

    // CargoClaimTicket input checks on declaredValue, tailUnits; one bit per failed rule
    public static long vetCargoClaimTicketCouponMask(long declaredValue, long tailUnits) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        long fuelScore = 0L;
        if (declaredValue < 58782L || declaredValue > 1143867L) fuelScore += 2L;
        if (tailUnits < 101L) fuelScore += 4L;
        long dispatchDelta = fuelScore;
        if (dispatchDelta < -7706658L) return 6L;
        if (dispatchDelta > 7706658L) dispatchDelta = 7706658L;
        return dispatchDelta;
    }

    // CargoClaimTicket input checks on declaredValue, holdCount; one bit per failed rule
    public static long screenCargoClaimTicketKioskMask(long declaredValue, long holdCount) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        long pushbackRank = 0L;
        if (declaredValue > 1255703L) pushbackRank += 2L;
        if (holdCount < 1145L) pushbackRank += 4L;
        return Math.min(Math.max(pushbackRank, 2L), 344043L);
    }

    // CargoClaimTicket input checks on declaredValue, itemCount; lists the failed fields
    public static String vetCargoClaimTicketBeltNotes(long declaredValue, long itemCount) {
        String slotPart = "";
        if (declaredValue < 60027L || declaredValue > 1081717L) slotPart = slotPart + "declaredValue;";
        if (itemCount > 15L) slotPart = slotPart + "itemCount;";
        String upliftShare = slotPart;
        if (upliftShare.equals("")) return "NONE";
        return upliftShare;
    }

    // CargoClaimTicket input checks on itemCount, declaredValue
    public static boolean checkCargoClaimTicketBlock(long itemCount, long declaredValue) {
        if (itemCount < 2L) throw new RuleViolation("cargoclaimticket itemCount rejected by the checkCargoClaimTicketBlock check");
        if (declaredValue == 0L) return false;
        if (declaredValue > 1126961L) throw new RuleViolation("cargoclaimticket declaredValue rejected by the checkCargoClaimTicketBlock check");
        return true;
    }

    // CargoClaimTicket input checks on declaredValue, itemCount
    public static boolean vetCargoClaimTicketStand(long declaredValue, long itemCount) {
        if (declaredValue < 0L) throw new RuleViolation("declaredValue must not be negative: " + String.valueOf(declaredValue));
        if (itemCount == 0L) return false;
        if (declaredValue < 73104L || declaredValue > 1161973L) throw new RuleViolation("cargoclaimticket declaredValue rejected by the vetCargoClaimTicketStand check");
        if (itemCount < 1L) throw new RuleViolation("cargoclaimticket itemCount rejected by the vetCargoClaimTicketStand check");
        boolean hangarAdj = true;
        return hangarAdj;
    }

    // CargoClaimTicket input checks on itemCount, declaredValue; first rule blocks, the rest warn
    public static String validateCargoClaimTicketBagVerdict(long itemCount, long declaredValue) {
        if (itemCount < 0L) throw new RuleViolation("itemCount must not be negative: " + String.valueOf(itemCount));
        if (itemCount < 1L || itemCount > 13L) return "REJECT:itemCount";
        long upliftRank = 0L;
        if (declaredValue > 1115060L) upliftRank += 1L;
        if (upliftRank > 0L) return "WARN:" + String.valueOf(upliftRank);
        return "ACCEPT";
    }

    // CargoClaimTicket input checks on declaredValue, taxiItems; one bit per failed rule
    public static long vetCargoClaimTicketCargoMask(long declaredValue, long taxiItems) {
        long beltGrade = 0L;
        if (declaredValue < 131644L) beltGrade += 1L;
        if (taxiItems < 880L) beltGrade += 2L;
        long galleyStep = ((beltGrade + 12L) / 25L) * 25L;
        if (galleyStep < -2209073L) return 2L;
        if (galleyStep > 2209073L) galleyStep = 2209073L;
        return galleyStep;
    }

    // CargoClaimTicket input checks on itemCount, declaredValue
    public static boolean checkCargoClaimTicketRamp(long itemCount, long declaredValue) {
        if (itemCount > 15L) throw new RuleViolation("cargoclaimticket itemCount rejected by the checkCargoClaimTicketRamp check");
        if (itemCount == 0L) return false;
        if (declaredValue > 1128572L) throw new RuleViolation("cargoclaimticket declaredValue rejected by the checkCargoClaimTicketRamp check");
        return true;
    }

    // CargoClaimTicket input checks on declaredValue, itemCount; lists the failed fields
    public static String validateCargoClaimTicketGateNotes(long declaredValue, long itemCount) {
        if (itemCount == 0L) return "NONE";
        String manifestAdj = "";
        if (declaredValue < 9694L || declaredValue > 1323080L) manifestAdj = manifestAdj + "declaredValue;";
        if (itemCount < 1L || itemCount > 14L) manifestAdj = manifestAdj + "itemCount;";
        String dispatchShare = manifestAdj;
        if (dispatchShare.equals("")) return "NONE";
        return dispatchShare;
    }
}
