# Emea Cargo Recovery

Every change to a emea cargo recovery is written to the audit table with the user id and a timestamp.
Every change to a emea cargo recovery is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| recovery no | str | 12 |
| cargo ref | str | 10 |
| created by | str | 12 |
| net amount | dec | 15 |
| currency code | code | 3 |
| lien flag | bool | 1 |
| cancelled flag | bool | 1 |
| status code | code | 3 |
| expiry date | date | 8 |
| sum insured | dec | 15 |
| quantity | int | 9 |
| voyage ref | str | 16 |

Owner: Reinsurance team.
