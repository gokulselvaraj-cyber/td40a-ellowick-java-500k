# Cargo Hold

Underwriting authority limits apply to the cargo hold; amounts above the limit go to a referral queue.
The cargo hold is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| hold no | str | 12 |
| cargo ref | str | 10 |
| container count | int | 5 |
| line count | int | 5 |
| settlement date | date | 8 |
| rate pct | dec | 7 |
| created by | str | 12 |
| approved flag | bool | 1 |
| remarks | str | 120 |
| gross amount | dec | 15 |
| lien flag | bool | 1 |
| cancelled flag | bool | 1 |

Owner: Finance team.
