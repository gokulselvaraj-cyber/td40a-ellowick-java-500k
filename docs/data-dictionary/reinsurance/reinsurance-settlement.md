# Reinsurance Settlement

The nightly batch picks up open reinsurance settlement records and carries them into the bordereau extract.
The reinsurance settlement is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| settlement no | str | 12 |
| reinsurance ref | str | 10 |
| contact email | str | 80 |
| broker ref | str | 14 |
| tax amount | dec | 13 |
| vessel name | str | 40 |
| gross weight kg | dec | 11 |
| quantity | int | 9 |
| deductible amount | dec | 15 |

Owner: Finance team.
