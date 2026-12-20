# Liability Instalment

The liability instalment is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open liability instalment records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| liability ref | str | 10 |
| cargo class | code | 4 |
| broker ref | str | 14 |
| remarks | str | 120 |
| port of loading | str | 5 |
| voyage ref | str | 16 |
| effective date | date | 8 |
| created by | str | 12 |
| surveyor ref | str | 12 |
| deductible amount | dec | 15 |
| container count | int | 5 |
| port of discharge | str | 5 |

Owner: Operations team.
