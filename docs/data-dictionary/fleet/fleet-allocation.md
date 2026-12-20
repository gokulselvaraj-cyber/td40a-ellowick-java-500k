# Fleet Allocation

The fleet allocation is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the fleet allocation totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| fleet ref | str | 12 |
| effective date | date | 8 |
| cargo class | code | 4 |
| created ts | ts | 26 |
| container count | int | 5 |
| port of discharge | str | 5 |
| settlement date | date | 8 |
| line count | int | 5 |
| updated ts | ts | 26 |

Owner: Underwriting team.
