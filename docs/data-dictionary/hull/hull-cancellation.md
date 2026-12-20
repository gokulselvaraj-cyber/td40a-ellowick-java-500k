# Hull Cancellation

The hull cancellation is created when the broker binds cover and is closed once the final settlement is posted.
The hull cancellation is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| cancellation no | str | 12 |
| hull ref | str | 10 |
| contact email | str | 80 |
| settlement date | date | 8 |
| port of discharge | str | 5 |
| lien flag | bool | 1 |
| surveyor ref | str | 12 |
| priority | int | 3 |
| tax amount | dec | 13 |
| created by | str | 12 |
| treaty ref | str | 12 |
| gross weight kg | dec | 11 |
| approved flag | bool | 1 |
| rate pct | dec | 7 |

Owner: Reinsurance team.
