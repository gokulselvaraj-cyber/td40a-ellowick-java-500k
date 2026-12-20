# Offshore Surveyor

Finance reconciles the offshore surveyor totals against the ledger at the end of each period.
The offshore surveyor is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| surveyor no | str | 12 |
| offshore ref | str | 16 |
| line count | int | 5 |
| container count | int | 5 |
| port of discharge | str | 5 |
| created by | str | 12 |
| insured name | str | 60 |
| gross amount | dec | 15 |
| treaty ref | str | 12 |
| cargo class | code | 4 |
| lien flag | bool | 1 |
| reserve amount | dec | 15 |
| deductible amount | dec | 15 |
| expiry date | date | 8 |

Owner: Finance team.
