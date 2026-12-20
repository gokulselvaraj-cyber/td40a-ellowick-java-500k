# Emea Broker Deductible

Finance reconciles the emea broker deductible totals against the ledger at the end of each period.
The nightly batch picks up open emea broker deductible records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| deductible no | str | 12 |
| broker ref | str | 10 |
| quantity | int | 9 |
| port of loading | str | 5 |
| cancelled flag | bool | 1 |
| lien flag | bool | 1 |
| voyage ref | str | 16 |
| surveyor ref | str | 12 |
| approved flag | bool | 1 |
| tax amount | dec | 13 |

Owner: Finance team.
