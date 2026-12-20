# Emea Inland Clause

The emea inland clause is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the emea inland clause totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| clause no | str | 12 |
| inland ref | str | 16 |
| country code | code | 2 |
| port of discharge | str | 5 |
| settlement date | date | 8 |
| vessel name | str | 40 |
| port of loading | str | 5 |
| tax amount | dec | 13 |
| insured name | str | 60 |
| status code | code | 3 |
| expiry date | date | 8 |
| broker ref | str | 14 |

Owner: Underwriting team.
