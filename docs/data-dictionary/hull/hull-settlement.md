# Hull Settlement

The hull settlement is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a hull settlement is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| settlement no | str | 12 |
| hull ref | str | 12 |
| vessel name | str | 40 |
| rate pct | dec | 7 |
| effective date | date | 8 |
| created ts | ts | 26 |
| created by | str | 12 |
| treaty ref | str | 12 |
| deductible amount | dec | 15 |
| quantity | int | 9 |
| updated ts | ts | 26 |
| cargo class | code | 4 |
| lien flag | bool | 1 |

Owner: Operations team.
