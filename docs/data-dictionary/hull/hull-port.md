# Hull Port

Finance reconciles the hull port totals against the ledger at the end of each period.
The nightly batch picks up open hull port records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| port no | str | 12 |
| hull ref | str | 16 |
| gross amount | dec | 15 |
| currency code | code | 3 |
| cargo class | code | 4 |
| priority | int | 3 |
| treaty ref | str | 12 |
| remarks | str | 120 |
| created ts | ts | 26 |
| rate pct | dec | 7 |
| port of loading | str | 5 |
| broker ref | str | 14 |
| insured name | str | 60 |

Owner: Finance team.
