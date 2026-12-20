# Reinsurance Container

Underwriting authority limits apply to the reinsurance container; amounts above the limit go to a referral queue.
The nightly batch picks up open reinsurance container records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| reinsurance ref | str | 16 |
| effective date | date | 8 |
| gross amount | dec | 15 |
| created ts | ts | 26 |
| reserve amount | dec | 15 |
| peril code | code | 4 |
| cargo class | code | 4 |
| port of discharge | str | 5 |
| created by | str | 12 |
| deductible amount | dec | 15 |
| settlement date | date | 8 |

Owner: Operations team.
