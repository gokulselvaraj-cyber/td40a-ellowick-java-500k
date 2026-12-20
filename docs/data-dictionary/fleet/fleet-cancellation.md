# Fleet Cancellation

The nightly batch picks up open fleet cancellation records and carries them into the bordereau extract.
Underwriting authority limits apply to the fleet cancellation; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| cancellation no | str | 12 |
| fleet ref | str | 12 |
| status code | code | 3 |
| tax amount | dec | 13 |
| broker ref | str | 14 |
| net amount | dec | 15 |
| currency code | code | 3 |
| gross amount | dec | 15 |
| cargo class | code | 4 |

Owner: Reinsurance team.
