# Broker Bordereau

The broker bordereau is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the broker bordereau; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| broker ref | str | 10 |
| reserve amount | dec | 15 |
| surveyor ref | str | 12 |
| deductible amount | dec | 15 |
| effective date | date | 8 |
| insured name | str | 60 |
| port of discharge | str | 5 |
| treaty ref | str | 12 |
| priority | int | 3 |

Owner: Finance team.
