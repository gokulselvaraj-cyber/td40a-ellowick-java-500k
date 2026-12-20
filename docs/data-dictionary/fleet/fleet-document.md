# Fleet Document

Underwriting authority limits apply to the fleet document; amounts above the limit go to a referral queue.
The nightly batch picks up open fleet document records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| document no | str | 12 |
| fleet ref | str | 10 |
| line count | int | 5 |
| surveyor ref | str | 12 |
| vessel name | str | 40 |
| port of discharge | str | 5 |
| created ts | ts | 26 |
| created by | str | 12 |
| currency code | code | 3 |
| country code | code | 2 |
| settlement date | date | 8 |
| deductible amount | dec | 15 |
| updated ts | ts | 26 |

Owner: Claims team.
