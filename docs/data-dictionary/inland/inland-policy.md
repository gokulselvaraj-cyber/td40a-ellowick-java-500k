# Inland Policy

Every change to a inland policy is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the inland policy; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| policy no | str | 12 |
| inland ref | str | 10 |
| peril code | code | 4 |
| treaty ref | str | 12 |
| created by | str | 12 |
| surveyor ref | str | 12 |
| quantity | int | 9 |
| deductible amount | dec | 15 |
| cargo class | code | 4 |

Owner: Claims team.
