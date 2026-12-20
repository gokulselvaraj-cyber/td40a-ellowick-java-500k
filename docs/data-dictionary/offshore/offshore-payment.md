# Offshore Payment

Every change to a offshore payment is written to the audit table with the user id and a timestamp.
The offshore payment is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| payment no | str | 12 |
| offshore ref | str | 16 |
| sum insured | dec | 15 |
| line count | int | 5 |
| insured name | str | 60 |
| voyage ref | str | 16 |
| treaty ref | str | 12 |
| tax amount | dec | 13 |
| cargo class | code | 4 |
| gross weight kg | dec | 11 |
| quantity | int | 9 |
| approved flag | bool | 1 |
| surveyor ref | str | 12 |
| expiry date | date | 8 |

Owner: Finance team.
