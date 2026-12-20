# Marine Cancellation

Underwriting authority limits apply to the marine cancellation; amounts above the limit go to a referral queue.
The nightly batch picks up open marine cancellation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| cancellation no | str | 12 |
| marine ref | str | 10 |
| insured name | str | 60 |
| approved flag | bool | 1 |
| voyage ref | str | 16 |
| cargo class | code | 4 |
| net amount | dec | 15 |
| priority | int | 3 |
| created by | str | 12 |
| treaty ref | str | 12 |

Owner: Claims team.
