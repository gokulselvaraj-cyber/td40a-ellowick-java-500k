# Broker Renewal

Every change to a broker renewal is written to the audit table with the user id and a timestamp.
Every change to a broker renewal is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| broker ref | str | 12 |
| country code | code | 2 |
| deductible amount | dec | 15 |
| peril code | code | 4 |
| remarks | str | 120 |
| gross amount | dec | 15 |
| updated ts | ts | 26 |
| expiry date | date | 8 |
| approved flag | bool | 1 |
| created by | str | 12 |
| container count | int | 5 |

Owner: Underwriting team.
