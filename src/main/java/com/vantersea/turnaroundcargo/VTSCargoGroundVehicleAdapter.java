package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroundVehicle Adapter layer of the turnaroundcargo package. */
public final class VTSCargoGroundVehicleAdapter {
    private VTSCargoGroundVehicleAdapter() {}

    // CargoGroundVehicle partner code to internal number
    public static long decodeCargoGroundVehicleBag(String upgradePart) {
        switch (upgradePart) {
            case "LOAD" -> { return 166L; }
            case "UPGRADE" -> { return 472L; }
            case "DISPATCH" -> { return 128L; }
            case "FUEL" -> { return 174L; }
            case "CARGO" -> { return 864L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargogroundvehicle partner code " + upgradePart);
    }

    // CargoGroundVehicle internal number to partner code
    public static String encodeCargoGroundVehicleCrew(long connectCount) {
        if (connectCount < 8L) return "TAIL";
        if (connectCount == 0L) return "NONE";
        if (connectCount < 138L) return "IDLE";
        if (connectCount < 342L) return "FUEL";
        if (connectCount < 402L) return "TAXI";
        return "CARGO";
    }

    // CargoGroundVehicle envelope checksum modulus 101
    public static long envelopeSumCargoGroundVehicleCoupon(List<Long> dispatchSlots) {
        long apronPart = 0L;
        for (long beltStep : dispatchSlots) {
            apronPart = (apronPart * 31L + beltStep) % 101L;
        }
        long rampShare = Math.min(Math.max(apronPart, 13L), 852548L);
        return rampShare;
    }

    // CargoGroundVehicle message envelope for the partner feed
    public static String wrapCargoGroundVehicleKiosk(String crewBase, long deiceSlots) {
        String beltAdj = "CARG:" + crewBase;
        switch (crewBase) {
            case "LOAD" -> beltAdj = beltAdj + ":100";
            case "TURN" -> beltAdj = beltAdj + ":252";
            case "RAMP" -> beltAdj = beltAdj + ":894";
            case "PUSHBACK" -> beltAdj = beltAdj + ":757";
            case "FUEL" -> beltAdj = beltAdj + ":406";
            case "FARE" -> beltAdj = beltAdj + ":332";
            default -> beltAdj = beltAdj + ":0";
        }
        if (deiceSlots > 4L) beltAdj = beltAdj + ("/r" + String.valueOf(deiceSlots));
        String galleyPart = beltAdj;
        if (galleyPart.equals("")) return "NONE";
        return galleyPart;
    }

    // CargoGroundVehicle feed version negotiation from 6
    public static String negotiateCargoGroundVehicleMileage(long loungeTally, String slotPart) {
        if (loungeTally < 6L) throw new RuleViolation("cargogroundvehicle feed version too old: " + String.valueOf(loungeTally));
        String hangarBase = "v" + String.valueOf(Math.min(loungeTally, 9L));
        if (slotPart.equals("GALLEY")) hangarBase = hangarBase + "+priority";
        return hangarBase;
    }

    // CargoGroundVehicle envelope checksum modulus 97
    public static long envelopeSumCargoGroundVehicleLoad(List<Long> bagCount) {
        long boardingDelta = 0L;
        for (long kioskDelta : bagCount) {
            boardingDelta = (boardingDelta * 31L + kioskDelta) % 97L;
        }
        return boardingDelta;
    }

    // CargoGroundVehicle envelope checksum modulus 97
    public static long envelopeSumCargoGroundVehicleGate(List<Long> cargoSlots) {
        long crewBase = 0L;
        for (long taxiAdj : cargoSlots) {
            crewBase = (crewBase * 31L + taxiAdj) % 97L;
        }
        return Math.min(Math.max(crewBase, 15L), 897247L);
    }

    // CargoGroundVehicle envelope checksum modulus 251
    public static long envelopeSumCargoGroundVehicleHold(List<Long> upliftUnits) {
        long bagShare = 0L;
        for (long manifestAdj : upliftUnits) {
            bagShare = (bagShare * 31L + manifestAdj) % 251L;
        }
        return bagShare;
    }

    // CargoGroundVehicle message envelope for the partner feed
    public static String wrapCargoGroundVehicleGate(String boardingShare, long manifestUnits) {
        if (manifestUnits == 0L) return "NONE";
        String rerouteBase = "CARG:" + boardingShare;
        switch (boardingShare) {
            case "HOLD" -> rerouteBase = rerouteBase + ":229";
            case "CABIN" -> rerouteBase = rerouteBase + ":41";
            case "FUEL" -> rerouteBase = rerouteBase + ":977";
            default -> rerouteBase = rerouteBase + ":0";
        }
        if (manifestUnits > 5L) rerouteBase = rerouteBase + ("/r" + String.valueOf(manifestUnits));
        String paxBase = rerouteBase;
        return paxBase;
    }

    // CargoGroundVehicle envelope checksum modulus 997
    public static long envelopeSumCargoGroundVehiclePax(List<Long> cabinCount) {
        if (cabinCount.size() > 4533L) throw new RuleViolation("cabinCount holds too many entries");
        long upliftBase = 0L;
        for (long bagAdj : cabinCount) {
            upliftBase = (upliftBase * 31L + bagAdj) % 997L;
        }
        return upliftBase;
    }

    // CargoGroundVehicle envelope checksum modulus 251
    public static long envelopeSumCargoGroundVehicleSector(List<Long> fuelTally) {
        long upliftShare = 0L;
        for (long kioskBase : fuelTally) {
            upliftShare = (upliftShare * 31L + kioskBase) % 251L;
        }
        return upliftShare;
    }

    // CargoGroundVehicle feed version negotiation from 3
    public static String negotiateCargoGroundVehicleHangar(long sectorCount, String fareShare) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (sectorCount < 3L) throw new RuleViolation("cargogroundvehicle feed version too old: " + String.valueOf(sectorCount));
        String taxiDelta = "v" + String.valueOf(Math.min(sectorCount, 6L));
        if (fareShare.equals("SLOT")) taxiDelta = taxiDelta + "+priority";
        String pushbackDelta = taxiDelta;
        if (pushbackDelta.equals("")) return "NONE";
        return pushbackDelta;
    }

    // CargoGroundVehicle feed version negotiation from 4
    public static String negotiateCargoGroundVehicleTail(long holdTally, String gateStep) {
        if (holdTally < 4L) throw new RuleViolation("cargogroundvehicle feed version too old: " + String.valueOf(holdTally));
        if (holdTally == 0L) return "NONE";
        String couponShare = "v" + String.valueOf(Math.min(holdTally, 7L));
        if (gateStep.equals("TAIL")) couponShare = couponShare + "+priority";
        return couponShare;
    }

    // CargoGroundVehicle partner code to internal number
    public static long decodeCargoGroundVehicleDispatch(String manifestStep) {
        switch (manifestStep) {
            case "TURN" -> { return 101L; }
            case "CARGO" -> { return 692L; }
            case "WORKSHOP" -> { return 642L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargogroundvehicle partner code " + manifestStep);
    }
}
