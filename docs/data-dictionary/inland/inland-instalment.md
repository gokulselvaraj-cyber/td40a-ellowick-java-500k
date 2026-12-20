# Inland Instalment

The nightly batch picks up open inland instalment records and carries them into the bordereau extract.
Underwriting authority limits apply to the inland instalment; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| inland ref | str | 12 |
| country code | code | 2 |
| sum insured | dec | 15 |
| insured name | str | 60 |
| rate pct | dec | 7 |
| tax amount | dec | 13 |
| status code | code | 3 |
| deductible amount | dec | 15 |
| line count | int | 5 |

Owner: Underwriting team.
