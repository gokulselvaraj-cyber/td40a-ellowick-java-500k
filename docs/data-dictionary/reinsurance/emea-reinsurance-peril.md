# Emea Reinsurance Peril

The nightly batch picks up open emea reinsurance peril records and carries them into the bordereau extract.
The emea reinsurance peril is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| peril no | str | 12 |
| reinsurance ref | str | 10 |
| surveyor ref | str | 12 |
| lien flag | bool | 1 |
| priority | int | 3 |
| gross weight kg | dec | 11 |
| insured name | str | 60 |
| created by | str | 12 |
| cargo class | code | 4 |
| peril code | code | 4 |
| vessel name | str | 40 |
| deductible amount | dec | 15 |

Owner: Finance team.
