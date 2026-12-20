# Emea Inland Premium

The emea inland premium is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the emea inland premium totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| inland ref | str | 16 |
| cancelled flag | bool | 1 |
| currency code | code | 3 |
| reserve amount | dec | 15 |
| country code | code | 2 |
| effective date | date | 8 |
| remarks | str | 120 |
| surveyor ref | str | 12 |

Owner: Claims team.
