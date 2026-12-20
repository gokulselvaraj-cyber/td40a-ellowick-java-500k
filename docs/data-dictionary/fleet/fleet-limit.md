# Fleet Limit

Every change to a fleet limit is written to the audit table with the user id and a timestamp.
The fleet limit is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| fleet ref | str | 16 |
| cargo class | code | 4 |
| insured name | str | 60 |
| treaty ref | str | 12 |
| settlement date | date | 8 |
| country code | code | 2 |
| quantity | int | 9 |
| vessel name | str | 40 |
| port of discharge | str | 5 |
| cancelled flag | bool | 1 |
| lien flag | bool | 1 |
| currency code | code | 3 |

Owner: Underwriting team.
