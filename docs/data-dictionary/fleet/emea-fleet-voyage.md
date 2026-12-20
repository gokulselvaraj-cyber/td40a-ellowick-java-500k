# Emea Fleet Voyage

Every change to a emea fleet voyage is written to the audit table with the user id and a timestamp.
The emea fleet voyage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| fleet ref | str | 16 |
| updated ts | ts | 26 |
| deductible amount | dec | 15 |
| net amount | dec | 15 |
| peril code | code | 4 |
| created ts | ts | 26 |
| priority | int | 3 |
| gross amount | dec | 15 |
| settlement date | date | 8 |
| expiry date | date | 8 |
| tax amount | dec | 13 |
| created by | str | 12 |

Owner: Reinsurance team.
