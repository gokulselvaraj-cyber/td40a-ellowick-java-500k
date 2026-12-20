# Project Reserve

Every change to a project reserve is written to the audit table with the user id and a timestamp.
Finance reconciles the project reserve totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| project ref | str | 16 |
| container count | int | 5 |
| created ts | ts | 26 |
| gross amount | dec | 15 |
| quantity | int | 9 |
| broker ref | str | 14 |
| voyage ref | str | 16 |
| cancelled flag | bool | 1 |
| effective date | date | 8 |
| updated ts | ts | 26 |
| status code | code | 3 |
| net amount | dec | 15 |
| line count | int | 5 |

Owner: Finance team.
