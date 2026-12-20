# Reinsurance Slip

Finance reconciles the reinsurance slip totals against the ledger at the end of each period.
Every change to a reinsurance slip is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| slip no | str | 12 |
| reinsurance ref | str | 16 |
| gross amount | dec | 15 |
| peril code | code | 4 |
| cargo class | code | 4 |
| contact email | str | 80 |
| reserve amount | dec | 15 |
| vessel name | str | 40 |
| settlement date | date | 8 |
| approved flag | bool | 1 |
| container count | int | 5 |

Owner: Finance team.
