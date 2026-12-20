# Emea Cargo Exclusion

Every change to a emea cargo exclusion is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the emea cargo exclusion; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| exclusion no | str | 12 |
| cargo ref | str | 16 |
| insured name | str | 60 |
| gross amount | dec | 15 |
| lien flag | bool | 1 |
| port of discharge | str | 5 |
| created ts | ts | 26 |
| status code | code | 3 |
| effective date | date | 8 |
| tax amount | dec | 13 |
| surveyor ref | str | 12 |

Owner: Reinsurance team.
