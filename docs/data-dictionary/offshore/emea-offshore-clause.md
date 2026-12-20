# Emea Offshore Clause

Every change to a emea offshore clause is written to the audit table with the user id and a timestamp.
Every change to a emea offshore clause is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| clause no | str | 12 |
| offshore ref | str | 10 |
| surveyor ref | str | 12 |
| remarks | str | 120 |
| status code | code | 3 |
| reserve amount | dec | 15 |
| expiry date | date | 8 |
| peril code | code | 4 |
| settlement date | date | 8 |
| sum insured | dec | 15 |
| cargo class | code | 4 |
| created ts | ts | 26 |
| port of discharge | str | 5 |

Owner: Reinsurance team.
