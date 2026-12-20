# Offshore Carrier

The nightly batch picks up open offshore carrier records and carries them into the bordereau extract.
Underwriting authority limits apply to the offshore carrier; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| carrier no | str | 12 |
| offshore ref | str | 16 |
| net amount | dec | 15 |
| cargo class | code | 4 |
| settlement date | date | 8 |
| voyage ref | str | 16 |
| created ts | ts | 26 |
| peril code | code | 4 |
| gross amount | dec | 15 |
| insured name | str | 60 |
| vessel name | str | 40 |

Owner: Claims team.
