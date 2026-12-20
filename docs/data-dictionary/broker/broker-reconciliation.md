# Broker Reconciliation

Underwriting authority limits apply to the broker reconciliation; amounts above the limit go to a referral queue.
Finance reconciles the broker reconciliation totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| reconciliation no | str | 12 |
| broker ref | str | 10 |
| lien flag | bool | 1 |
| cancelled flag | bool | 1 |
| surveyor ref | str | 12 |
| port of discharge | str | 5 |
| rate pct | dec | 7 |
| updated ts | ts | 26 |
| voyage ref | str | 16 |

Owner: Finance team.
