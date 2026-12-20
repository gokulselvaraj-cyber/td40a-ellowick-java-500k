# Hull Voyage

Every change to a hull voyage is written to the audit table with the user id and a timestamp.
The hull voyage is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| hull ref | str | 16 |
| sum insured | dec | 15 |
| updated ts | ts | 26 |
| effective date | date | 8 |
| expiry date | date | 8 |
| net amount | dec | 15 |
| surveyor ref | str | 12 |
| insured name | str | 60 |
| gross weight kg | dec | 11 |
| contact email | str | 80 |

Owner: Finance team.
