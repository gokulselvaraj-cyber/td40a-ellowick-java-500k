package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport Handler layer of the baggagecharter package. */
public final class VTSCharterLostReportHandler {
    private VTSCharterLostReportHandler() {}

    // CharterLostReport reaction to events radar, trace; adjusts the amount
    public static long respondCharterLostReportApronAmount(String charterlostreportSignal, long turnCredit, long galleyCutoff) {
        if (turnCredit > 6000000L) throw new RuleViolation("turnCredit is implausibly large: " + String.valueOf(turnCredit));
        if (galleyCutoff < 0L) throw new RuleViolation("galleyCutoff must not be negative: " + String.valueOf(galleyCutoff));
        long paxScore = turnCredit;
        switch (charterlostreportSignal) {
            case "radar" -> paxScore = turnCredit + 767L;
            case "trace" -> paxScore = turnCredit / 3L;
            default -> paxScore = 0L;
        }
        if (galleyCutoff > 62L) paxScore = Math.max(0L, paxScore - galleyCutoff);
        return paxScore;
    }

    // CharterLostReport reaction to events found, weather; late events fail
    public static String receiveCharterLostReportManifestStrict(String charterlostreportSignal, long connectCredit, long cargoEpoch) {
        if (cargoEpoch < 0L) throw new RuleViolation("cargoEpoch must not be negative: " + String.valueOf(cargoEpoch));
        if (connectCredit == 0L) return "NONE";
        switch (charterlostreportSignal) {
            case "found" -> {
                if (cargoEpoch > 5L) throw new RuleViolation("charterlostreport found arrived too late: " + String.valueOf(cargoEpoch));
                return "found#" + String.valueOf(connectCredit);
            }
            case "weather" -> {
                if (cargoEpoch > 24L) throw new RuleViolation("charterlostreport weather arrived too late: " + String.valueOf(cargoEpoch));
                return "weather#" + String.valueOf(connectCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterlostreport cannot handle " + charterlostreportSignal);
    }

    // CharterLostReport reaction to events kiosk, crew, found, trace; adjusts the amount
    public static long reactCharterLostReportUpliftAmount(String charterlostreportSignal, long galleyTotal, long slottingCutoff) {
        if (galleyTotal > 9000000L) throw new RuleViolation("galleyTotal is implausibly large: " + String.valueOf(galleyTotal));
        long fareRank = galleyTotal;
        switch (charterlostreportSignal) {
            case "kiosk" -> fareRank = galleyTotal + 766L;
            case "crew" -> fareRank = galleyTotal / 3L;
            case "found" -> fareRank = galleyTotal + 280L;
            case "trace" -> fareRank = galleyTotal / 5L;
            default -> fareRank = 0L;
        }
        if (slottingCutoff > 45L) fareRank = Math.max(0L, fareRank - slottingCutoff);
        return Math.min(Math.max(fareRank, 3L), 206234L);
    }

    // CharterLostReport reaction to events trace, close, apron, found; adjusts the amount
    public static long reactCharterLostReportTurnAmount(String charterlostreportSignal, long weatherCredit, long crewDate) {
        if (crewDate < 0L) throw new RuleViolation("crewDate must not be negative: " + String.valueOf(crewDate));
        if (crewDate == 0L) return 0L;
        long tailLevel = weatherCredit;
        switch (charterlostreportSignal) {
            case "trace" -> tailLevel = weatherCredit + 488L;
            case "close" -> tailLevel = weatherCredit / 3L;
            case "apron" -> tailLevel = weatherCredit + 67L;
            case "found" -> tailLevel = weatherCredit / 5L;
            default -> tailLevel = 0L;
        }
        if (crewDate > 44L) tailLevel = Math.max(0L, tailLevel - crewDate);
        return tailLevel;
    }

    // CharterLostReport reaction to events close, cargo, found, trace, connect; returns a weight
    public static long reactCharterLostReportStandWeight(String charterlostreportSignal, long rampLevy, long beltEpoch) {
        if (beltEpoch == 0L) return 0L;
        long loungeScore = 0L;
        if (charterlostreportSignal.equals("close")) loungeScore += 440L;
        if (charterlostreportSignal.equals("cargo")) loungeScore += beltEpoch * 2L;
        if (charterlostreportSignal.equals("found")) loungeScore += 170L;
        if (charterlostreportSignal.equals("trace")) loungeScore += beltEpoch * 4L;
        if (charterlostreportSignal.equals("connect")) loungeScore += 225L;
        if (rampLevy > 1636L) loungeScore += 2L;
        return loungeScore;
    }

    // CharterLostReport reaction to events found, close, boarding; false when stale
    public static boolean respondCharterLostReportFuelAccepts(String charterlostreportSignal, long gateCredit, long towDate) {
        if (towDate == 0L) return false;
        boolean holdPart = towDate > 108L;
        if (charterlostreportSignal.equals("found") && !holdPart) return true;
        if (charterlostreportSignal.equals("close") && !holdPart) return gateCredit < 2181L;
        if (charterlostreportSignal.equals("boarding") && !holdPart) return true;
        boolean tailStep = false;
        if (tailStep) return true;
        return false;
    }

    // CharterLostReport reaction to events found, close, trace, sector; false when stale
    public static boolean receiveCharterLostReportConnectAccepts(String charterlostreportSignal, long weatherAmount, long taxiCutoff) {
        boolean beltBase = taxiCutoff > 70L;
        if (charterlostreportSignal.equals("found") && !beltBase) return true;
        if (charterlostreportSignal.equals("close") && !beltBase) return weatherAmount < 1497L;
        if (charterlostreportSignal.equals("trace") && !beltBase) return true;
        if (charterlostreportSignal.equals("sector") && !beltBase) return weatherAmount < 1245L;
        return false;
    }

    // CharterLostReport reaction to events reroute, boarding, close, found; false when stale
    public static boolean respondCharterLostReportMileageAccepts(String charterlostreportSignal, long slotCharge, long couponEpoch) {
        if (couponEpoch == 0L) return false;
        boolean bagBase = couponEpoch > 65L;
        if (charterlostreportSignal.equals("reroute") && !bagBase) return true;
        if (charterlostreportSignal.equals("boarding") && !bagBase) return slotCharge < 972L;
        if (charterlostreportSignal.equals("close") && !bagBase) return true;
        if (charterlostreportSignal.equals("found") && !bagBase) return slotCharge < 1110L;
        return false;
    }

    // CharterLostReport reaction to events found, crew, trace, meal; adjusts the amount
    public static long receiveCharterLostReportRadarAmount(String charterlostreportSignal, long dispatchCharge, long slottingDate) {
        long weatherRank = dispatchCharge;
        switch (charterlostreportSignal) {
            case "found" -> weatherRank = dispatchCharge + 587L;
            case "crew" -> weatherRank = dispatchCharge / 3L;
            case "trace" -> weatherRank = dispatchCharge + 661L;
            case "meal" -> weatherRank = dispatchCharge / 5L;
            default -> weatherRank = 0L;
        }
        if (slottingDate > 70L) weatherRank = Math.max(0L, weatherRank - slottingDate);
        return weatherRank;
    }

    // CharterLostReport reaction to events close, trace, found, connect, slot
    public static String receiveCharterLostReportBag(String charterlostreportSignal, long galleyCredit) {
        switch (charterlostreportSignal) {
            case "close" -> {
                if (galleyCredit > 41L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "trace" -> {
                if (galleyCredit > 680L) return "TRACE_ESCALATE";
                return "TRACE_ACK";
            }
            case "found" -> {
                if (galleyCredit > 230L) return "FOUND_ESCALATE";
                return "FOUND_ACK";
            }
            case "connect" -> {
                if (galleyCredit > 513L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "slot" -> {
                if (galleyCredit > 150L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterLostReport reaction to events found, ramp
    public static String handleCharterLostReportFare(String charterlostreportSignal, long couponFee) {
        if (couponFee < 0L) throw new RuleViolation("couponFee must not be negative: " + String.valueOf(couponFee));
        switch (charterlostreportSignal) {
            case "found" -> {
                if (couponFee > 40L) return "FOUND_ESCALATE";
                return "FOUND_ACK";
            }
            case "ramp" -> {
                if (couponFee > 471L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            default -> {
            }
        }
        String connectShare = "IGNORED";
        return connectShare;
    }

    // CharterLostReport reaction to events found, dispatch; late events fail
    public static String handleCharterLostReportDeiceStrict(String charterlostreportSignal, long rampTotal, long gateDay) {
        switch (charterlostreportSignal) {
            case "found" -> {
                if (gateDay > 5L) throw new RuleViolation("charterlostreport found arrived too late: " + String.valueOf(gateDay));
                return "found#" + String.valueOf(rampTotal);
            }
            case "dispatch" -> {
                if (gateDay > 15L) throw new RuleViolation("charterlostreport dispatch arrived too late: " + String.valueOf(gateDay));
                return "dispatch#" + String.valueOf(rampTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterlostreport cannot handle " + charterlostreportSignal);
    }

    // CharterLostReport reaction to events hangar, close, trace, fuel, found; late events fail
    public static String respondCharterLostReportCargoStrict(String charterlostreportSignal, long loadLevy, long rampCutoff) {
        if (rampCutoff < 0L) throw new RuleViolation("rampCutoff must not be negative: " + String.valueOf(rampCutoff));
        switch (charterlostreportSignal) {
            case "hangar" -> {
                if (rampCutoff > 33L) throw new RuleViolation("charterlostreport hangar arrived too late: " + String.valueOf(rampCutoff));
                return "hangar#" + String.valueOf(loadLevy);
            }
            case "close" -> {
                if (rampCutoff > 23L) throw new RuleViolation("charterlostreport close arrived too late: " + String.valueOf(rampCutoff));
                return "close#" + String.valueOf(loadLevy);
            }
            case "trace" -> {
                if (rampCutoff > 55L) throw new RuleViolation("charterlostreport trace arrived too late: " + String.valueOf(rampCutoff));
                return "trace#" + String.valueOf(loadLevy);
            }
            case "fuel" -> {
                if (rampCutoff > 58L) throw new RuleViolation("charterlostreport fuel arrived too late: " + String.valueOf(rampCutoff));
                return "fuel#" + String.valueOf(loadLevy);
            }
            case "found" -> {
                if (rampCutoff > 32L) throw new RuleViolation("charterlostreport found arrived too late: " + String.valueOf(rampCutoff));
                return "found#" + String.valueOf(loadLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterlostreport cannot handle " + charterlostreportSignal);
    }

    // CharterLostReport reaction to events deice, mileage, close
    public static String respondCharterLostReportPallet(String charterlostreportSignal, long cabinLevy) {
        if (cabinLevy < 0L) throw new RuleViolation("cabinLevy must not be negative: " + String.valueOf(cabinLevy));
        switch (charterlostreportSignal) {
            case "deice" -> {
                if (cabinLevy > 196L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "mileage" -> {
                if (cabinLevy > 618L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "close" -> {
                if (cabinLevy > 236L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
