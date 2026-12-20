# Cargo Cession

The cargo cession is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a cargo cession is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| cession no | str | 12 |
| cargo ref | str | 12 |
| priority | int | 3 |
| country code | code | 2 |
| treaty ref | str | 12 |
| quantity | int | 9 |
| net amount | dec | 15 |
| rate pct | dec | 7 |
| gross amount | dec | 15 |
| remarks | str | 120 |
| effective date | date | 8 |
| deductible amount | dec | 15 |

Owner: Claims team.
