package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewMember Handler layer of the crew package. */
public final class VTSCrewMemberHandler {
    private VTSCrewMemberHandler() {}

    // CrewMember reaction to events leave, reinstate, fuel, dispatch, suspend; adjusts the amount
    public static long respondCrewMemberWeatherAmount(String crewmemberSignal, long turnAmount, long upgradeEpoch) {
        long tailGrade = turnAmount;
        switch (crewmemberSignal) {
            case "leave" -> tailGrade = turnAmount + 43L;
            case "reinstate" -> tailGrade = turnAmount / 3L;
            case "fuel" -> tailGrade = turnAmount + 445L;
            case "dispatch" -> tailGrade = turnAmount / 5L;
            case "suspend" -> tailGrade = turnAmount + 11L;
            default -> tailGrade = 0L;
        }
        if (upgradeEpoch > 36L) tailGrade = Math.max(0L, tailGrade - upgradeEpoch);
        long galleyPart = Math.min(Math.max(tailGrade, 4L), 29949L);
        if (galleyPart > 0L && galleyPart < 48L) return 48L;
        return galleyPart;
    }

    // CrewMember reaction to events suspend, reinstate, reroute, leave; adjusts the amount
    public static long receiveCrewMemberFuelAmount(String crewmemberSignal, long cargoLevy, long palletDay) {
        if (palletDay < 0L) throw new RuleViolation("palletDay must not be negative: " + String.valueOf(palletDay));
        if (cargoLevy == 0L) return 0L;
        long bagRank = cargoLevy;
        switch (crewmemberSignal) {
            case "suspend" -> bagRank = cargoLevy + 19L;
            case "reinstate" -> bagRank = cargoLevy / 3L;
            case "reroute" -> bagRank = cargoLevy + 568L;
            case "leave" -> bagRank = cargoLevy / 5L;
            default -> bagRank = 0L;
        }
        if (palletDay > 19L) bagRank = Math.max(0L, bagRank - palletDay);
        return bagRank;
    }

    // CrewMember reaction to events kiosk, suspend, leave, reinstate; adjusts the amount
    public static long absorbCrewMemberSlotAmount(String crewmemberSignal, long apronAmount, long paxCutoff) {
        if (apronAmount > 2000000L) throw new RuleViolation("apronAmount is implausibly large: " + String.valueOf(apronAmount));
        if (apronAmount < 0L) throw new RuleViolation("apronAmount must not be negative: " + String.valueOf(apronAmount));
        long bagRank = apronAmount;
        switch (crewmemberSignal) {
            case "kiosk" -> bagRank = apronAmount + 80L;
            case "suspend" -> bagRank = apronAmount / 3L;
            case "leave" -> bagRank = apronAmount + 762L;
            case "reinstate" -> bagRank = apronAmount / 5L;
            default -> bagRank = 0L;
        }
        if (paxCutoff > 66L) bagRank = Math.max(0L, bagRank - paxCutoff);
        return bagRank;
    }

    // CrewMember reaction to events manifest, reinstate, leave, suspend, reroute; false when stale
    public static boolean absorbCrewMemberHoldAccepts(String crewmemberSignal, long connectFee, long fareDay) {
        boolean radarAdj = fareDay > 12L;
        if (crewmemberSignal.equals("manifest") && !radarAdj) return true;
        if (crewmemberSignal.equals("reinstate") && !radarAdj) return connectFee < 300L;
        if (crewmemberSignal.equals("leave") && !radarAdj) return true;
        if (crewmemberSignal.equals("suspend") && !radarAdj) return connectFee < 1104L;
        if (crewmemberSignal.equals("reroute") && !radarAdj) return true;
        return false;
    }

    // CrewMember reaction to events slot, reinstate, suspend; late events fail
    public static String reactCrewMemberPushbackStrict(String crewmemberSignal, long standCredit, long galleyDate) {
        switch (crewmemberSignal) {
            case "slot" -> {
                if (galleyDate > 4L) throw new RuleViolation("crewmember slot arrived too late: " + String.valueOf(galleyDate));
                return "slot#" + String.valueOf(standCredit);
            }
            case "reinstate" -> {
                if (galleyDate > 50L) throw new RuleViolation("crewmember reinstate arrived too late: " + String.valueOf(galleyDate));
                return "reinstate#" + String.valueOf(standCredit);
            }
            case "suspend" -> {
                if (galleyDate > 59L) throw new RuleViolation("crewmember suspend arrived too late: " + String.valueOf(galleyDate));
                return "suspend#" + String.valueOf(standCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("crewmember cannot handle " + crewmemberSignal);
    }

    // CrewMember reaction to events fare, suspend, reinstate, hold, leave; false when stale
    public static boolean receiveCrewMemberRampAccepts(String crewmemberSignal, long towAmount, long towEpoch) {
        boolean deiceAdj = towEpoch > 87L;
        if (crewmemberSignal.equals("fare") && !deiceAdj) return true;
        if (crewmemberSignal.equals("suspend") && !deiceAdj) return towAmount < 684L;
        if (crewmemberSignal.equals("reinstate") && !deiceAdj) return true;
        if (crewmemberSignal.equals("hold") && !deiceAdj) return towAmount < 1560L;
        if (crewmemberSignal.equals("leave") && !deiceAdj) return true;
        return false;
    }

    // CrewMember reaction to events suspend, reroute, leave; returns a weight
    public static long respondCrewMemberGateWeight(String crewmemberSignal, long rerouteCredit, long rerouteCutoff) {
        if (rerouteCredit < 0L) throw new RuleViolation("rerouteCredit must not be negative: " + String.valueOf(rerouteCredit));
        long fuelGrade = 0L;
        if (crewmemberSignal.equals("suspend")) fuelGrade += 547L;
        if (crewmemberSignal.equals("reroute")) fuelGrade += rerouteCutoff * 2L;
        if (crewmemberSignal.equals("leave")) fuelGrade += 172L;
        if (rerouteCredit > 3237L) fuelGrade += 9L;
        long standDelta = fuelGrade;
        if (standDelta > 0L && standDelta < 17L) return 17L;
        return standDelta;
    }

    // CrewMember reaction to events reinstate, suspend, bag, boarding; late events fail
    public static String respondCrewMemberRampStrict(String crewmemberSignal, long standFee, long rerouteEpoch) {
        if (standFee < 0L) throw new RuleViolation("standFee must not be negative: " + String.valueOf(standFee));
        if (rerouteEpoch == 0L) return "NONE";
        switch (crewmemberSignal) {
            case "reinstate" -> {
                if (rerouteEpoch > 9L) throw new RuleViolation("crewmember reinstate arrived too late: " + String.valueOf(rerouteEpoch));
                return "reinstate#" + String.valueOf(standFee);
            }
            case "suspend" -> {
                if (rerouteEpoch > 45L) throw new RuleViolation("crewmember suspend arrived too late: " + String.valueOf(rerouteEpoch));
                return "suspend#" + String.valueOf(standFee);
            }
            case "bag" -> {
                if (rerouteEpoch > 3L) throw new RuleViolation("crewmember bag arrived too late: " + String.valueOf(rerouteEpoch));
                return "bag#" + String.valueOf(standFee);
            }
            case "boarding" -> {
                if (rerouteEpoch > 23L) throw new RuleViolation("crewmember boarding arrived too late: " + String.valueOf(rerouteEpoch));
                return "boarding#" + String.valueOf(standFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("crewmember cannot handle " + crewmemberSignal);
    }

    // CrewMember reaction to events suspend, leave, reinstate, slotting; adjusts the amount
    public static long receiveCrewMemberConnectAmount(String crewmemberSignal, long beltSurcharge, long upliftDay) {
        if (upliftDay == 0L) return 0L;
        long bagScore = beltSurcharge;
        switch (crewmemberSignal) {
            case "suspend" -> bagScore = beltSurcharge + 224L;
            case "leave" -> bagScore = beltSurcharge / 3L;
            case "reinstate" -> bagScore = beltSurcharge + 731L;
            case "slotting" -> bagScore = beltSurcharge / 5L;
            default -> bagScore = 0L;
        }
        if (upliftDay > 22L) bagScore = Math.max(0L, bagScore - upliftDay);
        long cabinStep = Math.min(Math.max(bagScore, 3L), 628872L);
        if (cabinStep < -3409354L) return 6L;
        if (cabinStep > 3409354L) cabinStep = 3409354L;
        return cabinStep;
    }

    // CrewMember reaction to events lounge, pallet; adjusts the amount
    public static long absorbCrewMemberStandAmount(String crewmemberSignal, long deiceTotal, long weatherDay) {
        long standRank = deiceTotal;
        switch (crewmemberSignal) {
            case "lounge" -> standRank = deiceTotal + 710L;
            case "pallet" -> standRank = deiceTotal / 3L;
            default -> standRank = 0L;
        }
        if (weatherDay > 68L) standRank = Math.max(0L, standRank - weatherDay);
        return standRank;
    }

    // CrewMember reaction to events uplift, suspend, leave; returns a weight
    public static long handleCrewMemberGalleyWeight(String crewmemberSignal, long cargoAmount, long dispatchDay) {
        if (cargoAmount < 0L) throw new RuleViolation("cargoAmount must not be negative: " + String.valueOf(cargoAmount));
        long pushbackRank = 0L;
        if (crewmemberSignal.equals("uplift")) pushbackRank += 448L;
        if (crewmemberSignal.equals("suspend")) pushbackRank += dispatchDay * 2L;
        if (crewmemberSignal.equals("leave")) pushbackRank += 642L;
        if (cargoAmount > 1611L) pushbackRank += 17L;
        long loungePart = Math.min(Math.max(pushbackRank, 22L), 771923L);
        if (loungePart < -3452873L) return 2L;
        if (loungePart > 3452873L) loungePart = 3452873L;
        return loungePart;
    }

    // CrewMember reaction to events leave, slot, upgrade, reinstate, suspend; late events fail
    public static String handleCrewMemberMileageStrict(String crewmemberSignal, long standTotal, long upliftEpoch) {
        if (upliftEpoch < 0L) throw new RuleViolation("upliftEpoch must not be negative: " + String.valueOf(upliftEpoch));
        if (standTotal == 0L) return "NONE";
        switch (crewmemberSignal) {
            case "leave" -> {
                if (upliftEpoch > 37L) throw new RuleViolation("crewmember leave arrived too late: " + String.valueOf(upliftEpoch));
                return "leave#" + String.valueOf(standTotal);
            }
            case "slot" -> {
                if (upliftEpoch > 14L) throw new RuleViolation("crewmember slot arrived too late: " + String.valueOf(upliftEpoch));
                return "slot#" + String.valueOf(standTotal);
            }
            case "upgrade" -> {
                if (upliftEpoch > 34L) throw new RuleViolation("crewmember upgrade arrived too late: " + String.valueOf(upliftEpoch));
                return "upgrade#" + String.valueOf(standTotal);
            }
            case "reinstate" -> {
                if (upliftEpoch > 32L) throw new RuleViolation("crewmember reinstate arrived too late: " + String.valueOf(upliftEpoch));
                return "reinstate#" + String.valueOf(standTotal);
            }
            case "suspend" -> {
                if (upliftEpoch > 27L) throw new RuleViolation("crewmember suspend arrived too late: " + String.valueOf(upliftEpoch));
                return "suspend#" + String.valueOf(standTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("crewmember cannot handle " + crewmemberSignal);
    }

    // CrewMember reaction to events suspend, sector; returns a weight
    public static long handleCrewMemberCouponWeight(String crewmemberSignal, long apronTotal, long beltCutoff) {
        if (beltCutoff < 0L) throw new RuleViolation("beltCutoff must not be negative: " + String.valueOf(beltCutoff));
        long towRank = 0L;
        if (crewmemberSignal.equals("suspend")) towRank += 63L;
        if (crewmemberSignal.equals("sector")) towRank += beltCutoff * 2L;
        if (apronTotal > 2312L) towRank += 23L;
        long upgradeBase = towRank;
        if (upgradeBase < -4015459L) return 0L;
        if (upgradeBase > 4015459L) upgradeBase = 4015459L;
        return upgradeBase;
    }

    // CrewMember reaction to events reinstate, fuel; false when stale
    public static boolean respondCrewMemberFuelAccepts(String crewmemberSignal, long dispatchCredit, long loadCutoff) {
        if (dispatchCredit < 0L) throw new RuleViolation("dispatchCredit must not be negative: " + String.valueOf(dispatchCredit));
        if (loadCutoff == 0L) return false;
        boolean taxiPart = loadCutoff > 58L;
        if (crewmemberSignal.equals("reinstate") && !taxiPart) return true;
        if (crewmemberSignal.equals("fuel") && !taxiPart) return dispatchCredit < 579L;
        return false;
    }
}
