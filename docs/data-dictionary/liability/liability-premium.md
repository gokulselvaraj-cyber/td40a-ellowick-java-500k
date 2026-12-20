# Liability Premium

The liability premium is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the liability premium; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| liability ref | str | 12 |
| treaty ref | str | 12 |
| priority | int | 3 |
| port of loading | str | 5 |
| voyage ref | str | 16 |
| gross weight kg | dec | 11 |
| contact email | str | 80 |
| line count | int | 5 |
| created by | str | 12 |
| broker ref | str | 14 |
| cancelled flag | bool | 1 |

Owner: Reinsurance team.
