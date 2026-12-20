# Marine Lineslip

Finance reconciles the marine lineslip totals against the ledger at the end of each period.
The marine lineslip is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| lineslip no | str | 12 |
| marine ref | str | 16 |
| line count | int | 5 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| sum insured | dec | 15 |
| container count | int | 5 |
| priority | int | 3 |
| reserve amount | dec | 15 |
| settlement date | date | 8 |

Owner: Underwriting team.
