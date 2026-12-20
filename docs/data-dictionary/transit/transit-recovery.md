# Transit Recovery

Every change to a transit recovery is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the transit recovery; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| recovery no | str | 12 |
| transit ref | str | 16 |
| insured name | str | 60 |
| broker ref | str | 14 |
| created by | str | 12 |
| country code | code | 2 |
| gross amount | dec | 15 |
| line count | int | 5 |
| quantity | int | 9 |
| sum insured | dec | 15 |
| tax amount | dec | 13 |
| contact email | str | 80 |
| surveyor ref | str | 12 |

Owner: Claims team.
