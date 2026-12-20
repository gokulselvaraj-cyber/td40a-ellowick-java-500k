# Hull Shipment

Underwriting authority limits apply to the hull shipment; amounts above the limit go to a referral queue.
The nightly batch picks up open hull shipment records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| shipment no | str | 12 |
| hull ref | str | 12 |
| effective date | date | 8 |
| peril code | code | 4 |
| cargo class | code | 4 |
| sum insured | dec | 15 |
| expiry date | date | 8 |
| currency code | code | 3 |
| created by | str | 12 |
| tax amount | dec | 13 |

Owner: Finance team.
