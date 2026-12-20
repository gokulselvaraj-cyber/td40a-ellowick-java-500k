# Emea Inland Endorsement

The emea inland endorsement is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea inland endorsement records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| inland ref | str | 12 |
| expiry date | date | 8 |
| created ts | ts | 26 |
| settlement date | date | 8 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| cargo class | code | 4 |
| insured name | str | 60 |
| sum insured | dec | 15 |
| cancelled flag | bool | 1 |

Owner: Reinsurance team.
