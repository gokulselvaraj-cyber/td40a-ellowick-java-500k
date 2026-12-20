# Emea Transit Reconciliation

The emea transit reconciliation is created when the broker binds cover and is closed once the final settlement is posted.
Finance reconciles the emea transit reconciliation totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| reconciliation no | str | 12 |
| transit ref | str | 16 |
| sum insured | dec | 15 |
| cargo class | code | 4 |
| broker ref | str | 14 |
| vessel name | str | 40 |
| status code | code | 3 |
| net amount | dec | 15 |
| gross amount | dec | 15 |

Owner: Operations team.
