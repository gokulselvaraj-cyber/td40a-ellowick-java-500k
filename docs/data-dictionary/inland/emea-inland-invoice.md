# Emea Inland Invoice

Finance reconciles the emea inland invoice totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea inland invoice; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| invoice no | str | 12 |
| inland ref | str | 10 |
| gross weight kg | dec | 11 |
| port of discharge | str | 5 |
| insured name | str | 60 |
| created by | str | 12 |
| effective date | date | 8 |
| voyage ref | str | 16 |
| rate pct | dec | 7 |
| remarks | str | 120 |
| approved flag | bool | 1 |
| contact email | str | 80 |

Owner: Claims team.
