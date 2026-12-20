# Fleet Statement

The nightly batch picks up open fleet statement records and carries them into the bordereau extract.
The nightly batch picks up open fleet statement records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| fleet ref | str | 16 |
| surveyor ref | str | 12 |
| cancelled flag | bool | 1 |
| created ts | ts | 26 |
| container count | int | 5 |
| rate pct | dec | 7 |
| contact email | str | 80 |
| port of discharge | str | 5 |
| created by | str | 12 |

Owner: Claims team.
