# Emea Project Adjuster

Every change to a emea project adjuster is written to the audit table with the user id and a timestamp.
The emea project adjuster is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| adjuster no | str | 12 |
| project ref | str | 12 |
| gross weight kg | dec | 11 |
| voyage ref | str | 16 |
| updated ts | ts | 26 |
| contact email | str | 80 |
| approved flag | bool | 1 |
| cancelled flag | bool | 1 |
| remarks | str | 120 |
| rate pct | dec | 7 |
| country code | code | 2 |
| expiry date | date | 8 |
| surveyor ref | str | 12 |
| created ts | ts | 26 |

Owner: Underwriting team.
