# Emea Transit Inspection

Every change to a emea transit inspection is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the emea transit inspection; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| inspection no | str | 12 |
| transit ref | str | 10 |
| voyage ref | str | 16 |
| priority | int | 3 |
| reserve amount | dec | 15 |
| net amount | dec | 15 |
| settlement date | date | 8 |
| peril code | code | 4 |
| gross weight kg | dec | 11 |
| cancelled flag | bool | 1 |
| rate pct | dec | 7 |
| insured name | str | 60 |
| deductible amount | dec | 15 |

Owner: Underwriting team.
