# Transit Journal

Every change to a transit journal is written to the audit table with the user id and a timestamp.
Every change to a transit journal is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| journal no | str | 12 |
| transit ref | str | 10 |
| settlement date | date | 8 |
| insured name | str | 60 |
| remarks | str | 120 |
| created ts | ts | 26 |
| net amount | dec | 15 |
| surveyor ref | str | 12 |
| deductible amount | dec | 15 |
| quantity | int | 9 |
| port of loading | str | 5 |

Owner: Underwriting team.
