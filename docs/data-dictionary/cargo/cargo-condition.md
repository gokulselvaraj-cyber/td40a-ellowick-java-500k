# Cargo Condition

The cargo condition is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the cargo condition totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| condition no | str | 12 |
| cargo ref | str | 10 |
| container count | int | 5 |
| created ts | ts | 26 |
| created by | str | 12 |
| sum insured | dec | 15 |
| voyage ref | str | 16 |
| reserve amount | dec | 15 |
| effective date | date | 8 |
| vessel name | str | 40 |
| lien flag | bool | 1 |
| expiry date | date | 8 |
| quantity | int | 9 |
| approved flag | bool | 1 |

Owner: Claims team.
