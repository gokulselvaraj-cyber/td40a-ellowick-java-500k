# Emea Inland Accumulation

The emea inland accumulation is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea inland accumulation; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| inland ref | str | 16 |
| reserve amount | dec | 15 |
| lien flag | bool | 1 |
| broker ref | str | 14 |
| quantity | int | 9 |
| sum insured | dec | 15 |
| currency code | code | 3 |
| updated ts | ts | 26 |
| created by | str | 12 |
| gross weight kg | dec | 11 |

Owner: Underwriting team.
