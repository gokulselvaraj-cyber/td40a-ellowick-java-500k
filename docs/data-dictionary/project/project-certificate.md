# Project Certificate

The nightly batch picks up open project certificate records and carries them into the bordereau extract.
The nightly batch picks up open project certificate records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| certificate no | str | 12 |
| project ref | str | 12 |
| updated ts | ts | 26 |
| port of loading | str | 5 |
| priority | int | 3 |
| approved flag | bool | 1 |
| cargo class | code | 4 |
| settlement date | date | 8 |
| container count | int | 5 |
| currency code | code | 3 |
| rate pct | dec | 7 |
| gross weight kg | dec | 11 |
| country code | code | 2 |

Owner: Claims team.
