# Vantersea airline and airport ground operations (fictional test data)

Fictional, generated test data for tooling. Every name, rule and number is invented; no real organisation is described.

Domain: flight operations, crew, baggage and turnaround. Java 21 with no third-party libraries: the few annotations and interfaces the code needs are in this repository.
Data is held in memory; the SQL text in each repository class shows the statement that would run.

## Packages

180 entities in 30 packages under `src/main/java/com/vantersea/`. Each entity has a record with its rules, layer classes (validator, policy, mapper, handler, job, schedule, adapter, audit hook, calculator), a review class, a repository and a service.
Each package has a facade, an API class, event consumers and timers, a nightly review job and a partner client with its sync job.

| Package | Entities |
|---|---|
| `src/main/java/com/vantersea/flightops/` | Flight, Rotation, Aircraft, GateAssignment, DelayEvent, SlotRequest |
| `src/main/java/com/vantersea/crew/` | CrewPairing, CrewMember, DutyRoster, TrainingRecord, RestPeriod, CrewSwap |
| `src/main/java/com/vantersea/baggage/` | BaggageItem, ClaimTicket, Container, TransferBag, LostReport, ScreeningScan |
| `src/main/java/com/vantersea/turnaround/` | TurnaroundTask, FuelOrder, CateringOrder, DeicingJob, PushbackRequest, GroundVehicle |
| `src/main/java/com/vantersea/loyalty/` | FrequentFlyer, MileageAccrual, AwardRedemption, TierReview, PartnerCredit, MemberBenefit |
| `src/main/java/com/vantersea/ticketing/` | Booking, FareQuote, ETicket, SeatMap, AncillarySale, GroupContract |
| `src/main/java/com/vantersea/maintenance/` | WorkPackage, DefectReport, ComponentFit, EngineRun, AirworthinessCheck, HangarSlot |
| `src/main/java/com/vantersea/control/` | FlightPlan, WeatherBrief, AirspaceNotice, DiversionCase, SlotSwap, DutyLog |
| `src/main/java/com/vantersea/lounge/` | LoungeVisit, SpecialAssistance, UnaccompaniedMinor, DeniedBoarding, MealVoucher, ComplaintCase |
| `src/main/java/com/vantersea/revenue/` | RevenueCoupon, CommissionStatement, RefundRequest, CurrencyRate, YieldTarget, InvoiceRun |
| `src/main/java/com/vantersea/flightopscargo/` | CargoFlight, CargoRotation, CargoAircraft, CargoGateAssignment, CargoDelayEvent, CargoSlotRequest |
| `src/main/java/com/vantersea/crewcargo/` | CargoCrewPairing, CargoCrewMember, CargoDutyRoster, CargoTrainingRecord, CargoRestPeriod, CargoCrewSwap |
| `src/main/java/com/vantersea/baggagecargo/` | CargoBaggageItem, CargoClaimTicket, CargoContainer, CargoTransferBag, CargoLostReport, CargoScreeningScan |
| `src/main/java/com/vantersea/turnaroundcargo/` | CargoTurnaroundTask, CargoFuelOrder, CargoCateringOrder, CargoDeicingJob, CargoPushbackRequest, CargoGroundVehicle |
| `src/main/java/com/vantersea/loyaltycargo/` | CargoFrequentFlyer, CargoMileageAccrual, CargoAwardRedemption, CargoTierReview, CargoPartnerCredit, CargoMemberBenefit |
| `src/main/java/com/vantersea/ticketingcargo/` | CargoBooking, CargoFareQuote, CargoETicket, CargoSeatMap, CargoAncillarySale, CargoGroupContract |
| `src/main/java/com/vantersea/maintenancecargo/` | CargoWorkPackage, CargoDefectReport, CargoComponentFit, CargoEngineRun, CargoAirworthinessCheck, CargoHangarSlot |
| `src/main/java/com/vantersea/controlcargo/` | CargoFlightPlan, CargoWeatherBrief, CargoAirspaceNotice, CargoDiversionCase, CargoSlotSwap, CargoDutyLog |
| `src/main/java/com/vantersea/loungecargo/` | CargoLoungeVisit, CargoSpecialAssistance, CargoUnaccompaniedMinor, CargoDeniedBoarding, CargoMealVoucher, CargoComplaintCase |
| `src/main/java/com/vantersea/revenuecargo/` | CargoRevenueCoupon, CargoCommissionStatement, CargoRefundRequest, CargoCurrencyRate, CargoYieldTarget, CargoInvoiceRun |
| `src/main/java/com/vantersea/flightopscharter/` | CharterFlight, CharterRotation, CharterAircraft, CharterGateAssignment, CharterDelayEvent, CharterSlotRequest |
| `src/main/java/com/vantersea/crewcharter/` | CharterCrewPairing, CharterCrewMember, CharterDutyRoster, CharterTrainingRecord, CharterRestPeriod, CharterCrewSwap |
| `src/main/java/com/vantersea/baggagecharter/` | CharterBaggageItem, CharterClaimTicket, CharterContainer, CharterTransferBag, CharterLostReport, CharterScreeningScan |
| `src/main/java/com/vantersea/turnaroundcharter/` | CharterTurnaroundTask, CharterFuelOrder, CharterCateringOrder, CharterDeicingJob, CharterPushbackRequest, CharterGroundVehicle |
| `src/main/java/com/vantersea/loyaltycharter/` | CharterFrequentFlyer, CharterMileageAccrual, CharterAwardRedemption, CharterTierReview, CharterPartnerCredit, CharterMemberBenefit |
| `src/main/java/com/vantersea/ticketingcharter/` | CharterBooking, CharterFareQuote, CharterETicket, CharterSeatMap, CharterAncillarySale, CharterGroupContract |
| `src/main/java/com/vantersea/maintenancecharter/` | CharterWorkPackage, CharterDefectReport, CharterComponentFit, CharterEngineRun, CharterAirworthinessCheck, CharterHangarSlot |
| `src/main/java/com/vantersea/controlcharter/` | CharterFlightPlan, CharterWeatherBrief, CharterAirspaceNotice, CharterDiversionCase, CharterSlotSwap, CharterDutyLog |
| `src/main/java/com/vantersea/loungecharter/` | CharterLoungeVisit, CharterSpecialAssistance, CharterUnaccompaniedMinor, CharterDeniedBoarding, CharterMealVoucher, CharterComplaintCase |
| `src/main/java/com/vantersea/revenuecharter/` | CharterRevenueCoupon, CharterCommissionStatement, CharterRefundRequest, CharterCurrencyRate, CharterYieldTarget, CharterInvoiceRun |

## Other folders

- `src/main/java/com/vantersea/app/` wiring (`VTSPlatform`), process start (`VTSMain`), topics, file watchers and lookup tables.
- `src/main/java/com/vantersea/batch/` one-off programs that nothing starts.
- `src/main/java/com/vantersea/archive/` a ledger class kept in a very deep folder chain.
- `src/test/java/com/vantersea/` two test classes per entity and `VTSAllTests`.
- `platform-contracts/` `Route`, `Consumes`, `Scheduled`, `EventBus`, `RuleViolation`, `TestKit`.
- `web/` JavaScript screen handlers that post to the routes (no web server is included).
- `db/schema.sql` tables, `db/triggers/` PL/pgSQL status triggers, `db/seed/` a reference data load.
- `reference-data/`, `samples/` large export, event log and build report samples.
- `tools/compile.sh` compile in several small javac runs; `tools/reporting/` a small Node report script and its image file.
- `Dockerfile` starts `VTSMain`.

## Build and test

```
sh tools/compile.sh out
java -cp out com.vantersea.app.VTSAllTests
```
