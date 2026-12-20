# Liability Document

Every change to a liability document is written to the audit table with the user id and a timestamp.
Finance reconciles the liability document totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| document no | str | 12 |
| liability ref | str | 10 |
| reserve amount | dec | 15 |
| port of loading | str | 5 |
| treaty ref | str | 12 |
| country code | code | 2 |
| contact email | str | 80 |
| remarks | str | 120 |
| approved flag | bool | 1 |
| settlement date | date | 8 |

Owner: Finance team.
