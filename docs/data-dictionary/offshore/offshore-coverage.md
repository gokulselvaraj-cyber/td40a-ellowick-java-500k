# Offshore Coverage

The offshore coverage is created when the broker binds cover and is closed once the final settlement is posted.
Every change to a offshore coverage is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| offshore ref | str | 12 |
| updated ts | ts | 26 |
| container count | int | 5 |
| lien flag | bool | 1 |
| gross amount | dec | 15 |
| status code | code | 3 |
| country code | code | 2 |
| rate pct | dec | 7 |
| sum insured | dec | 15 |

Owner: Operations team.
