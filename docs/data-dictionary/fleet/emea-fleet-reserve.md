# Emea Fleet Reserve

The emea fleet reserve is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea fleet reserve records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| fleet ref | str | 12 |
| created by | str | 12 |
| net amount | dec | 15 |
| settlement date | date | 8 |
| broker ref | str | 14 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| gross weight kg | dec | 11 |
| created ts | ts | 26 |
| reserve amount | dec | 15 |
| cancelled flag | bool | 1 |
| effective date | date | 8 |
| insured name | str | 60 |

Owner: Finance team.
