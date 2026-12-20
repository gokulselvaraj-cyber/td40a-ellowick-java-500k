# Inland Exposure

Every change to a inland exposure is written to the audit table with the user id and a timestamp.
Finance reconciles the inland exposure totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| inland ref | str | 10 |
| reserve amount | dec | 15 |
| contact email | str | 80 |
| settlement date | date | 8 |
| expiry date | date | 8 |
| peril code | code | 4 |
| port of discharge | str | 5 |
| created ts | ts | 26 |
| cancelled flag | bool | 1 |
| broker ref | str | 14 |

Owner: Operations team.
