# Fleet Coverage

Finance reconciles the fleet coverage totals against the ledger at the end of each period.
The fleet coverage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| fleet ref | str | 10 |
| lien flag | bool | 1 |
| settlement date | date | 8 |
| port of loading | str | 5 |
| tax amount | dec | 13 |
| sum insured | dec | 15 |
| surveyor ref | str | 12 |
| insured name | str | 60 |
| contact email | str | 80 |
| updated ts | ts | 26 |
| priority | int | 3 |
| remarks | str | 120 |

Owner: Claims team.
