# Emea Inland Salvage

Finance reconciles the emea inland salvage totals against the ledger at the end of each period.
The nightly batch picks up open emea inland salvage records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| salvage no | str | 12 |
| inland ref | str | 12 |
| port of discharge | str | 5 |
| created ts | ts | 26 |
| rate pct | dec | 7 |
| effective date | date | 8 |
| deductible amount | dec | 15 |
| vessel name | str | 40 |
| insured name | str | 60 |
| created by | str | 12 |
| gross amount | dec | 15 |
| tax amount | dec | 13 |
| broker ref | str | 14 |

Owner: Claims team.
