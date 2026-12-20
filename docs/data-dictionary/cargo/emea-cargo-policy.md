# Emea Cargo Policy

Finance reconciles the emea cargo policy totals against the ledger at the end of each period.
Every change to a emea cargo policy is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| policy no | str | 12 |
| cargo ref | str | 10 |
| surveyor ref | str | 12 |
| settlement date | date | 8 |
| deductible amount | dec | 15 |
| line count | int | 5 |
| approved flag | bool | 1 |
| created by | str | 12 |
| gross weight kg | dec | 11 |

Owner: Claims team.
