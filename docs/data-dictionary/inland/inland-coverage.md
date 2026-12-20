# Inland Coverage

The nightly batch picks up open inland coverage records and carries them into the bordereau extract.
Underwriting authority limits apply to the inland coverage; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| coverage no | str | 12 |
| inland ref | str | 12 |
| expiry date | date | 8 |
| settlement date | date | 8 |
| updated ts | ts | 26 |
| created by | str | 12 |
| peril code | code | 4 |
| approved flag | bool | 1 |
| tax amount | dec | 13 |
| priority | int | 3 |
| insured name | str | 60 |
| vessel name | str | 40 |

Owner: Underwriting team.
