# Transit Certificate

The transit certificate is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the transit certificate totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| certificate no | str | 12 |
| transit ref | str | 16 |
| status code | code | 3 |
| country code | code | 2 |
| surveyor ref | str | 12 |
| currency code | code | 3 |
| tax amount | dec | 13 |
| treaty ref | str | 12 |
| contact email | str | 80 |
| voyage ref | str | 16 |
| rate pct | dec | 7 |
| reserve amount | dec | 15 |
| cancelled flag | bool | 1 |
| gross amount | dec | 15 |

Owner: Underwriting team.
