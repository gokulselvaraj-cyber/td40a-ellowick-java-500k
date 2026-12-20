# Fleet Ledger

Finance reconciles the fleet ledger totals against the ledger at the end of each period.
Every change to a fleet ledger is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| ledger no | str | 12 |
| fleet ref | str | 16 |
| treaty ref | str | 12 |
| updated ts | ts | 26 |
| voyage ref | str | 16 |
| broker ref | str | 14 |
| lien flag | bool | 1 |
| vessel name | str | 40 |
| created ts | ts | 26 |

Owner: Operations team.
