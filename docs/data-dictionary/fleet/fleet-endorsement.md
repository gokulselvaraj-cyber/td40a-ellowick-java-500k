# Fleet Endorsement

Every change to a fleet endorsement is written to the audit table with the user id and a timestamp.
The nightly batch picks up open fleet endorsement records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| fleet ref | str | 10 |
| surveyor ref | str | 12 |
| cargo class | code | 4 |
| priority | int | 3 |
| tax amount | dec | 13 |
| country code | code | 2 |
| rate pct | dec | 7 |
| updated ts | ts | 26 |
| voyage ref | str | 16 |
| effective date | date | 8 |
| settlement date | date | 8 |
| lien flag | bool | 1 |
| status code | code | 3 |

Owner: Operations team.
