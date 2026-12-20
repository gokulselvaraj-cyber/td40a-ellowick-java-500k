# Emea Reinsurance Audit

Finance reconciles the emea reinsurance audit totals against the ledger at the end of each period.
Every change to a emea reinsurance audit is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| audit no | str | 12 |
| reinsurance ref | str | 16 |
| rate pct | dec | 7 |
| gross amount | dec | 15 |
| sum insured | dec | 15 |
| deductible amount | dec | 15 |
| port of discharge | str | 5 |
| settlement date | date | 8 |
| net amount | dec | 15 |
| broker ref | str | 14 |
| container count | int | 5 |

Owner: Finance team.
