# Reinsurance Inspection

The nightly batch picks up open reinsurance inspection records and carries them into the bordereau extract.
The reinsurance inspection is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| reinsurance ref | str | 12 |
| status code | code | 3 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| lien flag | bool | 1 |
| created by | str | 12 |
| surveyor ref | str | 12 |
| port of loading | str | 5 |
| reserve amount | dec | 15 |
| created ts | ts | 26 |
| broker ref | str | 14 |
| net amount | dec | 15 |
| effective date | date | 8 |

Owner: Underwriting team.
