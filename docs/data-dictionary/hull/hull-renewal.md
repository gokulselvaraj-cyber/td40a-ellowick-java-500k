# Hull Renewal

Finance reconciles the hull renewal totals against the ledger at the end of each period.
The nightly batch picks up open hull renewal records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| hull ref | str | 12 |
| net amount | dec | 15 |
| priority | int | 3 |
| insured name | str | 60 |
| sum insured | dec | 15 |
| settlement date | date | 8 |
| port of discharge | str | 5 |
| cargo class | code | 4 |
| gross amount | dec | 15 |

Owner: Operations team.
