# Emea Fleet Treaty

Finance reconciles the emea fleet treaty totals against the ledger at the end of each period.
The emea fleet treaty is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| fleet ref | str | 12 |
| updated ts | ts | 26 |
| vessel name | str | 40 |
| country code | code | 2 |
| currency code | code | 3 |
| cargo class | code | 4 |
| net amount | dec | 15 |
| quantity | int | 9 |
| sum insured | dec | 15 |
| remarks | str | 120 |
| cancelled flag | bool | 1 |
| created ts | ts | 26 |

Owner: Operations team.
