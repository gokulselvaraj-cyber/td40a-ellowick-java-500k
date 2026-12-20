# Project Allocation

Finance reconciles the project allocation totals against the ledger at the end of each period.
The project allocation is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| project ref | str | 10 |
| updated ts | ts | 26 |
| lien flag | bool | 1 |
| deductible amount | dec | 15 |
| broker ref | str | 14 |
| expiry date | date | 8 |
| insured name | str | 60 |
| contact email | str | 80 |
| line count | int | 5 |
| cancelled flag | bool | 1 |
| port of discharge | str | 5 |
| reserve amount | dec | 15 |

Owner: Finance team.
