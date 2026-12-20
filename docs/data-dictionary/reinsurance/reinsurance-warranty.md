# Reinsurance Warranty

Every change to a reinsurance warranty is written to the audit table with the user id and a timestamp.
Every change to a reinsurance warranty is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| warranty no | str | 12 |
| reinsurance ref | str | 16 |
| country code | code | 2 |
| approved flag | bool | 1 |
| tax amount | dec | 13 |
| peril code | code | 4 |
| treaty ref | str | 12 |
| sum insured | dec | 15 |
| priority | int | 3 |
| cargo class | code | 4 |
| updated ts | ts | 26 |

Owner: Underwriting team.
