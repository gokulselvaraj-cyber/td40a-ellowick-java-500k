# Hull Slip

Finance reconciles the hull slip totals against the ledger at the end of each period.
The nightly batch picks up open hull slip records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| slip no | str | 12 |
| hull ref | str | 12 |
| peril code | code | 4 |
| line count | int | 5 |
| approved flag | bool | 1 |
| container count | int | 5 |
| gross amount | dec | 15 |
| quantity | int | 9 |
| rate pct | dec | 7 |
| gross weight kg | dec | 11 |
| cancelled flag | bool | 1 |
| treaty ref | str | 12 |
| effective date | date | 8 |

Owner: Operations team.
