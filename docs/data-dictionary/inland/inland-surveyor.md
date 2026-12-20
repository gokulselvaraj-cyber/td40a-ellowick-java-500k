# Inland Surveyor

The inland surveyor is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the inland surveyor; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| surveyor no | str | 12 |
| inland ref | str | 16 |
| lien flag | bool | 1 |
| quantity | int | 9 |
| insured name | str | 60 |
| broker ref | str | 14 |
| remarks | str | 120 |
| treaty ref | str | 12 |
| cancelled flag | bool | 1 |

Owner: Underwriting team.
