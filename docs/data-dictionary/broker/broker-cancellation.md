# Broker Cancellation

The nightly batch picks up open broker cancellation records and carries them into the bordereau extract.
Finance reconciles the broker cancellation totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| cancellation no | str | 12 |
| broker ref | str | 16 |
| currency code | code | 3 |
| created by | str | 12 |
| lien flag | bool | 1 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| line count | int | 5 |
| port of discharge | str | 5 |
| gross amount | dec | 15 |
| container count | int | 5 |

Owner: Operations team.
