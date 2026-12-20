# Project Salvage

Finance reconciles the project salvage totals against the ledger at the end of each period.
The project salvage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| salvage no | str | 12 |
| project ref | str | 16 |
| sum insured | dec | 15 |
| remarks | str | 120 |
| approved flag | bool | 1 |
| settlement date | date | 8 |
| treaty ref | str | 12 |
| surveyor ref | str | 12 |
| status code | code | 3 |
| contact email | str | 80 |

Owner: Operations team.
