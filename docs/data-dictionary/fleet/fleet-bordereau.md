# Fleet Bordereau

Every change to a fleet bordereau is written to the audit table with the user id and a timestamp.
Every change to a fleet bordereau is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| fleet ref | str | 10 |
| peril code | code | 4 |
| contact email | str | 80 |
| priority | int | 3 |
| gross weight kg | dec | 11 |
| status code | code | 3 |
| net amount | dec | 15 |
| insured name | str | 60 |
| voyage ref | str | 16 |
| container count | int | 5 |
| updated ts | ts | 26 |
| port of discharge | str | 5 |
| quantity | int | 9 |

Owner: Reinsurance team.
