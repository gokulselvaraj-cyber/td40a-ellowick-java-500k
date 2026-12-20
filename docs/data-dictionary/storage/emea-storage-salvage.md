# Emea Storage Salvage

Finance reconciles the emea storage salvage totals against the ledger at the end of each period.
The nightly batch picks up open emea storage salvage records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| salvage no | str | 12 |
| storage ref | str | 16 |
| updated ts | ts | 26 |
| treaty ref | str | 12 |
| reserve amount | dec | 15 |
| sum insured | dec | 15 |
| tax amount | dec | 13 |
| created ts | ts | 26 |
| quantity | int | 9 |
| insured name | str | 60 |

Owner: Finance team.
