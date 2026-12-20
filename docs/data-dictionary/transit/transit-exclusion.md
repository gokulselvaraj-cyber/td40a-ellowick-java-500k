# Transit Exclusion

Every change to a transit exclusion is written to the audit table with the user id and a timestamp.
Finance reconciles the transit exclusion totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| exclusion no | str | 12 |
| transit ref | str | 12 |
| status code | code | 3 |
| quantity | int | 9 |
| deductible amount | dec | 15 |
| created by | str | 12 |
| contact email | str | 80 |
| settlement date | date | 8 |
| treaty ref | str | 12 |
| priority | int | 3 |
| net amount | dec | 15 |
| peril code | code | 4 |

Owner: Operations team.
