# Cargo Document

Finance reconciles the cargo document totals against the ledger at the end of each period.
The nightly batch picks up open cargo document records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| document no | str | 12 |
| cargo ref | str | 12 |
| voyage ref | str | 16 |
| created by | str | 12 |
| currency code | code | 3 |
| contact email | str | 80 |
| net amount | dec | 15 |
| line count | int | 5 |
| reserve amount | dec | 15 |
| effective date | date | 8 |
| insured name | str | 60 |
| gross amount | dec | 15 |
| updated ts | ts | 26 |

Owner: Operations team.
