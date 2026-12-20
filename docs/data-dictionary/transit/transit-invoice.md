# Transit Invoice

Every change to a transit invoice is written to the audit table with the user id and a timestamp.
The nightly batch picks up open transit invoice records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| invoice no | str | 12 |
| transit ref | str | 12 |
| quantity | int | 9 |
| created ts | ts | 26 |
| lien flag | bool | 1 |
| rate pct | dec | 7 |
| sum insured | dec | 15 |
| port of loading | str | 5 |
| vessel name | str | 40 |
| approved flag | bool | 1 |

Owner: Finance team.
