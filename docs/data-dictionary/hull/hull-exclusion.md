# Hull Exclusion

Underwriting authority limits apply to the hull exclusion; amounts above the limit go to a referral queue.
Every change to a hull exclusion is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| exclusion no | str | 12 |
| hull ref | str | 10 |
| effective date | date | 8 |
| lien flag | bool | 1 |
| tax amount | dec | 13 |
| created by | str | 12 |
| deductible amount | dec | 15 |
| status code | code | 3 |
| treaty ref | str | 12 |
| voyage ref | str | 16 |
| reserve amount | dec | 15 |
| country code | code | 2 |

Owner: Underwriting team.
