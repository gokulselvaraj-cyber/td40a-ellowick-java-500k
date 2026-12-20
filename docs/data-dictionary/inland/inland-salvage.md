# Inland Salvage

The nightly batch picks up open inland salvage records and carries them into the bordereau extract.
The inland salvage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| salvage no | str | 12 |
| inland ref | str | 12 |
| status code | code | 3 |
| gross weight kg | dec | 11 |
| insured name | str | 60 |
| approved flag | bool | 1 |
| gross amount | dec | 15 |
| treaty ref | str | 12 |
| line count | int | 5 |
| settlement date | date | 8 |
| cancelled flag | bool | 1 |
| cargo class | code | 4 |
| tax amount | dec | 13 |

Owner: Finance team.
