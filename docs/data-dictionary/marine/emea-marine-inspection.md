# Emea Marine Inspection

Every change to a emea marine inspection is written to the audit table with the user id and a timestamp.
The emea marine inspection is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| marine ref | str | 16 |
| container count | int | 5 |
| contact email | str | 80 |
| rate pct | dec | 7 |
| approved flag | bool | 1 |
| deductible amount | dec | 15 |
| peril code | code | 4 |
| vessel name | str | 40 |
| gross weight kg | dec | 11 |

Owner: Finance team.
