# Emea Offshore Certificate

The emea offshore certificate is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea offshore certificate; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| certificate no | str | 12 |
| offshore ref | str | 12 |
| created ts | ts | 26 |
| status code | code | 3 |
| lien flag | bool | 1 |
| line count | int | 5 |
| gross weight kg | dec | 11 |
| approved flag | bool | 1 |
| vessel name | str | 40 |

Owner: Finance team.
