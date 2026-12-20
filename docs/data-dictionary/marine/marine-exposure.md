# Marine Exposure

Finance reconciles the marine exposure totals against the ledger at the end of each period.
The nightly batch picks up open marine exposure records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| marine ref | str | 16 |
| port of loading | str | 5 |
| treaty ref | str | 12 |
| surveyor ref | str | 12 |
| currency code | code | 3 |
| net amount | dec | 15 |
| created ts | ts | 26 |
| settlement date | date | 8 |
| quantity | int | 9 |
| lien flag | bool | 1 |
| cargo class | code | 4 |
| container count | int | 5 |

Owner: Operations team.
