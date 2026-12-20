# Liability Referral

The nightly batch picks up open liability referral records and carries them into the bordereau extract.
Underwriting authority limits apply to the liability referral; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| liability ref | str | 16 |
| peril code | code | 4 |
| lien flag | bool | 1 |
| port of discharge | str | 5 |
| surveyor ref | str | 12 |
| line count | int | 5 |
| treaty ref | str | 12 |
| expiry date | date | 8 |
| quantity | int | 9 |
| port of loading | str | 5 |

Owner: Operations team.
