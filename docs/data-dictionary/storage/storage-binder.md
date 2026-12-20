# Storage Binder

The nightly batch picks up open storage binder records and carries them into the bordereau extract.
Finance reconciles the storage binder totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| binder no | str | 12 |
| storage ref | str | 12 |
| cancelled flag | bool | 1 |
| peril code | code | 4 |
| lien flag | bool | 1 |
| contact email | str | 80 |
| net amount | dec | 15 |
| cargo class | code | 4 |
| line count | int | 5 |
| created ts | ts | 26 |
| port of discharge | str | 5 |
| vessel name | str | 40 |
| currency code | code | 3 |
| remarks | str | 120 |

Owner: Operations team.
