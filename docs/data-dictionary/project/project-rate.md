# Project Rate

Underwriting authority limits apply to the project rate; amounts above the limit go to a referral queue.
Every change to a project rate is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| rate no | str | 12 |
| project ref | str | 16 |
| port of loading | str | 5 |
| gross weight kg | dec | 11 |
| voyage ref | str | 16 |
| status code | code | 3 |
| net amount | dec | 15 |
| cancelled flag | bool | 1 |
| created by | str | 12 |
| peril code | code | 4 |
| broker ref | str | 14 |

Owner: Operations team.
