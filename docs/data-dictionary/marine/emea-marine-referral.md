# Emea Marine Referral

Every change to a emea marine referral is written to the audit table with the user id and a timestamp.
The emea marine referral is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| marine ref | str | 10 |
| quantity | int | 9 |
| broker ref | str | 14 |
| vessel name | str | 40 |
| deductible amount | dec | 15 |
| remarks | str | 120 |
| insured name | str | 60 |
| cancelled flag | bool | 1 |
| country code | code | 2 |

Owner: Reinsurance team.
