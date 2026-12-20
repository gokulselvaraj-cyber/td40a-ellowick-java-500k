# Project Depot

The nightly batch picks up open project depot records and carries them into the bordereau extract.
The project depot is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| project ref | str | 16 |
| approved flag | bool | 1 |
| net amount | dec | 15 |
| reserve amount | dec | 15 |
| peril code | code | 4 |
| voyage ref | str | 16 |
| gross amount | dec | 15 |
| updated ts | ts | 26 |

Owner: Underwriting team.
