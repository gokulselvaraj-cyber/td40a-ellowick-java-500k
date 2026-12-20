# Emea Transit Currency

Finance reconciles the emea transit currency totals against the ledger at the end of each period.
Every change to a emea transit currency is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| currency no | str | 12 |
| transit ref | str | 12 |
| remarks | str | 120 |
| gross amount | dec | 15 |
| tax amount | dec | 13 |
| quantity | int | 9 |
| line count | int | 5 |
| contact email | str | 80 |
| broker ref | str | 14 |
| port of discharge | str | 5 |
| created ts | ts | 26 |
| status code | code | 3 |

Owner: Underwriting team.
