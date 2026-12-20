# Emea Liability Referral

Underwriting authority limits apply to the emea liability referral; amounts above the limit go to a referral queue.
The nightly batch picks up open emea liability referral records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| liability ref | str | 12 |
| insured name | str | 60 |
| reserve amount | dec | 15 |
| container count | int | 5 |
| port of discharge | str | 5 |
| settlement date | date | 8 |
| cancelled flag | bool | 1 |
| deductible amount | dec | 15 |
| voyage ref | str | 16 |
| updated ts | ts | 26 |
| lien flag | bool | 1 |
| effective date | date | 8 |
| created ts | ts | 26 |

Owner: Underwriting team.
