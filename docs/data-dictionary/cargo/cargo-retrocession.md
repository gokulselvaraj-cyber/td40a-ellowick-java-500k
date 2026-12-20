# Cargo Retrocession

Underwriting authority limits apply to the cargo retrocession; amounts above the limit go to a referral queue.
The cargo retrocession is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| retrocession no | str | 12 |
| cargo ref | str | 10 |
| country code | code | 2 |
| broker ref | str | 14 |
| port of discharge | str | 5 |
| lien flag | bool | 1 |
| created by | str | 12 |
| currency code | code | 3 |
| expiry date | date | 8 |
| cargo class | code | 4 |

Owner: Underwriting team.
