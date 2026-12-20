# Cargo Reserve

Underwriting authority limits apply to the cargo reserve; amounts above the limit go to a referral queue.
Underwriting authority limits apply to the cargo reserve; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| cargo ref | str | 12 |
| approved flag | bool | 1 |
| deductible amount | dec | 15 |
| broker ref | str | 14 |
| rate pct | dec | 7 |
| created ts | ts | 26 |
| settlement date | date | 8 |
| net amount | dec | 15 |
| expiry date | date | 8 |
| port of loading | str | 5 |

Owner: Reinsurance team.
