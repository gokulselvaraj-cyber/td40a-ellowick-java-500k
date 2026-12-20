# Broker Commission

Finance reconciles the broker commission totals against the ledger at the end of each period.
Every change to a broker commission is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| commission no | str | 12 |
| broker ref | str | 16 |
| reserve amount | dec | 15 |
| country code | code | 2 |
| port of discharge | str | 5 |
| priority | int | 3 |
| cargo class | code | 4 |
| remarks | str | 120 |
| created by | str | 12 |
| updated ts | ts | 26 |
| gross amount | dec | 15 |
| effective date | date | 8 |
| deductible amount | dec | 15 |

Owner: Claims team.
