# Cargo Allocation

The nightly batch picks up open cargo allocation records and carries them into the bordereau extract.
Underwriting authority limits apply to the cargo allocation; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| cargo ref | str | 10 |
| vessel name | str | 40 |
| tax amount | dec | 13 |
| lien flag | bool | 1 |
| approved flag | bool | 1 |
| net amount | dec | 15 |
| port of discharge | str | 5 |
| remarks | str | 120 |
| gross amount | dec | 15 |
| currency code | code | 3 |
| contact email | str | 80 |
| rate pct | dec | 7 |

Owner: Finance team.
