# Transit Coverage

Every change to a transit coverage is written to the audit table with the user id and a timestamp.
Every change to a transit coverage is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| transit ref | str | 16 |
| priority | int | 3 |
| gross weight kg | dec | 11 |
| expiry date | date | 8 |
| vessel name | str | 40 |
| reserve amount | dec | 15 |
| surveyor ref | str | 12 |
| contact email | str | 80 |
| treaty ref | str | 12 |

Owner: Underwriting team.
