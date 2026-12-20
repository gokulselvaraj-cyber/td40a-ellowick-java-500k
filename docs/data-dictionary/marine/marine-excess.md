# Marine Excess

Finance reconciles the marine excess totals against the ledger at the end of each period.
The marine excess is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| excess no | str | 12 |
| marine ref | str | 12 |
| line count | int | 5 |
| settlement date | date | 8 |
| port of discharge | str | 5 |
| vessel name | str | 40 |
| expiry date | date | 8 |
| reserve amount | dec | 15 |
| insured name | str | 60 |
| cancelled flag | bool | 1 |
| priority | int | 3 |
| created by | str | 12 |

Owner: Underwriting team.
