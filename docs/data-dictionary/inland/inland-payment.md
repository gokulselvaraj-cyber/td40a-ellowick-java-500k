# Inland Payment

Every change to a inland payment is written to the audit table with the user id and a timestamp.
The nightly batch picks up open inland payment records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| payment no | str | 12 |
| inland ref | str | 10 |
| created ts | ts | 26 |
| port of loading | str | 5 |
| gross weight kg | dec | 11 |
| status code | code | 3 |
| effective date | date | 8 |
| priority | int | 3 |
| tax amount | dec | 13 |
| rate pct | dec | 7 |
| treaty ref | str | 12 |

Owner: Operations team.
