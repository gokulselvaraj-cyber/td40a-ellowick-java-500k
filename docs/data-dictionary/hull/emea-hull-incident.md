# Emea Hull Incident

The emea hull incident is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea hull incident is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| incident no | str | 12 |
| hull ref | str | 12 |
| approved flag | bool | 1 |
| rate pct | dec | 7 |
| cancelled flag | bool | 1 |
| quantity | int | 9 |
| cargo class | code | 4 |
| gross amount | dec | 15 |
| gross weight kg | dec | 11 |
| created ts | ts | 26 |
| reserve amount | dec | 15 |

Owner: Finance team.
