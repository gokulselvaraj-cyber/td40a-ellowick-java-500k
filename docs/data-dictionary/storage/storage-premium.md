# Storage Premium

Finance reconciles the storage premium totals against the ledger at the end of each period.
Every change to a storage premium is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| storage ref | str | 16 |
| remarks | str | 120 |
| quantity | int | 9 |
| gross weight kg | dec | 11 |
| container count | int | 5 |
| deductible amount | dec | 15 |
| port of discharge | str | 5 |
| broker ref | str | 14 |
| currency code | code | 3 |
| cancelled flag | bool | 1 |

Owner: Operations team.
