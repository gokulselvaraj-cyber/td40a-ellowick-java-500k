# Liability Recovery

Underwriting authority limits apply to the liability recovery; amounts above the limit go to a referral queue.
The nightly batch picks up open liability recovery records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| recovery no | str | 12 |
| liability ref | str | 16 |
| port of loading | str | 5 |
| effective date | date | 8 |
| updated ts | ts | 26 |
| approved flag | bool | 1 |
| deductible amount | dec | 15 |
| created by | str | 12 |
| priority | int | 3 |

Owner: Underwriting team.
