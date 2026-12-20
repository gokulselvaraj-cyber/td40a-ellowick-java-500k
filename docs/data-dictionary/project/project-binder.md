# Project Binder

Finance reconciles the project binder totals against the ledger at the end of each period.
Every change to a project binder is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| binder no | str | 12 |
| project ref | str | 16 |
| insured name | str | 60 |
| effective date | date | 8 |
| vessel name | str | 40 |
| voyage ref | str | 16 |
| gross weight kg | dec | 11 |
| surveyor ref | str | 12 |
| cargo class | code | 4 |
| created ts | ts | 26 |

Owner: Reinsurance team.
