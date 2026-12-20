# Transit Document

Every change to a transit document is written to the audit table with the user id and a timestamp.
Every change to a transit document is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| document no | str | 12 |
| transit ref | str | 16 |
| approved flag | bool | 1 |
| peril code | code | 4 |
| cancelled flag | bool | 1 |
| quantity | int | 9 |
| line count | int | 5 |
| vessel name | str | 40 |
| gross weight kg | dec | 11 |
| port of loading | str | 5 |
| sum insured | dec | 15 |
| effective date | date | 8 |
| deductible amount | dec | 15 |
| tax amount | dec | 13 |

Owner: Reinsurance team.
