# Transit Deductible

Every change to a transit deductible is written to the audit table with the user id and a timestamp.
Finance reconciles the transit deductible totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| deductible no | str | 12 |
| transit ref | str | 16 |
| cargo class | code | 4 |
| effective date | date | 8 |
| sum insured | dec | 15 |
| created by | str | 12 |
| country code | code | 2 |
| quantity | int | 9 |
| contact email | str | 80 |
| voyage ref | str | 16 |
| cancelled flag | bool | 1 |

Owner: Reinsurance team.
