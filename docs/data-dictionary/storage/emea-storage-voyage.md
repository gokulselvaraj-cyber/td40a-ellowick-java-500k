# Emea Storage Voyage

Finance reconciles the emea storage voyage totals against the ledger at the end of each period.
The emea storage voyage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| storage ref | str | 10 |
| updated ts | ts | 26 |
| country code | code | 2 |
| vessel name | str | 40 |
| container count | int | 5 |
| voyage ref | str | 16 |
| rate pct | dec | 7 |
| created ts | ts | 26 |
| gross amount | dec | 15 |
| effective date | date | 8 |
| port of discharge | str | 5 |
| tax amount | dec | 13 |

Owner: Reinsurance team.
