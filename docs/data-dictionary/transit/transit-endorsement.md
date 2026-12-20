# Transit Endorsement

The transit endorsement is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the transit endorsement; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| transit ref | str | 10 |
| status code | code | 3 |
| contact email | str | 80 |
| lien flag | bool | 1 |
| currency code | code | 3 |
| expiry date | date | 8 |
| effective date | date | 8 |
| treaty ref | str | 12 |
| quantity | int | 9 |
| net amount | dec | 15 |
| voyage ref | str | 16 |
| tax amount | dec | 13 |

Owner: Underwriting team.
