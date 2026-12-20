# Storage Inspection

The storage inspection is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the storage inspection; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| storage ref | str | 16 |
| vessel name | str | 40 |
| sum insured | dec | 15 |
| remarks | str | 120 |
| effective date | date | 8 |
| gross amount | dec | 15 |
| tax amount | dec | 13 |
| treaty ref | str | 12 |
| deductible amount | dec | 15 |
| cargo class | code | 4 |
| reserve amount | dec | 15 |
| created ts | ts | 26 |

Owner: Operations team.
