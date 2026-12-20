# Emea Reinsurance Statement

Underwriting authority limits apply to the emea reinsurance statement; amounts above the limit go to a referral queue.
The nightly batch picks up open emea reinsurance statement records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| reinsurance ref | str | 16 |
| priority | int | 3 |
| tax amount | dec | 13 |
| created ts | ts | 26 |
| expiry date | date | 8 |
| net amount | dec | 15 |
| created by | str | 12 |
| line count | int | 5 |
| container count | int | 5 |
| cargo class | code | 4 |
| deductible amount | dec | 15 |

Owner: Finance team.
