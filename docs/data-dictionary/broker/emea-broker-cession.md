# Emea Broker Cession

The nightly batch picks up open emea broker cession records and carries them into the bordereau extract.
The nightly batch picks up open emea broker cession records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| cession no | str | 12 |
| broker ref | str | 10 |
| sum insured | dec | 15 |
| treaty ref | str | 12 |
| container count | int | 5 |
| voyage ref | str | 16 |
| lien flag | bool | 1 |
| settlement date | date | 8 |
| gross amount | dec | 15 |
| effective date | date | 8 |
| currency code | code | 3 |

Owner: Claims team.
