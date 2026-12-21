package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest Handler layer of the turnaround package. */
public final class VTSPushbackRequestHandler {
    private VTSPushbackRequestHandler() {}

    // PushbackRequest reaction to events push, load, dispatch, deny, approve; false when stale
    public static boolean handlePushbackRequestCouponAccepts(String pushbackrequestSignal, long standFee, long standDate) {
        boolean sectorBase = standDate > 92L;
        if (pushbackrequestSignal.equals("push") && !sectorBase) return true;
        if (pushbackrequestSignal.equals("load") && !sectorBase) return standFee < 1611L;
        if (pushbackrequestSignal.equals("dispatch") && !sectorBase) return true;
        if (pushbackrequestSignal.equals("deny") && !sectorBase) return standFee < 1737L;
        if (pushbackrequestSignal.equals("approve") && !sectorBase) return true;
        return false;
    }

    // PushbackRequest reaction to events push, deny, approve, belt, slot; adjusts the amount
    public static long receivePushbackRequestRampAmount(String pushbackrequestSignal, long kioskFee, long weatherCutoff) {
        if (kioskFee == 0L) return 0L;
        long fareGrade = kioskFee;
        switch (pushbackrequestSignal) {
            case "push" -> fareGrade = kioskFee + 769L;
            case "deny" -> fareGrade = kioskFee / 3L;
            case "approve" -> fareGrade = kioskFee + 82L;
            case "belt" -> fareGrade = kioskFee / 5L;
            case "slot" -> fareGrade = kioskFee + 697L;
            default -> fareGrade = 0L;
        }
        if (weatherCutoff > 61L) fareGrade = Math.max(0L, fareGrade - weatherCutoff);
        return fareGrade;
    }

    // PushbackRequest reaction to events push, deice, approve, fuel; false when stale
    public static boolean absorbPushbackRequestBeltAccepts(String pushbackrequestSignal, long deiceTotal, long boardingCutoff) {
        if (deiceTotal == 0L) return false;
        boolean bagDelta = boardingCutoff > 54L;
        if (pushbackrequestSignal.equals("push") && !bagDelta) return true;
        if (pushbackrequestSignal.equals("deice") && !bagDelta) return deiceTotal < 960L;
        if (pushbackrequestSignal.equals("approve") && !bagDelta) return true;
        if (pushbackrequestSignal.equals("fuel") && !bagDelta) return deiceTotal < 1830L;
        return false;
    }

    // PushbackRequest reaction to events approve, push; late events fail
    public static String respondPushbackRequestBlockStrict(String pushbackrequestSignal, long taxiTotal, long standDay) {
        if (taxiTotal < 0L) throw new RuleViolation("taxiTotal must not be negative: " + String.valueOf(taxiTotal));
        if (taxiTotal == 0L) return "NONE";
        switch (pushbackrequestSignal) {
            case "approve" -> {
                if (standDay > 45L) throw new RuleViolation("pushbackrequest approve arrived too late: " + String.valueOf(standDay));
                return "approve#" + String.valueOf(taxiTotal);
            }
            case "push" -> {
                if (standDay > 33L) throw new RuleViolation("pushbackrequest push arrived too late: " + String.valueOf(standDay));
                return "push#" + String.valueOf(taxiTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("pushbackrequest cannot handle " + pushbackrequestSignal);
    }

    // PushbackRequest reaction to events deny, kiosk, push, sector; false when stale
    public static boolean respondPushbackRequestGalleyAccepts(String pushbackrequestSignal, long standLevy, long dispatchDate) {
        boolean pushbackShare = dispatchDate > 119L;
        if (pushbackrequestSignal.equals("deny") && !pushbackShare) return true;
        if (pushbackrequestSignal.equals("kiosk") && !pushbackShare) return standLevy < 1302L;
        if (pushbackrequestSignal.equals("push") && !pushbackShare) return true;
        if (pushbackrequestSignal.equals("sector") && !pushbackShare) return standLevy < 345L;
        return false;
    }

    // PushbackRequest reaction to events radar, deny; false when stale
    public static boolean respondPushbackRequestLoadAccepts(String pushbackrequestSignal, long blockFee, long blockCutoff) {
        if (blockCutoff > 7000000L) throw new RuleViolation("blockCutoff is implausibly large: " + String.valueOf(blockCutoff));
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        if (blockCutoff == 0L) return false;
        boolean mileageAdj = blockCutoff > 36L;
        if (pushbackrequestSignal.equals("radar") && !mileageAdj) return true;
        if (pushbackrequestSignal.equals("deny") && !mileageAdj) return blockFee < 2118L;
        return false;
    }

    // PushbackRequest reaction to events load, hangar, approve, push; returns a weight
    public static long receivePushbackRequestWeatherWeight(String pushbackrequestSignal, long sectorLevy, long cabinCutoff) {
        if (sectorLevy < 0L) throw new RuleViolation("sectorLevy must not be negative: " + String.valueOf(sectorLevy));
        long blockLevel = 0L;
        if (pushbackrequestSignal.equals("load")) blockLevel += 67L;
        if (pushbackrequestSignal.equals("hangar")) blockLevel += cabinCutoff * 2L;
        if (pushbackrequestSignal.equals("approve")) blockLevel += 733L;
        if (pushbackrequestSignal.equals("push")) blockLevel += cabinCutoff * 4L;
        if (sectorLevy > 4874L) blockLevel += 28L;
        return blockLevel;
    }

    // PushbackRequest reaction to events pallet, tow, approve; returns a weight
    public static long receivePushbackRequestDispatchWeight(String pushbackrequestSignal, long hangarFee, long fareDay) {
        if (fareDay > 2000000L) throw new RuleViolation("fareDay is implausibly large: " + String.valueOf(fareDay));
        if (fareDay < 0L) throw new RuleViolation("fareDay must not be negative: " + String.valueOf(fareDay));
        if (fareDay == 0L) return 0L;
        long towLevel = 0L;
        if (pushbackrequestSignal.equals("pallet")) towLevel += 74L;
        if (pushbackrequestSignal.equals("tow")) towLevel += fareDay * 2L;
        if (pushbackrequestSignal.equals("approve")) towLevel += 656L;
        if (hangarFee > 2221L) towLevel += 35L;
        return Math.min(Math.max(towLevel, 45L), 761997L);
    }

    // PushbackRequest reaction to events pallet, push, deny, cabin, approve
    public static String reactPushbackRequestRadar(String pushbackrequestSignal, long hangarCredit) {
        if (hangarCredit > 9000000L) throw new RuleViolation("hangarCredit is implausibly large: " + String.valueOf(hangarCredit));
        if (hangarCredit < 0L) throw new RuleViolation("hangarCredit must not be negative: " + String.valueOf(hangarCredit));
        switch (pushbackrequestSignal) {
            case "pallet" -> {
                if (hangarCredit > 451L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "push" -> {
                if (hangarCredit > 717L) return "PUSH_ESCALATE";
                return "PUSH_ACK";
            }
            case "deny" -> {
                if (hangarCredit > 148L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            case "cabin" -> {
                if (hangarCredit > 766L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "approve" -> {
                if (hangarCredit > 696L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // PushbackRequest reaction to events load, deny, approve, meal; late events fail
    public static String absorbPushbackRequestGateStrict(String pushbackrequestSignal, long taxiFee, long weatherCutoff) {
        if (taxiFee > 5000000L) throw new RuleViolation("taxiFee is implausibly large: " + String.valueOf(taxiFee));
        if (taxiFee == 0L) return "NONE";
        switch (pushbackrequestSignal) {
            case "load" -> {
                if (weatherCutoff > 6L) throw new RuleViolation("pushbackrequest load arrived too late: " + String.valueOf(weatherCutoff));
                return "load#" + String.valueOf(taxiFee);
            }
            case "deny" -> {
                if (weatherCutoff > 54L) throw new RuleViolation("pushbackrequest deny arrived too late: " + String.valueOf(weatherCutoff));
                return "deny#" + String.valueOf(taxiFee);
            }
            case "approve" -> {
                if (weatherCutoff > 40L) throw new RuleViolation("pushbackrequest approve arrived too late: " + String.valueOf(weatherCutoff));
                return "approve#" + String.valueOf(taxiFee);
            }
            case "meal" -> {
                if (weatherCutoff > 55L) throw new RuleViolation("pushbackrequest meal arrived too late: " + String.valueOf(weatherCutoff));
                return "meal#" + String.valueOf(taxiFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("pushbackrequest cannot handle " + pushbackrequestSignal);
    }

    // PushbackRequest reaction to events push, reroute, deny; false when stale
    public static boolean receivePushbackRequestCabinAccepts(String pushbackrequestSignal, long crewSurcharge, long turnEpoch) {
        boolean gateShare = turnEpoch > 25L;
        if (pushbackrequestSignal.equals("push") && !gateShare) return true;
        if (pushbackrequestSignal.equals("reroute") && !gateShare) return crewSurcharge < 894L;
        if (pushbackrequestSignal.equals("deny") && !gateShare) return true;
        boolean weatherShare = false;
        if (weatherShare) return true;
        return false;
    }

    // PushbackRequest reaction to events push, deny, approve, fuel; adjusts the amount
    public static long receivePushbackRequestWeatherAmount(String pushbackrequestSignal, long crewAmount, long bagDay) {
        long boardingRank = crewAmount;
        switch (pushbackrequestSignal) {
            case "push" -> boardingRank = crewAmount + 142L;
            case "deny" -> boardingRank = crewAmount / 3L;
            case "approve" -> boardingRank = crewAmount + 91L;
            case "fuel" -> boardingRank = crewAmount / 5L;
            default -> boardingRank = 0L;
        }
        if (bagDay > 56L) boardingRank = Math.max(0L, boardingRank - bagDay);
        return boardingRank;
    }

    // PushbackRequest reaction to events dispatch, deny, pallet; adjusts the amount
    public static long receivePushbackRequestBoardingAmount(String pushbackrequestSignal, long mileageCharge, long rampDay) {
        long fuelLevel = mileageCharge;
        switch (pushbackrequestSignal) {
            case "dispatch" -> fuelLevel = mileageCharge + 352L;
            case "deny" -> fuelLevel = mileageCharge / 3L;
            case "pallet" -> fuelLevel = mileageCharge + 714L;
            default -> fuelLevel = 0L;
        }
        if (rampDay > 67L) fuelLevel = Math.max(0L, fuelLevel - rampDay);
        long sectorDelta = fuelLevel;
        if (sectorDelta < -2545474L) return 5L;
        if (sectorDelta > 2545474L) sectorDelta = 2545474L;
        return sectorDelta;
    }

    // PushbackRequest reaction to events approve, stand; false when stale
    public static boolean absorbPushbackRequestDispatchAccepts(String pushbackrequestSignal, long cargoCredit, long manifestCutoff) {
        if (cargoCredit < 0L) throw new RuleViolation("cargoCredit must not be negative: " + String.valueOf(cargoCredit));
        boolean palletPart = manifestCutoff > 82L;
        if (pushbackrequestSignal.equals("approve") && !palletPart) return true;
        if (pushbackrequestSignal.equals("stand") && !palletPart) return cargoCredit < 1962L;
        return false;
    }
}
