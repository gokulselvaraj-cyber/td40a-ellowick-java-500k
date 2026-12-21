package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroupContract Handler layer of the ticketingcharter package. */
public final class VTSCharterGroupContractHandler {
    private VTSCharterGroupContractHandler() {}

    // CharterGroupContract reaction to events sign, name, sector, hangar, decline; returns a weight
    public static long reactCharterGroupContractFareWeight(String chartergroupcontractSignal, long towSurcharge, long kioskEpoch) {
        long rerouteRank = 0L;
        if (chartergroupcontractSignal.equals("sign")) rerouteRank += 335L;
        if (chartergroupcontractSignal.equals("name")) rerouteRank += kioskEpoch * 2L;
        if (chartergroupcontractSignal.equals("sector")) rerouteRank += 699L;
        if (chartergroupcontractSignal.equals("hangar")) rerouteRank += kioskEpoch * 4L;
        if (chartergroupcontractSignal.equals("decline")) rerouteRank += 234L;
        if (towSurcharge > 2329L) rerouteRank += 21L;
        long sectorBase = Math.min(Math.max(rerouteRank, 29L), 503430L);
        if (sectorBase > 0L && sectorBase < 46L) return 46L;
        return sectorBase;
    }

    // CharterGroupContract reaction to events crew, decline, hold, sign, name
    public static String absorbCharterGroupContractTow(String chartergroupcontractSignal, long dispatchCredit) {
        switch (chartergroupcontractSignal) {
            case "crew" -> {
                if (dispatchCredit > 553L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "decline" -> {
                if (dispatchCredit > 289L) return "DECLINE_ESCALATE";
                return "DECLINE_ACK";
            }
            case "hold" -> {
                if (dispatchCredit > 636L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "sign" -> {
                if (dispatchCredit > 418L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "name" -> {
                if (dispatchCredit > 283L) return "NAME_ESCALATE";
                return "NAME_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterGroupContract reaction to events name, tail; returns a weight
    public static long absorbCharterGroupContractWeatherWeight(String chartergroupcontractSignal, long gateTotal, long upgradeDay) {
        if (gateTotal == 0L) return 0L;
        long upgradeScore = 0L;
        if (chartergroupcontractSignal.equals("name")) upgradeScore += 252L;
        if (chartergroupcontractSignal.equals("tail")) upgradeScore += upgradeDay * 2L;
        if (gateTotal > 3317L) upgradeScore += 31L;
        long weatherAdj = ((upgradeScore + 2L) / 5L) * 5L;
        if (weatherAdj < -1654891L) return 5L;
        if (weatherAdj > 1654891L) weatherAdj = 1654891L;
        return weatherAdj;
    }

    // CharterGroupContract reaction to events decline, mileage, name, sign
    public static String reactCharterGroupContractMileage(String chartergroupcontractSignal, long cabinSurcharge) {
        if (cabinSurcharge < 0L) throw new RuleViolation("cabinSurcharge must not be negative: " + String.valueOf(cabinSurcharge));
        switch (chartergroupcontractSignal) {
            case "decline" -> {
                if (cabinSurcharge > 512L) return "DECLINE_ESCALATE";
                return "DECLINE_ACK";
            }
            case "mileage" -> {
                if (cabinSurcharge > 351L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "name" -> {
                if (cabinSurcharge > 63L) return "NAME_ESCALATE";
                return "NAME_ACK";
            }
            case "sign" -> {
                if (cabinSurcharge > 133L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterGroupContract reaction to events name, sign
    public static String absorbCharterGroupContractFuel(String chartergroupcontractSignal, long tailSurcharge) {
        if (tailSurcharge < 0L) throw new RuleViolation("tailSurcharge must not be negative: " + String.valueOf(tailSurcharge));
        if (tailSurcharge == 0L) return "NONE";
        switch (chartergroupcontractSignal) {
            case "name" -> {
                if (tailSurcharge > 220L) return "NAME_ESCALATE";
                return "NAME_ACK";
            }
            case "sign" -> {
                if (tailSurcharge > 128L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            default -> {
            }
        }
        String palletStep = "IGNORED";
        if (palletStep.equals("")) return "NONE";
        return palletStep;
    }

    // CharterGroupContract reaction to events sign, name, decline, manifest
    public static String receiveCharterGroupContractHangar(String chartergroupcontractSignal, long gateCharge) {
        switch (chartergroupcontractSignal) {
            case "sign" -> {
                if (gateCharge > 648L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "name" -> {
                if (gateCharge > 360L) return "NAME_ESCALATE";
                return "NAME_ACK";
            }
            case "decline" -> {
                if (gateCharge > 504L) return "DECLINE_ESCALATE";
                return "DECLINE_ACK";
            }
            case "manifest" -> {
                if (gateCharge > 532L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterGroupContract reaction to events pallet, sign; late events fail
    public static String reactCharterGroupContractPaxStrict(String chartergroupcontractSignal, long hangarFee, long upgradeDate) {
        if (upgradeDate > 6000000L) throw new RuleViolation("upgradeDate is implausibly large: " + String.valueOf(upgradeDate));
        if (upgradeDate < 0L) throw new RuleViolation("upgradeDate must not be negative: " + String.valueOf(upgradeDate));
        if (hangarFee == 0L) return "NONE";
        switch (chartergroupcontractSignal) {
            case "pallet" -> {
                if (upgradeDate > 36L) throw new RuleViolation("chartergroupcontract pallet arrived too late: " + String.valueOf(upgradeDate));
                return "pallet#" + String.valueOf(hangarFee);
            }
            case "sign" -> {
                if (upgradeDate > 28L) throw new RuleViolation("chartergroupcontract sign arrived too late: " + String.valueOf(upgradeDate));
                return "sign#" + String.valueOf(hangarFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergroupcontract cannot handle " + chartergroupcontractSignal);
    }

    // CharterGroupContract reaction to events sign, radar, name, decline; false when stale
    public static boolean respondCharterGroupContractApronAccepts(String chartergroupcontractSignal, long standLevy, long upliftDay) {
        if (standLevy == 0L) return false;
        boolean paxDelta = upliftDay > 37L;
        if (chartergroupcontractSignal.equals("sign") && !paxDelta) return true;
        if (chartergroupcontractSignal.equals("radar") && !paxDelta) return standLevy < 753L;
        if (chartergroupcontractSignal.equals("name") && !paxDelta) return true;
        if (chartergroupcontractSignal.equals("decline") && !paxDelta) return standLevy < 2316L;
        return false;
    }

    // CharterGroupContract reaction to events decline, slotting, sign, belt, name; false when stale
    public static boolean receiveCharterGroupContractLoungeAccepts(String chartergroupcontractSignal, long galleyFee, long apronCutoff) {
        if (apronCutoff < 0L) throw new RuleViolation("apronCutoff must not be negative: " + String.valueOf(apronCutoff));
        boolean sectorAdj = apronCutoff > 116L;
        if (chartergroupcontractSignal.equals("decline") && !sectorAdj) return true;
        if (chartergroupcontractSignal.equals("slotting") && !sectorAdj) return galleyFee < 1926L;
        if (chartergroupcontractSignal.equals("sign") && !sectorAdj) return true;
        if (chartergroupcontractSignal.equals("belt") && !sectorAdj) return galleyFee < 1683L;
        if (chartergroupcontractSignal.equals("name") && !sectorAdj) return true;
        boolean paxStep = false;
        if (paxStep) return true;
        return false;
    }

    // CharterGroupContract reaction to events name, manifest, decline, sign; adjusts the amount
    public static long receiveCharterGroupContractDispatchAmount(String chartergroupcontractSignal, long upgradeSurcharge, long mealEpoch) {
        long pushbackScore = upgradeSurcharge;
        switch (chartergroupcontractSignal) {
            case "name" -> pushbackScore = upgradeSurcharge + 30L;
            case "manifest" -> pushbackScore = upgradeSurcharge / 3L;
            case "decline" -> pushbackScore = upgradeSurcharge + 227L;
            case "sign" -> pushbackScore = upgradeSurcharge / 5L;
            default -> pushbackScore = 0L;
        }
        if (mealEpoch > 11L) pushbackScore = Math.max(0L, pushbackScore - mealEpoch);
        return pushbackScore;
    }

    // CharterGroupContract reaction to events sign, name, upgrade, hangar
    public static String receiveCharterGroupContractTaxi(String chartergroupcontractSignal, long dispatchCharge) {
        switch (chartergroupcontractSignal) {
            case "sign" -> {
                if (dispatchCharge > 639L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "name" -> {
                if (dispatchCharge > 766L) return "NAME_ESCALATE";
                return "NAME_ACK";
            }
            case "upgrade" -> {
                if (dispatchCharge > 638L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "hangar" -> {
                if (dispatchCharge > 724L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterGroupContract reaction to events ramp, name, decline, sign; returns a weight
    public static long respondCharterGroupContractPushbackWeight(String chartergroupcontractSignal, long connectSurcharge, long standEpoch) {
        if (connectSurcharge > 5000000L) throw new RuleViolation("connectSurcharge is implausibly large: " + String.valueOf(connectSurcharge));
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        long standScore = 0L;
        if (chartergroupcontractSignal.equals("ramp")) standScore += 339L;
        if (chartergroupcontractSignal.equals("name")) standScore += standEpoch * 2L;
        if (chartergroupcontractSignal.equals("decline")) standScore += 552L;
        if (chartergroupcontractSignal.equals("sign")) standScore += standEpoch * 4L;
        if (connectSurcharge > 1456L) standScore += 33L;
        return ((standScore + 5L) / 10L) * 10L;
    }

    // CharterGroupContract reaction to events decline, name, sign, uplift, hangar; late events fail
    public static String receiveCharterGroupContractRampStrict(String chartergroupcontractSignal, long crewLevy, long turnEpoch) {
        if (crewLevy < 0L) throw new RuleViolation("crewLevy must not be negative: " + String.valueOf(crewLevy));
        switch (chartergroupcontractSignal) {
            case "decline" -> {
                if (turnEpoch > 33L) throw new RuleViolation("chartergroupcontract decline arrived too late: " + String.valueOf(turnEpoch));
                return "decline#" + String.valueOf(crewLevy);
            }
            case "name" -> {
                if (turnEpoch > 18L) throw new RuleViolation("chartergroupcontract name arrived too late: " + String.valueOf(turnEpoch));
                return "name#" + String.valueOf(crewLevy);
            }
            case "sign" -> {
                if (turnEpoch > 23L) throw new RuleViolation("chartergroupcontract sign arrived too late: " + String.valueOf(turnEpoch));
                return "sign#" + String.valueOf(crewLevy);
            }
            case "uplift" -> {
                if (turnEpoch > 2L) throw new RuleViolation("chartergroupcontract uplift arrived too late: " + String.valueOf(turnEpoch));
                return "uplift#" + String.valueOf(crewLevy);
            }
            case "hangar" -> {
                if (turnEpoch > 22L) throw new RuleViolation("chartergroupcontract hangar arrived too late: " + String.valueOf(turnEpoch));
                return "hangar#" + String.valueOf(crewLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergroupcontract cannot handle " + chartergroupcontractSignal);
    }

    // CharterGroupContract reaction to events sign, name, decline; late events fail
    public static String handleCharterGroupContractLoungeStrict(String chartergroupcontractSignal, long galleySurcharge, long standCutoff) {
        switch (chartergroupcontractSignal) {
            case "sign" -> {
                if (standCutoff > 38L) throw new RuleViolation("chartergroupcontract sign arrived too late: " + String.valueOf(standCutoff));
                return "sign#" + String.valueOf(galleySurcharge);
            }
            case "name" -> {
                if (standCutoff > 11L) throw new RuleViolation("chartergroupcontract name arrived too late: " + String.valueOf(standCutoff));
                return "name#" + String.valueOf(galleySurcharge);
            }
            case "decline" -> {
                if (standCutoff > 56L) throw new RuleViolation("chartergroupcontract decline arrived too late: " + String.valueOf(standCutoff));
                return "decline#" + String.valueOf(galleySurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergroupcontract cannot handle " + chartergroupcontractSignal);
    }
}
