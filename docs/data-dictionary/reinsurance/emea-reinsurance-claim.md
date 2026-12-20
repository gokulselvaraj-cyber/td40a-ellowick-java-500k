# Emea Reinsurance Claim

The nightly batch picks up open emea reinsurance claim records and carries them into the bordereau extract.
Finance reconciles the emea reinsurance claim totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| claim no | str | 12 |
| reinsurance ref | str | 10 |
| port of loading | str | 5 |
| treaty ref | str | 12 |
| country code | code | 2 |
| created ts | ts | 26 |
| vessel name | str | 40 |
| lien flag | bool | 1 |
| deductible amount | dec | 15 |
| status code | code | 3 |

Owner: Finance team.
