# Emea Broker Payment

The emea broker payment is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the emea broker payment totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| payment no | str | 12 |
| broker ref | str | 10 |
| status code | code | 3 |
| cancelled flag | bool | 1 |
| deductible amount | dec | 15 |
| priority | int | 3 |
| treaty ref | str | 12 |
| currency code | code | 3 |
| line count | int | 5 |
| effective date | date | 8 |
| gross amount | dec | 15 |
| created by | str | 12 |

Owner: Operations team.
