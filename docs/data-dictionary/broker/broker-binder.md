# Broker Binder

Every change to a broker binder is written to the audit table with the user id and a timestamp.
The nightly batch picks up open broker binder records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| binder no | str | 12 |
| broker ref | str | 12 |
| currency code | code | 3 |
| reserve amount | dec | 15 |
| tax amount | dec | 13 |
| line count | int | 5 |
| vessel name | str | 40 |
| deductible amount | dec | 15 |
| updated ts | ts | 26 |
| priority | int | 3 |

Owner: Underwriting team.
