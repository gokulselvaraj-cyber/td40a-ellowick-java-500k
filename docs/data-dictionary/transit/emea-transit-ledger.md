# Emea Transit Ledger

The emea transit ledger is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open emea transit ledger records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| ledger no | str | 12 |
| transit ref | str | 10 |
| gross weight kg | dec | 11 |
| created ts | ts | 26 |
| priority | int | 3 |
| updated ts | ts | 26 |
| status code | code | 3 |
| cancelled flag | bool | 1 |
| deductible amount | dec | 15 |
| currency code | code | 3 |
| effective date | date | 8 |
| treaty ref | str | 12 |
| lien flag | bool | 1 |

Owner: Operations team.
