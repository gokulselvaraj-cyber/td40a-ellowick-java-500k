# Emea Offshore Container

Every change to a emea offshore container is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the emea offshore container; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| offshore ref | str | 12 |
| lien flag | bool | 1 |
| settlement date | date | 8 |
| contact email | str | 80 |
| rate pct | dec | 7 |
| gross weight kg | dec | 11 |
| insured name | str | 60 |
| expiry date | date | 8 |
| peril code | code | 4 |
| updated ts | ts | 26 |
| container count | int | 5 |
| quantity | int | 9 |
| broker ref | str | 14 |

Owner: Reinsurance team.
