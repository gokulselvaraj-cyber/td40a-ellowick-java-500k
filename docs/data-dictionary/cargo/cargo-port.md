# Cargo Port

Finance reconciles the cargo port totals against the ledger at the end of each period.
Every change to a cargo port is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| port no | str | 12 |
| cargo ref | str | 16 |
| quantity | int | 9 |
| peril code | code | 4 |
| gross amount | dec | 15 |
| port of discharge | str | 5 |
| insured name | str | 60 |
| settlement date | date | 8 |
| treaty ref | str | 12 |
| cargo class | code | 4 |
| broker ref | str | 14 |
| currency code | code | 3 |

Owner: Reinsurance team.
