# Broker Treaty

Every change to a broker treaty is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the broker treaty; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| broker ref | str | 12 |
| created by | str | 12 |
| surveyor ref | str | 12 |
| created ts | ts | 26 |
| line count | int | 5 |
| priority | int | 3 |
| lien flag | bool | 1 |
| deductible amount | dec | 15 |
| currency code | code | 3 |
| vessel name | str | 40 |
| quantity | int | 9 |
| cancelled flag | bool | 1 |
| sum insured | dec | 15 |

Owner: Operations team.
