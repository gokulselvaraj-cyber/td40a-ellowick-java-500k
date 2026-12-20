# Fleet Cession

The nightly batch picks up open fleet cession records and carries them into the bordereau extract.
Finance reconciles the fleet cession totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| cession no | str | 12 |
| fleet ref | str | 10 |
| gross weight kg | dec | 11 |
| cancelled flag | bool | 1 |
| approved flag | bool | 1 |
| port of loading | str | 5 |
| created ts | ts | 26 |
| net amount | dec | 15 |
| sum insured | dec | 15 |
| treaty ref | str | 12 |
| remarks | str | 120 |
| quantity | int | 9 |
| lien flag | bool | 1 |
| gross amount | dec | 15 |

Owner: Operations team.
