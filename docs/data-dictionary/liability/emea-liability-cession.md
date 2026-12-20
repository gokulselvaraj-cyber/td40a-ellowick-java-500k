# Emea Liability Cession

Underwriting authority limits apply to the emea liability cession; amounts above the limit go to a referral queue.
The nightly batch picks up open emea liability cession records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| cession no | str | 12 |
| liability ref | str | 12 |
| country code | code | 2 |
| priority | int | 3 |
| currency code | code | 3 |
| created by | str | 12 |
| sum insured | dec | 15 |
| net amount | dec | 15 |
| container count | int | 5 |
| port of loading | str | 5 |

Owner: Reinsurance team.
