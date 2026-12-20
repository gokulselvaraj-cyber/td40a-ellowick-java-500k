# Inland Container

Every change to a inland container is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the inland container; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| inland ref | str | 10 |
| voyage ref | str | 16 |
| deductible amount | dec | 15 |
| cargo class | code | 4 |
| gross amount | dec | 15 |
| created ts | ts | 26 |
| priority | int | 3 |
| cancelled flag | bool | 1 |

Owner: Underwriting team.
