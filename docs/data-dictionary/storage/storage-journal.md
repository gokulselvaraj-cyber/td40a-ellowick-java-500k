# Storage Journal

Finance reconciles the storage journal totals against the ledger at the end of each period.
Finance reconciles the storage journal totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| journal no | str | 12 |
| storage ref | str | 10 |
| settlement date | date | 8 |
| approved flag | bool | 1 |
| remarks | str | 120 |
| lien flag | bool | 1 |
| port of loading | str | 5 |
| gross amount | dec | 15 |
| cargo class | code | 4 |
| insured name | str | 60 |
| status code | code | 3 |
| surveyor ref | str | 12 |

Owner: Operations team.
