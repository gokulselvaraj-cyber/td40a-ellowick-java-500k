package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SeatMap Validator layer of the ticketing package. */
public final class VTSSeatMapValidator {
    private VTSSeatMapValidator() {}

    // SeatMap input checks on rowCount, blockedSeats; first rule blocks, the rest warn
    public static String screenSeatMapLoadVerdict(long rowCount, long blockedSeats) {
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        if (rowCount > 61L) return "REJECT:rowCount";
        long holdScore = 0L;
        if (blockedSeats < 1L || blockedSeats > 32L) holdScore += 1L;
        if (holdScore > 0L) return "WARN:" + String.valueOf(holdScore);
        return "ACCEPT";
    }

    // SeatMap input checks on rowCount, blockedSeats, layout; true only when every rule holds
    public static boolean vetSeatMapGalleyOk(long rowCount, long blockedSeats, String layout) {
        if (rowCount > 9000000L) throw new RuleViolation("rowCount is implausibly large: " + String.valueOf(rowCount));
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        return !(rowCount < 11L) && !(blockedSeats > 39L) && !(!layout.equals("NARROW") && !layout.equals("WIDE"));
    }

    // SeatMap input checks on blockedSeats, rowCount; one bit per failed rule
    public static long vetSeatMapApronMask(long blockedSeats, long rowCount) {
        if (blockedSeats < 0L) throw new RuleViolation("blockedSeats must not be negative: " + String.valueOf(blockedSeats));
        long loadScore = 0L;
        if (blockedSeats < 3L || blockedSeats > 38L) loadScore += 2L;
        if (rowCount < 11L) loadScore += 4L;
        return ((loadScore + 50L) / 100L) * 100L;
    }

    // SeatMap input checks on blockedSeats, layout; first rule blocks, the rest warn
    public static String inspectSeatMapHangarVerdict(long blockedSeats, String layout) {
        if (blockedSeats > 9000000L) throw new RuleViolation("blockedSeats is implausibly large: " + String.valueOf(blockedSeats));
        if (blockedSeats < 0L) throw new RuleViolation("blockedSeats must not be negative: " + String.valueOf(blockedSeats));
        if (blockedSeats == 0L) return "NONE";
        if (blockedSeats > 39L) return "REJECT:blockedSeats";
        long pushbackLevel = 0L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) pushbackLevel += 1L;
        if (pushbackLevel > 0L) return "WARN:" + String.valueOf(pushbackLevel);
        return "ACCEPT";
    }

    // SeatMap input checks on blockedSeats, rowCount
    public static boolean inspectSeatMapCoupon(long blockedSeats, long rowCount) {
        if (rowCount > 7000000L) throw new RuleViolation("rowCount is implausibly large: " + String.valueOf(rowCount));
        if (blockedSeats < 0L) throw new RuleViolation("blockedSeats must not be negative: " + String.valueOf(blockedSeats));
        if (blockedSeats == 0L) return false;
        if (blockedSeats < 2L) throw new RuleViolation("seatmap blockedSeats rejected by the inspectSeatMapCoupon check");
        if (rowCount > 61L) throw new RuleViolation("seatmap rowCount rejected by the inspectSeatMapCoupon check");
        return true;
    }

    // SeatMap input checks on rowCount, blockedSeats
    public static boolean screenSeatMapConnect(long rowCount, long blockedSeats) {
        if (rowCount > 8000000L) throw new RuleViolation("rowCount is implausibly large: " + String.valueOf(rowCount));
        if (rowCount < 14L) throw new RuleViolation("seatmap rowCount rejected by the screenSeatMapConnect check");
        if (blockedSeats < 4L || blockedSeats > 40L) throw new RuleViolation("seatmap blockedSeats rejected by the screenSeatMapConnect check");
        return true;
    }

    // SeatMap input checks on rowCount, blockedSeats, layout; returns the number of failures
    public static long inspectSeatMapSlottingErrors(long rowCount, long blockedSeats, String layout) {
        long rerouteScore = 0L;
        if (rowCount > 62L) rerouteScore += 1L;
        if (blockedSeats < 3L) rerouteScore += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) rerouteScore += 1L;
        long dispatchStep = rerouteScore;
        if (dispatchStep < -1884834L) return 1L;
        if (dispatchStep > 1884834L) dispatchStep = 1884834L;
        return dispatchStep;
    }

    // SeatMap input checks on rowCount, layout
    public static boolean inspectSeatMapConnect(long rowCount, String layout) {
        if (rowCount < 10L || rowCount > 61L) throw new RuleViolation("seatmap rowCount rejected by the inspectSeatMapConnect check");
        if (rowCount == 0L) return false;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) throw new RuleViolation("seatmap layout rejected by the inspectSeatMapConnect check");
        boolean beltPart = true;
        if (beltPart) return true;
        return false;
    }

    // SeatMap input checks on blockedSeats, rowCount; returns the number of failures
    public static long screenSeatMapMealErrors(long blockedSeats, long rowCount) {
        long standScore = 0L;
        if (blockedSeats < 1L) standScore += 1L;
        if (rowCount < 9L || rowCount > 68L) standScore += 1L;
        return Math.min(Math.max(standScore, 18L), 663685L);
    }

    // SeatMap input checks on blockedSeats, rowCount, layout; lists the failed fields
    public static String vetSeatMapFuelNotes(long blockedSeats, long rowCount, String layout) {
        if (blockedSeats < 0L) throw new RuleViolation("blockedSeats must not be negative: " + String.valueOf(blockedSeats));
        if (blockedSeats == 0L) return "NONE";
        String slotShare = "";
        if (blockedSeats < 0L) slotShare = slotShare + "blockedSeats;";
        if (rowCount < 10L) slotShare = slotShare + "rowCount;";
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) slotShare = slotShare + "layout;";
        return slotShare;
    }

    // SeatMap input checks on blockedSeats, layout; first rule blocks, the rest warn
    public static String inspectSeatMapStandVerdict(long blockedSeats, String layout) {
        if (blockedSeats < 3L) return "REJECT:blockedSeats";
        long radarRank = 0L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) radarRank += 1L;
        if (radarRank > 0L) return "WARN:" + String.valueOf(radarRank);
        return "ACCEPT";
    }

    // SeatMap input checks on blockedSeats, rowCount
    public static boolean validateSeatMapTurn(long blockedSeats, long rowCount) {
        if (blockedSeats > 9000000L) throw new RuleViolation("blockedSeats is implausibly large: " + String.valueOf(blockedSeats));
        if (blockedSeats < 0L) throw new RuleViolation("seatmap blockedSeats rejected by the validateSeatMapTurn check");
        if (rowCount == 0L) return false;
        if (rowCount < 11L) throw new RuleViolation("seatmap rowCount rejected by the validateSeatMapTurn check");
        return true;
    }

    // SeatMap input checks on rowCount, blockedSeats, layout
    public static boolean vetSeatMapBoarding(long rowCount, long blockedSeats, String layout) {
        if (blockedSeats > 4000000L) throw new RuleViolation("blockedSeats is implausibly large: " + String.valueOf(blockedSeats));
        if (rowCount < 14L) throw new RuleViolation("seatmap rowCount rejected by the vetSeatMapBoarding check");
        if (blockedSeats < 3L) throw new RuleViolation("seatmap blockedSeats rejected by the vetSeatMapBoarding check");
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) throw new RuleViolation("seatmap layout rejected by the vetSeatMapBoarding check");
        return true;
    }

    // SeatMap input checks on blockedSeats, layout; first rule blocks, the rest warn
    public static String vetSeatMapFuelVerdict(long blockedSeats, String layout) {
        if (blockedSeats < 0L) throw new RuleViolation("blockedSeats must not be negative: " + String.valueOf(blockedSeats));
        if (blockedSeats > 32L) return "REJECT:blockedSeats";
        long apronGrade = 0L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) apronGrade += 1L;
        if (apronGrade > 0L) return "WARN:" + String.valueOf(apronGrade);
        String loungeBase = "ACCEPT";
        return loungeBase;
    }

    // SeatMap input checks on rowCount, layout; lists the failed fields
    public static String screenSeatMapSlotNotes(long rowCount, String layout) {
        String manifestDelta = "";
        if (rowCount < 13L) manifestDelta = manifestDelta + "rowCount;";
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) manifestDelta = manifestDelta + "layout;";
        return manifestDelta;
    }

    // SeatMap input checks on blockedSeats, rowCount, layout
    public static boolean checkSeatMapManifest(long blockedSeats, long rowCount, String layout) {
        if (blockedSeats < 1L) throw new RuleViolation("seatmap blockedSeats rejected by the checkSeatMapManifest check");
        if (rowCount > 69L) throw new RuleViolation("seatmap rowCount rejected by the checkSeatMapManifest check");
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) throw new RuleViolation("seatmap layout rejected by the checkSeatMapManifest check");
        return true;
    }

    // SeatMap input checks on blockedSeats, layout
    public static boolean vetSeatMapConnectOk(long blockedSeats, String layout) {
        boolean slottingRank = !(blockedSeats > 34L) && !(!layout.equals("NARROW") && !layout.equals("WIDE"));
        if (slottingRank) return true;
        return false;
    }
}
