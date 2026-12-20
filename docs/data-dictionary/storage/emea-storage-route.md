# Emea Storage Route

Underwriting authority limits apply to the emea storage route; amounts above the limit go to a referral queue.
Every change to a emea storage route is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| route no | str | 12 |
| storage ref | str | 10 |
| gross weight kg | dec | 11 |
| gross amount | dec | 15 |
| deductible amount | dec | 15 |
| port of loading | str | 5 |
| treaty ref | str | 12 |
| reserve amount | dec | 15 |
| rate pct | dec | 7 |
| lien flag | bool | 1 |
| broker ref | str | 14 |
| quantity | int | 9 |

Owner: Claims team.
