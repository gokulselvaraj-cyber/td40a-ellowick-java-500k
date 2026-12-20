# Fleet Manifest

Every change to a fleet manifest is written to the audit table with the user id and a timestamp.
Finance reconciles the fleet manifest totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| manifest no | str | 12 |
| fleet ref | str | 10 |
| settlement date | date | 8 |
| remarks | str | 120 |
| contact email | str | 80 |
| voyage ref | str | 16 |
| reserve amount | dec | 15 |
| net amount | dec | 15 |
| expiry date | date | 8 |
| gross amount | dec | 15 |

Owner: Operations team.
