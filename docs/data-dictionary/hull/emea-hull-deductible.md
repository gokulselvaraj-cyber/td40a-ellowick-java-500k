# Emea Hull Deductible

Finance reconciles the emea hull deductible totals against the ledger at the end of each period.
The nightly batch picks up open emea hull deductible records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| deductible no | str | 12 |
| hull ref | str | 12 |
| priority | int | 3 |
| expiry date | date | 8 |
| contact email | str | 80 |
| net amount | dec | 15 |
| voyage ref | str | 16 |
| container count | int | 5 |
| line count | int | 5 |
| deductible amount | dec | 15 |

Owner: Operations team.
