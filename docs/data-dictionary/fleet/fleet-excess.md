# Fleet Excess

Underwriting authority limits apply to the fleet excess; amounts above the limit go to a referral queue.
Every change to a fleet excess is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| excess no | str | 12 |
| fleet ref | str | 10 |
| broker ref | str | 14 |
| approved flag | bool | 1 |
| rate pct | dec | 7 |
| sum insured | dec | 15 |
| cancelled flag | bool | 1 |
| lien flag | bool | 1 |
| contact email | str | 80 |
| priority | int | 3 |

Owner: Finance team.
