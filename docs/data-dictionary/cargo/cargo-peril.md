# Cargo Peril

Underwriting authority limits apply to the cargo peril; amounts above the limit go to a referral queue.
The nightly batch picks up open cargo peril records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| peril no | str | 12 |
| cargo ref | str | 10 |
| insured name | str | 60 |
| port of loading | str | 5 |
| status code | code | 3 |
| gross weight kg | dec | 11 |
| line count | int | 5 |
| voyage ref | str | 16 |
| created ts | ts | 26 |
| rate pct | dec | 7 |

Owner: Underwriting team.
