# Broker Journal

The nightly batch picks up open broker journal records and carries them into the bordereau extract.
Finance reconciles the broker journal totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| journal no | str | 12 |
| broker ref | str | 10 |
| insured name | str | 60 |
| treaty ref | str | 12 |
| gross weight kg | dec | 11 |
| lien flag | bool | 1 |
| reserve amount | dec | 15 |
| currency code | code | 3 |
| container count | int | 5 |
| cancelled flag | bool | 1 |

Owner: Operations team.
