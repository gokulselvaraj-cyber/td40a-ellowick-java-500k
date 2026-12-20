# Storage Accumulation

Underwriting authority limits apply to the storage accumulation; amounts above the limit go to a referral queue.
Every change to a storage accumulation is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| accumulation no | str | 12 |
| storage ref | str | 12 |
| insured name | str | 60 |
| rate pct | dec | 7 |
| gross weight kg | dec | 11 |
| gross amount | dec | 15 |
| net amount | dec | 15 |
| peril code | code | 4 |
| country code | code | 2 |

Owner: Finance team.
