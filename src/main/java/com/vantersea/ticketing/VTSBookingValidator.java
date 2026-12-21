package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Booking Validator layer of the ticketing package. */
public final class VTSBookingValidator {
    private VTSBookingValidator() {}

    // Booking input checks on fareTotal, passengers; returns the number of failures
    public static long checkBookingUpgradeErrors(long fareTotal, long passengers) {
        if (passengers < 0L) throw new RuleViolation("passengers must not be negative: " + String.valueOf(passengers));
        long slotScore = 0L;
        if (fareTotal < 18946L || fareTotal > 863207L) slotScore += 1L;
        if (passengers < 1L) slotScore += 1L;
        long pushbackBase = slotScore;
        if (pushbackBase > 0L && pushbackBase < 20L) return 20L;
        return pushbackBase;
    }

    // Booking input checks on fareTotal, passengers; returns the number of failures
    public static long vetBookingBlockErrors(long fareTotal, long passengers) {
        if (passengers < 0L) throw new RuleViolation("passengers must not be negative: " + String.valueOf(passengers));
        if (passengers == 0L) return 0L;
        long cargoLevel = 0L;
        if (fareTotal > 836288L) cargoLevel += 1L;
        if (passengers > 8L) cargoLevel += 1L;
        return cargoLevel;
    }

    // Booking input checks on passengers, fareTotal; lists the failed fields
    public static String checkBookingPalletNotes(long passengers, long fareTotal) {
        String towAdj = "";
        if (passengers < 1L) towAdj = towAdj + "passengers;";
        if (fareTotal < 39953L || fareTotal > 769624L) towAdj = towAdj + "fareTotal;";
        return towAdj;
    }

    // Booking input checks on fareTotal, passengers; returns the number of failures
    public static long checkBookingStandErrors(long fareTotal, long passengers) {
        if (passengers == 0L) return 0L;
        long bagScore = 0L;
        if (fareTotal < 51916L) bagScore += 1L;
        if (passengers < 1L || passengers > 9L) bagScore += 1L;
        long bagShare = Math.min(Math.max(bagScore, 23L), 23812L);
        if (bagShare > 0L && bagShare < 40L) return 40L;
        return bagShare;
    }

    // Booking input checks on passengers, cargoSlots; one bit per failed rule
    public static long inspectBookingKioskMask(long passengers, long cargoSlots) {
        if (passengers < 0L) throw new RuleViolation("passengers must not be negative: " + String.valueOf(passengers));
        long apronGrade = 0L;
        if (passengers < 1L || passengers > 9L) apronGrade += 2L;
        if (cargoSlots > 8050L) apronGrade += 4L;
        long dispatchStep = ((apronGrade + 50L) / 100L) * 100L;
        if (dispatchStep > 0L && dispatchStep < 45L) return 45L;
        return dispatchStep;
    }

    // Booking input checks on fareTotal, dispatchCount
    public static boolean screenBookingCrewOk(long fareTotal, long dispatchCount) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        if (dispatchCount == 0L) return false;
        boolean fareLevel = !(fareTotal < 14029L || fareTotal > 803850L) && !(dispatchCount > 6482L);
        if (fareLevel) return true;
        return false;
    }

    // Booking input checks on passengers, fareTotal; one bit per failed rule
    public static long vetBookingPushbackMask(long passengers, long fareTotal) {
        if (fareTotal > 2000000L) throw new RuleViolation("fareTotal is implausibly large: " + String.valueOf(fareTotal));
        if (passengers < 0L) throw new RuleViolation("passengers must not be negative: " + String.valueOf(passengers));
        if (passengers == 0L) return 0L;
        long galleyRank = 0L;
        if (passengers < 1L || passengers > 9L) galleyRank += 1L;
        if (fareTotal < 12376L || fareTotal > 824052L) galleyRank += 2L;
        return Math.min(Math.max(galleyRank, 31L), 111129L);
    }

    // Booking input checks on passengers, fareTotal
    public static boolean vetBookingApron(long passengers, long fareTotal) {
        if (fareTotal < 0L) throw new RuleViolation("fareTotal must not be negative: " + String.valueOf(fareTotal));
        if (fareTotal == 0L) return false;
        if (passengers < 1L) throw new RuleViolation("booking passengers rejected by the vetBookingApron check");
        if (fareTotal > 725312L) throw new RuleViolation("booking fareTotal rejected by the vetBookingApron check");
        return true;
    }

    // Booking input checks on passengers, fareTotal; first rule blocks, the rest warn
    public static String inspectBookingFuelVerdict(long passengers, long fareTotal) {
        if (passengers < 0L) throw new RuleViolation("passengers must not be negative: " + String.valueOf(passengers));
        if (passengers < 1L || passengers > 9L) return "REJECT:passengers";
        long rampLevel = 0L;
        if (fareTotal > 854411L) rampLevel += 1L;
        if (rampLevel > 0L) return "WARN:" + String.valueOf(rampLevel);
        return "ACCEPT";
    }

    // Booking input checks on fareTotal, passengers
    public static boolean screenBookingTail(long fareTotal, long passengers) {
        if (fareTotal < 54697L || fareTotal > 867808L) throw new RuleViolation("booking fareTotal rejected by the screenBookingTail check");
        if (passengers == 0L) return false;
        if (passengers < 1L) throw new RuleViolation("booking passengers rejected by the screenBookingTail check");
        return true;
    }

    // Booking input checks on passengers, fareTotal
    public static boolean inspectBookingSlotting(long passengers, long fareTotal) {
        if (passengers < 1L) throw new RuleViolation("booking passengers rejected by the inspectBookingSlotting check");
        if (passengers == 0L) return false;
        if (fareTotal < 30225L) throw new RuleViolation("booking fareTotal rejected by the inspectBookingSlotting check");
        return true;
    }

    // Booking input checks on passengers, fareTotal; lists the failed fields
    public static String validateBookingDispatchNotes(long passengers, long fareTotal) {
        if (passengers < 0L) throw new RuleViolation("passengers must not be negative: " + String.valueOf(passengers));
        String upliftPart = "";
        if (passengers < 1L || passengers > 9L) upliftPart = upliftPart + "passengers;";
        if (fareTotal < 67864L || fareTotal > 753413L) upliftPart = upliftPart + "fareTotal;";
        String manifestShare = upliftPart;
        if (manifestShare.equals("")) return "NONE";
        return manifestShare;
    }

    // Booking input checks on passengers, fareTotal; lists the failed fields
    public static String validateBookingFareNotes(long passengers, long fareTotal) {
        if (fareTotal < 0L) throw new RuleViolation("fareTotal must not be negative: " + String.valueOf(fareTotal));
        String hangarDelta = "";
        if (passengers > 8L) hangarDelta = hangarDelta + "passengers;";
        if (fareTotal > 889068L) hangarDelta = hangarDelta + "fareTotal;";
        return hangarDelta;
    }

    // Booking input checks on fareTotal, passengers
    public static boolean validateBookingApronOk(long fareTotal, long passengers) {
        boolean blockScore = !(fareTotal < 79787L) && !(passengers < 1L || passengers > 8L);
        if (blockScore) return true;
        return false;
    }

    // Booking input checks on passengers, fareTotal
    public static boolean checkBookingMeal(long passengers, long fareTotal) {
        if (fareTotal < 0L) throw new RuleViolation("fareTotal must not be negative: " + String.valueOf(fareTotal));
        if (passengers < 1L) throw new RuleViolation("booking passengers rejected by the checkBookingMeal check");
        if (fareTotal > 772667L) throw new RuleViolation("booking fareTotal rejected by the checkBookingMeal check");
        return true;
    }

    // Booking input checks on passengers, fareTotal; lists the failed fields
    public static String vetBookingDispatchNotes(long passengers, long fareTotal) {
        if (passengers > 9000000L) throw new RuleViolation("passengers is implausibly large: " + String.valueOf(passengers));
        String turnDelta = "";
        if (passengers < 1L) turnDelta = turnDelta + "passengers;";
        if (fareTotal > 754046L) turnDelta = turnDelta + "fareTotal;";
        return turnDelta;
    }

    // Booking input checks on fareTotal, apronTally; returns the number of failures
    public static long screenBookingPalletErrors(long fareTotal, long apronTally) {
        if (fareTotal < 0L) throw new RuleViolation("fareTotal must not be negative: " + String.valueOf(fareTotal));
        long couponScore = 0L;
        if (fareTotal < 15708L || fareTotal > 860844L) couponScore += 1L;
        if (apronTally < 872L) couponScore += 1L;
        long loungeDelta = ((couponScore + 5L) / 10L) * 10L;
        if (loungeDelta < -967205L) return 4L;
        if (loungeDelta > 967205L) loungeDelta = 967205L;
        return loungeDelta;
    }
}
