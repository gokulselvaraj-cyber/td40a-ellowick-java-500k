# Emea Broker Endorsement

Finance reconciles the emea broker endorsement totals against the ledger at the end of each period.
The nightly batch picks up open emea broker endorsement records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| broker ref | str | 10 |
| gross amount | dec | 15 |
| container count | int | 5 |
| settlement date | date | 8 |
| currency code | code | 3 |
| country code | code | 2 |
| tax amount | dec | 13 |
| remarks | str | 120 |
| insured name | str | 60 |
| effective date | date | 8 |
| contact email | str | 80 |

Owner: Underwriting team.
