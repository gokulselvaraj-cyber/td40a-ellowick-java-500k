# Offshore Claim

The offshore claim is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open offshore claim records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| claim no | str | 12 |
| offshore ref | str | 10 |
| vessel name | str | 40 |
| status code | code | 3 |
| surveyor ref | str | 12 |
| priority | int | 3 |
| gross amount | dec | 15 |
| quantity | int | 9 |
| line count | int | 5 |
| updated ts | ts | 26 |
| peril code | code | 4 |
| rate pct | dec | 7 |

Owner: Finance team.
