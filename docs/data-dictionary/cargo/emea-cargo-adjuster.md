# Emea Cargo Adjuster

Underwriting authority limits apply to the emea cargo adjuster; amounts above the limit go to a referral queue.
Every change to a emea cargo adjuster is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| adjuster no | str | 12 |
| cargo ref | str | 12 |
| gross amount | dec | 15 |
| port of loading | str | 5 |
| approved flag | bool | 1 |
| currency code | code | 3 |
| cargo class | code | 4 |
| surveyor ref | str | 12 |
| settlement date | date | 8 |
| contact email | str | 80 |

Owner: Claims team.
