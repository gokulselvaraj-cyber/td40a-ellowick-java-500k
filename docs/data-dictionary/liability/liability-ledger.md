# Liability Ledger

Every change to a liability ledger is written to the audit table with the user id and a timestamp.
Every change to a liability ledger is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| ledger no | str | 12 |
| liability ref | str | 16 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| expiry date | date | 8 |
| created ts | ts | 26 |
| country code | code | 2 |
| cargo class | code | 4 |
| treaty ref | str | 12 |
| deductible amount | dec | 15 |
| updated ts | ts | 26 |
| contact email | str | 80 |
| tax amount | dec | 13 |

Owner: Operations team.
