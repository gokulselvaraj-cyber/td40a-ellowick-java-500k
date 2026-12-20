# Emea Storage Exposure

Every change to a emea storage exposure is written to the audit table with the user id and a timestamp.
The emea storage exposure is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| storage ref | str | 10 |
| gross amount | dec | 15 |
| rate pct | dec | 7 |
| quantity | int | 9 |
| settlement date | date | 8 |
| cancelled flag | bool | 1 |
| port of loading | str | 5 |
| broker ref | str | 14 |
| expiry date | date | 8 |
| created by | str | 12 |
| voyage ref | str | 16 |

Owner: Finance team.
