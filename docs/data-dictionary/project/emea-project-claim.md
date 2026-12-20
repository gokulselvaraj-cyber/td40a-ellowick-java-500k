# Emea Project Claim

The nightly batch picks up open emea project claim records and carries them into the bordereau extract.
The emea project claim is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| claim no | str | 12 |
| project ref | str | 10 |
| deductible amount | dec | 15 |
| currency code | code | 3 |
| line count | int | 5 |
| vessel name | str | 40 |
| created by | str | 12 |
| settlement date | date | 8 |
| insured name | str | 60 |

Owner: Finance team.
