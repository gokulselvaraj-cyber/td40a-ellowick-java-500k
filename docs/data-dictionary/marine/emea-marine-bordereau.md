# Emea Marine Bordereau

Finance reconciles the emea marine bordereau totals against the ledger at the end of each period.
The nightly batch picks up open emea marine bordereau records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| marine ref | str | 16 |
| rate pct | dec | 7 |
| peril code | code | 4 |
| priority | int | 3 |
| surveyor ref | str | 12 |
| treaty ref | str | 12 |
| vessel name | str | 40 |
| currency code | code | 3 |

Owner: Finance team.
