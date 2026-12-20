# Fleet Route

Finance reconciles the fleet route totals against the ledger at the end of each period.
The nightly batch picks up open fleet route records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| route no | str | 12 |
| fleet ref | str | 12 |
| quantity | int | 9 |
| treaty ref | str | 12 |
| broker ref | str | 14 |
| deductible amount | dec | 15 |
| sum insured | dec | 15 |
| contact email | str | 80 |
| tax amount | dec | 13 |

Owner: Claims team.
