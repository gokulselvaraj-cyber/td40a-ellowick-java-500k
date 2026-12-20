# Offshore Statement

The nightly batch picks up open offshore statement records and carries them into the bordereau extract.
Finance reconciles the offshore statement totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| offshore ref | str | 10 |
| updated ts | ts | 26 |
| remarks | str | 120 |
| created ts | ts | 26 |
| priority | int | 3 |
| deductible amount | dec | 15 |
| gross weight kg | dec | 11 |
| line count | int | 5 |

Owner: Reinsurance team.
