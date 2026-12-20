# Emea Transit Warranty

Underwriting authority limits apply to the emea transit warranty; amounts above the limit go to a referral queue.
The nightly batch picks up open emea transit warranty records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| warranty no | str | 12 |
| transit ref | str | 16 |
| line count | int | 5 |
| expiry date | date | 8 |
| voyage ref | str | 16 |
| port of discharge | str | 5 |
| approved flag | bool | 1 |
| port of loading | str | 5 |
| settlement date | date | 8 |
| reserve amount | dec | 15 |
| effective date | date | 8 |
| treaty ref | str | 12 |

Owner: Finance team.
