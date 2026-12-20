# Transit Warranty

Finance reconciles the transit warranty totals against the ledger at the end of each period.
Every change to a transit warranty is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| warranty no | str | 12 |
| transit ref | str | 16 |
| tax amount | dec | 13 |
| quantity | int | 9 |
| port of discharge | str | 5 |
| sum insured | dec | 15 |
| updated ts | ts | 26 |
| broker ref | str | 14 |
| gross amount | dec | 15 |
| line count | int | 5 |
| status code | code | 3 |
| peril code | code | 4 |

Owner: Finance team.
