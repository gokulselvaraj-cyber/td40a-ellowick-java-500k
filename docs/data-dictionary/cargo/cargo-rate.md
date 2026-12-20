# Cargo Rate

The nightly batch picks up open cargo rate records and carries them into the bordereau extract.
The nightly batch picks up open cargo rate records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| rate no | str | 12 |
| cargo ref | str | 16 |
| created ts | ts | 26 |
| sum insured | dec | 15 |
| cargo class | code | 4 |
| treaty ref | str | 12 |
| tax amount | dec | 13 |
| insured name | str | 60 |
| country code | code | 2 |
| gross amount | dec | 15 |
| net amount | dec | 15 |

Owner: Claims team.
