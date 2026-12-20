# Storage Incident

The nightly batch picks up open storage incident records and carries them into the bordereau extract.
The nightly batch picks up open storage incident records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| incident no | str | 12 |
| storage ref | str | 16 |
| insured name | str | 60 |
| tax amount | dec | 13 |
| approved flag | bool | 1 |
| created by | str | 12 |
| rate pct | dec | 7 |
| quantity | int | 9 |
| peril code | code | 4 |
| treaty ref | str | 12 |
| status code | code | 3 |
| created ts | ts | 26 |
| deductible amount | dec | 15 |

Owner: Finance team.
