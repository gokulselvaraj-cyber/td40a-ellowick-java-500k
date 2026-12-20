# Reinsurance Treaty

Every change to a reinsurance treaty is written to the audit table with the user id and a timestamp.
Every change to a reinsurance treaty is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| reinsurance ref | str | 12 |
| cargo class | code | 4 |
| peril code | code | 4 |
| surveyor ref | str | 12 |
| line count | int | 5 |
| remarks | str | 120 |
| container count | int | 5 |
| currency code | code | 3 |
| rate pct | dec | 7 |
| tax amount | dec | 13 |

Owner: Operations team.
