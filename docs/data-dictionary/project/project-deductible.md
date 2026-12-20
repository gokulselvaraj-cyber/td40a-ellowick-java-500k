# Project Deductible

Every change to a project deductible is written to the audit table with the user id and a timestamp.
Every change to a project deductible is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| deductible no | str | 12 |
| project ref | str | 16 |
| broker ref | str | 14 |
| gross amount | dec | 15 |
| vessel name | str | 40 |
| rate pct | dec | 7 |
| quantity | int | 9 |
| created by | str | 12 |
| created ts | ts | 26 |
| country code | code | 2 |
| peril code | code | 4 |
| port of loading | str | 5 |
| line count | int | 5 |
| priority | int | 3 |

Owner: Claims team.
