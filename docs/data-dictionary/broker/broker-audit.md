# Broker Audit

Underwriting authority limits apply to the broker audit; amounts above the limit go to a referral queue.
The nightly batch picks up open broker audit records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| audit no | str | 12 |
| broker ref | str | 16 |
| country code | code | 2 |
| currency code | code | 3 |
| vessel name | str | 40 |
| sum insured | dec | 15 |
| container count | int | 5 |
| priority | int | 3 |
| peril code | code | 4 |
| gross weight kg | dec | 11 |
| surveyor ref | str | 12 |
| approved flag | bool | 1 |
| reserve amount | dec | 15 |

Owner: Operations team.
