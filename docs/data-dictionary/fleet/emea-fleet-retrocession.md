# Emea Fleet Retrocession

Finance reconciles the emea fleet retrocession totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea fleet retrocession; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| retrocession no | str | 12 |
| fleet ref | str | 10 |
| approved flag | bool | 1 |
| reserve amount | dec | 15 |
| port of loading | str | 5 |
| insured name | str | 60 |
| contact email | str | 80 |
| broker ref | str | 14 |
| effective date | date | 8 |
| cargo class | code | 4 |

Owner: Underwriting team.
