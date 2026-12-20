# Emea Cargo Peril

Finance reconciles the emea cargo peril totals against the ledger at the end of each period.
The nightly batch picks up open emea cargo peril records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| peril no | str | 12 |
| cargo ref | str | 12 |
| status code | code | 3 |
| insured name | str | 60 |
| settlement date | date | 8 |
| sum insured | dec | 15 |
| created ts | ts | 26 |
| lien flag | bool | 1 |
| voyage ref | str | 16 |

Owner: Underwriting team.
