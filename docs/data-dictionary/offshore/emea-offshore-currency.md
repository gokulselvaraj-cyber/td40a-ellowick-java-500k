# Emea Offshore Currency

Underwriting authority limits apply to the emea offshore currency; amounts above the limit go to a referral queue.
Finance reconciles the emea offshore currency totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| offshore ref | str | 12 |
| contact email | str | 80 |
| reserve amount | dec | 15 |
| remarks | str | 120 |
| voyage ref | str | 16 |
| quantity | int | 9 |
| line count | int | 5 |
| vessel name | str | 40 |
| cancelled flag | bool | 1 |
| expiry date | date | 8 |
| approved flag | bool | 1 |
| surveyor ref | str | 12 |
| lien flag | bool | 1 |

Owner: Finance team.
