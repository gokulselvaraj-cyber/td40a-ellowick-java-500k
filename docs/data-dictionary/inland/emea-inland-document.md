# Emea Inland Document

Finance reconciles the emea inland document totals against the ledger at the end of each period.
The nightly batch picks up open emea inland document records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| document no | str | 12 |
| inland ref | str | 10 |
| deductible amount | dec | 15 |
| reserve amount | dec | 15 |
| expiry date | date | 8 |
| gross amount | dec | 15 |
| sum insured | dec | 15 |
| voyage ref | str | 16 |
| created ts | ts | 26 |
| port of discharge | str | 5 |
| vessel name | str | 40 |

Owner: Operations team.
