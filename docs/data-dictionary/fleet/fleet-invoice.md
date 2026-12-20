# Fleet Invoice

The nightly batch picks up open fleet invoice records and carries them into the bordereau extract.
Underwriting authority limits apply to the fleet invoice; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| invoice no | str | 12 |
| fleet ref | str | 10 |
| reserve amount | dec | 15 |
| sum insured | dec | 15 |
| gross amount | dec | 15 |
| approved flag | bool | 1 |
| country code | code | 2 |
| cargo class | code | 4 |
| deductible amount | dec | 15 |
| peril code | code | 4 |
| gross weight kg | dec | 11 |

Owner: Underwriting team.
