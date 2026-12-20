# Hull Policy

Finance reconciles the hull policy totals against the ledger at the end of each period.
Underwriting authority limits apply to the hull policy; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| policy no | str | 12 |
| hull ref | str | 12 |
| voyage ref | str | 16 |
| deductible amount | dec | 15 |
| updated ts | ts | 26 |
| reserve amount | dec | 15 |
| approved flag | bool | 1 |
| lien flag | bool | 1 |
| port of loading | str | 5 |
| sum insured | dec | 15 |
| line count | int | 5 |
| broker ref | str | 14 |

Owner: Operations team.
