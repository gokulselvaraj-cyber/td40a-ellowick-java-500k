# Offshore Rate

Underwriting authority limits apply to the offshore rate; amounts above the limit go to a referral queue.
The nightly batch picks up open offshore rate records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| rate no | str | 12 |
| offshore ref | str | 12 |
| container count | int | 5 |
| surveyor ref | str | 12 |
| priority | int | 3 |
| vessel name | str | 40 |
| port of loading | str | 5 |
| gross amount | dec | 15 |
| broker ref | str | 14 |
| effective date | date | 8 |
| insured name | str | 60 |
| treaty ref | str | 12 |
| peril code | code | 4 |

Owner: Reinsurance team.
