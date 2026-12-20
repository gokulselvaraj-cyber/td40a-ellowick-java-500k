# Emea Offshore Slip

Underwriting authority limits apply to the emea offshore slip; amounts above the limit go to a referral queue.
Finance reconciles the emea offshore slip totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| slip no | str | 12 |
| offshore ref | str | 12 |
| settlement date | date | 8 |
| country code | code | 2 |
| treaty ref | str | 12 |
| rate pct | dec | 7 |
| container count | int | 5 |
| effective date | date | 8 |
| cargo class | code | 4 |
| priority | int | 3 |
| approved flag | bool | 1 |
| gross amount | dec | 15 |

Owner: Claims team.
