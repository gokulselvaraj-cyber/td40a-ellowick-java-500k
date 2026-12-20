# Liability Incident

Every change to a liability incident is written to the audit table with the user id and a timestamp.
The liability incident is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| incident no | str | 12 |
| liability ref | str | 10 |
| broker ref | str | 14 |
| cargo class | code | 4 |
| treaty ref | str | 12 |
| settlement date | date | 8 |
| expiry date | date | 8 |
| sum insured | dec | 15 |
| created by | str | 12 |
| currency code | code | 3 |
| priority | int | 3 |
| net amount | dec | 15 |

Owner: Finance team.
