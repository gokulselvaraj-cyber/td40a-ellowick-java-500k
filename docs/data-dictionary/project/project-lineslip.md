# Project Lineslip

Underwriting authority limits apply to the project lineslip; amounts above the limit go to a referral queue.
Every change to a project lineslip is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| lineslip no | str | 12 |
| project ref | str | 16 |
| cancelled flag | bool | 1 |
| quantity | int | 9 |
| voyage ref | str | 16 |
| treaty ref | str | 12 |
| vessel name | str | 40 |
| port of discharge | str | 5 |
| gross weight kg | dec | 11 |
| broker ref | str | 14 |
| cargo class | code | 4 |
| created ts | ts | 26 |

Owner: Operations team.
