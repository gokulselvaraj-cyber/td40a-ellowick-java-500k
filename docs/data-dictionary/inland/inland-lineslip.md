# Inland Lineslip

The nightly batch picks up open inland lineslip records and carries them into the bordereau extract.
The inland lineslip is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| lineslip no | str | 12 |
| inland ref | str | 12 |
| approved flag | bool | 1 |
| priority | int | 3 |
| broker ref | str | 14 |
| status code | code | 3 |
| cancelled flag | bool | 1 |
| line count | int | 5 |
| net amount | dec | 15 |

Owner: Finance team.
