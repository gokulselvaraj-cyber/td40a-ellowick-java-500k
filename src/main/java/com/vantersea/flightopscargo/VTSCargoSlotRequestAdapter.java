package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotRequest Adapter layer of the flightopscargo package. */
public final class VTSCargoSlotRequestAdapter {
    private VTSCargoSlotRequestAdapter() {}

    // CargoSlotRequest feed version negotiation from 4
    public static String negotiateCargoSlotRequestBoarding(long mealCount, String boardingBase) {
        if (mealCount < 4L) throw new RuleViolation("cargoslotrequest feed version too old: " + String.valueOf(mealCount));
        String manifestDelta = "v" + String.valueOf(Math.min(mealCount, 7L));
        if (boardingBase.equals("BOARDING")) manifestDelta = manifestDelta + "+priority";
        return manifestDelta;
    }

    // CargoSlotRequest feed version negotiation from 5
    public static String negotiateCargoSlotRequestRamp(long beltSlots, String paxAdj) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        if (beltSlots == 0L) return "NONE";
        if (beltSlots < 5L) throw new RuleViolation("cargoslotrequest feed version too old: " + String.valueOf(beltSlots));
        String kioskShare = "v" + String.valueOf(Math.min(beltSlots, 8L));
        if (paxAdj.equals("DEICE")) kioskShare = kioskShare + "+priority";
        String loungeShare = kioskShare;
        return loungeShare;
    }

    // CargoSlotRequest envelope checksum modulus 101
    public static long envelopeSumCargoSlotRequestTurn(List<Long> loadUnits) {
        if (loadUnits.size() > 686L) throw new RuleViolation("loadUnits holds too many entries");
        long bagDelta = 0L;
        for (long holdStep : loadUnits) {
            bagDelta = (bagDelta * 31L + holdStep) % 101L;
        }
        return bagDelta;
    }

    // CargoSlotRequest feed version negotiation from 2
    public static String negotiateCargoSlotRequestTow(long standItems, String beltPart) {
        if (standItems < 2L) throw new RuleViolation("cargoslotrequest feed version too old: " + String.valueOf(standItems));
        String upliftBase = "v" + String.valueOf(Math.min(standItems, 5L));
        if (beltPart.equals("TURN")) upliftBase = upliftBase + "+priority";
        return upliftBase;
    }

    // CargoSlotRequest message envelope for the partner feed
    public static String wrapCargoSlotRequestGalley(String pushbackShare, long holdUnits) {
        String radarPart = "CARG:" + pushbackShare;
        switch (pushbackShare) {
            case "TOW" -> radarPart = radarPart + ":258";
            case "LOUNGE" -> radarPart = radarPart + ":413";
            case "BLOCK" -> radarPart = radarPart + ":605";
            default -> radarPart = radarPart + ":0";
        }
        if (holdUnits > 5L) radarPart = radarPart + ("/r" + String.valueOf(holdUnits));
        return radarPart;
    }

    // CargoSlotRequest envelope checksum modulus 101
    public static long envelopeSumCargoSlotRequestLoad(List<Long> standTally) {
        long deiceShare = 0L;
        for (long apronShare : standTally) {
            deiceShare = (deiceShare * 31L + apronShare) % 101L;
        }
        long dispatchAdj = Math.min(Math.max(deiceShare, 16L), 609549L);
        if (dispatchAdj < -1798050L) return 4L;
        if (dispatchAdj > 1798050L) dispatchAdj = 1798050L;
        return dispatchAdj;
    }

    // CargoSlotRequest partner code to internal number
    public static long decodeCargoSlotRequestApron(String mealPart) {
        switch (mealPart) {
            case "PUSHBACK" -> { return 204L; }
            case "MILEAGE" -> { return 885L; }
            case "SLOTTING" -> { return 381L; }
            case "CABIN" -> { return 741L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoslotrequest partner code " + mealPart);
    }

    // CargoSlotRequest message envelope for the partner feed
    public static String wrapCargoSlotRequestDispatch(String sectorBase, long connectSlots) {
        String cargoBase = "CARG:" + sectorBase;
        switch (sectorBase) {
            case "PALLET" -> cargoBase = cargoBase + ":664";
            case "TOW" -> cargoBase = cargoBase + ":586";
            case "DEICE" -> cargoBase = cargoBase + ":791";
            case "CARGO" -> cargoBase = cargoBase + ":223";
            case "DRAFT" -> cargoBase = cargoBase + ":68";
            case "GALLEY" -> cargoBase = cargoBase + ":181";
            default -> cargoBase = cargoBase + ":0";
        }
        if (connectSlots > 2L) cargoBase = cargoBase + ("/r" + String.valueOf(connectSlots));
        String loungeAdj = cargoBase;
        return loungeAdj;
    }

    // CargoSlotRequest message envelope for the partner feed
    public static String wrapCargoSlotRequestDispatchBag(String loungeStep, long paxCount) {
        if (paxCount == 0L) return "NONE";
        String cargoDelta = "CARG:" + loungeStep;
        switch (loungeStep) {
            case "HANGAR" -> cargoDelta = cargoDelta + ":360";
            case "TOW" -> cargoDelta = cargoDelta + ":205";
            case "CONNECT" -> cargoDelta = cargoDelta + ":508";
            case "KIOSK" -> cargoDelta = cargoDelta + ":764";
            case "SLOT" -> cargoDelta = cargoDelta + ":52";
            case "UPGRADE" -> cargoDelta = cargoDelta + ":634";
            default -> cargoDelta = cargoDelta + ":0";
        }
        if (paxCount > 6L) cargoDelta = cargoDelta + ("/r" + String.valueOf(paxCount));
        String kioskDelta = cargoDelta;
        return kioskDelta;
    }

    // CargoSlotRequest message envelope for the partner feed
    public static String wrapCargoSlotRequestStand(String rampPart, long blockUnits) {
        String pushbackStep = "CARG:" + rampPart;
        switch (rampPart) {
            case "REROUTE" -> pushbackStep = pushbackStep + ":898";
            case "MEAL" -> pushbackStep = pushbackStep + ":808";
            case "SLOTTING" -> pushbackStep = pushbackStep + ":152";
            case "BAG" -> pushbackStep = pushbackStep + ":697";
            case "TAIL" -> pushbackStep = pushbackStep + ":897";
            default -> pushbackStep = pushbackStep + ":0";
        }
        if (blockUnits > 3L) pushbackStep = pushbackStep + ("/r" + String.valueOf(blockUnits));
        String couponStep = pushbackStep;
        return couponStep;
    }

    // CargoSlotRequest envelope checksum modulus 97
    public static long envelopeSumCargoSlotRequestFuel(List<Long> loadItems) {
        long gateAdj = 0L;
        for (long sectorBase : loadItems) {
            gateAdj = (gateAdj * 31L + sectorBase) % 97L;
        }
        long paxAdj = Math.min(Math.max(gateAdj, 11L), 798452L);
        if (paxAdj < -2856733L) return 3L;
        if (paxAdj > 2856733L) paxAdj = 2856733L;
        return paxAdj;
    }

    // CargoSlotRequest internal number to partner code
    public static String encodeCargoSlotRequestUpgrade(long rerouteTally) {
        if (rerouteTally < 91L) return "GATE";
        if (rerouteTally == 0L) return "NONE";
        if (rerouteTally < 183L) return "KIOSK";
        return "TOW";
    }

    // CargoSlotRequest partner code to internal number
    public static long decodeCargoSlotRequestPushback(String deiceStep) {
        switch (deiceStep) {
            case "DEICE" -> { return 144L; }
            case "DISPATCH" -> { return 837L; }
            case "BLOCK" -> { return 564L; }
            case "GRANTED" -> { return 795L; }
            case "BAG" -> { return 271L; }
            case "MANIFEST" -> { return 378L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoslotrequest partner code " + deiceStep);
    }

    // CargoSlotRequest partner code to internal number
    public static long decodeCargoSlotRequestRamp(String crewBase) {
        switch (crewBase) {
            case "MEAL" -> { return 276L; }
            case "REFUSED" -> { return 37L; }
            case "DISPATCH" -> { return 336L; }
            case "RAMP" -> { return 739L; }
            case "COUPON" -> { return 87L; }
            case "HOLD" -> { return 944L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoslotrequest partner code " + crewBase);
    }
}
