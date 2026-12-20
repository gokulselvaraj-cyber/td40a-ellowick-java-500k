# Emea Fleet Depot

Finance reconciles the emea fleet depot totals against the ledger at the end of each period.
The emea fleet depot is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| fleet ref | str | 16 |
| status code | code | 3 |
| voyage ref | str | 16 |
| quantity | int | 9 |
| gross weight kg | dec | 11 |
| expiry date | date | 8 |
| broker ref | str | 14 |
| vessel name | str | 40 |
| contact email | str | 80 |
| gross amount | dec | 15 |
| insured name | str | 60 |
| container count | int | 5 |

Owner: Claims team.
