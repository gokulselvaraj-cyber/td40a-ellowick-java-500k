# Marine Depot

Every change to a marine depot is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the marine depot; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| marine ref | str | 16 |
| created by | str | 12 |
| broker ref | str | 14 |
| container count | int | 5 |
| port of loading | str | 5 |
| contact email | str | 80 |
| priority | int | 3 |
| line count | int | 5 |
| port of discharge | str | 5 |
| settlement date | date | 8 |
| vessel name | str | 40 |
| deductible amount | dec | 15 |
| updated ts | ts | 26 |

Owner: Claims team.
