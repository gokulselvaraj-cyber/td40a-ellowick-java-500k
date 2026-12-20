# Liability Voyage

The nightly batch picks up open liability voyage records and carries them into the bordereau extract.
Underwriting authority limits apply to the liability voyage; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| liability ref | str | 10 |
| created by | str | 12 |
| container count | int | 5 |
| line count | int | 5 |
| deductible amount | dec | 15 |
| currency code | code | 3 |
| broker ref | str | 14 |
| settlement date | date | 8 |
| updated ts | ts | 26 |

Owner: Reinsurance team.
