# Broker Accumulation

Finance reconciles the broker accumulation totals against the ledger at the end of each period.
The nightly batch picks up open broker accumulation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| broker ref | str | 10 |
| container count | int | 5 |
| deductible amount | dec | 15 |
| cargo class | code | 4 |
| status code | code | 3 |
| settlement date | date | 8 |
| expiry date | date | 8 |
| voyage ref | str | 16 |
| line count | int | 5 |

Owner: Underwriting team.
