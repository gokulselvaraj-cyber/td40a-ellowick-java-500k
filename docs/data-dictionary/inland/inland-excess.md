# Inland Excess

Every change to a inland excess is written to the audit table with the user id and a timestamp.
Every change to a inland excess is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| excess no | str | 12 |
| inland ref | str | 12 |
| country code | code | 2 |
| remarks | str | 120 |
| broker ref | str | 14 |
| expiry date | date | 8 |
| container count | int | 5 |
| effective date | date | 8 |
| contact email | str | 80 |
| priority | int | 3 |
| reserve amount | dec | 15 |
| currency code | code | 3 |
| deductible amount | dec | 15 |
| net amount | dec | 15 |

Owner: Claims team.
