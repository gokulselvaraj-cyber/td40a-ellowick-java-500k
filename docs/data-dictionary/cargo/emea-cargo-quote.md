# Emea Cargo Quote

Finance reconciles the emea cargo quote totals against the ledger at the end of each period.
The emea cargo quote is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| quote no | str | 12 |
| cargo ref | str | 16 |
| voyage ref | str | 16 |
| rate pct | dec | 7 |
| expiry date | date | 8 |
| line count | int | 5 |
| vessel name | str | 40 |
| gross amount | dec | 15 |
| approved flag | bool | 1 |
| lien flag | bool | 1 |
| effective date | date | 8 |
| reserve amount | dec | 15 |

Owner: Underwriting team.
