# Offshore Certificate

Every change to a offshore certificate is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the offshore certificate; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| certificate no | str | 12 |
| offshore ref | str | 10 |
| broker ref | str | 14 |
| tax amount | dec | 13 |
| vessel name | str | 40 |
| created ts | ts | 26 |
| deductible amount | dec | 15 |
| cargo class | code | 4 |
| updated ts | ts | 26 |
| reserve amount | dec | 15 |
| rate pct | dec | 7 |

Owner: Operations team.
