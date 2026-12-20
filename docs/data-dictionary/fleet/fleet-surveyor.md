# Fleet Surveyor

Every change to a fleet surveyor is written to the audit table with the user id and a timestamp.
The fleet surveyor is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| surveyor no | str | 12 |
| fleet ref | str | 12 |
| sum insured | dec | 15 |
| settlement date | date | 8 |
| vessel name | str | 40 |
| priority | int | 3 |
| contact email | str | 80 |
| created ts | ts | 26 |
| container count | int | 5 |
| currency code | code | 3 |
| port of loading | str | 5 |

Owner: Finance team.
