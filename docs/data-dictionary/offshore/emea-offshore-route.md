# Emea Offshore Route

Underwriting authority limits apply to the emea offshore route; amounts above the limit go to a referral queue.
Every change to a emea offshore route is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| route no | str | 12 |
| offshore ref | str | 12 |
| vessel name | str | 40 |
| tax amount | dec | 13 |
| approved flag | bool | 1 |
| sum insured | dec | 15 |
| remarks | str | 120 |
| expiry date | date | 8 |
| reserve amount | dec | 15 |
| treaty ref | str | 12 |
| created ts | ts | 26 |
| cargo class | code | 4 |

Owner: Operations team.
