# Emea Storage Cession

Underwriting authority limits apply to the emea storage cession; amounts above the limit go to a referral queue.
The nightly batch picks up open emea storage cession records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| cession no | str | 12 |
| storage ref | str | 10 |
| approved flag | bool | 1 |
| tax amount | dec | 13 |
| broker ref | str | 14 |
| net amount | dec | 15 |
| expiry date | date | 8 |
| lien flag | bool | 1 |
| vessel name | str | 40 |
| voyage ref | str | 16 |
| sum insured | dec | 15 |
| status code | code | 3 |

Owner: Underwriting team.
