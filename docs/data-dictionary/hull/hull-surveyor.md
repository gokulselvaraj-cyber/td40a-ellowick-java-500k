# Hull Surveyor

Every change to a hull surveyor is written to the audit table with the user id and a timestamp.
Every change to a hull surveyor is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| surveyor no | str | 12 |
| hull ref | str | 10 |
| remarks | str | 120 |
| lien flag | bool | 1 |
| contact email | str | 80 |
| port of discharge | str | 5 |
| expiry date | date | 8 |
| created by | str | 12 |
| sum insured | dec | 15 |
| quantity | int | 9 |
| settlement date | date | 8 |
| cargo class | code | 4 |
| gross amount | dec | 15 |

Owner: Reinsurance team.
