# Liability Reserve

The liability reserve is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the liability reserve; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| reserve no | str | 12 |
| liability ref | str | 12 |
| net amount | dec | 15 |
| remarks | str | 120 |
| gross amount | dec | 15 |
| peril code | code | 4 |
| approved flag | bool | 1 |
| settlement date | date | 8 |
| cargo class | code | 4 |

Owner: Underwriting team.
