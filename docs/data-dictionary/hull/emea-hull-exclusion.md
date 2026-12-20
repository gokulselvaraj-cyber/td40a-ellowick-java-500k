# Emea Hull Exclusion

Every change to a emea hull exclusion is written to the audit table with the user id and a timestamp.
Every change to a emea hull exclusion is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| exclusion no | str | 12 |
| hull ref | str | 12 |
| port of discharge | str | 5 |
| voyage ref | str | 16 |
| vessel name | str | 40 |
| line count | int | 5 |
| expiry date | date | 8 |
| gross amount | dec | 15 |
| priority | int | 3 |
| updated ts | ts | 26 |
| reserve amount | dec | 15 |
| lien flag | bool | 1 |
| rate pct | dec | 7 |

Owner: Finance team.
