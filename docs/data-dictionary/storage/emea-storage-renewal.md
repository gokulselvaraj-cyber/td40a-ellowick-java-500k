# Emea Storage Renewal

Finance reconciles the emea storage renewal totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea storage renewal; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| storage ref | str | 16 |
| approved flag | bool | 1 |
| surveyor ref | str | 12 |
| gross weight kg | dec | 11 |
| cancelled flag | bool | 1 |
| sum insured | dec | 15 |
| net amount | dec | 15 |
| cargo class | code | 4 |
| contact email | str | 80 |
| port of loading | str | 5 |
| voyage ref | str | 16 |
| settlement date | date | 8 |
| broker ref | str | 14 |

Owner: Claims team.
