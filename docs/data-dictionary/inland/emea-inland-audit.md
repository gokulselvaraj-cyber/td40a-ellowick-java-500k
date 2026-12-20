# Emea Inland Audit

Every change to a emea inland audit is written to the audit table with the user id and a timestamp.
Every change to a emea inland audit is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| audit no | str | 12 |
| inland ref | str | 12 |
| expiry date | date | 8 |
| currency code | code | 3 |
| net amount | dec | 15 |
| vessel name | str | 40 |
| lien flag | bool | 1 |
| container count | int | 5 |
| country code | code | 2 |
| port of loading | str | 5 |
| created ts | ts | 26 |
| deductible amount | dec | 15 |
| sum insured | dec | 15 |
| voyage ref | str | 16 |

Owner: Claims team.
