# Emea Fleet Invoice

Finance reconciles the emea fleet invoice totals against the ledger at the end of each period.
The emea fleet invoice is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| invoice no | str | 12 |
| fleet ref | str | 12 |
| sum insured | dec | 15 |
| deductible amount | dec | 15 |
| voyage ref | str | 16 |
| lien flag | bool | 1 |
| line count | int | 5 |
| broker ref | str | 14 |
| currency code | code | 3 |
| country code | code | 2 |

Owner: Finance team.
