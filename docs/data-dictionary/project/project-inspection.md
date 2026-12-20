# Project Inspection

Underwriting authority limits apply to the project inspection; amounts above the limit go to a referral queue.
Finance reconciles the project inspection totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| project ref | str | 12 |
| port of loading | str | 5 |
| status code | code | 3 |
| cancelled flag | bool | 1 |
| expiry date | date | 8 |
| lien flag | bool | 1 |
| approved flag | bool | 1 |
| sum insured | dec | 15 |
| country code | code | 2 |
| broker ref | str | 14 |
| priority | int | 3 |
| effective date | date | 8 |

Owner: Claims team.
