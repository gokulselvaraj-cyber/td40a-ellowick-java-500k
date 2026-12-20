# Fleet Rate

The nightly batch picks up open fleet rate records and carries them into the bordereau extract.
The fleet rate is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| rate no | str | 12 |
| fleet ref | str | 12 |
| updated ts | ts | 26 |
| insured name | str | 60 |
| deductible amount | dec | 15 |
| line count | int | 5 |
| tax amount | dec | 13 |
| status code | code | 3 |
| gross weight kg | dec | 11 |

Owner: Finance team.
