# Cargo Coverage

The cargo coverage is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the cargo coverage totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| cargo ref | str | 16 |
| contact email | str | 80 |
| vessel name | str | 40 |
| container count | int | 5 |
| lien flag | bool | 1 |
| insured name | str | 60 |
| remarks | str | 120 |
| gross amount | dec | 15 |
| approved flag | bool | 1 |
| currency code | code | 3 |
| created by | str | 12 |
| expiry date | date | 8 |

Owner: Finance team.
