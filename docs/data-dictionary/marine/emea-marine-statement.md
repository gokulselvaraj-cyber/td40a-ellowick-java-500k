# Emea Marine Statement

The emea marine statement is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea marine statement is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| marine ref | str | 16 |
| surveyor ref | str | 12 |
| rate pct | dec | 7 |
| currency code | code | 3 |
| quantity | int | 9 |
| created by | str | 12 |
| priority | int | 3 |
| tax amount | dec | 13 |
| settlement date | date | 8 |

Owner: Underwriting team.
