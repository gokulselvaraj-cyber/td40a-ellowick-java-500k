# Storage Treaty

The nightly batch picks up open storage treaty records and carries them into the bordereau extract.
Underwriting authority limits apply to the storage treaty; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| storage ref | str | 12 |
| insured name | str | 60 |
| priority | int | 3 |
| approved flag | bool | 1 |
| treaty ref | str | 12 |
| tax amount | dec | 13 |
| updated ts | ts | 26 |
| vessel name | str | 40 |

Owner: Reinsurance team.
