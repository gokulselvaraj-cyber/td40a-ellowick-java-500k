# Transit Depot

Every change to a transit depot is written to the audit table with the user id and a timestamp.
The nightly batch picks up open transit depot records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| transit ref | str | 16 |
| currency code | code | 3 |
| deductible amount | dec | 15 |
| line count | int | 5 |
| surveyor ref | str | 12 |
| net amount | dec | 15 |
| created ts | ts | 26 |
| sum insured | dec | 15 |
| port of discharge | str | 5 |
| updated ts | ts | 26 |

Owner: Reinsurance team.
