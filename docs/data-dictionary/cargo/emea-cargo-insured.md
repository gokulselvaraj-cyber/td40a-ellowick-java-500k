# Emea Cargo Insured

Finance reconciles the emea cargo insured totals against the ledger at the end of each period.
The nightly batch picks up open emea cargo insured records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| insured no | str | 12 |
| cargo ref | str | 16 |
| status code | code | 3 |
| lien flag | bool | 1 |
| broker ref | str | 14 |
| quantity | int | 9 |
| contact email | str | 80 |
| surveyor ref | str | 12 |
| remarks | str | 120 |

Owner: Operations team.
