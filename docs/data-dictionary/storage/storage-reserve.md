# Storage Reserve

Finance reconciles the storage reserve totals against the ledger at the end of each period.
Underwriting authority limits apply to the storage reserve; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| storage ref | str | 16 |
| settlement date | date | 8 |
| remarks | str | 120 |
| currency code | code | 3 |
| sum insured | dec | 15 |
| insured name | str | 60 |
| quantity | int | 9 |
| created ts | ts | 26 |
| gross amount | dec | 15 |
| cargo class | code | 4 |
| approved flag | bool | 1 |

Owner: Claims team.
