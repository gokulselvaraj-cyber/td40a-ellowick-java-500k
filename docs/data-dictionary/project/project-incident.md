# Project Incident

The nightly batch picks up open project incident records and carries them into the bordereau extract.
The nightly batch picks up open project incident records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| incident no | str | 12 |
| project ref | str | 16 |
| rate pct | dec | 7 |
| broker ref | str | 14 |
| line count | int | 5 |
| lien flag | bool | 1 |
| priority | int | 3 |
| port of discharge | str | 5 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| vessel name | str | 40 |
| container count | int | 5 |
| peril code | code | 4 |
| created ts | ts | 26 |

Owner: Claims team.
