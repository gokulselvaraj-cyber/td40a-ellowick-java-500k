# Emea Broker Condition

Underwriting authority limits apply to the emea broker condition; amounts above the limit go to a referral queue.
The emea broker condition is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| condition no | str | 12 |
| broker ref | str | 10 |
| remarks | str | 120 |
| net amount | dec | 15 |
| effective date | date | 8 |
| rate pct | dec | 7 |
| status code | code | 3 |
| cancelled flag | bool | 1 |
| settlement date | date | 8 |

Owner: Operations team.
