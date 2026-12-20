# Broker Quote

The nightly batch picks up open broker quote records and carries them into the bordereau extract.
Underwriting authority limits apply to the broker quote; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| quote no | str | 12 |
| broker ref | str | 12 |
| effective date | date | 8 |
| reserve amount | dec | 15 |
| treaty ref | str | 12 |
| gross amount | dec | 15 |
| priority | int | 3 |
| peril code | code | 4 |
| approved flag | bool | 1 |
| net amount | dec | 15 |

Owner: Reinsurance team.
