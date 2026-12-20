# Storage Retrocession

Underwriting authority limits apply to the storage retrocession; amounts above the limit go to a referral queue.
Finance reconciles the storage retrocession totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| retrocession no | str | 12 |
| storage ref | str | 10 |
| vessel name | str | 40 |
| broker ref | str | 14 |
| quantity | int | 9 |
| updated ts | ts | 26 |
| created by | str | 12 |
| lien flag | bool | 1 |
| cargo class | code | 4 |
| created ts | ts | 26 |
| treaty ref | str | 12 |

Owner: Claims team.
