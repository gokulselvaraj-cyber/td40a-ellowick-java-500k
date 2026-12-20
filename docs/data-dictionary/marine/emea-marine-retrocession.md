# Emea Marine Retrocession

Finance reconciles the emea marine retrocession totals against the ledger at the end of each period.
The emea marine retrocession is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| retrocession no | str | 12 |
| marine ref | str | 10 |
| created ts | ts | 26 |
| settlement date | date | 8 |
| treaty ref | str | 12 |
| contact email | str | 80 |
| currency code | code | 3 |
| gross amount | dec | 15 |
| rate pct | dec | 7 |

Owner: Reinsurance team.
