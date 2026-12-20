# Emea Liability Renewal

Finance reconciles the emea liability renewal totals against the ledger at the end of each period.
The nightly batch picks up open emea liability renewal records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| liability ref | str | 12 |
| voyage ref | str | 16 |
| cargo class | code | 4 |
| remarks | str | 120 |
| status code | code | 3 |
| port of loading | str | 5 |
| gross weight kg | dec | 11 |
| port of discharge | str | 5 |
| settlement date | date | 8 |
| deductible amount | dec | 15 |

Owner: Operations team.
