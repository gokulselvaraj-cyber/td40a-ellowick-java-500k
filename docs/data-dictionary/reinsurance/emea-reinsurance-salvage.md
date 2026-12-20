# Emea Reinsurance Salvage

Underwriting authority limits apply to the emea reinsurance salvage; amounts above the limit go to a referral queue.
The emea reinsurance salvage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| salvage no | str | 12 |
| reinsurance ref | str | 16 |
| net amount | dec | 15 |
| created ts | ts | 26 |
| vessel name | str | 40 |
| status code | code | 3 |
| rate pct | dec | 7 |
| currency code | code | 3 |
| effective date | date | 8 |
| country code | code | 2 |
| surveyor ref | str | 12 |
| lien flag | bool | 1 |
| sum insured | dec | 15 |
| cargo class | code | 4 |

Owner: Operations team.
