# Emea Liability Port

Finance reconciles the emea liability port totals against the ledger at the end of each period.
Every change to a emea liability port is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| port no | str | 12 |
| liability ref | str | 10 |
| deductible amount | dec | 15 |
| contact email | str | 80 |
| peril code | code | 4 |
| cancelled flag | bool | 1 |
| created by | str | 12 |
| priority | int | 3 |
| approved flag | bool | 1 |
| status code | code | 3 |

Owner: Finance team.
