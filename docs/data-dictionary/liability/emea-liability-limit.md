# Emea Liability Limit

Finance reconciles the emea liability limit totals against the ledger at the end of each period.
Underwriting authority limits apply to the emea liability limit; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| liability ref | str | 12 |
| line count | int | 5 |
| expiry date | date | 8 |
| lien flag | bool | 1 |
| gross weight kg | dec | 11 |
| sum insured | dec | 15 |
| surveyor ref | str | 12 |
| gross amount | dec | 15 |

Owner: Reinsurance team.
