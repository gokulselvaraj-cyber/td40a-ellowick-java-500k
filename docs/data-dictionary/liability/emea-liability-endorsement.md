# Emea Liability Endorsement

The nightly batch picks up open emea liability endorsement records and carries them into the bordereau extract.
Underwriting authority limits apply to the emea liability endorsement; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| liability ref | str | 10 |
| created ts | ts | 26 |
| quantity | int | 9 |
| country code | code | 2 |
| currency code | code | 3 |
| cancelled flag | bool | 1 |
| port of loading | str | 5 |
| created by | str | 12 |
| priority | int | 3 |
| deductible amount | dec | 15 |

Owner: Reinsurance team.
