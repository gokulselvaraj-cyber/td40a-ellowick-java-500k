# Storage Container

The storage container is created when the broker binds cover and is closed once the final settlement is posted.
The storage container is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| storage ref | str | 10 |
| expiry date | date | 8 |
| created by | str | 12 |
| approved flag | bool | 1 |
| vessel name | str | 40 |
| peril code | code | 4 |
| gross weight kg | dec | 11 |
| reserve amount | dec | 15 |
| rate pct | dec | 7 |
| remarks | str | 120 |
| treaty ref | str | 12 |

Owner: Operations team.
