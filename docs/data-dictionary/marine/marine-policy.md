# Marine Policy

Finance reconciles the marine policy totals against the ledger at the end of each period.
The nightly batch picks up open marine policy records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| policy no | str | 12 |
| marine ref | str | 16 |
| insured name | str | 60 |
| vessel name | str | 40 |
| port of loading | str | 5 |
| net amount | dec | 15 |
| voyage ref | str | 16 |
| line count | int | 5 |
| reserve amount | dec | 15 |
| treaty ref | str | 12 |
| container count | int | 5 |
| tax amount | dec | 13 |
| gross weight kg | dec | 11 |
| gross amount | dec | 15 |

Owner: Reinsurance team.
