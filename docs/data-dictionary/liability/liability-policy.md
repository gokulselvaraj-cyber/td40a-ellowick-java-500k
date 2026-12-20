# Liability Policy

Underwriting authority limits apply to the liability policy; amounts above the limit go to a referral queue.
Every change to a liability policy is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| policy no | str | 12 |
| liability ref | str | 12 |
| deductible amount | dec | 15 |
| surveyor ref | str | 12 |
| currency code | code | 3 |
| approved flag | bool | 1 |
| updated ts | ts | 26 |
| effective date | date | 8 |
| voyage ref | str | 16 |
| line count | int | 5 |
| created ts | ts | 26 |
| port of loading | str | 5 |

Owner: Reinsurance team.
