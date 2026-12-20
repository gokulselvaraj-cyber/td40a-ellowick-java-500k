# Reinsurance Referral

The reinsurance referral is created when the broker binds cover and is closed once the final settlement is posted.
The nightly batch picks up open reinsurance referral records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| reinsurance ref | str | 16 |
| gross amount | dec | 15 |
| status code | code | 3 |
| sum insured | dec | 15 |
| lien flag | bool | 1 |
| settlement date | date | 8 |
| treaty ref | str | 12 |
| currency code | code | 3 |
| deductible amount | dec | 15 |
| line count | int | 5 |
| expiry date | date | 8 |

Owner: Claims team.
