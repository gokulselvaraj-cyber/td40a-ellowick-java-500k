# Emea Offshore Statement

The nightly batch picks up open emea offshore statement records and carries them into the bordereau extract.
Finance reconciles the emea offshore statement totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| offshore ref | str | 16 |
| tax amount | dec | 13 |
| gross amount | dec | 15 |
| created ts | ts | 26 |
| deductible amount | dec | 15 |
| updated ts | ts | 26 |
| voyage ref | str | 16 |
| contact email | str | 80 |
| sum insured | dec | 15 |
| approved flag | bool | 1 |

Owner: Operations team.
