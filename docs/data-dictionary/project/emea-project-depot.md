# Emea Project Depot

Finance reconciles the emea project depot totals against the ledger at the end of each period.
The emea project depot is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| project ref | str | 12 |
| settlement date | date | 8 |
| status code | code | 3 |
| tax amount | dec | 13 |
| created ts | ts | 26 |
| remarks | str | 120 |
| cancelled flag | bool | 1 |
| port of discharge | str | 5 |
| surveyor ref | str | 12 |
| deductible amount | dec | 15 |
| gross weight kg | dec | 11 |

Owner: Finance team.
