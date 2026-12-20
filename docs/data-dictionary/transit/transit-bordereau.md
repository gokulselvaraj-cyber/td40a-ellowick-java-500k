# Transit Bordereau

Every change to a transit bordereau is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the transit bordereau; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| transit ref | str | 16 |
| treaty ref | str | 12 |
| remarks | str | 120 |
| reserve amount | dec | 15 |
| insured name | str | 60 |
| gross amount | dec | 15 |
| gross weight kg | dec | 11 |
| surveyor ref | str | 12 |
| broker ref | str | 14 |
| cancelled flag | bool | 1 |
| updated ts | ts | 26 |
| tax amount | dec | 13 |

Owner: Operations team.
