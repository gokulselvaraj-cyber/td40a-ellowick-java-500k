# Broker Endorsement

Every change to a broker endorsement is written to the audit table with the user id and a timestamp.
Every change to a broker endorsement is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| broker ref | str | 10 |
| effective date | date | 8 |
| currency code | code | 3 |
| gross amount | dec | 15 |
| created ts | ts | 26 |
| updated ts | ts | 26 |
| quantity | int | 9 |
| deductible amount | dec | 15 |
| port of loading | str | 5 |
| gross weight kg | dec | 11 |
| created by | str | 12 |

Owner: Claims team.
