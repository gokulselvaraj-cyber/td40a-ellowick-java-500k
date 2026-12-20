# Offshore Clause

The nightly batch picks up open offshore clause records and carries them into the bordereau extract.
Underwriting authority limits apply to the offshore clause; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| clause no | str | 12 |
| offshore ref | str | 10 |
| gross weight kg | dec | 11 |
| gross amount | dec | 15 |
| tax amount | dec | 13 |
| lien flag | bool | 1 |
| sum insured | dec | 15 |
| quantity | int | 9 |
| reserve amount | dec | 15 |
| surveyor ref | str | 12 |

Owner: Finance team.
