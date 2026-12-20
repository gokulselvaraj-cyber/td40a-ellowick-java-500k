# Inland Exclusion

Underwriting authority limits apply to the inland exclusion; amounts above the limit go to a referral queue.
The nightly batch picks up open inland exclusion records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| exclusion no | str | 12 |
| inland ref | str | 10 |
| surveyor ref | str | 12 |
| priority | int | 3 |
| currency code | code | 3 |
| status code | code | 3 |
| insured name | str | 60 |
| country code | code | 2 |
| sum insured | dec | 15 |
| broker ref | str | 14 |

Owner: Claims team.
