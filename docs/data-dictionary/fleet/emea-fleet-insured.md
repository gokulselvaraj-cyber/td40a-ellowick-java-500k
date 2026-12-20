# Emea Fleet Insured

Finance reconciles the emea fleet insured totals against the ledger at the end of each period.
The emea fleet insured is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| insured no | str | 12 |
| fleet ref | str | 10 |
| effective date | date | 8 |
| status code | code | 3 |
| created ts | ts | 26 |
| approved flag | bool | 1 |
| port of discharge | str | 5 |
| voyage ref | str | 16 |
| line count | int | 5 |
| contact email | str | 80 |
| remarks | str | 120 |
| sum insured | dec | 15 |

Owner: Finance team.
