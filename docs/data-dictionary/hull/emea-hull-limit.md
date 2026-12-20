# Emea Hull Limit

Underwriting authority limits apply to the emea hull limit; amounts above the limit go to a referral queue.
Finance reconciles the emea hull limit totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| hull ref | str | 12 |
| cancelled flag | bool | 1 |
| reserve amount | dec | 15 |
| contact email | str | 80 |
| insured name | str | 60 |
| voyage ref | str | 16 |
| surveyor ref | str | 12 |
| remarks | str | 120 |

Owner: Operations team.
