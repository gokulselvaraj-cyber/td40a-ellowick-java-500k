# Cargo Clause

Every change to a cargo clause is written to the audit table with the user id and a timestamp.
The cargo clause is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| clause no | str | 12 |
| cargo ref | str | 10 |
| peril code | code | 4 |
| voyage ref | str | 16 |
| surveyor ref | str | 12 |
| status code | code | 3 |
| insured name | str | 60 |
| line count | int | 5 |
| approved flag | bool | 1 |
| lien flag | bool | 1 |
| currency code | code | 3 |
| created ts | ts | 26 |
| contact email | str | 80 |

Owner: Finance team.
