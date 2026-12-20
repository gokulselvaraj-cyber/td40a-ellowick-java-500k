# Project Tariff

The nightly batch picks up open project tariff records and carries them into the bordereau extract.
The project tariff is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| project ref | str | 16 |
| peril code | code | 4 |
| surveyor ref | str | 12 |
| line count | int | 5 |
| tax amount | dec | 13 |
| settlement date | date | 8 |
| quantity | int | 9 |
| created by | str | 12 |
| created ts | ts | 26 |
| priority | int | 3 |

Owner: Claims team.
