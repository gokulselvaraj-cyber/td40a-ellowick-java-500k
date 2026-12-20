# Inland Retrocession

The nightly batch picks up open inland retrocession records and carries them into the bordereau extract.
Finance reconciles the inland retrocession totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| retrocession no | str | 12 |
| inland ref | str | 10 |
| settlement date | date | 8 |
| port of discharge | str | 5 |
| contact email | str | 80 |
| port of loading | str | 5 |
| lien flag | bool | 1 |
| vessel name | str | 40 |
| treaty ref | str | 12 |
| expiry date | date | 8 |
| updated ts | ts | 26 |
| rate pct | dec | 7 |
| sum insured | dec | 15 |

Owner: Finance team.
