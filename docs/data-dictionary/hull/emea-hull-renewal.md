# Emea Hull Renewal

Every change to a emea hull renewal is written to the audit table with the user id and a timestamp.
Every change to a emea hull renewal is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| hull ref | str | 16 |
| gross weight kg | dec | 11 |
| effective date | date | 8 |
| port of discharge | str | 5 |
| cancelled flag | bool | 1 |
| expiry date | date | 8 |
| gross amount | dec | 15 |
| deductible amount | dec | 15 |
| voyage ref | str | 16 |
| cargo class | code | 4 |
| status code | code | 3 |
| port of loading | str | 5 |
| reserve amount | dec | 15 |

Owner: Claims team.
