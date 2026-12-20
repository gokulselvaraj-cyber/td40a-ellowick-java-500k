# Project Endorsement

Every change to a project endorsement is written to the audit table with the user id and a timestamp.
Every change to a project endorsement is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| project ref | str | 10 |
| status code | code | 3 |
| updated ts | ts | 26 |
| gross amount | dec | 15 |
| lien flag | bool | 1 |
| remarks | str | 120 |
| cancelled flag | bool | 1 |
| quantity | int | 9 |
| cargo class | code | 4 |

Owner: Underwriting team.
