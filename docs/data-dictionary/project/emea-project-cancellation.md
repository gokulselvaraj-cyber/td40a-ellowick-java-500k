# Emea Project Cancellation

Underwriting authority limits apply to the emea project cancellation; amounts above the limit go to a referral queue.
Every change to a emea project cancellation is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| cancellation no | str | 12 |
| project ref | str | 12 |
| cargo class | code | 4 |
| lien flag | bool | 1 |
| created by | str | 12 |
| approved flag | bool | 1 |
| net amount | dec | 15 |
| surveyor ref | str | 12 |
| settlement date | date | 8 |
| port of discharge | str | 5 |
| treaty ref | str | 12 |
| country code | code | 2 |

Owner: Claims team.
