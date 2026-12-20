# Emea Liability Accumulation

Finance reconciles the emea liability accumulation totals against the ledger at the end of each period.
The emea liability accumulation is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| liability ref | str | 12 |
| port of discharge | str | 5 |
| updated ts | ts | 26 |
| created ts | ts | 26 |
| effective date | date | 8 |
| gross weight kg | dec | 11 |
| deductible amount | dec | 15 |
| lien flag | bool | 1 |
| sum insured | dec | 15 |

Owner: Underwriting team.
