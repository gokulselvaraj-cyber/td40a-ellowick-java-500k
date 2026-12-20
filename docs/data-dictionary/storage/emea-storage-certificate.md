# Emea Storage Certificate

The emea storage certificate is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea storage certificate; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| certificate no | str | 12 |
| storage ref | str | 16 |
| reserve amount | dec | 15 |
| rate pct | dec | 7 |
| approved flag | bool | 1 |
| quantity | int | 9 |
| vessel name | str | 40 |
| deductible amount | dec | 15 |
| broker ref | str | 14 |
| insured name | str | 60 |
| gross weight kg | dec | 11 |

Owner: Claims team.
