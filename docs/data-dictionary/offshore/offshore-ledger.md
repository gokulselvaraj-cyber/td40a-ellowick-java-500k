# Offshore Ledger

Finance reconciles the offshore ledger totals against the ledger at the end of each period.
The offshore ledger is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| ledger no | str | 12 |
| offshore ref | str | 10 |
| lien flag | bool | 1 |
| deductible amount | dec | 15 |
| reserve amount | dec | 15 |
| cargo class | code | 4 |
| container count | int | 5 |
| broker ref | str | 14 |
| updated ts | ts | 26 |
| priority | int | 3 |
| insured name | str | 60 |

Owner: Underwriting team.
