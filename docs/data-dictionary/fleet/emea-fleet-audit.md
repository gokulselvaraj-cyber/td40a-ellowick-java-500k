# Emea Fleet Audit

Every change to a emea fleet audit is written to the audit table with the user id and a timestamp.
The emea fleet audit is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| audit no | str | 12 |
| fleet ref | str | 10 |
| currency code | code | 3 |
| quantity | int | 9 |
| insured name | str | 60 |
| settlement date | date | 8 |
| cargo class | code | 4 |
| priority | int | 3 |
| container count | int | 5 |
| remarks | str | 120 |
| country code | code | 2 |
| voyage ref | str | 16 |
| tax amount | dec | 13 |

Owner: Operations team.
