# Emea Reinsurance Accumulation

The nightly batch picks up open emea reinsurance accumulation records and carries them into the bordereau extract.
Underwriting authority limits apply to the emea reinsurance accumulation; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| reinsurance ref | str | 16 |
| effective date | date | 8 |
| created ts | ts | 26 |
| insured name | str | 60 |
| reserve amount | dec | 15 |
| expiry date | date | 8 |
| gross amount | dec | 15 |
| port of discharge | str | 5 |
| settlement date | date | 8 |

Owner: Operations team.
