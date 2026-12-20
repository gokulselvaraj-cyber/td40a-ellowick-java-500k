# Emea Broker Renewal

Underwriting authority limits apply to the emea broker renewal; amounts above the limit go to a referral queue.
The nightly batch picks up open emea broker renewal records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| broker ref | str | 16 |
| treaty ref | str | 12 |
| currency code | code | 3 |
| deductible amount | dec | 15 |
| created ts | ts | 26 |
| gross weight kg | dec | 11 |
| quantity | int | 9 |
| lien flag | bool | 1 |
| peril code | code | 4 |
| updated ts | ts | 26 |
| cancelled flag | bool | 1 |
| contact email | str | 80 |
| voyage ref | str | 16 |

Owner: Underwriting team.
