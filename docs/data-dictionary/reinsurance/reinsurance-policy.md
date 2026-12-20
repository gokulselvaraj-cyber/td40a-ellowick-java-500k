# Reinsurance Policy

Underwriting authority limits apply to the reinsurance policy; amounts above the limit go to a referral queue.
The nightly batch picks up open reinsurance policy records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| policy no | str | 12 |
| reinsurance ref | str | 16 |
| settlement date | date | 8 |
| approved flag | bool | 1 |
| surveyor ref | str | 12 |
| treaty ref | str | 12 |
| gross weight kg | dec | 11 |
| lien flag | bool | 1 |
| quantity | int | 9 |
| reserve amount | dec | 15 |
| created by | str | 12 |
| effective date | date | 8 |

Owner: Claims team.
