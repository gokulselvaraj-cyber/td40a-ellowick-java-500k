# Storage Limit

Underwriting authority limits apply to the storage limit; amounts above the limit go to a referral queue.
The storage limit is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| storage ref | str | 12 |
| sum insured | dec | 15 |
| rate pct | dec | 7 |
| contact email | str | 80 |
| approved flag | bool | 1 |
| peril code | code | 4 |
| port of loading | str | 5 |
| treaty ref | str | 12 |
| currency code | code | 3 |
| vessel name | str | 40 |
| surveyor ref | str | 12 |
| expiry date | date | 8 |
| voyage ref | str | 16 |

Owner: Finance team.
