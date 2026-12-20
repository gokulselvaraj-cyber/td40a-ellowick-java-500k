# Reinsurance Journal

The reinsurance journal is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the reinsurance journal; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| journal no | str | 12 |
| reinsurance ref | str | 16 |
| updated ts | ts | 26 |
| deductible amount | dec | 15 |
| gross amount | dec | 15 |
| treaty ref | str | 12 |
| container count | int | 5 |
| effective date | date | 8 |
| insured name | str | 60 |
| net amount | dec | 15 |

Owner: Underwriting team.
