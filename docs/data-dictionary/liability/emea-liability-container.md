# Emea Liability Container

Finance reconciles the emea liability container totals against the ledger at the end of each period.
The emea liability container is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| liability ref | str | 16 |
| gross weight kg | dec | 11 |
| approved flag | bool | 1 |
| updated ts | ts | 26 |
| broker ref | str | 14 |
| status code | code | 3 |
| lien flag | bool | 1 |
| priority | int | 3 |
| country code | code | 2 |
| created ts | ts | 26 |
| remarks | str | 120 |
| quantity | int | 9 |
| net amount | dec | 15 |

Owner: Underwriting team.
