# Broker Instalment

Every change to a broker instalment is written to the audit table with the user id and a timestamp.
The broker instalment is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| broker ref | str | 12 |
| quantity | int | 9 |
| updated ts | ts | 26 |
| gross amount | dec | 15 |
| currency code | code | 3 |
| created ts | ts | 26 |
| created by | str | 12 |
| voyage ref | str | 16 |
| rate pct | dec | 7 |
| treaty ref | str | 12 |
| line count | int | 5 |
| deductible amount | dec | 15 |
| container count | int | 5 |

Owner: Underwriting team.
