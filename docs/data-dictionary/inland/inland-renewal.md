# Inland Renewal

The nightly batch picks up open inland renewal records and carries them into the bordereau extract.
Underwriting authority limits apply to the inland renewal; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| inland ref | str | 16 |
| deductible amount | dec | 15 |
| remarks | str | 120 |
| peril code | code | 4 |
| broker ref | str | 14 |
| sum insured | dec | 15 |
| tax amount | dec | 13 |
| created by | str | 12 |
| gross weight kg | dec | 11 |
| created ts | ts | 26 |
| lien flag | bool | 1 |
| net amount | dec | 15 |
| insured name | str | 60 |

Owner: Finance team.
