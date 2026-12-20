# Offshore Bordereau

The nightly batch picks up open offshore bordereau records and carries them into the bordereau extract.
Underwriting authority limits apply to the offshore bordereau; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| bordereau no | str | 12 |
| offshore ref | str | 12 |
| effective date | date | 8 |
| gross amount | dec | 15 |
| lien flag | bool | 1 |
| deductible amount | dec | 15 |
| vessel name | str | 40 |
| reserve amount | dec | 15 |
| insured name | str | 60 |

Owner: Operations team.
