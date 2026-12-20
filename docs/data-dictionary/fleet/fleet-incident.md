# Fleet Incident

Every change to a fleet incident is written to the audit table with the user id and a timestamp.
Every change to a fleet incident is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| incident no | str | 12 |
| fleet ref | str | 16 |
| insured name | str | 60 |
| created by | str | 12 |
| expiry date | date | 8 |
| updated ts | ts | 26 |
| line count | int | 5 |
| deductible amount | dec | 15 |
| rate pct | dec | 7 |
| country code | code | 2 |
| quantity | int | 9 |

Owner: Claims team.
