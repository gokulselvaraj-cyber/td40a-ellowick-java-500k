# Emea Inland Claim

Underwriting authority limits apply to the emea inland claim; amounts above the limit go to a referral queue.
Every change to a emea inland claim is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| claim no | str | 12 |
| inland ref | str | 10 |
| tax amount | dec | 13 |
| line count | int | 5 |
| settlement date | date | 8 |
| vessel name | str | 40 |
| treaty ref | str | 12 |
| priority | int | 3 |
| net amount | dec | 15 |
| lien flag | bool | 1 |
| status code | code | 3 |
| sum insured | dec | 15 |

Owner: Underwriting team.
