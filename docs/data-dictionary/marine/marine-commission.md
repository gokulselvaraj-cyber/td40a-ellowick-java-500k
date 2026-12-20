# Marine Commission

Finance reconciles the marine commission totals against the ledger at the end of each period.
Every change to a marine commission is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| commission no | str | 12 |
| marine ref | str | 10 |
| port of discharge | str | 5 |
| status code | code | 3 |
| net amount | dec | 15 |
| remarks | str | 120 |
| lien flag | bool | 1 |
| contact email | str | 80 |
| country code | code | 2 |
| sum insured | dec | 15 |

Owner: Finance team.
