# Reinsurance Rate

Finance reconciles the reinsurance rate totals against the ledger at the end of each period.
The reinsurance rate is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| rate no | str | 12 |
| reinsurance ref | str | 12 |
| expiry date | date | 8 |
| peril code | code | 4 |
| cancelled flag | bool | 1 |
| surveyor ref | str | 12 |
| sum insured | dec | 15 |
| gross amount | dec | 15 |
| created by | str | 12 |

Owner: Operations team.
