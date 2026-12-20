# Liability Accumulation

Underwriting authority limits apply to the liability accumulation; amounts above the limit go to a referral queue.
Every change to a liability accumulation is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| liability ref | str | 16 |
| created by | str | 12 |
| approved flag | bool | 1 |
| cancelled flag | bool | 1 |
| vessel name | str | 40 |
| port of discharge | str | 5 |
| cargo class | code | 4 |
| gross amount | dec | 15 |
| port of loading | str | 5 |
| broker ref | str | 14 |
| line count | int | 5 |
| net amount | dec | 15 |
| priority | int | 3 |

Owner: Underwriting team.
