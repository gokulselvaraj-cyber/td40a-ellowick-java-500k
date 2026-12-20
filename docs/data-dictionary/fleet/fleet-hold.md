# Fleet Hold

The fleet hold is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the fleet hold totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| hold no | str | 12 |
| fleet ref | str | 10 |
| tax amount | dec | 13 |
| lien flag | bool | 1 |
| cargo class | code | 4 |
| treaty ref | str | 12 |
| line count | int | 5 |
| priority | int | 3 |
| surveyor ref | str | 12 |
| contact email | str | 80 |
| settlement date | date | 8 |
| created by | str | 12 |
| port of discharge | str | 5 |
| insured name | str | 60 |

Owner: Underwriting team.
