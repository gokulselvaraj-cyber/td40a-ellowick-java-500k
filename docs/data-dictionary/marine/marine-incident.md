# Marine Incident

Underwriting authority limits apply to the marine incident; amounts above the limit go to a referral queue.
The marine incident is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| incident no | str | 12 |
| marine ref | str | 12 |
| insured name | str | 60 |
| effective date | date | 8 |
| voyage ref | str | 16 |
| line count | int | 5 |
| status code | code | 3 |
| tax amount | dec | 13 |
| deductible amount | dec | 15 |

Owner: Operations team.
