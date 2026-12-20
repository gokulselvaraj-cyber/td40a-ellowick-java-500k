# Hull Invoice

Every change to a hull invoice is written to the audit table with the user id and a timestamp.
The nightly batch picks up open hull invoice records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| invoice no | str | 12 |
| hull ref | str | 10 |
| approved flag | bool | 1 |
| net amount | dec | 15 |
| port of discharge | str | 5 |
| expiry date | date | 8 |
| gross weight kg | dec | 11 |
| currency code | code | 3 |
| tax amount | dec | 13 |
| updated ts | ts | 26 |

Owner: Underwriting team.
