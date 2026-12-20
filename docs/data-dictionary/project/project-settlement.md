# Project Settlement

The nightly batch picks up open project settlement records and carries them into the bordereau extract.
The project settlement is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| settlement no | str | 12 |
| project ref | str | 16 |
| surveyor ref | str | 12 |
| sum insured | dec | 15 |
| created ts | ts | 26 |
| deductible amount | dec | 15 |
| voyage ref | str | 16 |
| currency code | code | 3 |
| gross weight kg | dec | 11 |
| gross amount | dec | 15 |

Owner: Reinsurance team.
