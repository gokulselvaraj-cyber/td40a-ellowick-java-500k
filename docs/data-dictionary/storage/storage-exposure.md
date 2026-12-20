# Storage Exposure

Underwriting authority limits apply to the storage exposure; amounts above the limit go to a referral queue.
Finance reconciles the storage exposure totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| storage ref | str | 10 |
| port of loading | str | 5 |
| vessel name | str | 40 |
| contact email | str | 80 |
| priority | int | 3 |
| cargo class | code | 4 |
| effective date | date | 8 |
| country code | code | 2 |
| insured name | str | 60 |
| created by | str | 12 |

Owner: Reinsurance team.
