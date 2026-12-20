# Broker Cession

Finance reconciles the broker cession totals against the ledger at the end of each period.
The broker cession is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| cession no | str | 12 |
| broker ref | str | 10 |
| deductible amount | dec | 15 |
| remarks | str | 120 |
| container count | int | 5 |
| updated ts | ts | 26 |
| created ts | ts | 26 |
| lien flag | bool | 1 |
| cargo class | code | 4 |
| peril code | code | 4 |
| status code | code | 3 |
| effective date | date | 8 |
| quantity | int | 9 |
| vessel name | str | 40 |

Owner: Claims team.
