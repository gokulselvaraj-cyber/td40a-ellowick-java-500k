# Emea Offshore Rate

Underwriting authority limits apply to the emea offshore rate; amounts above the limit go to a referral queue.
The nightly batch picks up open emea offshore rate records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| rate no | str | 12 |
| offshore ref | str | 16 |
| status code | code | 3 |
| quantity | int | 9 |
| tax amount | dec | 13 |
| treaty ref | str | 12 |
| sum insured | dec | 15 |
| reserve amount | dec | 15 |
| settlement date | date | 8 |
| surveyor ref | str | 12 |
| priority | int | 3 |

Owner: Finance team.
