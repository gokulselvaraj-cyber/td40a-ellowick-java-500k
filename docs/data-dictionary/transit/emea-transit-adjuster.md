# Emea Transit Adjuster

Every change to a emea transit adjuster is written to the audit table with the user id and a timestamp.
Finance reconciles the emea transit adjuster totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| adjuster no | str | 12 |
| transit ref | str | 16 |
| lien flag | bool | 1 |
| cargo class | code | 4 |
| net amount | dec | 15 |
| container count | int | 5 |
| peril code | code | 4 |
| treaty ref | str | 12 |
| port of discharge | str | 5 |
| created by | str | 12 |
| status code | code | 3 |
| port of loading | str | 5 |

Owner: Operations team.
