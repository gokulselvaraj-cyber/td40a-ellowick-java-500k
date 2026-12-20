# Inland Referral

The nightly batch picks up open inland referral records and carries them into the bordereau extract.
Underwriting authority limits apply to the inland referral; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| inland ref | str | 16 |
| vessel name | str | 40 |
| voyage ref | str | 16 |
| settlement date | date | 8 |
| expiry date | date | 8 |
| tax amount | dec | 13 |
| currency code | code | 3 |
| peril code | code | 4 |
| rate pct | dec | 7 |
| gross amount | dec | 15 |

Owner: Finance team.
