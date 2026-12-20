# Transit Hold

Every change to a transit hold is written to the audit table with the user id and a timestamp.
Every change to a transit hold is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| hold no | str | 12 |
| transit ref | str | 16 |
| surveyor ref | str | 12 |
| port of discharge | str | 5 |
| currency code | code | 3 |
| updated ts | ts | 26 |
| line count | int | 5 |
| created ts | ts | 26 |
| approved flag | bool | 1 |
| treaty ref | str | 12 |
| reserve amount | dec | 15 |
| net amount | dec | 15 |
| vessel name | str | 40 |

Owner: Claims team.
