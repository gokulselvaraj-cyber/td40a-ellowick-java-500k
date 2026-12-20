# Inland Voyage

The nightly batch picks up open inland voyage records and carries them into the bordereau extract.
Underwriting authority limits apply to the inland voyage; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| inland ref | str | 12 |
| net amount | dec | 15 |
| cancelled flag | bool | 1 |
| remarks | str | 120 |
| line count | int | 5 |
| port of loading | str | 5 |
| surveyor ref | str | 12 |
| treaty ref | str | 12 |

Owner: Finance team.
