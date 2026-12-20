# Emea Reinsurance Premium

Finance reconciles the emea reinsurance premium totals against the ledger at the end of each period.
The emea reinsurance premium is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| reinsurance ref | str | 16 |
| peril code | code | 4 |
| port of loading | str | 5 |
| broker ref | str | 14 |
| approved flag | bool | 1 |
| created by | str | 12 |
| cargo class | code | 4 |
| deductible amount | dec | 15 |

Owner: Operations team.
