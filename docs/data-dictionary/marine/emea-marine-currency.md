# Emea Marine Currency

Underwriting authority limits apply to the emea marine currency; amounts above the limit go to a referral queue.
Every change to a emea marine currency is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| marine ref | str | 16 |
| country code | code | 2 |
| port of discharge | str | 5 |
| updated ts | ts | 26 |
| created ts | ts | 26 |
| rate pct | dec | 7 |
| surveyor ref | str | 12 |
| voyage ref | str | 16 |
| remarks | str | 120 |
| container count | int | 5 |
| cancelled flag | bool | 1 |
| quantity | int | 9 |
| settlement date | date | 8 |

Owner: Reinsurance team.
