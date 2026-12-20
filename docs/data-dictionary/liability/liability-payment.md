# Liability Payment

Finance reconciles the liability payment totals against the ledger at the end of each period.
The liability payment is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| payment no | str | 12 |
| liability ref | str | 10 |
| treaty ref | str | 12 |
| container count | int | 5 |
| voyage ref | str | 16 |
| reserve amount | dec | 15 |
| currency code | code | 3 |
| surveyor ref | str | 12 |
| lien flag | bool | 1 |
| peril code | code | 4 |
| approved flag | bool | 1 |

Owner: Underwriting team.
