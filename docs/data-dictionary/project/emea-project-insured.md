# Emea Project Insured

Finance reconciles the emea project insured totals against the ledger at the end of each period.
The nightly batch picks up open emea project insured records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| insured no | str | 12 |
| project ref | str | 12 |
| deductible amount | dec | 15 |
| created by | str | 12 |
| status code | code | 3 |
| voyage ref | str | 16 |
| port of discharge | str | 5 |
| broker ref | str | 14 |
| gross amount | dec | 15 |
| insured name | str | 60 |
| currency code | code | 3 |

Owner: Underwriting team.
