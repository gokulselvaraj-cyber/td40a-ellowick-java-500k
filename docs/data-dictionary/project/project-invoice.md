# Project Invoice

The project invoice is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open project invoice records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| invoice no | str | 12 |
| project ref | str | 16 |
| surveyor ref | str | 12 |
| net amount | dec | 15 |
| tax amount | dec | 13 |
| voyage ref | str | 16 |
| quantity | int | 9 |
| port of loading | str | 5 |
| created ts | ts | 26 |
| effective date | date | 8 |
| contact email | str | 80 |
| rate pct | dec | 7 |

Owner: Reinsurance team.
