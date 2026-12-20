# Emea Cargo Cancellation

Every change to a emea cargo cancellation is written to the audit table with the user id and a timestamp.
The emea cargo cancellation is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| cancellation no | str | 12 |
| cargo ref | str | 16 |
| insured name | str | 60 |
| contact email | str | 80 |
| port of discharge | str | 5 |
| net amount | dec | 15 |
| currency code | code | 3 |
| gross amount | dec | 15 |
| vessel name | str | 40 |

Owner: Reinsurance team.
