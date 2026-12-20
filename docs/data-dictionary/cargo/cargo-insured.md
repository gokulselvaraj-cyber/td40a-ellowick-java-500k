# Cargo Insured

The cargo insured is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the cargo insured totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| insured no | str | 12 |
| cargo ref | str | 16 |
| updated ts | ts | 26 |
| country code | code | 2 |
| vessel name | str | 40 |
| broker ref | str | 14 |
| lien flag | bool | 1 |
| currency code | code | 3 |
| expiry date | date | 8 |
| surveyor ref | str | 12 |
| sum insured | dec | 15 |

Owner: Reinsurance team.
