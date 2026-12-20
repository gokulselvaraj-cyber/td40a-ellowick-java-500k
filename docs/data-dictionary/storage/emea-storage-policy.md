# Emea Storage Policy

Finance reconciles the emea storage policy totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea storage policy; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| policy no | str | 12 |
| storage ref | str | 10 |
| treaty ref | str | 12 |
| sum insured | dec | 15 |
| port of discharge | str | 5 |
| status code | code | 3 |
| contact email | str | 80 |
| peril code | code | 4 |
| voyage ref | str | 16 |
| expiry date | date | 8 |
| net amount | dec | 15 |
| insured name | str | 60 |

Owner: Reinsurance team.
