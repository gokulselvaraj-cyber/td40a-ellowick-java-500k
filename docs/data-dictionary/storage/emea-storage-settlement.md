# Emea Storage Settlement

Finance reconciles the emea storage settlement totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea storage settlement; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| settlement no | str | 12 |
| storage ref | str | 12 |
| cancelled flag | bool | 1 |
| voyage ref | str | 16 |
| port of discharge | str | 5 |
| treaty ref | str | 12 |
| status code | code | 3 |
| country code | code | 2 |
| surveyor ref | str | 12 |
| approved flag | bool | 1 |
| lien flag | bool | 1 |

Owner: Claims team.
