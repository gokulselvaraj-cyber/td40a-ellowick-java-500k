# Emea Broker Surveyor

The emea broker surveyor is created when the broker binds cover and is closed once the final settlement is posted.
The emea broker surveyor is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| surveyor no | str | 12 |
| broker ref | str | 16 |
| net amount | dec | 15 |
| updated ts | ts | 26 |
| priority | int | 3 |
| cancelled flag | bool | 1 |
| cargo class | code | 4 |
| vessel name | str | 40 |
| status code | code | 3 |
| created by | str | 12 |
| country code | code | 2 |
| settlement date | date | 8 |

Owner: Finance team.
