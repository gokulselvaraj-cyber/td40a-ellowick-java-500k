# Emea Cargo Coverage

Finance reconciles the emea cargo coverage totals against the ledger at the end of each period.
The nightly batch picks up open emea cargo coverage records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| cargo ref | str | 10 |
| gross weight kg | dec | 11 |
| insured name | str | 60 |
| rate pct | dec | 7 |
| updated ts | ts | 26 |
| created ts | ts | 26 |
| broker ref | str | 14 |
| line count | int | 5 |
| container count | int | 5 |
| effective date | date | 8 |
| priority | int | 3 |

Owner: Underwriting team.
