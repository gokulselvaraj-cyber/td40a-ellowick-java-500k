# Emea Cargo Referral

The emea cargo referral is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea cargo referral is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| cargo ref | str | 16 |
| approved flag | bool | 1 |
| updated ts | ts | 26 |
| settlement date | date | 8 |
| port of loading | str | 5 |
| created ts | ts | 26 |
| expiry date | date | 8 |
| currency code | code | 3 |
| tax amount | dec | 13 |

Owner: Reinsurance team.
