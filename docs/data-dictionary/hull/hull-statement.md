# Hull Statement

The nightly batch picks up open hull statement records and carries them into the bordereau extract.
Finance reconciles the hull statement totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| hull ref | str | 12 |
| rate pct | dec | 7 |
| created by | str | 12 |
| port of discharge | str | 5 |
| treaty ref | str | 12 |
| tax amount | dec | 13 |
| reserve amount | dec | 15 |
| vessel name | str | 40 |
| created ts | ts | 26 |
| country code | code | 2 |
| cargo class | code | 4 |

Owner: Reinsurance team.
