# Hull Payment

Every change to a hull payment is written to the audit table with the user id and a timestamp.
The hull payment is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| payment no | str | 12 |
| hull ref | str | 16 |
| port of discharge | str | 5 |
| line count | int | 5 |
| lien flag | bool | 1 |
| vessel name | str | 40 |
| gross amount | dec | 15 |
| gross weight kg | dec | 11 |
| deductible amount | dec | 15 |
| rate pct | dec | 7 |
| port of loading | str | 5 |

Owner: Claims team.
