# Emea Fleet Inspection

Every change to a emea fleet inspection is written to the audit table with the user id and a timestamp.
Every change to a emea fleet inspection is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| fleet ref | str | 10 |
| peril code | code | 4 |
| priority | int | 3 |
| tax amount | dec | 13 |
| approved flag | bool | 1 |
| port of discharge | str | 5 |
| port of loading | str | 5 |
| status code | code | 3 |
| gross weight kg | dec | 11 |
| gross amount | dec | 15 |

Owner: Finance team.
