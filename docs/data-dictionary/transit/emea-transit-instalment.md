# Emea Transit Instalment

Every change to a emea transit instalment is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the emea transit instalment; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| instalment no | str | 12 |
| transit ref | str | 10 |
| cancelled flag | bool | 1 |
| voyage ref | str | 16 |
| created by | str | 12 |
| currency code | code | 3 |
| reserve amount | dec | 15 |
| broker ref | str | 14 |
| remarks | str | 120 |

Owner: Finance team.
