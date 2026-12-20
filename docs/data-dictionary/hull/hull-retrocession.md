# Hull Retrocession

Underwriting authority limits apply to the hull retrocession; amounts above the limit go to a referral queue.
Every change to a hull retrocession is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| retrocession no | str | 12 |
| hull ref | str | 16 |
| cargo class | code | 4 |
| expiry date | date | 8 |
| remarks | str | 120 |
| net amount | dec | 15 |
| rate pct | dec | 7 |
| country code | code | 2 |
| gross weight kg | dec | 11 |
| priority | int | 3 |
| gross amount | dec | 15 |
| created by | str | 12 |

Owner: Finance team.
