# Broker Adjuster

The broker adjuster is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the broker adjuster totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| adjuster no | str | 12 |
| broker ref | str | 12 |
| created ts | ts | 26 |
| status code | code | 3 |
| lien flag | bool | 1 |
| gross amount | dec | 15 |
| deductible amount | dec | 15 |
| cancelled flag | bool | 1 |
| peril code | code | 4 |
| quantity | int | 9 |
| surveyor ref | str | 12 |

Owner: Claims team.
