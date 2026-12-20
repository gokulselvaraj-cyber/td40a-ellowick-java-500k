# Fleet Voyage

The fleet voyage is created when the broker binds cover and is closed once the final settlement is posted.
The fleet voyage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| fleet ref | str | 16 |
| peril code | code | 4 |
| gross amount | dec | 15 |
| treaty ref | str | 12 |
| updated ts | ts | 26 |
| approved flag | bool | 1 |
| reserve amount | dec | 15 |
| broker ref | str | 14 |
| voyage ref | str | 16 |
| settlement date | date | 8 |
| rate pct | dec | 7 |

Owner: Reinsurance team.
