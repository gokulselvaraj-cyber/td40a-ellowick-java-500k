# Emea Reinsurance Document

Underwriting authority limits apply to the emea reinsurance document; amounts above the limit go to a referral queue.
The nightly batch picks up open emea reinsurance document records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| document no | str | 12 |
| reinsurance ref | str | 10 |
| voyage ref | str | 16 |
| deductible amount | dec | 15 |
| created ts | ts | 26 |
| created by | str | 12 |
| port of loading | str | 5 |
| peril code | code | 4 |
| priority | int | 3 |

Owner: Underwriting team.
