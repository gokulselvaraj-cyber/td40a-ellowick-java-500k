# Offshore Accumulation

Finance reconciles the offshore accumulation totals against the ledger at the end of each period.
The nightly batch picks up open offshore accumulation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| offshore ref | str | 12 |
| cargo class | code | 4 |
| surveyor ref | str | 12 |
| lien flag | bool | 1 |
| insured name | str | 60 |
| status code | code | 3 |
| broker ref | str | 14 |
| currency code | code | 3 |

Owner: Reinsurance team.
