# Liability Endorsement

Underwriting authority limits apply to the liability endorsement; amounts above the limit go to a referral queue.
Every change to a liability endorsement is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| endorsement no | str | 12 |
| liability ref | str | 16 |
| insured name | str | 60 |
| remarks | str | 120 |
| created by | str | 12 |
| net amount | dec | 15 |
| country code | code | 2 |
| cancelled flag | bool | 1 |
| port of discharge | str | 5 |
| settlement date | date | 8 |
| status code | code | 3 |
| effective date | date | 8 |

Owner: Finance team.
