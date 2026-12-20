# Project Slip

Every change to a project slip is written to the audit table with the user id and a timestamp.
Every change to a project slip is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| slip no | str | 12 |
| project ref | str | 12 |
| currency code | code | 3 |
| net amount | dec | 15 |
| container count | int | 5 |
| broker ref | str | 14 |
| gross weight kg | dec | 11 |
| surveyor ref | str | 12 |
| treaty ref | str | 12 |
| rate pct | dec | 7 |
| settlement date | date | 8 |
| insured name | str | 60 |

Owner: Claims team.
