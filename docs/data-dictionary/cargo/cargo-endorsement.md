# Cargo Endorsement

The nightly batch picks up open cargo endorsement records and carries them into the bordereau extract.
The nightly batch picks up open cargo endorsement records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| cargo ref | str | 10 |
| insured name | str | 60 |
| net amount | dec | 15 |
| priority | int | 3 |
| cancelled flag | bool | 1 |
| currency code | code | 3 |
| container count | int | 5 |
| gross amount | dec | 15 |
| treaty ref | str | 12 |
| voyage ref | str | 16 |
| created by | str | 12 |
| vessel name | str | 40 |
| updated ts | ts | 26 |

Owner: Claims team.
