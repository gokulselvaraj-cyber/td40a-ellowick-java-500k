# Emea Cargo Commission

The nightly batch picks up open emea cargo commission records and carries them into the bordereau extract.
The emea cargo commission is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| commission no | str | 12 |
| cargo ref | str | 10 |
| port of loading | str | 5 |
| gross weight kg | dec | 11 |
| net amount | dec | 15 |
| line count | int | 5 |
| settlement date | date | 8 |
| broker ref | str | 14 |
| voyage ref | str | 16 |

Owner: Reinsurance team.
