# Emea Transit Referral

The nightly batch picks up open emea transit referral records and carries them into the bordereau extract.
Every change to a emea transit referral is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| referral no | str | 12 |
| transit ref | str | 10 |
| insured name | str | 60 |
| port of discharge | str | 5 |
| status code | code | 3 |
| cargo class | code | 4 |
| expiry date | date | 8 |
| effective date | date | 8 |
| voyage ref | str | 16 |
| net amount | dec | 15 |
| currency code | code | 3 |

Owner: Finance team.
