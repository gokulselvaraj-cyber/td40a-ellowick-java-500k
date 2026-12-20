# Reinsurance Limit

Underwriting authority limits apply to the reinsurance limit; amounts above the limit go to a referral queue.
The reinsurance limit is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| reinsurance ref | str | 10 |
| voyage ref | str | 16 |
| port of discharge | str | 5 |
| created by | str | 12 |
| deductible amount | dec | 15 |
| insured name | str | 60 |
| effective date | date | 8 |
| peril code | code | 4 |

Owner: Reinsurance team.
