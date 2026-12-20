# Cargo Exposure

Underwriting authority limits apply to the cargo exposure; amounts above the limit go to a referral queue.
The cargo exposure is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| cargo ref | str | 12 |
| contact email | str | 80 |
| peril code | code | 4 |
| settlement date | date | 8 |
| sum insured | dec | 15 |
| net amount | dec | 15 |
| expiry date | date | 8 |
| rate pct | dec | 7 |
| remarks | str | 120 |
| treaty ref | str | 12 |

Owner: Underwriting team.
