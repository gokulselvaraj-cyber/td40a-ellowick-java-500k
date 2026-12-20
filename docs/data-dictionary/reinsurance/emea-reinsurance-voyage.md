# Emea Reinsurance Voyage

The emea reinsurance voyage is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a emea reinsurance voyage is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| reinsurance ref | str | 12 |
| peril code | code | 4 |
| status code | code | 3 |
| vessel name | str | 40 |
| created ts | ts | 26 |
| container count | int | 5 |
| rate pct | dec | 7 |
| remarks | str | 120 |

Owner: Operations team.
