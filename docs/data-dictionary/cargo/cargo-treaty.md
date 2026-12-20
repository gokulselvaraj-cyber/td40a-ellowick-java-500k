# Cargo Treaty

Finance reconciles the cargo treaty totals against the ledger at the end of each period.
The cargo treaty is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| cargo ref | str | 10 |
| created ts | ts | 26 |
| effective date | date | 8 |
| voyage ref | str | 16 |
| currency code | code | 3 |
| updated ts | ts | 26 |
| rate pct | dec | 7 |
| reserve amount | dec | 15 |

Owner: Underwriting team.
