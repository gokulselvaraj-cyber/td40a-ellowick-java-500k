# Cargo Audit

Underwriting authority limits apply to the cargo audit; amounts above the limit go to a referral queue.
The cargo audit is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| audit no | str | 12 |
| cargo ref | str | 12 |
| lien flag | bool | 1 |
| country code | code | 2 |
| settlement date | date | 8 |
| reserve amount | dec | 15 |
| broker ref | str | 14 |
| insured name | str | 60 |
| approved flag | bool | 1 |
| vessel name | str | 40 |
| effective date | date | 8 |
| net amount | dec | 15 |

Owner: Operations team.
