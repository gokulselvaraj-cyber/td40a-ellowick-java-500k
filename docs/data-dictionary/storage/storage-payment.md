# Storage Payment

Finance reconciles the storage payment totals against the ledger at the end of each period.
The storage payment is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| payment no | str | 12 |
| storage ref | str | 12 |
| voyage ref | str | 16 |
| created ts | ts | 26 |
| insured name | str | 60 |
| net amount | dec | 15 |
| effective date | date | 8 |
| currency code | code | 3 |
| broker ref | str | 14 |
| expiry date | date | 8 |
| rate pct | dec | 7 |
| cargo class | code | 4 |
| contact email | str | 80 |
| lien flag | bool | 1 |

Owner: Underwriting team.
