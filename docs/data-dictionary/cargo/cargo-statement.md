# Cargo Statement

Finance reconciles the cargo statement totals against the ledger at the end of each period.
The nightly batch picks up open cargo statement records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| cargo ref | str | 16 |
| lien flag | bool | 1 |
| country code | code | 2 |
| port of discharge | str | 5 |
| created ts | ts | 26 |
| quantity | int | 9 |
| contact email | str | 80 |
| currency code | code | 3 |

Owner: Reinsurance team.
