# Emea Cargo Exposure

Every change to a emea cargo exposure is written to the audit table with the user id and a timestamp.
The emea cargo exposure is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| cargo ref | str | 16 |
| port of loading | str | 5 |
| updated ts | ts | 26 |
| currency code | code | 3 |
| expiry date | date | 8 |
| settlement date | date | 8 |
| broker ref | str | 14 |
| quantity | int | 9 |
| net amount | dec | 15 |
| status code | code | 3 |

Owner: Finance team.
