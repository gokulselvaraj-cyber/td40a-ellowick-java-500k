# Emea Project Vessel

Every change to a emea project vessel is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the emea project vessel; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| vessel no | str | 12 |
| project ref | str | 16 |
| cancelled flag | bool | 1 |
| status code | code | 3 |
| cargo class | code | 4 |
| quantity | int | 9 |
| deductible amount | dec | 15 |
| net amount | dec | 15 |
| rate pct | dec | 7 |
| effective date | date | 8 |
| gross weight kg | dec | 11 |

Owner: Reinsurance team.
