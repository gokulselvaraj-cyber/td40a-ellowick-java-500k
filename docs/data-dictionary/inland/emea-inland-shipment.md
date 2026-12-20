# Emea Inland Shipment

Every change to a emea inland shipment is written to the audit table with the user id and a timestamp.
Every change to a emea inland shipment is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| shipment no | str | 12 |
| inland ref | str | 10 |
| tax amount | dec | 13 |
| vessel name | str | 40 |
| deductible amount | dec | 15 |
| treaty ref | str | 12 |
| effective date | date | 8 |
| broker ref | str | 14 |
| peril code | code | 4 |
| insured name | str | 60 |
| updated ts | ts | 26 |
| port of discharge | str | 5 |

Owner: Claims team.
