# Fleet Binder

Finance reconciles the fleet binder totals against the ledger at the end of each period.
Every change to a fleet binder is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| binder no | str | 12 |
| fleet ref | str | 16 |
| quantity | int | 9 |
| settlement date | date | 8 |
| sum insured | dec | 15 |
| broker ref | str | 14 |
| line count | int | 5 |
| deductible amount | dec | 15 |
| voyage ref | str | 16 |
| tax amount | dec | 13 |

Owner: Finance team.
