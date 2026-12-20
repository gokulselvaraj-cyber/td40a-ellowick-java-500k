# Liability Insured

Every change to a liability insured is written to the audit table with the user id and a timestamp.
Every change to a liability insured is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| insured no | str | 12 |
| liability ref | str | 16 |
| status code | code | 3 |
| treaty ref | str | 12 |
| line count | int | 5 |
| lien flag | bool | 1 |
| reserve amount | dec | 15 |
| created by | str | 12 |
| gross weight kg | dec | 11 |
| rate pct | dec | 7 |
| currency code | code | 3 |

Owner: Operations team.
