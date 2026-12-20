# Emea Marine Commission

The emea marine commission is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea marine commission is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| commission no | str | 12 |
| marine ref | str | 10 |
| priority | int | 3 |
| status code | code | 3 |
| port of discharge | str | 5 |
| created ts | ts | 26 |
| effective date | date | 8 |
| cancelled flag | bool | 1 |
| reserve amount | dec | 15 |

Owner: Finance team.
