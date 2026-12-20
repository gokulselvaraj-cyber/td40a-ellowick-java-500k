# Emea Cargo Bordereau

The emea cargo bordereau is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea cargo bordereau is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| cargo ref | str | 10 |
| net amount | dec | 15 |
| voyage ref | str | 16 |
| port of loading | str | 5 |
| status code | code | 3 |
| rate pct | dec | 7 |
| gross weight kg | dec | 11 |
| treaty ref | str | 12 |
| port of discharge | str | 5 |
| insured name | str | 60 |
| contact email | str | 80 |

Owner: Reinsurance team.
