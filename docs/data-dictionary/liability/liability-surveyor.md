# Liability Surveyor

Underwriting authority limits apply to the liability surveyor; amounts above the limit go to a referral queue.
Finance reconciles the liability surveyor totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| surveyor no | str | 12 |
| liability ref | str | 10 |
| approved flag | bool | 1 |
| reserve amount | dec | 15 |
| surveyor ref | str | 12 |
| vessel name | str | 40 |
| voyage ref | str | 16 |
| remarks | str | 120 |
| container count | int | 5 |

Owner: Claims team.
