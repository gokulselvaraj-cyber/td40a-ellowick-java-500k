# Marine Warranty

Every change to a marine warranty is written to the audit table with the user id and a timestamp.
The marine warranty is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| warranty no | str | 12 |
| marine ref | str | 10 |
| gross weight kg | dec | 11 |
| broker ref | str | 14 |
| updated ts | ts | 26 |
| cargo class | code | 4 |
| status code | code | 3 |
| settlement date | date | 8 |
| currency code | code | 3 |
| peril code | code | 4 |

Owner: Operations team.
