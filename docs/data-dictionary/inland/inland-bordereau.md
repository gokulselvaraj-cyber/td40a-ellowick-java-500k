# Inland Bordereau

The nightly batch picks up open inland bordereau records and carries them into the bordereau extract.
The inland bordereau is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| inland ref | str | 10 |
| gross amount | dec | 15 |
| created ts | ts | 26 |
| sum insured | dec | 15 |
| voyage ref | str | 16 |
| reserve amount | dec | 15 |
| vessel name | str | 40 |
| country code | code | 2 |
| updated ts | ts | 26 |
| tax amount | dec | 13 |
| created by | str | 12 |
| settlement date | date | 8 |

Owner: Reinsurance team.
