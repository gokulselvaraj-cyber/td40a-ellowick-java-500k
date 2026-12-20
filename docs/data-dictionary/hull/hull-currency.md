# Hull Currency

Finance reconciles the hull currency totals against the ledger at the end of each period.
The nightly batch picks up open hull currency records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| hull ref | str | 12 |
| gross amount | dec | 15 |
| effective date | date | 8 |
| voyage ref | str | 16 |
| expiry date | date | 8 |
| quantity | int | 9 |
| gross weight kg | dec | 11 |
| vessel name | str | 40 |
| created ts | ts | 26 |
| created by | str | 12 |
| port of loading | str | 5 |
| cargo class | code | 4 |

Owner: Reinsurance team.
